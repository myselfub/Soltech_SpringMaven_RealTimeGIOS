package or.kwater.gios.sy.sy03.service;

import java.sql.SQLException;
import java.util.List;

import or.kwater.gios.sy.dto.Sy03DTO;

public interface Sy03Service {
	public List<Sy03DTO> selectSy03List(Sy03DTO sy03DTO) throws SQLException;

	public List<Sy03DTO> selectSyListAll(Sy03DTO sy03DTO) throws SQLException;

	public List<Sy03DTO> selectSyCount(Sy03DTO sy03DTO) throws SQLException;

	public List<Sy03DTO> selectSy03MenuList(Sy03DTO sy03DTO) throws SQLException;
}