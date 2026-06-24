package or.kwater.gios.sr.sr02.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.sr.dto.Sr00DTO;
import or.kwater.gios.sr.dto.Sr02DTO;

@Mapper
public interface Sr02Mapper {
	public List<Sr00DTO> selectPlantList(Sr00DTO sr00dto) throws SQLException;

	public List<Sr02DTO> selectSr02_AI(Sr02DTO sr02dto) throws SQLException;

	public List<Sr02DTO> selectSr02_AO(Sr02DTO sr02dto) throws SQLException;

	public List<Sr02DTO> selectSr02_DI(Sr02DTO sr02dto) throws SQLException;

	public List<Sr02DTO> selectSr02_DO(Sr02DTO sr02dto) throws SQLException;

	public List<Sr02DTO> selectSr02_CA(Sr02DTO sr02dto) throws SQLException;
}