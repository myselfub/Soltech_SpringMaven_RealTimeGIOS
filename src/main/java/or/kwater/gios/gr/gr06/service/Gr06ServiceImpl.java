package or.kwater.gios.gr.gr06.service;

import java.sql.SQLException;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.gr.dto.Gr06DTO;
import or.kwater.gios.gr.gr06.mapper.Gr06Mapper;

@Service("gr06Service")
public class Gr06ServiceImpl extends EgovAbstractServiceImpl implements Gr06Service {
	@Resource(name = "gr06Mapper")
	private Gr06Mapper gr06Mapper;

	@Override
	public List<Gr06DTO> selectGr060100List(Gr06DTO gr06dto) throws SQLException {
		return gr06Mapper.selectGr060100List(gr06dto);
	}

	@Override
	public List<Gr06DTO> selectGr060200List(Gr06DTO gr06dto) throws SQLException {
		return gr06Mapper.selectGr060200List(gr06dto);
	}

	@Override
	public List<Gr06DTO> selectGroupList(Gr06DTO gr06dto) throws SQLException {
		return gr06Mapper.selectGroupList(gr06dto);
	}

	@Override
	public List<Gr06DTO> selectPlantList(Gr06DTO gr06dto) throws SQLException {
		return gr06Mapper.selectPlantList(gr06dto);
	}

	@Override
	public List<Gr06DTO> selectCategoryList(Gr06DTO gr06dto) throws SQLException {
		return gr06Mapper.selectCategoryList(gr06dto);
	}

	@Override
	public List<Gr06DTO> selectGr060300List(Gr06DTO gr06dto) throws SQLException {
		return gr06Mapper.selectGr060300List(gr06dto);
	}
}