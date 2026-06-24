package or.kwater.gios.gr.gr06.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.gr.dto.Gr06DTO;

@Mapper
public interface Gr06Mapper {
	public List<Gr06DTO> selectGr060100List(Gr06DTO gr06dto) throws SQLException;

	public List<Gr06DTO> selectGr060200List(Gr06DTO gr06dto) throws SQLException;

	public List<Gr06DTO> selectGroupList(Gr06DTO gr06dto) throws SQLException;

	public List<Gr06DTO> selectPlantList(Gr06DTO gr06dto) throws SQLException;

	public List<Gr06DTO> selectCategoryList(Gr06DTO gr06dto) throws SQLException;

	public List<Gr06DTO> selectGr060300List(Gr06DTO gr06dto) throws SQLException;
}