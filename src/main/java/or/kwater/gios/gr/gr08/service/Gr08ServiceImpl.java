package or.kwater.gios.gr.gr08.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.gr.dto.Gr08DTO;
import or.kwater.gios.gr.gr08.mapper.Gr08Mapper;

@Service("gr08Service")
public class Gr08ServiceImpl extends EgovAbstractServiceImpl implements Gr08Service {
	@Resource(name = "gr08Mapper")
	private Gr08Mapper gr08Mapper;

	@Override
	public List<Gr08DTO> selectGr080000ReportList(Gr08DTO gr08dto) throws SQLException {
		return gr08Mapper.selectGr080000ReportList(gr08dto);
	}

	@Override
	public Map<String, Object> selectGr080001ReportDetail(Gr08DTO gr08dto) throws SQLException {
		return gr08Mapper.selectGr080001ReportDetail(gr08dto);
	}

	@Override
	public int insertGr080001Report(Gr08DTO gr08dto) throws SQLException {
		return gr08Mapper.insertGr080001Report(gr08dto);
	}

	@Override
	public int updateGr080001Report(Gr08DTO gr08dto) throws SQLException {
		return gr08Mapper.updateGr080001Report(gr08dto);
	}

	@Override
	public int deleteGr080001Report(Gr08DTO gr08dto) throws SQLException {
		return gr08Mapper.deleteGr080001Report(gr08dto);
	}
}