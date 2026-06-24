package or.kwater.gios.gr.gr01.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.gr.dto.Gr01DTO;;

@Mapper
public interface Gr01Mapper {
	public List<Gr01DTO> selectGr01DataList(Gr01DTO gr01DTO) throws SQLException;

	public List<Gr01DTO> selectGr01Data(Gr01DTO gr01DTO) throws SQLException;

	public int insertGr01(Gr01DTO gr01DTO) throws SQLException;

	public int updateGr01(Gr01DTO gr01DTO) throws SQLException;

	public int deleteGr01(Gr01DTO gr01dto) throws SQLException;
}