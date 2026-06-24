package or.kwater.gios.gr.gr03.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import or.kwater.gios.gr.dto.Gr03DTO;

public interface Gr03Service {
	public List<Gr03DTO> selectGr03Worker(Gr03DTO gr03DTO) throws SQLException;

	public int registGr03Commute(Gr03DTO gr03DTO) throws SQLException;

	public int registGr03Ilbo(Gr03DTO gr03DTO) throws SQLException;

	public int modifyGr03Ilbo(Gr03DTO gr03DTO) throws SQLException;

	public int deleteGr03Ilbo(Gr03DTO gr03DTO) throws SQLException;

	public List<Gr03DTO> selectGr03BeforeIlboList(Gr03DTO gr03DTO) throws SQLException;

	public List<Gr03DTO> selectGr03IlboList(Gr03DTO gr03DTO) throws SQLException;

	public List<Gr03DTO> selectGr03ExcelList(Gr03DTO gr03DTO) throws SQLException;

	public Object selectGr03ExcelTitle(Gr03DTO gr03DTO) throws SQLException;

	public List<Gr03DTO> selectGr03CommuteList(Gr03DTO gr03DTO) throws SQLException;

	public Map<String, Object> selectGr03IlboDetail(Gr03DTO gr03DTO) throws SQLException;

	public List<Gr03DTO> selectGr03BeforeCommuteList(Gr03DTO gr03DTO) throws SQLException;

	public int requestGr03(Gr03DTO gr03DTO) throws Exception;

	// 22.07.05 설비관리-점검정비일보 : 결재승인관련
	public Gr03DTO selectGr03UserPaymentCheck(Gr03DTO gr03DTO) throws SQLException;

	public Gr03DTO selectGr03IlboPaymentStatus(Gr03DTO gr03DTO) throws SQLException;

	public int updateGr03IlboPaymentStatus(Gr03DTO gr03DTO) throws SQLException;
	
	public List<Gr03DTO> selectGr03PaymentStatusCalendar(Gr03DTO gr03DTO) throws SQLException;
}