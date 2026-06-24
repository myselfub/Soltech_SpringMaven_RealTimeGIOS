package or.kwater.gios.common.payment.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.web.common.dto.PaymentDTO;

@Mapper
public interface PaymentMapper {
	public List<PaymentDTO> selectDeptList() throws SQLException;

	public List<PaymentDTO> selectUserList() throws SQLException;

	public List<PaymentDTO> selectLastLineAppointPayment(PaymentDTO paymentDTO) throws SQLException;

	public List<PaymentDTO> selectPaymentStatus(PaymentDTO paymentDTO) throws SQLException;

	public PaymentDTO selectTargetPayment(PaymentDTO paymentDTO) throws SQLException;

	public int insertPayment(List<PaymentDTO> paymentDTOList) throws SQLException;

	public int updatePayment(PaymentDTO paymentDTO) throws SQLException;
}