package or.kwater.gios.al.al03.service;

import java.sql.SQLException;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.al.al03.mapper.Al03Mapper;
import or.kwater.gios.al.dto.Al03DTO;

@Service("al03Service")
public class Al03ServiceImpl extends EgovAbstractServiceImpl implements Al03Service {
	@Resource(name = "al03Mapper")
	private Al03Mapper al03Mapper;

	@Override
	public List<Al03DTO> selectAl03ArmList(Al03DTO al03dto) throws SQLException {
		return al03Mapper.selectAl03ArmList(al03dto);
	}

	@Override
	public List<Al03DTO> selectAl03MonArmList(Al03DTO al03dto) throws SQLException {
		return al03Mapper.selectAl03MonArmList(al03dto);
	}

	@Override
	public int updateAl03MonArmList(Al03DTO al03dto) throws SQLException {
		return al03Mapper.updateAl03MonArmList(al03dto);
	}

	@Override
	public List<Al03DTO> selectAl03StatsArmList(Al03DTO al03dto) throws SQLException {
		return al03Mapper.selectAl03StatsArmList(al03dto);
	}

	@Override
	public List<Al03DTO> selectAl03SelectArmList(Al03DTO al03dto) throws SQLException {
		return al03Mapper.selectAl03SelectArmList(al03dto);
	}

	@Override
	public int deleteAl03ArmList(Al03DTO al03dto) throws SQLException {
		return al03Mapper.deleteAl03ArmList(al03dto);
	}
}