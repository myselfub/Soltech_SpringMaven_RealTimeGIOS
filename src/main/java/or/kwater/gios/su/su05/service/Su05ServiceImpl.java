package or.kwater.gios.su.su05.service;

import java.sql.SQLException;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.su.dto.Su05DTO;
import or.kwater.gios.su.su05.mapper.Su05Mapper;

@Service("su05Service")
public class Su05ServiceImpl extends EgovAbstractServiceImpl implements Su05Service {
	@Resource(name = "su05Mapper")
	private Su05Mapper su05Mapper;

	@Override
	public List<Su05DTO> selectSu05DataList() throws SQLException {
		return su05Mapper.selectSu05DataList();
	}

	@Override
	public List<Su05DTO> selectSu05List() throws SQLException {
		return su05Mapper.selectSu05List();
	}

	@Override
	public int insertSu05(Su05DTO su05dto) throws SQLException {
		return su05Mapper.insertSu05(su05dto);
	}

	@Override
	public int updateSu05(Su05DTO su05dto) throws SQLException {
		return su05Mapper.updateSu05(su05dto);
	}

	@Override
	public List<Su05DTO> selectSu05Data(Su05DTO su05dto) throws SQLException {
		return su05Mapper.selectSu05Data(su05dto);
	}

	@Override
	public List<Su05DTO> selectSu050300Data(Su05DTO su05dto) throws SQLException {
		return su05Mapper.selectSu050300Data(su05dto);
	}

	@Override
	public int deleteSu05(Su05DTO su05dto) throws SQLException {
		return su05Mapper.deleteSu05(su05dto);
	}
}