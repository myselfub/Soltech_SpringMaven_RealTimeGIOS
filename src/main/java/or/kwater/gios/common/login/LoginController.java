package or.kwater.gios.common.login;

import java.util.HashMap;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.codehaus.jackson.map.ObjectMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mobile.device.Device;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import egovframework.rte.fdl.property.EgovPropertyService;
import or.kwater.gios.common.login.service.LoginService;
import or.kwater.gios.sy.dto.Sy01DTO;
import or.kwater.gios.sy.sy01.service.Sy01Service;
import or.kwater.gios.web.common.dto.LoginDTO;
import or.kwater.gios.web.utils.CommonUtil;

@Controller
public class LoginController {
	@Resource(name = "loginService")
	private LoginService loginService;
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/*******************************************************************************
	 * 로그인 페이지 이동
	 * 
	 * @author SoltechSystem 김유빈
	 * @since 2022-06-01
	 * @return JSP 페이지
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/login", method = RequestMethod.GET)
	public String login(HttpServletRequest request, HttpServletResponse response, HttpSession session, Device device,
			Model model) throws Exception {
		String jspPage = "";
		String usr_id = (String) session.getAttribute("usr_id");
		String serverDomain = propertiesService.getString("mobileServerDomain");
		String serverIp = propertiesService.getString("mobileServerIp");
		boolean isMobile = false;
		if (request.getServerName() != null
				&& (request.getServerName().equals(serverDomain) || request.getServerName().equals(serverIp))) {
			isMobile = true;
		}
		if (device.isMobile() || device.isTablet() || isMobile) {
			jspPage = "m_gios";
			if (usr_id == null || "".equals(usr_id)) {
				session.invalidate();
				model.addAttribute("movePage", "/resources/views/ws/mb/mb_login.xml");
			} else {
				jspPage = "redirect:/";
			}
		} else {
			jspPage = "login";
			if (usr_id == null || "".equals(usr_id)) {
				model.addAttribute("redirectQuery", "login");
			}
		}

		return jspPage;
	}

	/*******************************************************************************
	 * 모바일 로그인 1차인증
	 * 
	 * @author SoltechSystem 최범석
	 * @since 2022-07-01
	 * @return resultCode
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/login-mobile", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> loginMobile(HttpServletRequest request, HttpServletResponse response,
			@RequestBody Map<String, Map<String, Object>> reqData, Device device) throws Exception {
		if (device == null || (!device.isMobile() && !device.isTablet())) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.NOT_FOUND);
		}
		HttpSession session = request.getSession();
		LoginDTO loginDTO = new LoginDTO();
		LoginDTO resultDTO = new LoginDTO();
		ObjectMapper mapper = new ObjectMapper();
		loginDTO = mapper.convertValue(reqData.get("loginData"), LoginDTO.class);
		Map<String, Object> result = new HashMap<>();
		Map<String, String> resultMsg = new HashMap<>();
		Map<String, String> smsMap = new HashMap<>();
		loginDTO.setEmp_no(loginDTO.getUsr_id());
		loginDTO.setUsr_pw(CommonUtil.getSHA512(loginDTO.getUsr_pw()));
		resultDTO = loginService.loginByEmpNoAndPwd(loginDTO);
		// resultDTO = loginService.loginByIdAndPwd(loginDTO);
		String status = resultDTO.getLogin_status();
		String toPhoneNum = resultDTO.getMobile_phone();

		if (CommonUtil.isValid(toPhoneNum)) {
			String loginOTPCode = CommonUtil.randomNum(6);
			if (loginOTPCode == null) {
				return new ResponseEntity<Map<String, Object>>(HttpStatus.INTERNAL_SERVER_ERROR);
			}
			smsMap.put("to_phone_num", toPhoneNum);
			smsMap.put("to_name", resultDTO.getUsr_nm());
			smsMap.put("sms_msg", propertiesService.getString("loginOTPAuthSmsMsgPrefix") + loginOTPCode
					+ propertiesService.getString("loginOTPAuthSmsMsgSuffix"));
			smsMap.put("tag_id", propertiesService.getString("loginOTPAuthSmsTagId"));
			smsMap.put("from_phone_num", propertiesService.getString("loginOTPAuthSmsFromNumber"));
			loginService.loginSms(smsMap);

			if (device != null && (device.isMobile() || device.isTablet())) {
				session.setAttribute("login_otp_code", loginOTPCode);
				session.setMaxInactiveInterval(5 * 60);
			}
		} else if ("success".equals(status)) {
			status = "errorSms";
		}

		if ("success".equals(status)) {
			resultMsg.put("status", status);
			resultMsg.put("msg", "SMS 인증번호 입력");
			result.put("resultMsg", resultMsg);
		} else if ("error".equals(status)) {
			resultMsg.put("errorItem", "PASSWORD");
			resultMsg.put("msg", "사용자 정보 또는 비밀번호가 잘못되었습니다.");
			resultMsg.put("status", status);
			result.put("resultMsg", resultMsg);
		} else if ("errorSms".equals(status)) {
			resultMsg.put("errorItem", "MOBILEPHONE");
			resultMsg.put("msg", "2차 인증 실패(휴대폰 번호 미등록)");
			resultMsg.put("status", status);
			result.put("resultMsg", resultMsg);
		} else {
			resultMsg.put("errorItem", "ID");
			resultMsg.put("msg", "사용자 정보 또는 비밀번호가 잘못되었습니다.");
			resultMsg.put("status", status);
			result.put("resultMsg", resultMsg);
		}
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 모바일 로그인 2차인증
	 * 
	 * @author SoltechSystem 최범석
	 * @since 2022-07-01
	 * @return resultCode
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/login-otp", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> loginOTP(HttpServletRequest request, HttpServletResponse response,
			Device device, @RequestBody Map<String, Map<String, Object>> reqData) throws Exception {
		if (device == null || (!device.isMobile() && !device.isTablet())) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.NOT_FOUND);
		}
		HttpSession session = request.getSession();
		LoginDTO loginDTO = new LoginDTO();
		ObjectMapper mapper = new ObjectMapper();
		loginDTO = mapper.convertValue(reqData.get("loginData"), LoginDTO.class);
		Map<String, Object> result = new HashMap<>();
		Map<String, String> resultMsg = new HashMap<>();
		String status = "";

		if (loginDTO.getLogin_otp_code().equals(session.getAttribute("login_otp_code"))) {
			status = "success";
		} else {
			status = "error";
		}

		if ("success".equals(status)) {
			resultMsg.put("status", status);
			resultMsg.put("msg", "인증 성공");
			result.put("resultMsg", resultMsg);
		} else {
			resultMsg.put("status", status);
			resultMsg.put("msg", "인증번호가 일치하지않습니다.");
			result.put("resultMsg", resultMsg);
		}
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@Deprecated
	// @RequestMapping(value = "/login", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> login(@RequestBody Map<String, Map<String, Object>> reqData,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		LoginDTO loginDTO = new LoginDTO();
		LoginDTO resultDTO = new LoginDTO();
		ObjectMapper mapper = new ObjectMapper();
		loginDTO = mapper.convertValue(reqData.get("loginData"), LoginDTO.class);
		Map<String, Object> result = new HashMap<>();
		Map<String, String> resultMsg = new HashMap<>();
		loginDTO.setUsr_pw(CommonUtil.getSHA512(loginDTO.getUsr_pw()));
		resultDTO = loginService.loginByIdAndPwd(loginDTO);
		String status = resultDTO.getLogin_status();

		if ("success".equals(status)) {
			resultMsg.put("status", status);
			resultMsg.put("msg", "로그인 성공");
			result.put("resultMsg", resultMsg);
		} else if ("error".equals(status)) {
			resultMsg.put("errorItem", "PASSWORD");
			resultMsg.put("msg", "로그인 실패(패스워드 불일치)");
			resultMsg.put("status", status);
			result.put("resultMsg", resultMsg);
		} else {
			resultMsg.put("errorItem", "ID");
			resultMsg.put("msg", "사용자 정보가 존재하지 않습니다.");
			resultMsg.put("status", status);
			result.put("resultMsg", resultMsg);
		}
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = "/logout", method = RequestMethod.GET)
	public String logout(HttpSession session, HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		if (auth != null && auth.isAuthenticated()) {
			new SecurityContextLogoutHandler().logout(request, response, auth);
		}
		session.invalidate();

		return "redirect:/";
	}

	/*******************************************************************************
	 * 로그인 -> 사용자 90일 경과 패스워드 변경
	 * 
	 * @author 정기석
	 * @since 2023-05-10
	 * @serial Sy01DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@Resource(name = "sy01Service")
	private Sy01Service sy01Service;
	@RequestMapping(value = "/login-pw-change", method = RequestMethod.PUT)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> updateSyPw(@RequestBody Map<String, Map<String, Object>> param) throws Exception {
		ObjectMapper mapper = new ObjectMapper();
		Map<String, Object> result = new HashMap<String, Object>();
		Sy01DTO sy01DTO = mapper.convertValue(param.get("updatePass"), Sy01DTO.class);

		String prePw = sy01DTO.getPre_pw();
		String pw = sy01DTO.getUsr_pw();

		if (!"".equals(pw) && pw.matches("^(?=.*?[#?!@$%^&*-]).{9,}$") && !pw.equals(prePw)) {
			sy01DTO.setUsr_pw(CommonUtil.getSHA512(sy01DTO.getUsr_pw()));
			sy01Service.updateSyPw(sy01DTO);
			result.put("ok", true);
			result.put("msg", "수정되었습니다.");
			//return new ResponseEntity<Map<String, Object>>(result, HttpStatus.NO_CONTENT);
		} else {
			result.put("ok", false);
			result.put("msg", "비밀번호를 확인해주세요.");
		}
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}
}