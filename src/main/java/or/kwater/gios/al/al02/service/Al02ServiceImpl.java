package or.kwater.gios.al.al02.service;

import java.sql.SQLException;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.al.al02.mapper.Al02Mapper;
import or.kwater.gios.al.dto.Al02DTO;

@Service("al02Service")
public class Al02ServiceImpl extends EgovAbstractServiceImpl implements Al02Service {
	@Resource(name = "al02Mapper")
	private Al02Mapper al02Mapper;

	@Override
	public List<Al02DTO> selectAl02ArmList(Al02DTO al02dto) throws SQLException {
		return al02Mapper.selectAl02ArmList(al02dto);
	}

	@Override
	public List<Al02DTO> selectAl02ArmAllList(Al02DTO al02dto) throws SQLException {
		return al02Mapper.selectAl02ArmAllList(al02dto);
	}

	@Override
	public int upsertAl02RsAt(Al02DTO al02DTO) throws SQLException {
		return al02Mapper.upsertAl02RsAt(al02DTO);
	}

	@Override
	public List<Al02DTO> selectAl02EventList(Al02DTO al02dto) throws SQLException {
		return al02Mapper.selectAl02EventList(al02dto);
	}

	@Override
	public List<Al02DTO> selectAl02EventAllList(Al02DTO al02dto) throws SQLException {
		return al02Mapper.selectAl02EventAllList(al02dto);
	}

	@Override
	public List<Al02DTO> selectAlEventCount(Al02DTO al02DTO) throws SQLException {
		return al02Mapper.selectAlEventCount(al02DTO);
	}

	@Override
	public List<Al02DTO> selectAl02SmsList(Al02DTO al02DTO) throws SQLException {
		return al02Mapper.selectAl02SmsList(al02DTO);
	}

	@Override
	public List<Al02DTO> selectAl02SmsAllList(Al02DTO al02DTO) throws SQLException {
		return al02Mapper.selectAl02SmsAllList(al02DTO);
	}
}