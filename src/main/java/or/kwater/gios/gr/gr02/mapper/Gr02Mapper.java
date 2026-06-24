package or.kwater.gios.gr.gr02.mapper;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.gr.dto.Gr0202DTO;
import or.kwater.gios.gr.dto.Gr02DTO;

@Mapper
public interface Gr02Mapper {
	public List<Gr02DTO> selectGr02List(Gr02DTO gr02dto) throws SQLException;

	public Map<String, Object> selectGr02Detail(Gr02DTO gr02dto) throws SQLException;

	public int insertGr02(Gr02DTO gr02dto) throws SQLException;

	public int updateGr02(Gr02DTO gr02dto) throws SQLException;

	public int deleteGr02(Gr02DTO gr02dto) throws SQLException;

	public List<Gr0202DTO> selectGr0202List(Gr0202DTO gr0202dto) throws SQLException;

	public int insertGr0202(Gr0202DTO gr0202dto) throws SQLException;
}