package or.kwater.gios.mn.mn02.service;

import java.sql.SQLException;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.mn.dto.Mn02DTO;
import or.kwater.gios.mn.mn02.mapper.Mn02Mapper;

@Service("mn02Service")
public class Mn02ServiceImpl extends EgovAbstractServiceImpl implements Mn02Service {
	@Resource(name = "mn02Mapper")
	private Mn02Mapper mn02Mapper;

	@Override
	public List<Mn02DTO> selectMn02List(Mn02DTO mn02DTO) throws SQLException {
		return mn02Mapper.selectMn02List(mn02DTO);
	}

	@Override
	public List<Mn02DTO> selectMn02(Mn02DTO mn02DTO) throws SQLException {
		return mn02Mapper.selectMn02(mn02DTO);
	}

	@Override
	public int selectMn02Version(Mn02DTO mn02DTO) throws SQLException {
		return mn02Mapper.selectMn02Version(mn02DTO);
	}

	@Override
	public int selectMn02No(Mn02DTO mn02DTO) throws SQLException {
		return mn02Mapper.selectMn02No(mn02DTO);
	}

	@Override
	public int insertMn02(Mn02DTO mn02DTO) throws SQLException {
		return mn02Mapper.insertMn02(mn02DTO);
	}

	@Override
	public int insertNewVersionMn02(Mn02DTO mn02DTO) throws SQLException {
		return mn02Mapper.insertNewVersionMn02(mn02DTO);
	}

	@Override
	public int updateMn02(Mn02DTO mn02DTO) throws SQLException {
		return mn02Mapper.updateMn02(mn02DTO);
	}

	@Override
	public int deleteMn02(Mn02DTO mn02DTO) throws SQLException {
		return mn02Mapper.deleteMn02(mn02DTO);
	}

	@Override
	public int deleteMn02Version(Mn02DTO mn02DTO) throws SQLException {
		return mn02Mapper.deleteMn02Version(mn02DTO);
	}

	@Override
	public Mn02DTO selectMn02NewVersion(Mn02DTO mn02DTO) throws SQLException {
		return mn02Mapper.selectMn02NewVersion(mn02DTO);
	}

	@Override
	public List<Mn02DTO> selectMn02VersionList(Mn02DTO mn02DTO) throws SQLException {
		return mn02Mapper.selectMn02VersionList(mn02DTO);
	}
}