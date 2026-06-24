package or.kwater.gios.web.utils.service;

import java.sql.SQLException;

import or.kwater.gios.web.common.dto.LogAopDTO;

public interface LogAopService {
	public int insertLog(LogAopDTO logAopDTO) throws SQLException;
}