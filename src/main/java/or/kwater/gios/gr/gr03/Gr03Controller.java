package or.kwater.gios.gr.gr03;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import or.kwater.gios.gr.dto.Gr03DTO;
import or.kwater.gios.gr.gr03.service.Gr03Service;
import or.kwater.gios.web.utils.CommonUtil;
import or.kwater.gios.web.utils.GrReportExcelDownUtils;

@Controller
@RequestMapping("/gr")
public class Gr03Controller {
	@Resource(name = "gr03Service")
	private Gr03Service gr03Service;
	private final Map<String, Map<String, Object>> downloadMap = new HashMap<String, Map<String, Object>>();

	/*******************************************************************************
	 * 근무자 목록 조회
	 * 
	 * @author 노소라
	 * @since 2022-01-26
	 * @serial Gr03DTO
	 * @param menuId
	 *            : 메뉴ID
	 * @return 발전관리코드 목록 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr-worker", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getInstCd(@RequestParam("searchWkLoc") String searchWkLoc)
			throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Gr03DTO gr03DTO = new Gr03DTO();

		gr03DTO.setSearchWkLoc(searchWkLoc);
		gr03DTO.setSchemaName("09");
		result.put("grWorker", gr03Service.selectGr03Worker(gr03DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 출퇴근 등록
	 * 
	 * @author 노소라
	 * @since 2022-01-26
	 * @serial Gr03DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/gr030100", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Object> registGr03Commute(@RequestBody Map<String, Map<String, Object>> registData)
			throws Exception {
		Gr03DTO gr03DTO = new Gr03DTO();
		ObjectMapper mapper = new ObjectMapper();
		gr03DTO = mapper.convertValue(registData.get("commuteRegist"), Gr03DTO.class);
		gr03DTO.setSchemaName("09");
		gr03Service.registGr03Commute(gr03DTO);

		return new ResponseEntity<Object>(HttpStatus.CREATED);
	}

	/*******************************************************************************
	 * 점검정비업무 등록
	 * 
	 * @author 노소라
	 * @since 2022-01-28
	 * @serial Gr03DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/gr030200", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> registGr03Ilbo(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> registData) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Gr03DTO gr03DTO = new Gr03DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);
		gr03DTO = objMapper.convertValue(registData.get("ilboDetail"), Gr03DTO.class);
		gr03DTO.setSchemaName("09");

		result = CommonUtil.checkAU(session);
		if ((Boolean) result.get("ok")) {
			gr03Service.registGr03Ilbo(gr03DTO);
			return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
		}

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 점검정비업무 수정
	 * 
	 * @author 노소라
	 * @since 2022-02-03
	 * @serial Gr03DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/gr030200", method = RequestMethod.PUT)
	@ResponseBody
	public ResponseEntity<Object> modifyGr03Ilbo(@RequestBody Map<String, Map<String, Object>> modifyData)
			throws Exception {
		Gr03DTO gr03DTO = new Gr03DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);
		gr03DTO = objMapper.convertValue(modifyData.get("ilboDetail"), Gr03DTO.class);
		gr03DTO.setSchemaName("09");

		gr03Service.modifyGr03Ilbo(gr03DTO);

		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
	}

	/*******************************************************************************
	 * 점검정비업무 삭제
	 * 
	 * @author 노소라
	 * @since 2022-02-04
	 * @serial Gr03DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/gr030200/delete", method = RequestMethod.PUT)
	@ResponseBody
	public ResponseEntity<Object> deleteGr03Ilbo(@RequestBody Map<String, Map<String, Object>> deleteData)
			throws Exception {
		Gr03DTO gr03DTO = new Gr03DTO();
		ObjectMapper mapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);
		gr03DTO = mapper.convertValue(deleteData.get("ilboDetail"), Gr03DTO.class);
		gr03DTO.setSchemaName("09");
		gr03Service.deleteGr03Ilbo(gr03DTO);

		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
	}

	/*******************************************************************************
	 * 점검정비업무 상세 조회
	 * 
	 * @author 노소라
	 * @since 2022-02-04
	 * @serial Gr03DTO
	 * @param searchWorkNo
	 *            : 조회작업번호
	 * @param searchSeq
	 *            : 조회SEQ
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/gr030200", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getGr03IlboDetail(@RequestParam("searchWorkNo") String searchWorkNo,
			@RequestParam("searchSeq") String searchSeq) throws Exception {
		Map<String, Object> result = new HashMap<>();
		Gr03DTO gr03DTO = new Gr03DTO();

		gr03DTO.setSearchWorkNo(searchWorkNo);
		gr03DTO.setSearchSeq(searchSeq);
		gr03DTO.setSchemaName("09");

		result.put("ilboDetail", gr03Service.selectGr03IlboDetail(gr03DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 점검정비일보 목록 조회
	 * 
	 * @author 노소라
	 * @since 2022-02-03
	 * @serial Gr03DTO
	 * @param searchWorkDate
	 *            : 장비점검 조회 기준일
	 * @return 점검정비일보 목록 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/gr030000-before", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getGr03BeforeIlboList(
			@RequestParam(value = "searchWorkDate", required = false) String searchWorkDate) throws Exception {
		Gr03DTO gr03DTO = new Gr03DTO();
		JSONObject jData = new JSONObject();
		JSONArray jBoArrBefore = new JSONArray();
		JSONArray jDamArrBefore = new JSONArray();
		JSONArray jMsDamArrBefore = new JSONArray();
		JSONArray jSpecialArrBefore = new JSONArray();
		JSONArray jCommonArrBefore = new JSONArray();

		gr03DTO.setSearchWorkDate(searchWorkDate);
		gr03DTO.setSchemaName("09");

		List<Gr03DTO> resultTmpBefore = gr03Service.selectGr03BeforeIlboList(gr03DTO);

		for (int i = 0; i < resultTmpBefore.size(); i++) {
			JSONObject jObjBefore = new JSONObject();
			Gr03DTO dtoTmpBefore = resultTmpBefore.get(i);

			jObjBefore.put("f_site_gubun", dtoTmpBefore.getF_site_gbn());
			jObjBefore.put("f_site_area", dtoTmpBefore.getF_site_area());
			jObjBefore.put("f_site_power_plant", dtoTmpBefore.getF_site_plant());
			jObjBefore.put("f_equip_major_category", dtoTmpBefore.getF_equip_major_category());
			jObjBefore.put("f_equip_sub_category", dtoTmpBefore.getF_equip_sub_category());
			jObjBefore.put("f_equip_host", dtoTmpBefore.getF_equip_host());
			jObjBefore.put("f_requestor", dtoTmpBefore.getF_requestor());
			jObjBefore.put("f_request_date", dtoTmpBefore.getF_request_date());
			jObjBefore.put("f_subject", dtoTmpBefore.getF_subject());
			jObjBefore.put("f_contents", dtoTmpBefore.getF_contents());
			jObjBefore.put("f_worker_no", dtoTmpBefore.getF_worker_no());
			jObjBefore.put("f_work_date", dtoTmpBefore.getF_work_date());
			jObjBefore.put("f_complete_date", dtoTmpBefore.getF_complete_date());
			jObjBefore.put("f_report_file", dtoTmpBefore.getF_report_file());
			jObjBefore.put("f_work_no", dtoTmpBefore.getF_work_no());
			jObjBefore.put("f_seq", dtoTmpBefore.getF_seq());
			jObjBefore.put("f_work_state", dtoTmpBefore.getF_work_state());
			jObjBefore.put("f_equip_no", dtoTmpBefore.getF_equip_no());
			switch (dtoTmpBefore.getF_site_gbn()) {
			case "01":
				jDamArrBefore.add(jObjBefore);
				break;
			case "02":
				jBoArrBefore.add(jObjBefore);
				break;
			case "03":
				jMsDamArrBefore.add(jObjBefore);
				break;
			case "04":
				jCommonArrBefore.add(jObjBefore);
				break;
			case "05":
				jSpecialArrBefore.add(jObjBefore);
				break;
			default:
				continue;
			}
		}
		jData.put("jDamArrBefore", jDamArrBefore);
		jData.put("jBoArrBefore", jBoArrBefore);
		jData.put("jMsDamArrBefore", jMsDamArrBefore);
		jData.put("jCommonArrBefore", jCommonArrBefore);
		jData.put("jSpecialArrBefore", jSpecialArrBefore);

		return new ResponseEntity<Map<String, Object>>(jData, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 점검정비일보 목록 조회
	 * 
	 * @author 노소라
	 * @since 2022-02-03
	 * @serial Gr03DTO
	 * @param searchWorkDate
	 *            : 장비점검 조회 기준일
	 * @return 점검정비일보 목록 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/gr030000", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getGr03IlboList(
			@RequestParam(value = "searchWorkDate", required = false) String searchWorkDate) throws Exception {
		Gr03DTO gr03DTO = new Gr03DTO();
		JSONObject jData = new JSONObject();
		JSONArray jBoArr = new JSONArray();
		JSONArray jDamArr = new JSONArray();
		JSONArray jMsDamArr = new JSONArray();
		JSONArray jSpecialArr = new JSONArray();
		JSONArray jCommonArr = new JSONArray();
		JSONArray jCommuteData = new JSONArray();

		gr03DTO.setSearchWorkDate(searchWorkDate);
		gr03DTO.setSchemaName("09");

		List<Gr03DTO> resultTmp = gr03Service.selectGr03IlboList(gr03DTO);

		for (int i = 0; i < resultTmp.size(); i++) {
			JSONObject jObj = new JSONObject();
			Gr03DTO dtoTmp = resultTmp.get(i);

			jObj.put("f_site_gubun", dtoTmp.getF_site_gbn());
			jObj.put("f_site_area", dtoTmp.getF_site_area());
			jObj.put("f_site_power_plant", dtoTmp.getF_site_plant());
			jObj.put("f_equip_major_category", dtoTmp.getF_equip_major_category());
			jObj.put("f_equip_sub_category", dtoTmp.getF_equip_sub_category());
			jObj.put("f_equip_host", dtoTmp.getF_equip_host());
			jObj.put("f_requestor", dtoTmp.getF_requestor());
			jObj.put("f_request_date", dtoTmp.getF_request_date());
			jObj.put("f_subject", dtoTmp.getF_subject());
			jObj.put("f_contents", dtoTmp.getF_contents());
			jObj.put("f_worker_no", dtoTmp.getF_worker_no());
			jObj.put("f_work_date", dtoTmp.getF_work_date());
			jObj.put("f_complete_date", dtoTmp.getF_complete_date());
			jObj.put("f_report_file", dtoTmp.getF_report_file());
			jObj.put("f_work_no", dtoTmp.getF_work_no());
			jObj.put("f_seq", dtoTmp.getF_seq());
			jObj.put("f_work_state", dtoTmp.getF_work_state());
			jObj.put("f_equip_no", dtoTmp.getF_equip_no());
			switch (dtoTmp.getF_site_gbn()) {
			case "01":
				jDamArr.add(jObj);
				break;
			case "02":
				jBoArr.add(jObj);
				break;
			case "03":
				jMsDamArr.add(jObj);
				break;
			case "04":
				jCommonArr.add(jObj);
				break;
			case "05":
				jSpecialArr.add(jObj);
				break;
			default:
				continue;
			}
		}
		jData.put("jDamArr", jDamArr);
		jData.put("jBoArr", jBoArr);
		jData.put("jMsDamArr", jMsDamArr);
		jData.put("jCommonArr", jCommonArr);
		jData.put("jSpecialArr", jSpecialArr);

		List<Gr03DTO> commList = gr03Service.selectGr03CommuteList(gr03DTO);
		for (int i = 0; i < commList.size(); i++) {
			JSONObject jObj = new JSONObject();
			Gr03DTO dtoTmp = commList.get(i);

			jObj.put("f_work_date", gr03DTO.getF_work_date());
			jObj.put("f_worker_no", dtoTmp.getF_worker_no());
			jObj.put("f_work_code", dtoTmp.getF_work_code());

			jCommuteData.add(jObj);
		}
		jData.put("jCommute", jCommuteData);
		// 전일실적
		JSONArray jBoArrBefore = new JSONArray();
		JSONArray jDamArrBefore = new JSONArray();
		JSONArray jMsDamArrBefore = new JSONArray();
		JSONArray jSpecialArrBefore = new JSONArray();
		JSONArray jCommonArrBefore = new JSONArray();

		List<Gr03DTO> resultTmpBefore = gr03Service.selectGr03BeforeIlboList(gr03DTO);

		for (int i = 0; i < resultTmpBefore.size(); i++) {
			JSONObject jObjBefore = new JSONObject();
			Gr03DTO dtoTmpBefore = resultTmpBefore.get(i);

			jObjBefore.put("f_site_gubun", dtoTmpBefore.getF_site_gbn());
			jObjBefore.put("f_site_area", dtoTmpBefore.getF_site_area());
			jObjBefore.put("f_site_power_plant", dtoTmpBefore.getF_site_plant());
			jObjBefore.put("f_equip_major_category", dtoTmpBefore.getF_equip_major_category());
			jObjBefore.put("f_equip_sub_category", dtoTmpBefore.getF_equip_sub_category());
			jObjBefore.put("f_equip_host", dtoTmpBefore.getF_equip_host());
			jObjBefore.put("f_requestor", dtoTmpBefore.getF_requestor());
			jObjBefore.put("f_request_date", dtoTmpBefore.getF_request_date());
			jObjBefore.put("f_subject", dtoTmpBefore.getF_subject());
			jObjBefore.put("f_contents", dtoTmpBefore.getF_contents());
			jObjBefore.put("f_worker_no", dtoTmpBefore.getF_worker_no());
			jObjBefore.put("f_work_date", dtoTmpBefore.getF_work_date());
			jObjBefore.put("f_complete_date", dtoTmpBefore.getF_complete_date());
			jObjBefore.put("f_report_file", dtoTmpBefore.getF_report_file());
			jObjBefore.put("f_work_no", dtoTmpBefore.getF_work_no());
			jObjBefore.put("f_seq", dtoTmpBefore.getF_seq());
			jObjBefore.put("f_work_state", dtoTmpBefore.getF_work_state());
			jObjBefore.put("f_equip_no", dtoTmpBefore.getF_equip_no());
			switch (dtoTmpBefore.getF_site_gbn()) {
			case "01":
				jDamArrBefore.add(jObjBefore);
				break;
			case "02":
				jBoArrBefore.add(jObjBefore);
				break;
			case "03":
				jMsDamArrBefore.add(jObjBefore);
				break;
			case "04":
				jCommonArrBefore.add(jObjBefore);
				break;
			case "05":
				jSpecialArrBefore.add(jObjBefore);
				break;
			default:
				continue;
			}
		}
		jData.put("jDamArrBefore", jDamArrBefore);
		jData.put("jBoArrBefore", jBoArrBefore);
		jData.put("jMsDamArrBefore", jMsDamArrBefore);
		jData.put("jCommonArrBefore", jCommonArrBefore);
		jData.put("jSpecialArrBefore", jSpecialArrBefore);

		return new ResponseEntity<Map<String, Object>>(jData, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 점검정비일보 승인 요청
	 * 
	 * @author 정기석,한유정(승인결재내용 추가)
	 * @since 2022-07-02
	 * @serial Gr03DTO
	 * @param date
	 *            : 장비점검 조회 기준일 user : 사용자
	 * @return 점검정비일보 목록 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr03-request", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Object> requestGr03(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> reqData) throws Exception {
		String empNo = (String) session.getAttribute("emp_no");
		ObjectMapper mapper = new ObjectMapper();
		Gr03DTO gr03DTO = mapper.convertValue(reqData.get("request"), Gr03DTO.class);

		// 결재 승인 요청으로 일보컬럼의 상태값 변경
		gr03DTO.setSchemaName("09");
		gr03DTO.setF_usr_id(empNo);
		gr03DTO.setF_payment_status(gr03DTO.getF_status());
		gr03DTO.setSearchWorkDate(gr03DTO.getDate());
		gr03Service.updateGr03IlboPaymentStatus(gr03DTO);

		return new ResponseEntity<Object>(HttpStatus.CREATED);
	}

	/*******************************************************************************
	 * 점검정비일보 목록 조회
	 * 
	 * @author 한유정
	 * @since 2022-07-05
	 * @serial Gr03DTO
	 * @param searchWorkDate
	 *            : 점검정비일보 조회 기준일
	 * @return 설비관리-점검정비일보 : 결재승인관련
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr030000-payment", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getGr03Payment(HttpSession session,
			@RequestParam(value = "searchWorkDate", required = false) String searchWorkDate) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Gr03DTO gr03DTO = new Gr03DTO();

		String f_usr_id = (String) session.getAttribute("usr_id");
		if (f_usr_id == null) {
			f_usr_id = "";
		}
		gr03DTO.setSearchWorkDate(searchWorkDate);
		gr03DTO.setF_usr_id(f_usr_id);
		gr03DTO.setSchemaName("09");

		Gr03DTO gr03Result = new Gr03DTO();;
		gr03Result = gr03Service.selectGr03UserPaymentCheck(gr03DTO);
		gr03Result.setF_payment_status(gr03Service.selectGr03IlboPaymentStatus(gr03DTO).getF_payment_status());

		result.put("jPayment", gr03Result);
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 점검정비일보 목록 조회
	 * 
	 * @author 한유정
	 * @since 2022-07-05
	 * @serial Gr03DTO
	 * @param searchWorkDate
	 *            : 점검정비일보 조회 기준일
	 * @return 설비관리-점검정비일보 : 결재승인관련
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "excel-ilbo", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getGr03ExcelList(HttpServletRequest request,
			@RequestParam(value = "searchWorkDate", required = false) String searchWorkDate) throws Exception {
		Gr03DTO gr03dto = new Gr03DTO();
		JSONObject jData = new JSONObject();

		gr03dto.setSearchWorkDate(searchWorkDate);
		gr03dto.setSchemaName("09");

		List<Gr03DTO> excelList = gr03Service.selectGr03ExcelList(gr03dto);
		jData.put("excelList", excelList);

		return new ResponseEntity<Map<String, Object>>(jData, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 점검정비일보 사업명 조회
	 * 
	 * @author 정기석
	 * @since 2024-02-15
	 * @serial Gr03DTO
	 * @param searchWorkDate
	 *            : 점검정비일보 조회 년도
	 * @return 사업명
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "excel-ilbo-title", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getGr03ExcelTitle(@RequestParam(value = "date", required = false) String date) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Gr03DTO gr03dto = new Gr03DTO();

		gr03dto.setDate(date);
		gr03dto.setSchemaName("09");

		result.put("excelTitle", gr03Service.selectGr03ExcelTitle(gr03dto));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************/
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/gr030000-excel-file-down", method = RequestMethod.GET)
	@ResponseBody
	public void excelFileDownload2(HttpServletRequest request, HttpServletResponse response) throws Exception {
		if (downloadMap != null) {
			Map<String, Object> downMap = downloadMap.get(request.getSession().getId());
			if (downMap != null) {
				if (downMap.get("excelFileName") == null || downMap.get("downFileName") == null
						|| downMap.get("excelDataList") == null) {
					System.err.println(this.getClass().getName() + " : ExcelDownload Exception");
				} else {
					String excelFileName = (String) downMap.get("excelFileName");
					String downFileName = (String) downMap.get("downFileName");
					List<Gr03DTO> excelDataList = (List<Gr03DTO>) downMap.get("excelDataList");

					String filePath = request.getSession().getServletContext().getResource("/").getPath()
							+ "\\resources\\templates\\gr\\" + excelFileName + ".xlsx";
					new GrReportExcelDownUtils(request, response, filePath, excelFileName, downFileName,
							(String) request.getSession().getAttribute("usr_id"), "", "").readXlsxDataGr03(filePath,
									excelFileName, excelDataList);
				}
			} else {
				System.err.println(this.getClass().getName() + " : ExcelDownload Exception");
			}
		} else {
			System.err.println(this.getClass().getName() + " : ExcelDownload Exception");
		}
		downloadMap.remove(request.getSession().getId());
	}

	@RequestMapping(value = "/gr030000-excel-file-down", method = RequestMethod.POST)
	@ResponseBody
	public void excelFileDownload(@RequestBody Map<String, List<Object>> excelData, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		ObjectMapper mapper = new ObjectMapper();
		List<Gr03DTO> gr03List = new ArrayList<>();
		List<Object> objList = excelData.get("excelList");

		for (Object obj : objList) {
			Gr03DTO gr03dto = mapper.convertValue(obj, Gr03DTO.class);
			gr03List.add(gr03dto);
		}

		Map<String, Object> downInfoMap = new HashMap<String, Object>();
		List<Gr03DTO> excelDataList = gr03List;
		String excelFileName = "GR030000_ko_KR";
		String downFileName = "점검정비일보";
		downInfoMap.put("excelFileName", excelFileName);
		downInfoMap.put("downFileName", downFileName);
		downInfoMap.put("excelDataList", excelDataList);
		downloadMap.put(request.getSession().getId(), downInfoMap);
	}

	/*******************************************************************************
	 * 달력의 승인관련 리스트
	 * 
	 * @author 김유빈, 정기석
	 * @since 2023-06-08
	 * @serial Gr03DTO
	 * @param searchDate
	 *            : 조회 년월
	 * @return 해당 월에 승인관련 리스트
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr030000-status", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectGr03PaymentStatusCalendar(
			@RequestParam("searchDate") String searchDate) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Gr03DTO gr03DTO = new Gr03DTO();
		gr03DTO.setSearchFrom(searchDate);//searchWorkDate
		result.put("commuteStatus", gr03Service.selectGr03PaymentStatusCalendar(gr03DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}
}