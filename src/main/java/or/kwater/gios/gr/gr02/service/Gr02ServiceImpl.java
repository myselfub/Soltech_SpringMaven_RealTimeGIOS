package or.kwater.gios.gr.gr02.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.gr.dto.Gr0202DTO;
import or.kwater.gios.gr.dto.Gr02DTO;
import or.kwater.gios.gr.gr02.mapper.Gr02Mapper;

@Service("gr02Service")
public class Gr02ServiceImpl extends EgovAbstractServiceImpl implements Gr02Service {
	@Resource(name = "gr02Mapper")
	private Gr02Mapper gr02Mapper;

	@Override
	public List<Gr02DTO> getGr02List(Gr02DTO gr02dto) throws SQLException {
		return gr02Mapper.selectGr02List(gr02dto);
	}

	@Override
	public Map<String, Object> getGr02Detail(Gr02DTO gr02dto) throws SQLException {
		return gr02Mapper.selectGr02Detail(gr02dto);
	}

	@Override
	public int registGr02(Gr02DTO gr02dto) throws SQLException {
		return gr02Mapper.insertGr02(gr02dto);
	}

	@Override
	public int modifyGr02(Gr02DTO gr02dto) throws SQLException {
		return gr02Mapper.updateGr02(gr02dto);
	}

	@Override
	public int deleteGr02(Gr02DTO gr02dto) throws SQLException {
		return gr02Mapper.deleteGr02(gr02dto);
	}

	@Override
	public List<Gr0202DTO> getGr0202List(Gr0202DTO gr0202dto) throws SQLException {
		return gr02Mapper.selectGr0202List(gr0202dto);
	}

	@Override
	public int registGr0202(Gr0202DTO gr0202dto) throws SQLException {
		return gr02Mapper.insertGr0202(gr0202dto);
	}
}