package or.kwater.gios.sy.sy04.service;

import java.sql.SQLException;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.sy.dto.Sy04DTO;
import or.kwater.gios.sy.sy04.mapper.Sy04Mapper;

@Service("sy04Service")
public class Sy04ServiceImpl extends EgovAbstractServiceImpl implements Sy04Service {
	@Resource(name = "sy04Mapper")
	private Sy04Mapper sy04Mapper;

	@Override
	public List<Sy04DTO> selectSy04User() throws SQLException {
		return sy04Mapper.selectSy04User();
	}

	@Override
	public List<Sy04DTO> selectSy04Day(Sy04DTO sy04dto) throws SQLException {
		return sy04Mapper.selectSy04Day(sy04dto);
	}

	@Override
	public List<Sy04DTO> selectSy04PageView(Sy04DTO sy04dto) throws SQLException {
		return sy04Mapper.selectSy04PageView(sy04dto);
	}

	@Override
	public List<Sy04DTO> selectSy04Device(Sy04DTO sy04dto) throws SQLException {
		return sy04Mapper.selectSy04Device(sy04dto);
	}

	@Override
	public List<Sy04DTO> selectSy04Browser(Sy04DTO sy04dto) throws SQLException {
		return sy04Mapper.selectSy04Browser(sy04dto);
	}
}