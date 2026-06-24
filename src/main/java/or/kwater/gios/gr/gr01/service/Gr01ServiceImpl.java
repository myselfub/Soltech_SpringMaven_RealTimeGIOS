package or.kwater.gios.gr.gr01.service;

import java.sql.SQLException;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.gr.dto.Gr01DTO;
import or.kwater.gios.gr.gr01.mapper.Gr01Mapper;

@Service("gr01Service")
public class Gr01ServiceImpl extends EgovAbstractServiceImpl implements Gr01Service {
	@Resource(name = "gr01Mapper")
	private Gr01Mapper gr01Mapper;

	@Override
	public List<Gr01DTO> selectGr01to010000List(Gr01DTO gr01DTO) throws SQLException {
		return gr01Mapper.selectGr01DataList(gr01DTO);
	}

	@Override
	public List<Gr01DTO> selectGr01to010000(Gr01DTO gr01DTO) throws SQLException {
		return gr01Mapper.selectGr01Data(gr01DTO);
	}

	@Override
	public int insertGr01(Gr01DTO gr01DTO) throws SQLException {
		return gr01Mapper.insertGr01(gr01DTO);
	}

	@Override
	public int updateGr01(Gr01DTO gr01DTO) throws SQLException {
		return gr01Mapper.updateGr01(gr01DTO);
	}

	@Override
	public int deleteGr01(Gr01DTO gr01DTO) throws SQLException {
		return gr01Mapper.deleteGr01(gr01DTO);
	}
}