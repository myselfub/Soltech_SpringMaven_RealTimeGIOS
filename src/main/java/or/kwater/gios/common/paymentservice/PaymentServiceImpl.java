package or.kwater.gios.common.paymentservice;

import java.sql.SQLException;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.common.payment.mapper.PaymentMapper;
import or.kwater.gios.web.common.dto.PaymentDTO;

@Service("paymentService")
public class PaymentServiceImpl extends EgovAbstractServiceImpl implements PaymentService {
	@Resource(name = "paymentMapper")
	private PaymentMapper paymentMapper;

	@Override
	public List<PaymentDTO> selectDeptList() throws SQLException {
		return paymentMapper.selectDeptList();
	}

	@Override
	public List<PaymentDTO> selectUserList() throws SQLException {
		return paymentMapper.selectUserList();
	}

	@Override
	public List<PaymentDTO> selectLastLineAppointPayment(PaymentDTO paymentDTO) throws SQLException {
		return paymentMapper.selectLastLineAppointPayment(paymentDTO);
	}

	public List<PaymentDTO> selectPaymentStatus(PaymentDTO paymentDTO) throws SQLException {
		return paymentMapper.selectPaymentStatus(paymentDTO);
	}

	public PaymentDTO selectTargetPayment(PaymentDTO paymentDTO) throws SQLException {
		_createPaymentKey(paymentDTO);
		return paymentMapper.selectTargetPayment(paymentDTO);
	}

	@Override
	public int insertPayment(List<PaymentDTO> paymentDTOList) throws SQLException {
		for (PaymentDTO paymentDTO : paymentDTOList) {
			_createPaymentKey(paymentDTO);
		}
		return paymentMapper.insertPayment(paymentDTOList);
	}

	@Override
	public int updatePayment(PaymentDTO paymentDTO) throws SQLException {
		_createPaymentKey(paymentDTO);
		paymentDTO.setPayment_key(paymentDTO.getPayment_key() + "%");
		return paymentMapper.updatePayment(paymentDTO);
	}

	private void _createPaymentKey(PaymentDTO paymentDTO) {
		if (paymentDTO.getPayment_key() == null || "".equals(paymentDTO.getPayment_key())) {
			String targetDate = paymentDTO.getPayment_target_date().replace("-", "");
			String payment_key = paymentDTO.getPayment_type() + "_" + targetDate + "_";
			paymentDTO.setPayment_key(payment_key);
		}
	}
}