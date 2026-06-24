package or.kwater.gios.common.login.service;

import java.sql.SQLException;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.common.login.mapper.LoginMapper;
import or.kwater.gios.web.common.dto.LoginDTO;

@Service("loginService")
public class LoginServiceImpl extends EgovAbstractServiceImpl implements LoginService {
	@Resource(name = "loginMapper")
	private LoginMapper loginMapper;

	@Override
	public LoginDTO loginById(LoginDTO loginDTO) throws SQLException {
		return loginMapper.loginById(loginDTO);
	}

	@Override
	public LoginDTO loginByEmpNo(LoginDTO loginDTO) throws SQLException {
		return loginMapper.loginByEmpNo(loginDTO);
	}

	@Override
	public LoginDTO loginByIdAndPwd(LoginDTO loginDTO) throws SQLException {
		LoginDTO resultDTO = loginMapper.loginByIdAndPwd(loginDTO);
		// 사용자가 존재하지 않을 경우
		if (resultDTO == null) {
			resultDTO = new LoginDTO();
			resultDTO.setLogin_status("notexist");

			// 사용자가 존재할 경우
		} else {
			String PASSWORD = (String) resultDTO.getUsr_pw();
			String reqPASSWORD = (String) loginDTO.getUsr_pw();

			// 패스워드 일치
			if (PASSWORD.equals(reqPASSWORD)) {

				resultDTO.setUsr_pw("");
				resultDTO.setLogin_status("success");
			} else { // 패스워드 불일치
				resultDTO.setLogin_status("error");
			}
		}
		return resultDTO;
	}

	@Override
	public LoginDTO loginByEmpNoAndPwd(LoginDTO loginDTO) throws SQLException {
		LoginDTO resultDTO = loginMapper.loginByEmpNoAndPwd(loginDTO);
		// 사용자가 존재하지 않을 경우
		if (resultDTO == null) {
			resultDTO = new LoginDTO();
			resultDTO.setLogin_status("notexist");

			// 사용자가 존재할 경우
		} else {
			String PASSWORD = (String) resultDTO.getUsr_pw();
			String reqPASSWORD = (String) loginDTO.getUsr_pw();

			// 패스워드 일치
			if (PASSWORD.equals(reqPASSWORD)) {

				resultDTO.setUsr_pw("");
				resultDTO.setLogin_status("success");

			} else { // 패스워드 불일치
				resultDTO.setLogin_status("error");
			}
		}
		return resultDTO;
	}

	@Override
	public void loginSms(Map<String, String> map) throws SQLException {
		loginMapper.loginSms(map);
	}

	@Override
	public int lastLoginTime(LoginDTO loginDTO) throws SQLException {
		return loginMapper.lastLoginTime(loginDTO);
	}
}