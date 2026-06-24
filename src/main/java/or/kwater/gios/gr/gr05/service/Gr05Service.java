package or.kwater.gios.gr.gr05.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import or.kwater.gios.gr.dto.Gr05DTO;

public interface Gr05Service {
	public List<Gr05DTO> selectGr050100MntnList(Gr05DTO gr05dto) throws SQLException;

	public Map<String, Object> selectGr0501010MntnDetail(Gr05DTO gr05dto) throws SQLException;

	public int insertGr050101Mntn(Gr05DTO gr05dto) throws SQLException;

	public int updateGr050101Mntn(Gr05DTO gr05dto) throws SQLException;

	public int deleteGr050101Mntn(Gr05DTO gr05dto) throws SQLException;
}