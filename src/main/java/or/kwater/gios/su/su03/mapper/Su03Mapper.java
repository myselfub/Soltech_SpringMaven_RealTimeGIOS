package or.kwater.gios.su.su03.mapper;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.su.dto.Su00DTO;
import or.kwater.gios.su.dto.Su03DTO;

@Mapper
public interface Su03Mapper {
	public List<Su00DTO> selectSu00CdList(Su00DTO su00dto) throws SQLException;

	public List<Su03DTO> selectSu030000List(Su03DTO su03dto) throws SQLException;

	public List<Su03DTO> selectSu03FaqUsrInfo(Su03DTO su03dto) throws SQLException;

	public Map<String, Object> selectSu030001Detail(Su03DTO su03dto) throws SQLException;

	public Integer selectFaqId() throws SQLException;

	public int insertSu030001Faq(Su03DTO su03dto) throws SQLException;

	public int insertFaqComCode(Su03DTO su03dto) throws SQLException;

	public int insertFaqStatHistory(Su03DTO su03dto) throws SQLException;

	public int insertFaqAlarm(Su03DTO su03dto) throws SQLException;

	public int insertFaqSmsToManager(Su03DTO su03dto) throws SQLException;

	public int deleteFaqStatHistory(Su03DTO su03dto) throws SQLException;

	public int deleteFaqAlarm(Su03DTO su03dto) throws SQLException;

	public int deleteSu030001Faq(Su03DTO su03dto) throws SQLException;

	public int updateSu030001FaqState(Su03DTO su03dto) throws SQLException;

	public int updateSu030001FaqFile(Su03DTO su03dto) throws SQLException;

	public int insertFaqSmsToReqUser(Su03DTO su03dto) throws SQLException;

	public int updateSu030001Faq(Su03DTO su03dto) throws SQLException;

	public int updateSu030001FaqDt(Su03DTO su03dto) throws SQLException;
}