package or.kwater.gios.ms.ms03.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.ms.dto.Ms03DTO;
import or.kwater.gios.ms.dto.Ms03DqtyDTO;
import or.kwater.gios.ms.dto.Ms03RecDTO;
import or.kwater.gios.ms.dto.Ms03RemarkDTO;

@Mapper
public interface Ms03Mapper {
	public List<Ms03DTO> selectMs03DataList(Ms03DTO ms03DTO) throws SQLException;

	public List<Ms03DqtyDTO> selectMs03DqtyDataList(Ms03DqtyDTO ms03DqtyDTO) throws SQLException;

	public List<Ms03RecDTO> selectMs03RecDataList(Ms03RecDTO ms03RecDTO) throws SQLException;

	public Ms03RemarkDTO selectMs03StateRemark(Ms03RemarkDTO ms03RemarkDTO) throws SQLException;

	public int upsertMs03StateRemark(Ms03RemarkDTO ms03RemarkDTO) throws SQLException;
}