package or.kwater.gios.common;

import java.io.IOException;
import java.io.UnsupportedEncodingException;

import javax.annotation.Resource;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.mobile.device.Device;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.fasoo.adk.crypto.JCryptoEncDec;
import com.fasoo.crypto.InvalidCipherTextException;

import egovframework.rte.fdl.property.EgovPropertyService;
import or.kwater.gios.common.login.service.LoginService;
import or.kwater.gios.common.menu.service.MenuService;
import or.kwater.gios.web.common.dto.LoginDTO;
import or.kwater.gios.web.utils.service.SecurityService;

@Controller
public class HomeController {
	@Resource(name = "menuService")
	private MenuService menuService;
	@Resource(name = "loginService")
	private LoginService loginService;
	@Resource(name = "securityService")
	private SecurityService securityService;
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/*******************************************************************************
	 * Home
	 * 
	 * @author SoltechSystem 김유빈
	 * @since 2021-12-13
	 * @return JSP페이지명
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/home", method = RequestMethod.GET)
	public String home(HttpServletRequest request, HttpServletResponse response, HttpSession session, Device device,
			Model model, @RequestParam(value = "empno", required = false, defaultValue = "") String empNo)
			throws Exception {
		String jspPage = "gios";
		String serverDomain = propertiesService.getString("mobileServerDomain");
		String serverIp = propertiesService.getString("mobileServerIp");
		boolean isMobile = false;

		if (request.getServerName() != null
				&& (request.getServerName().equals(serverDomain) || request.getServerName().equals(serverIp))) {
			isMobile = true;
			if (device.isNormal() || request.getServerName().equals(serverIp)) {
				// 2024-02-14 jgs 추가. 모바일 PC, IP로 접근 불가능하도록 수정
				jspPage = "block";
				return jspPage;
			}
		}
		if (device.isMobile() || device.isTablet() || isMobile) {
			String usr_id = (String) session.getAttribute("usr_id");
			if (usr_id == null || "".equals(usr_id)) {
				jspPage = "redirect:/login";
			} else {
				jspPage = "m_gios";
				model.addAttribute("movePage", "/resources/views/ws/mb/mb_layout.xml");
			}
		} else {
			boolean redirectHome = false;
			if (empNo != null && !"".equals(empNo)) { // empno=15C9E07120694B97CE6DAC4A5411F525
				JCryptoEncDec crypto = new JCryptoEncDec();
				String ssokey = propertiesService.getString("fasoo.sso.key");
				crypto.SetKeyValue(ssokey);
				String decodeEmpNo = "";
				LoginDTO loginDTO = new LoginDTO();
				try {
					decodeEmpNo = crypto.decryptDecString(empNo);
					loginDTO.setEmp_no(decodeEmpNo);
					loginDTO = loginService.loginByEmpNo(loginDTO);
					if (session.getAttribute("usr_id") == null || "".equals(session.getAttribute("usr_id"))) {
						if (loginDTO != null) {
							String usr_id = loginDTO.getUsr_id();
							if (usr_id != null && !"".equals(usr_id)) {
								Authentication auth = new UsernamePasswordAuthenticationToken(loginDTO, "",
										loginDTO.getAuthorities());
								SecurityContext securityContext = SecurityContextHolder.getContext();
								securityContext.setAuthentication(auth);
								session.setAttribute("SPRING_SECURITY_CONTEXT", securityContext);
								securityService.onAuthenticationSuccess(request, response, auth);
							} else {
								redirectHome = true;
							}
						} else {
							redirectHome = true;
						}
					}
				} catch (UnsupportedEncodingException | IllegalArgumentException | InvalidCipherTextException e) {
					System.err.println(this.getClass().getName() + " : Decode Exception");
				} catch (IOException | ServletException e) {
					System.err.println(this.getClass().getName() + " : Auth Exception");
				} catch (Exception e) {
					System.err.println(this.getClass().getName() + " : Not Matched");
					redirectHome = true;
				}
				if (redirectHome) {
					jspPage = "redirect:/";
				} else {
					jspPage = "redirect:/login";
				}
			} else {
				model.addAttribute("movePage", "/resources/views/ws/common/layout.xml");
			}
		}

		return jspPage;
	}

	@RequestMapping(value = "/error", method = RequestMethod.GET)
	public String error(Model model) throws Exception {
		model.addAttribute("movePage", "");

		return "error";
	}
}