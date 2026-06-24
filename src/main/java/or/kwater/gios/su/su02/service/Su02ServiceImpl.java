package or.kwater.gios.su.su02.service;

import java.sql.SQLException;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.su.dto.Su02DTO;
import or.kwater.gios.su.su02.mapper.Su02Mapper;

@Service("su02Service")
public class Su02ServiceImpl extends EgovAbstractServiceImpl implements Su02Service {
	@Resource(name = "su02Mapper")
	private Su02Mapper su02Mapper;

	@Override
	public List<Su02DTO> selectGridDataList1(Su02DTO su02dto) throws SQLException {
		return su02Mapper.selectGridDataList1(su02dto);
	}

	@Override
	public List<Su02DTO> selectGridDataList2(Su02DTO su02dto) throws SQLException {
		return su02Mapper.selectGridDataList2(su02dto);
	}

	@Override
	public List<Su02DTO> selectGridDataList3(Su02DTO su02dto) throws SQLException {
		return su02Mapper.selectGridDataList3(su02dto);
	}
	
	@Override
	public List<Su02DTO> selectGridCalcDataList(Su02DTO su02dto) throws SQLException {
		return su02Mapper.selectGridCalcDataList(su02dto);
	}

	@Override
	public int updateGridDataList3(Su02DTO su02dto) throws SQLException {
		return su02Mapper.updateGridDataList3(su02dto);
	}

	@Override
	public int deleteSaveData(Su02DTO su02dto) throws SQLException {
		return su02Mapper.deleteSaveData(su02dto);
	}
}