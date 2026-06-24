package or.kwater.gios.gr.gr04.mapper;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.gr.dto.Gr04DTO;

@Mapper
public interface Gr04Mapper {
	public List<Gr04DTO> selectGr040100List(Gr04DTO gr04dto) throws SQLException;

	public Integer selectGr040100Seq(Gr04DTO gr04dto) throws SQLException;

	public int insertGr040100ExcelToJangbi(Gr04DTO gr04dto) throws SQLException;

	public int insertGr040100ExcelToSulbi(Gr04DTO gr04dto) throws SQLException;

	public int insertGr040100ExcelToSulbiIp(Gr04DTO gr04dto) throws SQLException;

	public int deleteGr040100ExcelToSulbi(Gr04DTO gr04dto) throws SQLException;

	public int deleteGr040100ExcelToSulbiIp(Gr04DTO gr04dto) throws SQLException;

	public int deleteGr040101Sulbi(Gr04DTO gr04dto) throws SQLException;

	public int deleteGr040101SulbiIp(Gr04DTO gr04dto) throws SQLException;

	public int restoreGr040101Sulbi(Gr04DTO gr04dto) throws SQLException;

	public int restoreGr040101SulbiIp(Gr04DTO gr04dto) throws SQLException;

	public int insertGr040101Sulbi(Gr04DTO gr04dto) throws SQLException;

	public int insertGr040101SulbiIp(Gr04DTO gr04dto) throws SQLException;

	public int updateGr040101Sulbi(Gr04DTO gr04dto) throws SQLException;

	public int updateGr040101SulbiIp(Gr04DTO gr04dto) throws SQLException;

	public Integer selectGr040101EquipNo(Gr04DTO gr04dto) throws SQLException;

	public Map<String, Object> selectGr040101SulbiDetail(Gr04DTO gr04dto) throws SQLException;

	public List<Gr04DTO> selectGr040102JangbiList(Gr04DTO gr04dto) throws SQLException;

	public int insertGr040101Jangbi(Gr04DTO gr04dto) throws SQLException;

	public int updateGr040101JangbiHost(Gr04DTO gr04dto) throws SQLException;

	public int deleteGr040101Jangbi(Gr04DTO gr04dto) throws SQLException;

	public int restoreGr040101Jangbi(Gr04DTO gr04dto) throws SQLException;

	public Integer selectGr040101SameJangbi(Gr04DTO gr04dto) throws SQLException;

	public List<Gr04DTO> selectGr040103GojangHistory(Gr04DTO gr04dto) throws SQLException;

	public List<Gr04DTO> selectGr040103IlboHistory(Gr04DTO gr04dto) throws SQLException;

	public List<Gr04DTO> selectGr040200GojangList(Gr04DTO gr04dto) throws SQLException;

	public int insertGr040200Gojang(Gr04DTO gr04dto) throws SQLException;

	public int updateGr040200Gojang(Gr04DTO gr04dto) throws SQLException;

	public int deleteGr040200Gojang(Gr04DTO gr04dto) throws SQLException;

	public Map<String, Object> selectGr040201GojangDetail(Gr04DTO gr04dto) throws SQLException;

	public List<Gr04DTO> selectGr040300List(Gr04DTO gr04dto) throws SQLException;

	public Map<String, Object> selectGr040201LastSeq(Gr04DTO gr04dto) throws SQLException;

	public int insertGr040301Yeabi(Gr04DTO gr04dto) throws SQLException;

	public int updateGr040301Yeabi(Gr04DTO gr04dto) throws SQLException;

	public int deleteGr040301Yeabi(Gr04DTO gr04dtos) throws SQLException;

	public Map<String, Object> selectGr040301YeabiDetail(Gr04DTO gr04dto) throws SQLException;

	public Integer selectGr040301HostCnt(Gr04DTO gr04dto) throws SQLException;
}