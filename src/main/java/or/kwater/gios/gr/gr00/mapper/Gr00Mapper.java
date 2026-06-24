package or.kwater.gios.gr.gr00.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.gr.dto.Gr00DTO;;

@Mapper
public interface Gr00Mapper {
	public List<Gr00DTO> selectGr00PlantCodeList(Gr00DTO gr00DTO) throws SQLException;

	public List<Gr00DTO> selectGr00GbnCodeList(Gr00DTO gr00DTO) throws SQLException;

	public List<Gr00DTO> selectGr00GbnCodeDetailCode(Gr00DTO gr00DTO) throws SQLException;

	public List<Gr00DTO> selectGr00ModelGbn(Gr00DTO gr00dto) throws SQLException;

	public List<Gr00DTO> selectGr00SiteGbn(Gr00DTO gr00dto) throws SQLException;

	public List<Gr00DTO> selectGr00ChangedAreaCode(Gr00DTO gr00dto) throws SQLException;

	public List<Gr00DTO> selectGr00ChangedPwPltCode(Gr00DTO gr00dto) throws SQLException;

	public List<Gr00DTO> selectGr00ChangedMjCatCode(Gr00DTO gr00dto) throws SQLException;

	public List<Gr00DTO> selectGr00ChangedSbCatCode(Gr00DTO gr00dto) throws SQLException;

	public List<Gr00DTO> selectGr00ChangedHostCode(Gr00DTO gr00dto) throws SQLException;
}