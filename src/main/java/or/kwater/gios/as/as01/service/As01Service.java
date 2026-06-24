package or.kwater.gios.as.as01.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import or.kwater.gios.su.dto.Su02DTO;

public interface As01Service {
	public List<Su02DTO> selectWLPDataList(Su02DTO su02dto) throws SQLException;

	public Map<String, Object> callWlpApiGet(Map<String, String> params) throws Exception;

	public Map<String, Object> callWlpApiPost(Map<String, Object> bodys) throws Exception;
}