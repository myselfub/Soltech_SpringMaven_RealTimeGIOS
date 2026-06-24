package or.kwater.gios.su.su01.service;

import java.sql.SQLException;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.su.dto.Su01DTO;
import or.kwater.gios.su.su01.mapper.Su01Mapper;

@Service("su01Service")
public class Su01ServiceImpl extends EgovAbstractServiceImpl implements Su01Service {
	@Resource(name = "su01Mapper")
	private Su01Mapper su01Mapper;

	public Su01DTO setNowTime() throws SQLException {
		return su01Mapper.setNowTime();
	}

	public List<Su01DTO> getArm(Su01DTO su01DTO) throws SQLException {
		return su01Mapper.getArm(su01DTO);
	}

	public int setArm(Su01DTO su01DTO) throws SQLException {
		return su01Mapper.setArm(su01DTO);
	}

	public List<Su01DTO> getGridData() throws SQLException {
		return su01Mapper.getGridData();
	}

	public List<Su01DTO> getHistoryData() throws SQLException {
		return su01Mapper.getHistoryData();
	}
}