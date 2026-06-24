package or.kwater.gios.sy.sy03.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.sy.dto.Sy03DTO;

@Mapper
public interface Sy03Mapper {
	public List<Sy03DTO> selectSy03List(Sy03DTO sy03DTO) throws SQLException;

	public List<Sy03DTO> selectSyListAll(Sy03DTO sy03DTO) throws SQLException;

	public List<Sy03DTO> selectSyCount(Sy03DTO sy03DTO) throws SQLException;

	public List<Sy03DTO> selectSy03MenuList(Sy03DTO sy03DTO) throws SQLException;
}