package or.kwater.gios.gr.gr03.service;

import java.sql.SQLException;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import egovframework.rte.fdl.property.EgovPropertyService;
import or.kwater.gios.common.paymentservice.PaymentService;
import or.kwater.gios.gr.dto.Gr03DTO;
import or.kwater.gios.gr.gr03.mapper.Gr03Mapper;
import or.kwater.gios.web.common.dto.EmailDTO;
import or.kwater.gios.web.common.dto.PaymentDTO;
import or.kwater.gios.web.utils.mapper.EmailMapper;

@Service("gr03Service")
public class Gr03ServiceImpl extends EgovAbstractServiceImpl implements Gr03Service {
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;
	@Resource(name = "gr03Mapper")
	private Gr03Mapper gr03Mapper;
	@Resource(name = "paymentService")
	private PaymentService paymentService;
	@Resource(name = "emailMapper")
	private EmailMapper emailMapper;

	@Override
	public List<Gr03DTO> selectGr03Worker(Gr03DTO gr03DTO) throws SQLException {
		return gr03Mapper.selectGr03WorkerList(gr03DTO);
	}

	@Override
	public int registGr03Commute(Gr03DTO gr03DTO) throws SQLException {
		return gr03Mapper.insertGr03Commute(gr03DTO);
	}

	@Override
	public int registGr03Ilbo(Gr03DTO gr03DTO) throws SQLException {
		return gr03Mapper.insertGr03Ilbo(gr03DTO);
	}

	@Override
	public int modifyGr03Ilbo(Gr03DTO gr03DTO) throws SQLException {
		return gr03Mapper.updateGr03Ilbo(gr03DTO);
	}

	@Override
	public List<Gr03DTO> selectGr03BeforeIlboList(Gr03DTO gr03DTO) throws SQLException {
		return gr03Mapper.selectGr03BeforeIlboList(gr03DTO);
	}

	@Override
	public List<Gr03DTO> selectGr03IlboList(Gr03DTO gr03DTO) throws SQLException {
		return gr03Mapper.selectGr03IlboList(gr03DTO);
	}

	@Override
	public List<Gr03DTO> selectGr03ExcelList(Gr03DTO gr03DTO) throws SQLException {
		return gr03Mapper.selectGr03ExcelList(gr03DTO);
	}

	@Override
	public Object selectGr03ExcelTitle(Gr03DTO gr03DTO) throws SQLException {
		return gr03Mapper.selectGr03ExcelTitle(gr03DTO);
	}

	@Override
	public List<Gr03DTO> selectGr03BeforeCommuteList(Gr03DTO gr03DTO) throws SQLException {
		return gr03Mapper.selectGr03BeforeCommuteList(gr03DTO);
	}

	@Override
	public List<Gr03DTO> selectGr03CommuteList(Gr03DTO gr03DTO) throws SQLException {
		return gr03Mapper.selectGr03CommuteList(gr03DTO);
	}

	@Override
	public int deleteGr03Ilbo(Gr03DTO gr03DTO) throws SQLException {
		return gr03Mapper.deleteGr03Ilbo(gr03DTO);
	}

	@Override
	public Map<String, Object> selectGr03IlboDetail(Gr03DTO gr03DTO) throws SQLException {
		return gr03Mapper.selectGr03IlboDetail(gr03DTO);
	}

	@Override
	public int requestGr03(Gr03DTO gr03DTO) throws Exception {
		int result = 0;
		EmailDTO emailDTO = new EmailDTO();
		emailDTO.setMenu_id(propertiesService.getString("gr03MenuID"));
		emailDTO.setSender(gr03DTO.getF_usr_id());
		emailDTO.setReceiver("");
		emailDTO.setTitle(propertiesService.getString("gr03EmailTitle"));
		emailDTO.setContents(emailDTO.getReplaceHtmlCode(gr03DTO.getDate(),
				propertiesService.getString("gr03EmailPrefix"), propertiesService.getString("gr03EmailSuffix")));

		result += emailMapper.insertEmail(emailDTO);

		return result;
	}

	// 22.07.05 설비관리-점검정비일보 : 결재승인관련
	@Override
	public Gr03DTO selectGr03UserPaymentCheck(Gr03DTO gr03DTO) throws SQLException {
		return gr03Mapper.selectGr03UserPaymentCheck(gr03DTO);
	}

	@Override
	public Gr03DTO selectGr03IlboPaymentStatus(Gr03DTO gr03DTO) throws SQLException {
		return gr03Mapper.selectGr03IlboPaymentStatus(gr03DTO);
	}

	@Override
	public int updateGr03IlboPaymentStatus(Gr03DTO gr03DTO) throws SQLException {
		int result = 0;

		String f_date = gr03DTO.getSearchWorkDate();
		String payment_target_date = gr03DTO.getSearchWorkDate();
		String sender = gr03DTO.getF_usr_id();
		String receiver = gr03DTO.getF_usr_id();

		if (f_date != null && !"".equals(f_date) && f_date.length() == 8) {
			f_date = f_date.substring(0, 4) + "년 " + f_date.substring(4, 6) + "월 " + f_date.substring(6, 8) + "일";
			payment_target_date = payment_target_date.substring(0, 4) + "-" + payment_target_date.substring(4, 6) + "-"
					+ payment_target_date.substring(6, 8);
		} else {
			f_date = "";
		}

		PaymentDTO paymentParamDTO = new PaymentDTO();
		PaymentDTO paymentResultDTO = null;
		paymentParamDTO.setPayment_type(gr03DTO.getPayment_type());
		paymentParamDTO.setPayment_target_date(payment_target_date);
		switch (gr03DTO.getF_status()) {
		case "2": // 승인요청중
			gr03DTO.setF_mail_yn("Y");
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
			gr03Mapper.updateGr03IlboPaymentStatus(gr03DTO);
			break;
		case "3":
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
				gr03DTO.setF_mail_yn("Y");
				receiver = paymentResultDTO.getPayment_receiver();
			} else { // 결재 라인이 끝났으면
				gr03DTO.setF_mail_yn("N");
			}
			break;
		case "4":
			gr03DTO.setF_mail_yn("N");
			paymentParamDTO.setPayment_receiver(receiver);
			paymentResultDTO = paymentService.selectTargetPayment(paymentParamDTO);
			paymentParamDTO.setPayment_key(paymentResultDTO.getPayment_key());
			paymentParamDTO.setPayment_sender(paymentResultDTO.getPayment_sender());
			paymentParamDTO.setPayment_status("R");
			paymentParamDTO.setPayment_receiver("");
			paymentService.updatePayment(paymentParamDTO);
			break;
		case "5":
			gr03DTO.setF_mail_yn("N");
			paymentParamDTO.setPayment_sender(sender);
			paymentResultDTO = paymentService.selectTargetPayment(paymentParamDTO);
			paymentParamDTO.setPayment_key(paymentResultDTO.getPayment_key());
			paymentParamDTO.setPayment_status("D");
			paymentService.updatePayment(paymentParamDTO);
			break;
		}

		// 메일을 보내기 위해 조건추가
		if ("Y".equals(gr03DTO.getF_mail_yn())) {
			EmailDTO emailDTO = new EmailDTO();
			emailDTO.setMenu_id(propertiesService.getString("gr03MenuID"));
			emailDTO.setSender(sender);
			emailDTO.setReceiver(receiver);
			emailDTO.setTitle(propertiesService.getString("gr03EmailTitle"));
			emailDTO.setContents(emailDTO.getReplaceHtmlCode(gr03DTO.getDate(),
					propertiesService.getString("gr03EmailPrefix"), propertiesService.getString("gr03EmailSuffix")));

			result += emailMapper.insertEmail(emailDTO);
		} else {
			result += gr03Mapper.updateGr03IlboPaymentStatus(gr03DTO);
		}

		return result;
	}
	@Override
	public List<Gr03DTO> selectGr03PaymentStatusCalendar(Gr03DTO gr03DTO) throws SQLException {
		return gr03Mapper.selectGr03PaymentStatusCalendar(gr03DTO);
	}
}