package or.kwater.gios.sy.sy03.service;

import java.sql.SQLException;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.sy.dto.Sy03DTO;
import or.kwater.gios.sy.sy03.mapper.Sy03Mapper;

@Service("sy03Service")
public class Sy03ServiceImpl extends EgovAbstractServiceImpl implements Sy03Service {
	@Resource(name = "sy03Mapper")
	private Sy03Mapper sy03Mapper;

	@Override
	public List<Sy03DTO> selectSy03List(Sy03DTO sy03DTO) throws SQLException {
		return sy03Mapper.selectSy03List(sy03DTO);
	}

	@Override
	public List<Sy03DTO> selectSyListAll(Sy03DTO sy03DTO) throws SQLException {
		return sy03Mapper.selectSyListAll(sy03DTO);
	}

	@Override
	public List<Sy03DTO> selectSyCount(Sy03DTO sy03DTO) throws SQLException {
		return sy03Mapper.selectSyCount(sy03DTO);
	}

	@Override
	public List<Sy03DTO> selectSy03MenuList(Sy03DTO sy03DTO) throws SQLException {
		return sy03Mapper.selectSyCount(sy03DTO);
	}
}