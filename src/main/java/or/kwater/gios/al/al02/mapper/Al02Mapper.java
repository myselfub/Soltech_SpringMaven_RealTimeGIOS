package or.kwater.gios.al.al02.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.al.dto.Al02DTO;

@Mapper
public interface Al02Mapper {
	public List<Al02DTO> selectAl02ArmList(Al02DTO al02dto) throws SQLException;

	public List<Al02DTO> selectAl02ArmAllList(Al02DTO al02dto) throws SQLException;

	public int upsertAl02RsAt(Al02DTO al02DTO) throws SQLException;

	public List<Al02DTO> selectAl02EventList(Al02DTO al02dto) throws SQLException;

	public List<Al02DTO> selectAl02EventAllList(Al02DTO al02dto) throws SQLException;

	public List<Al02DTO> selectAlEventCount(Al02DTO al02DTO) throws SQLException;

	public List<Al02DTO> selectAl02SmsList(Al02DTO al02DTO) throws SQLException;

	public List<Al02DTO> selectAl02SmsAllList(Al02DTO al02DTO) throws SQLException;
}