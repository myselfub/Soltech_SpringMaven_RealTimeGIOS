package or.kwater.gios.mn.mn01.service;

import java.sql.SQLException;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.mn.dto.Mn01DTO;
import or.kwater.gios.mn.mn01.mapper.Mn01Mapper;

@Service("mn01Service")
public class Mn01ServiceImpl extends EgovAbstractServiceImpl implements Mn01Service {
	@Resource(name = "mn01Mapper")
	private Mn01Mapper mn01Mapper;

	@Override
	public List<Mn01DTO> selectMn01DataList(Mn01DTO mn01DTO) throws SQLException {
		return mn01Mapper.selectMn01DataList(mn01DTO);
	}

	@Override
	public List<Mn01DTO> selectMn01Data(Mn01DTO mn01DTO) throws SQLException {
		return mn01Mapper.selectMn01Data(mn01DTO);
	}

	@Override
	public int insertMn01(Mn01DTO mn01DTO) throws SQLException {
		return mn01Mapper.insertMn01(mn01DTO);
	}

	@Override
	public int updateMn01(Mn01DTO mn01DTO) throws SQLException {
		return mn01Mapper.updateMn01(mn01DTO);
	}

	@Override
	public int deleteMn01(Mn01DTO mn01DTO) throws SQLException {
		return mn01Mapper.deleteMn01(mn01DTO);
	}
}