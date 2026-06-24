package or.kwater.gios.al.al01.service;

import java.sql.SQLException;
import java.util.List;

import or.kwater.gios.al.dto.Al01DTO;

public interface Al01Service {
	public List<Al01DTO> selectAl01ArmList(Al01DTO al01DTO) throws SQLException;

	public List<Al01DTO> selectAl01ArmList2(Al01DTO al01DTO) throws SQLException;
}