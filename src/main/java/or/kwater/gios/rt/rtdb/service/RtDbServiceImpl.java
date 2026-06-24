package or.kwater.gios.rt.rtdb.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.rt.dto.RtDbDTO;
import or.kwater.gios.rt.rtdb.mapper.RtDbMapper;

@Service("rtDbService")
public class RtDbServiceImpl extends EgovAbstractServiceImpl implements RtDbService {
	@Resource(name = "rtDbMapper")
	private RtDbMapper rtDbMapper;

	@Override
	public Object main_query1_1(RtDbDTO rtDbDTO) throws SQLException {
		return rtDbMapper.main_query1_1(rtDbDTO);
	}

	@Override
	public List<Map<String, String>> main_query1_2() throws SQLException {
		return rtDbMapper.main_query1_2();
	}

	@Override
	public List<Map<String, String>> main_query1_3(RtDbDTO rtDbDTO) throws SQLException {
		return rtDbMapper.main_query1_3(rtDbDTO);
	}

	@Override
	public List<Map<String, String>> main_query1_4(RtDbDTO rtDbDTO) throws SQLException {
		return rtDbMapper.main_query1_4(rtDbDTO);
	}

	@Override
	public List<Map<String, String>> main_query2_2(RtDbDTO rtDbDTO) throws SQLException {
		return rtDbMapper.main_query2_2(rtDbDTO);
	}

	@Override
	public List<Map<String, String>> main_query2_3() throws SQLException {
		return rtDbMapper.main_query2_3();
	}

	@Override
	public List<Map<String, String>> main_query2_4() throws SQLException {
		return rtDbMapper.main_query2_4();
	}

	@Override
	public Object main_query3_2(RtDbDTO rtDbDTO) throws SQLException {
		return rtDbMapper.main_query3_2(rtDbDTO);
	}

	@Override
	public List<Map<String, String>> main_query3_3(RtDbDTO rtDbDTO) throws SQLException {
		return rtDbMapper.main_query3_3(rtDbDTO);
	}

	@Override
	public List<Map<String, String>> main_query3_4(RtDbDTO rtDbDTO) throws SQLException {
		return rtDbMapper.main_query3_4(rtDbDTO);
	}

	@Override
	public List<Map<String, String>> main_query3_5(RtDbDTO rtDbDTO) throws SQLException {
		return rtDbMapper.main_query3_5(rtDbDTO);
	}

	@Override
	public List<Map<String, String>> main_query4_1() throws SQLException {
		return rtDbMapper.main_query4_1();
	}

	@Override
	public List<Map<String, String>> main_query4_2() throws SQLException {
		return rtDbMapper.main_query4_2();
	}

	@Override
	public List<Map<String, String>> main_query4_3() throws SQLException {
		return rtDbMapper.main_query4_3();
	}

	@Override
	public List<Map<String, String>> main_query4_4() throws SQLException {
		return rtDbMapper.main_query4_4();
	}

	@Override
	public Object main_query8_1(RtDbDTO rtDbDTO) throws SQLException {
		return rtDbMapper.main_query8_1(rtDbDTO);
	}

	@Override
	public List<Map<String, String>> main_query8_2(RtDbDTO rtDbDTO) throws SQLException {
		return rtDbMapper.main_query8_2(rtDbDTO);
	}

	@Override
	public List<Map<String, String>> main_query9_1() throws SQLException {
		return rtDbMapper.main_query9_1();
	}

	@Override
	public List<Map<String, String>> main_query10_1(RtDbDTO rtDbDTO) throws SQLException {
		return rtDbMapper.main_query10_1(rtDbDTO);
	}

	@Override
	public Object rt_db_alarm() throws SQLException {
		return rtDbMapper.rt_db_alarm();
	}
}