package or.kwater.gios.al.al04.service;

import java.sql.SQLException;
import java.util.List;

import or.kwater.gios.al.dto.Al04DTO;

public interface Al04Service {
	public List<Al04DTO> selectAl04UserSmsList(Al04DTO al04DTO) throws SQLException;
}