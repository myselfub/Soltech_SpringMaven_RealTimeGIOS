package or.kwater.gios.su.su06.service;

import java.sql.SQLException;
import java.util.Comparator;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import egovframework.rte.fdl.property.EgovPropertyService;
import or.kwater.gios.common.paymentservice.PaymentService;
import or.kwater.gios.su.dto.Su06DTO;
import or.kwater.gios.su.su06.mapper.Su06Mapper;
import or.kwater.gios.web.common.dto.EmailDTO;
import or.kwater.gios.web.common.dto.PaymentDTO;
import or.kwater.gios.web.utils.mapper.EmailMapper;

@Service("su06Service")
public class Su06ServiceImpl extends EgovAbstractServiceImpl implements Su06Service {
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;
	@Resource(name = "su06Mapper")
	private Su06Mapper su06Mapper;
	@Resource(name = "paymentService")
	private PaymentService paymentService;
	@Resource(name = "emailMapper")
	private EmailMapper emailMapper;

	@Override
	public List<Su06DTO> selectSu06CommuteList(Su06DTO su06DTO) throws SQLException {
		return su06Mapper.selectSu06CommuteList(su06DTO);
	}

	public Su06DTO selectSu06CommuteDetail(Su06DTO su06DTO) throws SQLException {
		return su06Mapper.selectSu06CommuteDetail(su06DTO);
	}

	@Override
	public List<Su06DTO> selectSu06WorkUsrListAll() throws SQLException {
		return su06Mapper.selectSu06WorkUsrListAll();
	}

	@Override
	public List<Su06DTO> selectSu06WorkUsrInfo(Su06DTO su06DTO) throws SQLException {
		return su06Mapper.selectSu06WorkUsrInfo(su06DTO);
	}

	@Override
	public int insertSu06(Su06DTO su06DTO) throws SQLException {
		return su06Mapper.insertSu06(su06DTO);
	}

	@Override
	public int updateSu06(Su06DTO su06DTO) throws SQLException {
		return su06Mapper.updateSu06(su06DTO);
	}

	@Override
	public int deleteSu06(Su06DTO su06DTO) throws SQLException {
		return su06Mapper.deleteSu06(su06DTO);
	}

	@Override
	public Su06DTO selectSu06Worker(Su06DTO su06DTO) throws SQLException {
		return su06Mapper.selectSu06Worker(su06DTO);
	}

	@Override
	public List<Su06DTO> selectSu06WorkUsrList(Su06DTO su06DTO) throws SQLException {
		return su06Mapper.selectSu06WorkUsrList(su06DTO);
	}

	// 22.07.06 운영지원-근태관리 : 결재승인관련
	@Override
	public Su06DTO selectSu06UserPaymentCheck(Su06DTO su06DTO) throws SQLException {
		return su06Mapper.selectSu06UserPaymentCheck(su06DTO);
	}

	@Override
	public Su06DTO selectSu06IlboPaymentStatus(Su06DTO su06DTO) throws SQLException {
		return su06Mapper.selectSu06IlboPaymentStatus(su06DTO);
	}

	@Override
	public List<Su06DTO> selectSu06PaymentStatusCalendar(Su06DTO su06DTO) throws SQLException {
		return su06Mapper.selectSu06PaymentStatusCalendar(su06DTO);
	}

	@Override
	public int updateSu06IlboPaymentStatus(Su06DTO su06DTO) throws Exception {
		int result = 0;

		String f_date = su06DTO.getF_date();
		String payment_target_date = su06DTO.getF_date();
		String sender = su06DTO.getF_usr_id();
		String receiver = su06DTO.getF_usr_id();

		if (f_date != null && !"".equals(f_date) && f_date.length() == 8) {
			f_date = f_date.substring(0, 4) + "년 " + f_date.substring(4, 6) + "월 " + f_date.substring(6, 8) + "일";
			payment_target_date = payment_target_date.substring(0, 4) + "-" + payment_target_date.substring(4, 6) + "-"
					+ payment_target_date.substring(6, 8);
		} else {
			f_date = "";
		}

		PaymentDTO paymentParamDTO = new PaymentDTO();
		PaymentDTO paymentResultDTO = null;
		paymentParamDTO.setPayment_type(su06DTO.getPayment_type());
		paymentParamDTO.setPayment_target_date(payment_target_date);
		switch (su06DTO.getF_status()) {
		case "2": // 승인요청중
			su06DTO.setF_mail_yn("Y");
			paymentParamDTO.setPayment_sender(sender);
			List<PaymentDTO> paymentInsertDTOList = paymentService.selectLastLineAppointPayment(paymentParamDTO);
			receiver = paymentInsertDTOList.stream().min(Comparator.comparing(PaymentDTO::getPayment_seq))
					.orElse(paymentInsertDTOList.get(0)).getPayment_receiver();
			for (PaymentDTO paymentInsertDTO : paymentInsertDTOList) {
				paymentInsertDTO.setPayment_key(null);
				paymentInsertDTO.setPayment_type(paymentParamDTO.getPayment_type());
				paymentInsertDTO.setPayment_sender(sender);
				paymentInsertDTO.setPayment_target_date(paymentParamDTO.getPayment_target_date());
				paymentInsertDTO.setPayment_status("B");
			}
			paymentService.insertPayment(paymentInsertDTOList);
			// 스테이터스 변경
			su06Mapper.updateSu06IlboPaymentStatus(su06DTO);
			break;
		case "3": // 승인완료
			paymentParamDTO.setPayment_receiver(receiver);
			paymentResultDTO = paymentService.selectTargetPayment(paymentParamDTO);
			sender = paymentResultDTO.getPayment_sender();
			paymentParamDTO.setPayment_key(paymentResultDTO.getPayment_key());
			paymentParamDTO.setPayment_status("C");
			paymentService.updatePayment(paymentParamDTO);
			paymentParamDTO.setPayment_sender(sender);
			paymentParamDTO.setPayment_receiver(null);
			paymentResultDTO = paymentService.selectTargetPayment(paymentParamDTO);
			if (paymentResultDTO != null && !"".equals(paymentResultDTO.getPayment_receiver())) {
				su06DTO.setF_mail_yn("Y");
				receiver = paymentResultDTO.getPayment_receiver();
			} else { // 결재 라인이 끝났으면
				su06DTO.setF_mail_yn("N");
			}
			break;
		case "4": // 반려
			su06DTO.setF_mail_yn("N");
			paymentParamDTO.setPayment_receiver(receiver);
			paymentResultDTO = paymentService.selectTargetPayment(paymentParamDTO);
			paymentParamDTO.setPayment_key(paymentResultDTO.getPayment_key());
			paymentParamDTO.setPayment_sender(paymentResultDTO.getPayment_sender());
			paymentParamDTO.setPayment_status("R");
			paymentParamDTO.setPayment_receiver("");
			paymentService.updatePayment(paymentParamDTO);
			break;
		case "5": // 회수
			su06DTO.setF_mail_yn("N");
			paymentParamDTO.setPayment_sender(sender);
			paymentResultDTO = paymentService.selectTargetPayment(paymentParamDTO);
			paymentParamDTO.setPayment_key(paymentResultDTO.getPayment_key());
			paymentParamDTO.setPayment_status("D");
			paymentService.updatePayment(paymentParamDTO);
			break;
		}

		// 메일을 보내기 위해 조건추가
		if ("Y".equals(su06DTO.getF_mail_yn())) {
			EmailDTO emailDTO = new EmailDTO();
			emailDTO.setMenu_id(propertiesService.getString("su06MenuID"));
			emailDTO.setSender(sender);
			emailDTO.setReceiver(receiver);
			emailDTO.setTitle(propertiesService.getString("su06EmailTitle"));
			emailDTO.setContents(emailDTO.getReplaceHtmlCode(propertiesService.getString("su06EmailPrefix"), f_date,
					propertiesService.getString("su06EmailSuffix")));

			result += emailMapper.insertEmail(emailDTO);
		} else {
			// 스테이터스 변경
			su06Mapper.updateSu06IlboPaymentStatus(su06DTO);
		}

		return result;
	}

	@Override
	public List<Su06DTO> selectSu06WorkerList(Su06DTO su06DTO) throws SQLException {
		return su06Mapper.selectSu06WorkerList(su06DTO);
	}

	@Override
	public int insertSu06Worker(Su06DTO su06DTO) throws SQLException {
		return su06Mapper.insertSu06Worker(su06DTO);
	}

	@Override
	public int updateSu06Worker(Su06DTO su06DTO) throws SQLException {
		return su06Mapper.updateSu06Worker(su06DTO);
	}

	@Override
	public int deleteSu06Worker(Su06DTO su06DTO) throws SQLException {
		return su06Mapper.deleteSu06Worker(su06DTO);
	}
}