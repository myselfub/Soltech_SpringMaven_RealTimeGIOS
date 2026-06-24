package or.kwater.gios.ts.ts09.service;

import java.sql.SQLException;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.ts.dto.TsDemandResponseDTO;
import or.kwater.gios.ts.ts09.mapper.Ts09Mapper;

@Service("ts09Service")
public class Ts09ServiceImpl extends EgovAbstractServiceImpl implements Ts09Service {
	@Resource(name = "ts09Mapper")
	private Ts09Mapper ts09Mapper;

	@Override
	public List<TsDemandResponseDTO> selectTs09List(TsDemandResponseDTO tsDemandResponseDTO) throws SQLException {
		return ts09Mapper.selectTs09List(tsDemandResponseDTO);
	}

	@Override
	public TsDemandResponseDTO selectTs09(TsDemandResponseDTO tsDemandResponseDTO) throws SQLException {
		return ts09Mapper.selectTs09(tsDemandResponseDTO);
	}

	@Override
	public List<TsDemandResponseDTO> getPlant(TsDemandResponseDTO tsDemandResponseDTO) throws SQLException {
		return ts09Mapper.getPlant(tsDemandResponseDTO);
	}

	@Override
	public int upsertTs09(TsDemandResponseDTO tsDemandResponseDTO) throws SQLException {
		return ts09Mapper.upsertTs09(tsDemandResponseDTO);
	}

	@Override
	public int deleteTs09(TsDemandResponseDTO tsDemandResponseDTO) throws SQLException {
		return ts09Mapper.deleteTs09(tsDemandResponseDTO);
	}

	@Override
	public List<TsDemandResponseDTO> selectTs09Day(TsDemandResponseDTO tsDemandResponseDTO) throws SQLException {
		return ts09Mapper.selectTs09Day(tsDemandResponseDTO);
	}

	@Override
	public List<TsDemandResponseDTO> selectTs09Month(TsDemandResponseDTO tsDemandResponseDTO) throws SQLException {
		return ts09Mapper.selectTs09Month(tsDemandResponseDTO);
	}

	@Override
	public List<TsDemandResponseDTO> selectTs09Plant(TsDemandResponseDTO tsDemandResponseDTO) throws SQLException {
		return ts09Mapper.selectTs09Plant(tsDemandResponseDTO);
	}

}