package or.kwater.gios.gr.gr05.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.gr.dto.Gr05DTO;
import or.kwater.gios.gr.gr05.mapper.Gr05Mapper;

@Service("gr05Service")
public class Gr05ServiceImpl extends EgovAbstractServiceImpl implements Gr05Service {
	@Resource(name = "gr05Mapper")
	private Gr05Mapper gr05Mapper;

	@Override
	public List<Gr05DTO> selectGr050100MntnList(Gr05DTO gr05dto) throws SQLException {
		return gr05Mapper.selectGr050100MntnList(gr05dto);
	}

	@Override
	public Map<String, Object> selectGr0501010MntnDetail(Gr05DTO gr05dto) throws SQLException {
		return gr05Mapper.selectGr0501010MntnDetail(gr05dto);
	}

	@Override
	public int insertGr050101Mntn(Gr05DTO gr05dto) throws SQLException {
		return gr05Mapper.insertGr050101Mntn(gr05dto);
	}

	@Override
	public int updateGr050101Mntn(Gr05DTO gr05dto) throws SQLException {
		return gr05Mapper.updateGr050101Mntn(gr05dto);
	}

	@Override
	public int deleteGr050101Mntn(Gr05DTO gr05dto) throws SQLException {
		return gr05Mapper.deleteGr050101Mntn(gr05dto);
	}
}