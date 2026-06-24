package or.kwater.gios.sr.sr02.service;

import java.sql.SQLException;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.sr.dto.Sr00DTO;
import or.kwater.gios.sr.dto.Sr02DTO;
import or.kwater.gios.sr.sr02.mapper.Sr02Mapper;

@Service("sr02Service")
public class Sr02ServiceImpl extends EgovAbstractServiceImpl implements Sr02Service {
	@Resource(name = "sr02Mapper")
	private Sr02Mapper sr02Mapper;

	@Override
	public List<Sr00DTO> selectPlantList(Sr00DTO sr00dto) throws SQLException {
		return sr02Mapper.selectPlantList(sr00dto);
	}

	@Override
	public List<Sr02DTO> getSr02_AI(Sr02DTO sr02dto) throws SQLException {
		return sr02Mapper.selectSr02_AI(sr02dto);
	}

	@Override
	public List<Sr02DTO> getSr02_AO(Sr02DTO sr02dto) throws SQLException {
		return sr02Mapper.selectSr02_AO(sr02dto);
	}

	@Override
	public List<Sr02DTO> getSr02_DI(Sr02DTO sr02dto) throws SQLException {
		return sr02Mapper.selectSr02_DI(sr02dto);
	}

	@Override
	public List<Sr02DTO> getSr02_DO(Sr02DTO sr02dto) throws SQLException {
		return sr02Mapper.selectSr02_DO(sr02dto);
	}

	@Override
	public List<Sr02DTO> getSr02_CA(Sr02DTO sr02dto) throws SQLException {
		return sr02Mapper.selectSr02_CA(sr02dto);
	}
}