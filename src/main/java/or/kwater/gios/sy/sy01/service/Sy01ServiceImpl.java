package or.kwater.gios.sy.sy01.service;

import java.sql.SQLException;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.sy.dto.Sy01DTO;
import or.kwater.gios.sy.sy01.mapper.Sy01Mapper;
import or.kwater.gios.web.common.dto.GbnCodeDTO;

@Service("sy01Service")
public class Sy01ServiceImpl extends EgovAbstractServiceImpl implements Sy01Service {
	@Resource(name = "sy01Mapper")
	private Sy01Mapper sy01Mapper;

	@Override
	public List<Sy01DTO> selectSy01to010000List(Sy01DTO sy01DTO) throws SQLException {
		return sy01Mapper.selectSy01DataList(sy01DTO);
	}

	@Override
	public List<GbnCodeDTO> selectBoxList(GbnCodeDTO gbncodeDTO) throws SQLException {
		return sy01Mapper.selectBoxList(gbncodeDTO);
	}

	@Override
	public int insertSy01(Sy01DTO sy01DTO) throws SQLException {
		return sy01Mapper.insertSy01(sy01DTO);
	}

	@Override
	public int updateSy01(Sy01DTO sy01DTO) throws SQLException {
		return sy01Mapper.updateSy01(sy01DTO);
	}

	@Override
	public int updateSyPw(Sy01DTO sy01DTO) throws SQLException {
		return sy01Mapper.updateSyPw(sy01DTO);
	}

	@Override
	public int deleteSy01(Sy01DTO sy01DTO) throws SQLException {
		return sy01Mapper.deleteSy01(sy01DTO);
	}

	@Override
	public int checkDuplicateSy01(Sy01DTO sy01DTO) throws SQLException {
		return sy01Mapper.checkDuplicateSy01(sy01DTO);
	}
}