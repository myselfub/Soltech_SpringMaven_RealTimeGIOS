package or.kwater.gios.su.su06.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.su.dto.Su06DTO;

@Mapper
public interface Su06Mapper {
	public List<Su06DTO> selectSu06CommuteList(Su06DTO su06DTO) throws SQLException;

	public Su06DTO selectSu06CommuteDetail(Su06DTO su06DTO) throws SQLException;

	public List<Su06DTO> selectSu06WorkUsrListAll() throws SQLException;

	public int insertSu06(Su06DTO su06DTO) throws SQLException;

	public int updateSu06(Su06DTO su06DTO) throws SQLException;

	public int deleteSu06(Su06DTO su06DTO) throws SQLException;

	public Su06DTO selectSu06Worker(Su06DTO su06DTO) throws SQLException;

	public List<Su06DTO> selectSu06WorkUsrList(Su06DTO su06DTO) throws SQLException;

	public List<Su06DTO> selectSu06WorkUsrInfo(Su06DTO su06DTO) throws SQLException;

	// 22.07.06 운영지원-근태관리 : 결재승인관련
	public Su06DTO selectSu06UserPaymentCheck(Su06DTO su06DTO) throws SQLException;

	public Su06DTO selectSu06IlboPaymentStatus(Su06DTO su06DTO) throws SQLException;

	public List<Su06DTO> selectSu06PaymentStatusCalendar(Su06DTO su06DTO) throws SQLException;

	public int updateSu06IlboPaymentStatus(Su06DTO su06DTO) throws SQLException;

	public List<Su06DTO> selectSu06WorkerList(Su06DTO su06DTO) throws SQLException;

	public int insertSu06Worker(Su06DTO su06DTO) throws SQLException;

	public int updateSu06Worker(Su06DTO su06DTO) throws SQLException;

	public int deleteSu06Worker(Su06DTO su06DTO) throws SQLException;
}