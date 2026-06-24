package or.kwater.gios.su.su06;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.codehaus.jackson.map.ObjectMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import or.kwater.gios.su.dto.Su06DTO;
import or.kwater.gios.su.su06.service.Su06Service;
import or.kwater.gios.web.utils.CommonUtil;

@Controller
@RequestMapping("/su")
public class Su06Controller {
	@Resource(name = "su06Service")
	private Su06Service su06Service;

	@RequestMapping(value = "/su-worker", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getInstCd(@RequestParam("f_worker_nm") String f_worker_nm)
			throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Su06DTO su06dto = new Su06DTO();
		su06dto.setF_worker_nm(f_worker_nm);
		result.put("suWorker", su06Service.selectSu06Worker(su06dto));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = "/su-workerList", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getInstCdList(@RequestParam("flag") String flag) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Su06DTO su06dto = new Su06DTO();
		su06dto.setFlag(flag);
		result.put("suWorker", su06Service.selectSu06WorkUsrList(su06dto));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = "/su060000-usrList", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectSu0601WorkUsrList() throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		result.put("commuteUsrList", su06Service.selectSu06WorkUsrListAll());
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = "/su060000-usrInfo", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectSu0601WorkUsrInfo(@RequestParam("usr_id") String usr_id)
			throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Su06DTO su06dto = new Su06DTO();
		su06dto.setF_usr_id(usr_id);
		result.put("commuteUsrInfo", su06Service.selectSu06WorkUsrInfo(su06dto));
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	// 근태 목록 조회
	@RequestMapping(value = "/su060000", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectSu06CommuteList(@RequestParam("usr_id") String usr_id,
			@RequestParam("searchFrom") String searchFrom, @RequestParam("searchTo") String searchTo) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Su06DTO su06DTO = new Su06DTO();
		su06DTO.setF_worker_no(usr_id);
		su06DTO.setSearchFrom(searchFrom);
		su06DTO.setSearchTo(searchTo);
		result.put("commuteList", su06Service.selectSu06CommuteList(su06DTO));
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	// 근태 상세 조회
	@RequestMapping(value = "/su060000-detail", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectSu06Commute(@RequestParam("usr_id") String usr_id,
			@RequestParam("cre_date") String cre_date) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Su06DTO su06DTO = new Su06DTO();
		su06DTO.setF_worker_no(usr_id);
		su06DTO.setF_cre_date(cre_date);
		result.put("commuteDetail", su06Service.selectSu06CommuteDetail(su06DTO));
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	// 근태 등록
	@RequestMapping(value = "/su060000", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> insertSu06(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> registData) throws Exception {
		Su06DTO su06DTO = new Su06DTO();
		ObjectMapper mapper = new ObjectMapper();
		su06DTO = mapper.convertValue(registData.get("commuteRegist"), Su06DTO.class);

		Map<String, Object> result = CommonUtil.checkAU(session);
		if ((Boolean) result.get("ok")) {
			su06Service.insertSu06(su06DTO);
			return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
		}

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	// 근태 수정
	@RequestMapping(value = "/su060000", method = RequestMethod.PUT)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> updateSu06(@RequestBody Map<String, Map<String, Object>> registData)
			throws Exception {
		Su06DTO su06DTO = new Su06DTO();
		ObjectMapper mapper = new ObjectMapper();
		su06DTO = mapper.convertValue(registData.get("commuteDetail"), Su06DTO.class);
		su06Service.updateSu06(su06DTO);

		return new ResponseEntity<Map<String, Object>>(HttpStatus.NO_CONTENT);
	}

	// 근태 삭제
	@RequestMapping(value = "/su060000", method = RequestMethod.DELETE)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> deleteSu06(@RequestBody Map<String, Map<String, Object>> registData)
			throws Exception {
		Su06DTO su06DTO = new Su06DTO();
		ObjectMapper mapper = new ObjectMapper();
		su06DTO = mapper.convertValue(registData.get("commuteDelete"), Su06DTO.class);
		if (su06DTO == null) {
			su06DTO = mapper.convertValue(registData.get("commuteDetail"), Su06DTO.class);
		}
		su06Service.deleteSu06(su06DTO);

		return new ResponseEntity<Map<String, Object>>(HttpStatus.NO_CONTENT);
	}

	/*******************************************************************************
	 * 근태 승인 요청
	 * 
	 * @author 한유정(승인결재)
	 * @since 2022-07-06
	 * @serial Su06DTO
	 * @param date
	 *            : 근무일 조회
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/su06-request", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> requestSu06(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> reqData) throws Exception {
		String empNo = (String) session.getAttribute("emp_no");
		ObjectMapper mapper = new ObjectMapper();
		Su06DTO su06DTO = mapper.convertValue(reqData.get("request"), Su06DTO.class);

		// 결재 승인 요청으로 일보컬럼의 상태값 변경
		su06DTO.setSchemaName("09");
		su06DTO.setF_usr_id(empNo);
		su06DTO.setF_worker_list(Arrays.asList(su06DTO.getF_worker_no().split(",")));
		su06DTO.setF_payment_status(su06DTO.getF_status());
		su06DTO.setSearchFrom(su06DTO.getF_date());
		su06Service.updateSu06IlboPaymentStatus(su06DTO);

		return new ResponseEntity<Map<String, Object>>(HttpStatus.CREATED);
	}

	/*******************************************************************************
	 * 점검정비일보 목록 조회
	 * 
	 * @author 한유정
	 * @since 2022-07-06
	 * @serial Su06DTO
	 * @param searchWorkDate
	 *            : 근태결재 조회 기준일
	 * @return 운영지원-근태관리 : 결재승인관련
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/su060000-payment", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getSu06Payment(HttpServletRequest request,
			@RequestParam(value = "searchWorkDate", required = false) String searchWorkDate) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Su06DTO su06DTO = new Su06DTO();

		HttpSession session = request.getSession();
		String f_usr_id = (String) session.getAttribute("usr_id");
		if (f_usr_id == null) {
			f_usr_id = "";
		}
		su06DTO.setSearchFrom(searchWorkDate);
		su06DTO.setF_usr_id(f_usr_id);
		su06DTO.setSchemaName("09");

		Su06DTO su06DTOResult = su06Service.selectSu06UserPaymentCheck(su06DTO);
		su06DTOResult.setF_payment_status(su06Service.selectSu06IlboPaymentStatus(su06DTO).getF_payment_status());

		result.put("jPayment", su06DTOResult);
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 달력의 승인관련 리스트
	 * 
	 * @author 김유빈
	 * @since 2022-11-18
	 * @serial Su06DTO
	 * @param searchDate
	 *            : 조회 년월
	 * @return 해당 월에 승인관련 리스트
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/su060000-status", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectSu06PaymentStatusCalendar(
			@RequestParam("searchDate") String searchDate) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Su06DTO su06DTO = new Su06DTO();
		su06DTO.setSearchFrom(searchDate);
		result.put("commuteStatus", su06Service.selectSu06PaymentStatusCalendar(su06DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 근무자 목록 조회
	 * 
	 * @author 정기석
	 * @since 2022-09-01
	 * @serial Su06DTO
	 * @param location
	 *            : 지역
	 * @return 근무자 목록
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/su060400", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getSu06Worker(@RequestParam("location") String location,
			@RequestParam("flag") String flag) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Su06DTO su06DTO = new Su06DTO();
		su06DTO.setF_worker_location(location);
		su06DTO.setFlag(flag);

		result.put("workerList", su06Service.selectSu06WorkerList(su06DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 근무자 등록
	 * 
	 * @author 정기석
	 * @since 2022-09-13
	 * @serial Su06DTO
	 * @param no,
	 *            nm, location, level,role, pn, part, work
	 * @return 근무자 등록
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/su060400", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> insertSu06Worker(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> insertData) throws Exception {
		Su06DTO su06DTO = new Su06DTO();
		ObjectMapper mapper = new ObjectMapper();
		su06DTO = mapper.convertValue(insertData.get("workerData"), Su06DTO.class);

		Map<String, Object> result = CommonUtil.checkAU(session);
		if ((Boolean) result.get("ok")) {
			su06Service.insertSu06Worker(su06DTO);
			return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
		}

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 근무자 수정
	 * 
	 * @author 정기석
	 * @since 2022-09-13
	 * @serial Su06DTO
	 * @param no,
	 *            nm, location, level,role, pn, part, work
	 * @return 근무자 수정
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/su060400", method = RequestMethod.PUT)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> updateSu06Worker(@RequestBody Map<String, Map<String, Object>> updateData)
			throws Exception {
		Su06DTO su06DTO = new Su06DTO();
		ObjectMapper mapper = new ObjectMapper();
		su06DTO = mapper.convertValue(updateData.get("workerData"), Su06DTO.class);
		su06Service.updateSu06Worker(su06DTO);

		return new ResponseEntity<Map<String, Object>>(HttpStatus.NO_CONTENT);
	}

	/*******************************************************************************
	 * 근무자 삭제
	 * 
	 * @author 정기석
	 * @since 2022-09-13
	 * @serial Su06DTO
	 * @param no
	 * @return 근무자 삭제
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/su060400", method = RequestMethod.DELETE)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> deleteSu06Worker(@RequestBody Map<String, Map<String, Object>> deleteData)
			throws Exception {
		Su06DTO su06DTO = new Su06DTO();
		ObjectMapper mapper = new ObjectMapper();
		su06DTO = mapper.convertValue(deleteData.get("workerData"), Su06DTO.class);
		su06Service.deleteSu06Worker(su06DTO);

		return new ResponseEntity<Map<String, Object>>(HttpStatus.NO_CONTENT);
	}
}