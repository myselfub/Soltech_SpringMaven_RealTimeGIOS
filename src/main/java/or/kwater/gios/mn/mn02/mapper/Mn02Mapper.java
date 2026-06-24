package or.kwater.gios.mn.mn02.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.mn.dto.Mn02DTO;

@Mapper
public interface Mn02Mapper {
	public List<Mn02DTO> selectMn02List(Mn02DTO mn02DTO) throws SQLException;

	public List<Mn02DTO> selectMn02(Mn02DTO mn02DTO) throws SQLException;

	public int selectMn02Version(Mn02DTO mn02DTO) throws SQLException;

	public int selectMn02No(Mn02DTO mn02DTO) throws SQLException;

	public int insertMn02(Mn02DTO mn02DTO) throws SQLException;

	public int insertNewVersionMn02(Mn02DTO mn02DTO) throws SQLException;

	public int updateMn02(Mn02DTO mn02DTO) throws SQLException;

	public int deleteMn02(Mn02DTO mn02DTO) throws SQLException;

	public int deleteMn02Version(Mn02DTO mn02DTO) throws SQLException;

	public Mn02DTO selectMn02NewVersion(Mn02DTO mn02DTO) throws SQLException;

	public List<Mn02DTO> selectMn02VersionList(Mn02DTO mn02DTO) throws SQLException;
}