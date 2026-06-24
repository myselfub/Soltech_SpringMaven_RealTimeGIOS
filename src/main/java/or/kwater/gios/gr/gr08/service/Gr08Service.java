package or.kwater.gios.gr.gr08.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import or.kwater.gios.gr.dto.Gr08DTO;

public interface Gr08Service {
	public List<Gr08DTO> selectGr080000ReportList(Gr08DTO gr08dto) throws SQLException;

	public Map<String, Object> selectGr080001ReportDetail(Gr08DTO gr08dto) throws SQLException;

	public int insertGr080001Report(Gr08DTO gr08dto) throws SQLException;

	public int updateGr080001Report(Gr08DTO gr08dto) throws SQLException;

	public int deleteGr080001Report(Gr08DTO gr08dto) throws SQLException;
}