package or.kwater.gios.gr.gr00.service;

import java.sql.SQLException;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.gr.dto.Gr00DTO;
import or.kwater.gios.gr.gr00.mapper.Gr00Mapper;

@Service("gr00Service")
public class Gr00ServiceImpl extends EgovAbstractServiceImpl implements Gr00Service {
	@Resource(name = "gr00Mapper")
	private Gr00Mapper gr00Mapper;

	@Override
	public List<Gr00DTO> selectGr00PlantCodeList(Gr00DTO Gr00DTO) throws SQLException {
		return gr00Mapper.selectGr00PlantCodeList(Gr00DTO);
	}

	@Override
	public List<Gr00DTO> selectGr00GbnCodeList(Gr00DTO Gr00DTO) throws SQLException {
		return gr00Mapper.selectGr00GbnCodeList(Gr00DTO);
	}

	@Override
	public List<Gr00DTO> selectGr00GbnCodeDetailCode(Gr00DTO Gr00DTO) throws SQLException {
		return gr00Mapper.selectGr00GbnCodeDetailCode(Gr00DTO);
	}

	@Override
	public List<Gr00DTO> selectGr00SiteGbn(Gr00DTO gr00dto) throws SQLException {
		return gr00Mapper.selectGr00SiteGbn(gr00dto);
	}

	@Override
	public List<Gr00DTO> selectGr00ChangedAreaCode(Gr00DTO gr00dto) throws SQLException {
		return gr00Mapper.selectGr00ChangedAreaCode(gr00dto);
	}

	@Override
	public List<Gr00DTO> selectGr00ChangedPwPltCode(Gr00DTO gr00dto) throws SQLException {
		return gr00Mapper.selectGr00ChangedPwPltCode(gr00dto);
	}

	@Override
	public List<Gr00DTO> selectGr00ChangedMjCatCode(Gr00DTO gr00dto) throws SQLException {
		return gr00Mapper.selectGr00ChangedMjCatCode(gr00dto);
	}

	@Override
	public List<Gr00DTO> selectGr00ChangedSbCatCode(Gr00DTO gr00dto) throws SQLException {
		return gr00Mapper.selectGr00ChangedSbCatCode(gr00dto);
	}

	@Override
	public List<Gr00DTO> selectGr00ChangedHostCode(Gr00DTO gr00dto) throws SQLException {
		return gr00Mapper.selectGr00ChangedHostCode(gr00dto);
	}
}