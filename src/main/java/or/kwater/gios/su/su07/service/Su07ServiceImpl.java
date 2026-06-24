package or.kwater.gios.su.su07.service;

import java.sql.SQLException;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.su.dto.Su07DTO;
import or.kwater.gios.su.su07.mapper.Su07Mapper;

@Service("su07Service")
public class Su07ServiceImpl extends EgovAbstractServiceImpl implements Su07Service {
	@Resource(name = "su07Mapper")
	private Su07Mapper su07Mapper;

	@Override
	public List<Su07DTO> selectDamList(Su07DTO su07DTO) throws SQLException {
		return su07Mapper.selectDamList(su07DTO);
	}

	@Override
	public List<Su07DTO> select(Su07DTO su07DTO) throws SQLException {
		return su07Mapper.select(su07DTO);
	}

	@Override
	public List<Su07DTO> selectSo(Su07DTO su07DTO) throws SQLException {
		return su07Mapper.selectSo(su07DTO);
	}

	@Override
	public int insert(Su07DTO su07DTO) throws SQLException {
		return su07Mapper.insert(su07DTO);
	}
}