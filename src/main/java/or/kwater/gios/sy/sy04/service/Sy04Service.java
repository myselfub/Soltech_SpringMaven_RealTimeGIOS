package or.kwater.gios.sy.sy04.service;

import java.sql.SQLException;
import java.util.List;

import or.kwater.gios.sy.dto.Sy04DTO;

public interface Sy04Service {
	public List<Sy04DTO> selectSy04User() throws SQLException;

	public List<Sy04DTO> selectSy04Day(Sy04DTO sy04dto) throws SQLException;

	public List<Sy04DTO> selectSy04PageView(Sy04DTO sy04dto) throws SQLException;

	public List<Sy04DTO> selectSy04Device(Sy04DTO sy04dto) throws SQLException;

	public List<Sy04DTO> selectSy04Browser(Sy04DTO sy04dto) throws SQLException;
}