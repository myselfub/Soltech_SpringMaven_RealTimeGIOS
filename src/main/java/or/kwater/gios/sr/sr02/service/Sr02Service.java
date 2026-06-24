package or.kwater.gios.sr.sr02.service;

import java.sql.SQLException;
import java.util.List;

import or.kwater.gios.sr.dto.Sr00DTO;
import or.kwater.gios.sr.dto.Sr02DTO;

public interface Sr02Service {
	public List<Sr00DTO> selectPlantList(Sr00DTO sr00dto) throws SQLException;

	public List<Sr02DTO> getSr02_AI(Sr02DTO sr02dto) throws SQLException;

	public List<Sr02DTO> getSr02_AO(Sr02DTO sr02dto) throws SQLException;

	public List<Sr02DTO> getSr02_DI(Sr02DTO sr02dto) throws SQLException;

	public List<Sr02DTO> getSr02_DO(Sr02DTO sr02dto) throws SQLException;

	public List<Sr02DTO> getSr02_CA(Sr02DTO sr02dto) throws SQLException;
}