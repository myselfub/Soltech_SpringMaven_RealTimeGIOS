package or.kwater.gios.common.login.service;

import java.sql.SQLException;
import java.util.Map;

import or.kwater.gios.web.common.dto.LoginDTO;

public interface LoginService {
	public LoginDTO loginById(LoginDTO loginDTO) throws SQLException;

	public LoginDTO loginByEmpNo(LoginDTO loginDTO) throws SQLException;

	public LoginDTO loginByIdAndPwd(LoginDTO loginDTO) throws SQLException;

	public LoginDTO loginByEmpNoAndPwd(LoginDTO loginDTO) throws SQLException;

	public void loginSms(Map<String, String> map) throws SQLException;

	public int lastLoginTime(LoginDTO loginDTO) throws SQLException;
}