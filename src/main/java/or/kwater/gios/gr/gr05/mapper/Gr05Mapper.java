package or.kwater.gios.gr.gr05.mapper;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.gr.dto.Gr05DTO;

@Mapper
public interface Gr05Mapper {
	public List<Gr05DTO> selectGr050100MntnList(Gr05DTO gr05dto) throws SQLException;

	public int insertGr050101Mntn(Gr05DTO gr05dto) throws SQLException;

	public int updateGr050101Mntn(Gr05DTO gr05dto) throws SQLException;

	public int deleteGr050101Mntn(Gr05DTO gr05dto) throws SQLException;

	public Map<String, Object> selectGr0501010MntnDetail(Gr05DTO gr05dto) throws SQLException;
}