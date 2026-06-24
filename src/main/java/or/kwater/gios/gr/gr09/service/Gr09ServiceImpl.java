package or.kwater.gios.gr.gr09.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.gr.dto.Gr09DTO;
import or.kwater.gios.gr.gr09.mapper.Gr09Mapper;

@Service("gr09Service")
public class Gr09ServiceImpl extends EgovAbstractServiceImpl implements Gr09Service {
	@Resource(name = "gr09Mapper")
	private Gr09Mapper gr09Mapper;

	@Override
	public List<Gr09DTO> selectGr090000WorkReqList(Gr09DTO gr09dto) throws SQLException {
		return gr09Mapper.selectGr090000WorkReqList(gr09dto);
	}

	@Override
	public Gr09DTO selectGr090001WorkReqWorkNo(Gr09DTO gr09dto) throws SQLException {
		return gr09Mapper.selectGr090001WorkReqWorkNo(gr09dto);
	}

	@Override
	public Map<String, Object> selectGr090002WorkReqDetail(Gr09DTO gr09dto) throws SQLException {
		return gr09Mapper.selectGr090002WorkReqDetail(gr09dto);
	}

	@Override
	public int insertGr090001WorkReq(Gr09DTO gr09dto) throws SQLException {
		return gr09Mapper.insertGr090001WorkReq(gr09dto);
	}

	@Override
	public int updateGr090002WorkReq(Gr09DTO gr09dto) throws SQLException {
		return gr09Mapper.updateGr090002WorkReq(gr09dto);
	}

	@Override
	public int deleteGr090002WorkReq(Gr09DTO gr09dto) throws SQLException {
		return gr09Mapper.deleteGr090002WorkReq(gr09dto);
	}
}