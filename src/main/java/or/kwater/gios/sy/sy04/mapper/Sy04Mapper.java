package or.kwater.gios.sy.sy04.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.sy.dto.Sy04DTO;

@Mapper
public interface Sy04Mapper {
	public List<Sy04DTO> selectSy04User() throws SQLException;

	public List<Sy04DTO> selectSy04Day(Sy04DTO sy04dto) throws SQLException;

	public List<Sy04DTO> selectSy04PageView(Sy04DTO sy04dto) throws SQLException;

	public List<Sy04DTO> selectSy04Device(Sy04DTO sy04dto) throws SQLException;

	public List<Sy04DTO> selectSy04Browser(Sy04DTO sy04dto) throws SQLException;
}