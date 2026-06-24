package or.kwater.gios.rt.rtdb.mapper;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.rt.dto.RtDbDTO;

@Mapper
public interface RtDbMapper {
	public Object main_query1_1(RtDbDTO rtDbDTO) throws SQLException;

	public List<Map<String, String>> main_query1_2() throws SQLException;

	public List<Map<String, String>> main_query1_3(RtDbDTO rtDbDTO) throws SQLException;

	public List<Map<String, String>> main_query1_4(RtDbDTO rtDbDTO) throws SQLException;

	public List<Map<String, String>> main_query2_2(RtDbDTO rtDbDTO) throws SQLException;

	public List<Map<String, String>> main_query2_3() throws SQLException;

	public List<Map<String, String>> main_query2_4() throws SQLException;

	public Object main_query3_2(RtDbDTO rtDbDTO) throws SQLException;

	public List<Map<String, String>> main_query3_3(RtDbDTO rtDbDTO) throws SQLException;

	public List<Map<String, String>> main_query3_4(RtDbDTO rtDbDTO) throws SQLException;

	public List<Map<String, String>> main_query3_5(RtDbDTO rtDbDTO) throws SQLException;

	public List<Map<String, String>> main_query4_1() throws SQLException;

	public List<Map<String, String>> main_query4_2() throws SQLException;

	public List<Map<String, String>> main_query4_3() throws SQLException;

	public List<Map<String, String>> main_query4_4() throws SQLException;

	public Object main_query8_1(RtDbDTO rtDbDTO) throws SQLException;

	public List<Map<String, String>> main_query8_2(RtDbDTO rtDbDTO) throws SQLException;

	public List<Map<String, String>> main_query9_1() throws SQLException;

	public List<Map<String, String>> main_query10_1(RtDbDTO rtDbDTO) throws SQLException;

	public Object rt_db_alarm() throws SQLException;
}