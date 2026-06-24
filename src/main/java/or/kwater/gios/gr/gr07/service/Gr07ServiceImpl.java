package or.kwater.gios.gr.gr07.service;

import java.sql.SQLException;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.gr.dto.Gr07DTO;
import or.kwater.gios.gr.gr07.mapper.Gr07Mapper;

@Service("gr07Service")
public class Gr07ServiceImpl extends EgovAbstractServiceImpl implements Gr07Service {
	@Resource(name = "gr07Mapper")
	private Gr07Mapper gr07Mapper;

	@Override
	public List<Gr07DTO> selectGr070102List(Gr07DTO gr07dto) throws SQLException {
		return gr07Mapper.selectGr070102List(gr07dto);
	}

	@Override
	public List<Gr07DTO> selectGr070105List(Gr07DTO gr07dto) throws SQLException {
		return gr07Mapper.selectGr070105List(gr07dto);
	}

	@Override
	public List<Gr07DTO> selectGr070107List(Gr07DTO gr07dto) throws SQLException {
		return gr07Mapper.selectGr070107List(gr07dto);
	}

	@Override
	public List<Gr07DTO> selectGr070202List(Gr07DTO gr07dto) throws SQLException {
		return gr07Mapper.selectGr070202List(gr07dto);
	}

	@Override
	public List<Gr07DTO> selectGr070302List(Gr07DTO gr07dto) throws SQLException {
		return gr07Mapper.selectGr070302List(gr07dto);
	}

	@Override
	public List<Gr07DTO> selectGr070303List(Gr07DTO gr07dto) throws SQLException {
		return gr07Mapper.selectGr070303List(gr07dto);
	}

	@Override
	public List<Gr07DTO> selectGr070401List(Gr07DTO gr07dto) throws SQLException {
		return gr07Mapper.selectGr070401List(gr07dto);
	}
}