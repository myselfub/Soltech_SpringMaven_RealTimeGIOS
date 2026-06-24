package or.kwater.gios.al.al01.service;

import java.sql.SQLException;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.al.al01.mapper.Al01Mapper;
import or.kwater.gios.al.dto.Al01DTO;

@Service("al01Service")
public class Al01ServiceImpl extends EgovAbstractServiceImpl implements Al01Service {
	@Resource(name = "al01Mapper")
	private Al01Mapper al01Mapper;

	@Override
	public List<Al01DTO> selectAl01ArmList(Al01DTO al01dto) throws SQLException {
		return al01Mapper.selectAl01ArmList(al01dto);
	}

	@Override
	public List<Al01DTO> selectAl01ArmList2(Al01DTO al01dto) throws SQLException {
		return al01Mapper.selectAl01ArmList2(al01dto);
	}
}