package or.kwater.gios.mn.mn01.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.mn.dto.Mn01DTO;

@Mapper
public interface Mn01Mapper {
	public List<Mn01DTO> selectMn01DataList(Mn01DTO mn01dto) throws SQLException;

	public List<Mn01DTO> selectMn01Data(Mn01DTO mn01DTO) throws SQLException;

	public int insertMn01(Mn01DTO mn01DTO) throws SQLException;

	public int updateMn01(Mn01DTO mn01DTO) throws SQLException;

	public int deleteMn01(Mn01DTO mn01dto) throws SQLException;
}
