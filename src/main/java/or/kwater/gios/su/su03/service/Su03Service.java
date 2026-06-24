package or.kwater.gios.su.su03.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpSession;
import or.kwater.gios.su.dto.Su00DTO;
import or.kwater.gios.su.dto.Su03DTO;

public interface Su03Service {
	public List<Su00DTO> selectSu00CdList(Su00DTO su00DTO) throws SQLException;

	public List<Su03DTO> selectSu030000List(Su03DTO su03dto) throws SQLException;

	public List<Su03DTO> selectSu03FaqUsrInfo(Su03DTO su03dto) throws SQLException;

	public Map<String, Object> selectSu030001Detail(Su03DTO su03dto) throws SQLException;

	public int insertSu030001Faq(Su03DTO su03dto) throws SQLException;

	public int deleteSu030001Faq(Su03DTO su03dto) throws SQLException;

	public int updateSu030001State(HttpSession session, Su03DTO su03dto) throws SQLException;

	public int updateSu030001Faq(Su03DTO su03dto) throws SQLException;

	public int insertSu030001FaqConfirm(Su03DTO su03dto) throws SQLException;

	public int updateSu030001FaqFile(Su03DTO su03dto) throws SQLException;
}