package or.kwater.gios.su.su01.service;

import java.sql.SQLException;
import java.util.List;

import or.kwater.gios.su.dto.Su01DTO;

public interface Su01Service {
	public Su01DTO setNowTime() throws SQLException;

	public List<Su01DTO> getArm(Su01DTO su01DTO) throws SQLException;

	public int setArm(Su01DTO su01DTO) throws SQLException;

	public List<Su01DTO> getGridData() throws SQLException;

	public List<Su01DTO> getHistoryData() throws SQLException;
}