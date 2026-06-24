package or.kwater.gios.gr.gr06.service;

import java.sql.SQLException;
import java.util.List;

import or.kwater.gios.gr.dto.Gr06DTO;

public interface Gr06Service {
	public List<Gr06DTO> selectGr060100List(Gr06DTO gr06dto) throws SQLException;

	public List<Gr06DTO> selectGr060200List(Gr06DTO gr06dto) throws SQLException;

	public List<Gr06DTO> selectGroupList(Gr06DTO gr06dto) throws SQLException;

	public List<Gr06DTO> selectPlantList(Gr06DTO gr06dto) throws SQLException;

	public List<Gr06DTO> selectCategoryList(Gr06DTO gr06dto) throws SQLException;

	public List<Gr06DTO> selectGr060300List(Gr06DTO gr06dto) throws SQLException;
}