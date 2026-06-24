package or.kwater.gios.web.utils.service;

import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang3.StringEscapeUtils;
import org.springframework.http.MediaType;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.http.server.ServletServerHttpResponse;
import org.springframework.mobile.device.Device;
import org.springframework.mobile.device.DeviceUtils;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.authentication.logout.LogoutSuccessHandler;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Service;

import or.kwater.gios.common.login.service.LoginService;
import or.kwater.gios.web.common.dto.LoginDTO;
import or.kwater.gios.web.utils.CommonUtil;
import or.kwater.gios.web.utils.LogAop;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Service
public class SecurityService implements UserDetailsService, AuthenticationProvider, AuthenticationSuccessHandler,
		AuthenticationFailureHandler, AccessDeniedHandler, LogoutSuccessHandler {
	@Resource(name = "loginService")
	private LoginService loginService;
	@Resource(name = "logAop")
	private LogAop logAop;

	/*******************************************************************************
	 * User 정보로 로그인 UserDetailsService(SpringSecurity)의 로그인 과정
	 * 
	 * @author SoltechSystem 김유빈
	 * @since 2022-06-01
	 * @serial {@link LoginDTO}
	 * @return LoginDTO extends UserDetails 로그인 정보
	 * @throws UsernameNotFoundException
	 * @version 1.0.0
	 * @contents 22.07.25 usr_id => emp_no로 변경
	 */
	@Override
	public UserDetails loadUserByUsername(String usr_id) throws UsernameNotFoundException {
		LoginDTO resultDTO = null;
		LoginDTO loginDTO = new LoginDTO();
		loginDTO.setUsr_id(usr_id);
		loginDTO.setEmp_no(loginDTO.getUsr_id());
		try {
			// resultDTO = loginService.loginById(loginDTO);
			resultDTO = loginService.loginByEmpNo(loginDTO);
		} catch (SQLException e) {
			System.err.println(this.getClass().getName() + " : Exception");
			throw new UsernameNotFoundException("Query Exception");
		}
		if (resultDTO == null || resultDTO.getUsr_id() == null || "".equals(resultDTO.getUsr_id())) {
			throw new UsernameNotFoundException(usr_id + " EmpNo Missmatch");
		}

		return resultDTO;
	}

	/*******************************************************************************
	 * login(POST) 접속 처리 AuthenticationProvider(SpringSecurity)의 로그인 처리
	 * 
	 * @author SoltechSystem 김유빈
	 * @since 2022-06-01
	 * @serial {@link LoginDTO}
	 * @return Authentication 로그인 정보 및 토큰
	 * @throws AuthenticationException
	 * @version 1.0.0
	 * @contents 22.07.25 usr_id => emp_no로 변경
	 */
	@Override
	public Authentication authenticate(Authentication auth) throws AuthenticationException, BadCredentialsException {
		String usr_id = (String) auth.getPrincipal();
		String usr_pw = (String) auth.getCredentials();
		LoginDTO loginDTO = (LoginDTO) loadUserByUsername(usr_id);
		String sha_pw = "";
		try {
			usr_pw = StringEscapeUtils.unescapeHtml4(usr_pw);
			sha_pw = CommonUtil.getSHA512(usr_pw);
		} catch (NoSuchAlgorithmException nsae) {
			System.err.println(this.getClass().getName() + " : Encode Exception");
			throw new BadCredentialsException("Encode Exception");
		}
		if (loginDTO == null || !sha_pw.equals(loginDTO.getUsr_pw())) {
			throw new BadCredentialsException(usr_id + " Password Missmatch");
		}

		return new UsernamePasswordAuthenticationToken(loginDTO, "", loginDTO.getAuthorities());
	}

	/*******************************************************************************
	 * UsernamePasswordAuthenticationToken을 지원하는지 확인
	 * AuthenticationProvider(SpringSecurity)의 로그인 기능
	 * 
	 * @author SoltechSystem 김유빈
	 * @since 2022-06-01
	 * @return boolean 지원 유무
	 * @version 1.0.0
	 * @contents
	 */
	@Override
	public boolean supports(Class<?> auth) {
		return UsernamePasswordAuthenticationToken.class.equals(auth);
	}

	/*******************************************************************************
	 * Login 성공시 처리 AuthenticationSuccessHandler(SpringSecurity)의 로그인 성공 처리
	 * 
	 * @author SoltechSystem 김유빈
	 * @since 2022-06-01
	 * @serial {@link LoginDTO}
	 * @throws AuthenticationException
	 * @version 1.0.0
	 * @contents
	 */
	@Override
	public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication auth)
			throws IOException, ServletException {
		LoginDTO loginDTO = (LoginDTO) auth.getPrincipal();
		String roll_grp_id = auth.getAuthorities().toString();
		HttpSession session = request.getSession();
		session.setAttribute("usr_id", loginDTO.getUsr_id());
		session.setAttribute("emp_no", loginDTO.getEmp_no());
		session.setAttribute("roll_grp_id", loginDTO.getAuthoritiesCode(roll_grp_id));
		session.setAttribute("duty", loginDTO.getDuty());
		((LoginDTO) auth.getPrincipal()).setSession_time(Long.toHexString(request.getSession().getCreationTime()));
		((LoginDTO) auth.getPrincipal()).setSession_id(request.getSession().getId());
		// session.setAttribute("dept_code", "");

		// 로그아웃 없이 브라우저 종료시 처리를 위한 정보 세션
		if (request != null) {
			session.setAttribute("usr_device", DeviceUtils.getCurrentDevice(request));
			session.setAttribute("usr_ip", logAop.getClientIP(request));
			session.setAttribute("usr_agent", request.getHeader("User-Agent"));
		}

		try {
			loginService.lastLoginTime(loginDTO);
		} catch (SQLException e) {
			System.err.println(this.getClass().getName() + " : SQL Exception");
		}

		Map<String, Object> result = new HashMap<String, Object>();
		Map<String, String> resultMsg = new HashMap<String, String>();

		/*
		 * // 마지막 접속 페이지 String redirect = request.getParameter("redirect"); if
		 * (redirect != null && "".equals(redirect)) { resultMsg.put("redirect",
		 * redirect); }
		 */

		resultMsg.put("code", "01");
		resultMsg.put("msg", "로그인 성공");
		resultMsg.put("check", "N");

		/** 패스워드 90일 경과 판별 */
		//현재 날짜 가져오기
		LocalDate now = LocalDate.now();

		//판별 데이터 가져오기
		if (loginDTO.getUsr_pw_date() != null) {
			String dataString = loginDTO.getUsr_pw_date();
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
			LocalDate dataDate = LocalDate.parse(dataString, formatter);

			//날짜 차이 계산
			long daysBetween = now.toEpochDay() - dataDate.toEpochDay();

			if (daysBetween >= 90) {
				resultMsg.put("msg", "비밀번호 변경일이 90일이 지났습니다.\n비밀번호를 변경해주세요");
				resultMsg.put("check", "Y");
			}
		} else {
			resultMsg.put("msg", "비밀번호 변경일이 90일이 지났습니다.\n비밀번호를 변경해주세요");
			resultMsg.put("check", "Y");
		}
		/** 패스워드 90일 경과 판별 끝 */

		result.put("resultMsg", resultMsg);

		MappingJackson2HttpMessageConverter jsonConverter = new MappingJackson2HttpMessageConverter();
		if (jsonConverter.canWrite(result.getClass(), MediaType.APPLICATION_JSON)) {
			jsonConverter.write(result, MediaType.APPLICATION_JSON, new ServletServerHttpResponse(response));
		}
	}

	/*******************************************************************************
	 * Login 실패시 처리 AuthenticationFailureHandler(SpringSecurity)의 로그인 실패 처리
	 * 
	 * @author SoltechSystem 김유빈
	 * @since 2022-06-01
	 * @throws IOException,
	 *             ServletException
	 * @version 1.0.0
	 * @contents
	 */
	@Override
	public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response,
			AuthenticationException authException) throws IOException, ServletException {
		String code = "";
		String msg = "";
		if (authException instanceof UsernameNotFoundException) { // 아이디
			code = "02";
			msg = "사용자 정보 또는 비밀번호가 잘못되었습니다.";
		} else if (authException instanceof BadCredentialsException) { // 비밀번호
			code = "03";
			msg = "사용자 정보 또는 비밀번호가 잘못되었습니다.";
		} else {
			code = "04";
			msg = "로그인 실패";
			System.err.println(authException.getClass() + " " + authException.getMessage());
		}

		Map<String, Object> result = new HashMap<String, Object>();
		Map<String, String> resultMsg = new HashMap<String, String>();
		resultMsg.put("code", code);
		resultMsg.put("msg", msg);
		result.put("resultMsg", resultMsg);

		MappingJackson2HttpMessageConverter jsonConverter = new MappingJackson2HttpMessageConverter();
		if (jsonConverter.canWrite(result.getClass(), MediaType.APPLICATION_JSON)) {
			jsonConverter.write(result, MediaType.APPLICATION_JSON, new ServletServerHttpResponse(response));
		}
	}

	/*******************************************************************************
	 * 접근권한이 없을 때 처리 AccessDeniedHandler(SpringSecurity)의 접근 거부 처리
	 * 
	 * @author SoltechSystem 김유빈
	 * @since 2022-06-01
	 * @throws IOException,
	 *             ServletException
	 * @version 1.0.0
	 * @contents
	 */
	@Override
	public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException accessException)
			throws IOException, ServletException {
		Device device = DeviceUtils.getCurrentDevice(request);
		if (device != null && (device.isMobile() || device.isTablet())) {
			response.sendRedirect("/login");
		} else {
			Map<String, Object> result = new HashMap<String, Object>();
			Map<String, String> resultMsg = new HashMap<String, String>();
			resultMsg.put("code", "403");
			resultMsg.put("msg", "접근 권한 없음");
			//result.put("resultMsg", resultMsg);
			//result.put("","");
			// 24.10.31 취약점 조치 관련 에러코드 및 결과코드 표출 방지를 위한 error 페이지 전환
			response.sendRedirect("/error");
			response.setStatus(HttpServletResponse.SC_FORBIDDEN);
			response.setContentType("application/json;charset=UTF-8");

			MappingJackson2HttpMessageConverter jsonConverter = new MappingJackson2HttpMessageConverter();
			if (jsonConverter.canWrite(result.getClass(), MediaType.APPLICATION_JSON)) {
				jsonConverter.write(result, MediaType.APPLICATION_JSON, new ServletServerHttpResponse(response));
			}
		}
	}

	/*******************************************************************************
	 * Logout 성공시 LogoutSuccessHandler(SpringSecurity)의 로그아웃 성공 처리
	 * 
	 * @author SoltechSystem 김유빈
	 * @since 2022-10-24
	 * @version 1.0.0
	 * @contents
	 */
	@Override
	public void onLogoutSuccess(HttpServletRequest request, HttpServletResponse response, Authentication auth)
			throws IOException, ServletException {
		try {
			Map<String, Object> param = new HashMap<String, Object>();
			param.put("point", this.getClass().getSimpleName() + ".onLogoutSuccess");
			param.put("usr_id", ((LoginDTO) auth.getPrincipal()).getUsr_id());
			param.put("session_time", ((LoginDTO) auth.getPrincipal()).getSession_time());
			param.put("session_id", ((LoginDTO) auth.getPrincipal()).getSession_id());
			logAop.insertLog(null, param);
		} catch (Exception e) {
			System.err.println(this.getClass().getName() + " : Log Exception");
		}
		if (auth != null && auth.isAuthenticated()) {
			new SecurityContextLogoutHandler().logout(request, response, auth);
			SecurityContextHolder.getContext().setAuthentication(null);
		}
		request.getSession().invalidate();

		response.setStatus(HttpServletResponse.SC_OK);
		response.sendRedirect("/");
	}
}