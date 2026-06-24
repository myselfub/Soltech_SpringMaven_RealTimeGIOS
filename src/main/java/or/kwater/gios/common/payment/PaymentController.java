package or.kwater.gios.common.payment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import org.codehaus.jackson.map.ObjectMapper;
import org.codehaus.jackson.map.type.TypeFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import or.kwater.gios.common.paymentservice.PaymentService;
import or.kwater.gios.web.common.dto.PaymentDTO;

@Controller
@RequestMapping("/payment")
public class PaymentController {
	@Resource(name = "paymentService")
	private PaymentService paymentService;

	/*******************************************************************************
	 * K-Water 조직도 부서 리스트
	 * 
	 * @author 김유빈
	 * @since 2022-11-28
	 * @serial PaymentDTO
	 * @return 조직도 부서 리스트
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/dept-list", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectDeptList() throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		result.put("paymentLineList", paymentService.selectDeptList());

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * K-Water 조직도 유저 리스트
	 * 
	 * @author 김유빈
	 * @since 2022-11-29
	 * @serial PaymentDTO
	 * @return 조직도 부서 리스트
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/user-list", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectDeptUserList() throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		result.put("paymentLineList", paymentService.selectUserList());

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * K-Water 조직도 결재 라인 조회
	 * 
	 * @author 김유빈
	 * @since 2022-11-28
	 * @serial PaymentDTO
	 * @return 조직도 부서 리스트
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/line", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectLastLineAppointPayment(HttpSession session,
			@RequestParam("payment_type") String payment_type) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		String emp_no = (String) session.getAttribute("emp_no");

		PaymentDTO paymentDTO = new PaymentDTO();
		paymentDTO.setPayment_sender(emp_no);
		paymentDTO.setPayment_type(payment_type);

		result.put("paymentList", paymentService.selectLastLineAppointPayment(paymentDTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * K-Water 조직도 결재 라인 등록
	 * 
	 * @author 김유빈
	 * @since 2022-11-28
	 * @serial PaymentDTO
	 * @return 조직도 부서 리스트
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/line", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> insertPayment(HttpSession session,
			@RequestBody Map<String, List<Map<String, Object>>> param) throws Exception {
		String emp_no = (String) session.getAttribute("emp_no");
		ObjectMapper mapper = new ObjectMapper();
		List<PaymentDTO> paymentDTOList = new ArrayList<PaymentDTO>();
		/*
		 * 들어있지 않는 변수가 있어도 무시 (DTO에서 @JsonIgnoreProperties(ignoreUnknown = true)
		 * 로 처리 가능) mapper.configure(MapperFeature.
		 * ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);
		 */
		// Map To DTO List
		paymentDTOList = mapper.convertValue(param.get("paymentList"),
				TypeFactory.defaultInstance().constructCollectionType(List.class, PaymentDTO.class));

		for (PaymentDTO paymentDTO : paymentDTOList) {
			paymentDTO.setPayment_sender(emp_no);
		}
		paymentService.insertPayment(paymentDTOList);

		return new ResponseEntity<Map<String, Object>>(HttpStatus.CREATED);
	}

	/*******************************************************************************
	 * K-Water 결재 상태 조회
	 * 
	 * @author 김유빈
	 * @since 2022-12-05
	 * @serial PaymentDTO
	 * @return 조직도 부서 리스트
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/line-status", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectPaymentStatus(@RequestParam("payment_type") String payment_type,
			@RequestParam("payment_target_date") String payment_target_date) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		PaymentDTO paymentDTO = new PaymentDTO();
		paymentDTO.setPayment_type(payment_type);
		paymentDTO.setPayment_target_date(payment_target_date);

		result.put("paymentStatusList", paymentService.selectPaymentStatus(paymentDTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * K-Water 결재 현재 결재 대상
	 * 
	 * @author 김유빈
	 * @since 2022-12-05
	 * @serial PaymentDTO
	 * @return 조직도 부서 리스트
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/line-target", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectTargetPayment(@RequestParam("payment_type") String payment_type,
			@RequestParam("payment_target_date") String payment_target_date) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		PaymentDTO paymentDTO = new PaymentDTO();
		paymentDTO.setPayment_type(payment_type);
		paymentDTO.setPayment_target_date(payment_target_date);

		result.put("paymentList", paymentService.selectTargetPayment(paymentDTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}
}