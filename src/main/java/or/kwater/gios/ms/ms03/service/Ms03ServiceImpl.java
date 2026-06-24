package or.kwater.gios.ms.ms03.service;

import java.sql.SQLException;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import or.kwater.gios.ms.dto.Ms03DTO;
import or.kwater.gios.ms.dto.Ms03DqtyDTO;
import or.kwater.gios.ms.dto.Ms03RecDTO;
import or.kwater.gios.ms.dto.Ms03RemarkDTO;
import or.kwater.gios.ms.ms03.mapper.Ms03Mapper;

@Service("ms03Service")
public class Ms03ServiceImpl implements Ms03Service {
	@Resource(name = "ms03Mapper")
	private Ms03Mapper ms03Mapper;

	@Override
	public List<Ms03DTO> selectMs03DataList(Ms03DTO ms03dto) throws SQLException {
		return ms03Mapper.selectMs03DataList(ms03dto);
	}

	@Override
	public List<Ms03DqtyDTO> selectMs03DqtyDataList(Ms03DqtyDTO ms03DqtyDTO) throws SQLException {
		return ms03Mapper.selectMs03DqtyDataList(ms03DqtyDTO);
	}

	@Override
	public List<Ms03RecDTO> selectMs03RecDataList(Ms03RecDTO ms03RecDTO) throws SQLException {
		return ms03Mapper.selectMs03RecDataList(ms03RecDTO);
	}

	@Override
	public Ms03RemarkDTO selectMs03StateRemark(Ms03RemarkDTO ms03RemarkDTO) throws SQLException {
		return ms03Mapper.selectMs03StateRemark(ms03RemarkDTO);
	}

	@Override
	public int upsertMs03StateRemark(Ms03RemarkDTO ms03RemarkDTO) throws SQLException {
		return ms03Mapper.upsertMs03StateRemark(ms03RemarkDTO);
	}
}