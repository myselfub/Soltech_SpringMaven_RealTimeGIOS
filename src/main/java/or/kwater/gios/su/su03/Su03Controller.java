package or.kwater.gios.su.su03;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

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

import or.kwater.gios.su.dto.Su00DTO;
import or.kwater.gios.su.dto.Su03DTO;
import or.kwater.gios.su.su03.service.Su03Service;
import or.kwater.gios.web.utils.CommonUtil;

@Controller
@RequestMapping("/su")
public class Su03Controller {
	@Resource(name = "su03Service")
	private Su03Service su03Service;

	/*******************************************************************************
	 * 기술지원 코드 목록 조회(공통)
	 * 
	 * @author 노소라
	 * @since 2022-03-30
	 * @serial Su00DTO
	 * @param searchClCode
	 *            : 코드
	 * @return 기술지원 코드 목록 조회(공통)
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/su-code-list", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getSuCodeList(@RequestParam("searchClCode") String searchClCode)
			throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Su00DTO su00DTO = new Su00DTO();
		su00DTO.setsearchClCode(searchClCode);
		su00DTO.setSchemaName("09");
		result.put("suCodeList", su03Service.selectSu00CdList(su00DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 기술지원 요청 목록 조회
	 * 
	 * @author 노소라
	 * @since 2022-03-30
	 * @serial Su03DTO
	 * @param searchReqFromDate
	 *            : 요청기간 시작일자
	 * @param searchReqToDate
	 *            : 요청기간 종료일자
	 * @param searchRequestor
	 *            : 요청자
	 * @param searchWrkFnlGbnCd
	 *            : 처리 구분
	 * @param searchWrkFnlGbnCdDetail
	 *            : 처리 구분 상세
	 * @param searchMjrReqClCode
	 *            : 댐/보
	 * @param searchMdlReqClCode
	 *            : 본사/권역
	 * @param searchMnrReqClCode
	 *            : 발전소
	 * @param searchMjrEqpClCode
	 *            : 대분류
	 * @param searchMdlEqpClCode
	 *            : 소분류
	 * @param searchMnrEqpClCode
	 *            : 설비
	 * @param searchCompFromDate
	 *            : 완료기간 시작일자
	 * @param searchCompToDate
	 *            : 완료기간 종료일자
	 * @param searchWorker
	 *            : 작업자
	 * @return 기술지원 요청 목록 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/su030000", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getFaqsDataList(
			@RequestParam("searchReqFromDate") String searchReqFromDate,
			@RequestParam("searchReqToDate") String searchReqToDate,
			@RequestParam("searchRequestor") String searchRequestor,
			@RequestParam("searchWrkFnlGbnCd") String searchWrkFnlGbnCd,
			@RequestParam("searchWrkFnlGbnCdDetail") String searchWrkFnlGbnCdDetail,
			@RequestParam("searchMjrReqClCode") String searchMjrReqClCode,
			@RequestParam("searchMdlReqClCode") String searchMdlReqClCode,
			@RequestParam("searchMnrReqClCode") String searchMnrReqClCode,
			@RequestParam("searchMjrEqpClCode") String searchMjrEqpClCode,
			@RequestParam("searchMdlEqpClCode") String searchMdlEqpClCode,
			@RequestParam("searchMnrEqpClCode") String searchMnrEqpClCode,
			@RequestParam("searchCompDtType") String searchCompDtType,
			@RequestParam("searchCompFromDate") String searchCompFromDate,
			@RequestParam("searchCompToDate") String searchCompToDate,
			@RequestParam("searchWorker") String searchWorker) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Su03DTO su03DTO = new Su03DTO();

		su03DTO.setSearchReqFromDate(searchReqFromDate);
		su03DTO.setSearchReqToDate(searchReqToDate);
		su03DTO.setSearchRequestor(searchRequestor);
		su03DTO.setSearchWrkFnlGbnCd(searchWrkFnlGbnCd);
		su03DTO.setSearchWrkFnlGbnCdDetail(searchWrkFnlGbnCdDetail);
		su03DTO.setSearchMjrReqClCode(searchMjrReqClCode);
		su03DTO.setSearchMdlReqClCode(searchMdlReqClCode);
		su03DTO.setSearchMnrReqClCode(searchMnrReqClCode);
		su03DTO.setSearchMjrEqpClCode(searchMjrEqpClCode);
		su03DTO.setSearchMdlEqpClCode(searchMdlEqpClCode);
		su03DTO.setSearchMnrEqpClCode(searchMnrEqpClCode);
		su03DTO.setSearchCompDtType(searchCompDtType);
		su03DTO.setSearchCompFromDate(searchCompFromDate);
		su03DTO.setSearchCompToDate(searchCompToDate);
		su03DTO.setSearchWorker(searchWorker);
		su03DTO.setSchemaName("09");

		result.put("faqList", su03Service.selectSu030000List(su03DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 기술지원 요청 관리자 권한 조회
	 * 
	 * @author 최범석
	 * @since 2022-07-28
	 * @serial Su03DTO
	 * @param usr_id
	 *            : 아이디
	 * @return 기술지원 요청 관리자 권한
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/su030000-usr-info", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectSu0301FaqUsrInfo(@RequestParam("usr_id") String usr_id)
			throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Su03DTO su03dto = new Su03DTO();
		su03dto.setUsr_id(usr_id);
		result.put("faqUsrInfo", su03Service.selectSu03FaqUsrInfo(su03dto));
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 기술지원 요청 상세 조회
	 * 
	 * @author 노소라
	 * @since 2022-04-01
	 * @serial Su03DTO
	 * @return 기술지원 요청 상세 조회
	 * @param searchFaqId
	 *            : faq번호
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/su030001", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getFaqDetail(@RequestParam("searchFaqId") String searchFaqId)
			throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Su03DTO su03DTO = new Su03DTO();

		su03DTO.setSearchFaqId(searchFaqId);
		su03DTO.setSchemaName("09");

		result.put("faqDetail", su03Service.selectSu030001Detail(su03DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 기술지원 요청 등록
	 * 
	 * @author 노소라
	 * @since 2022-04-01
	 * @serial Su03DTO
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/su030001", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> insertSu030001Faq(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> registData) throws Exception {
		Su03DTO su03DTO = new Su03DTO();
		String empNo = (String) session.getAttribute("emp_no");
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);
		su03DTO = objMapper.convertValue(registData.get("faqDetail"), Su03DTO.class);

		String usrName = su03DTO.getFaq_usr_id();

		Map<String, Object> result = CommonUtil.checkAU(session);
		if ((Boolean) result.get("ok")) {
			result = CommonUtil.checkIA(session, usrName);
			if ((Boolean) result.get("ok")) {
				String[] reqDataArr = {"", "", "", "", "", "", "", "", "", ""};
				String requestDataTemp = su03DTO.getFaq_cnts();
				int idx = 0;
				while (requestDataTemp.length() > 0) {
					if (requestDataTemp.length() > 30000) {
						reqDataArr[idx] = requestDataTemp.substring(0, 30000);
						requestDataTemp = requestDataTemp.substring(30000);
					} else {
						reqDataArr[idx] = requestDataTemp.substring(0, requestDataTemp.length());
						requestDataTemp = "";
					}
					idx++;
					if (idx > reqDataArr.length -1) {
						break;
					}
				}
				if (requestDataTemp.length() > 0) {
					reqDataArr[reqDataArr.length - 1] += "...";
				}

				su03DTO.setFaq_cont1(reqDataArr[0]);
				su03DTO.setFaq_cont2(reqDataArr[1]);
				su03DTO.setFaq_cont3(reqDataArr[2]);
				su03DTO.setFaq_cont4(reqDataArr[3]);
				su03DTO.setFaq_cont5(reqDataArr[4]);
				su03DTO.setFaq_cont6(reqDataArr[5]);
				su03DTO.setFaq_cont7(reqDataArr[6]);
				su03DTO.setFaq_cont8(reqDataArr[7]);
				su03DTO.setFaq_cont9(reqDataArr[8]);
				su03DTO.setFaq_cont10(reqDataArr[9]);

				su03DTO.setSchemaName("09");
				su03DTO.setIns_id(empNo);
				su03Service.insertSu030001Faq(su03DTO);

				//result.put("msg", "기술지원 요청이 등록되었습니다.");
				return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
			}
		}
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 기술지원 요청 수정
	 * 
	 * @author 노소라
	 * @since 2022-04-01
	 * @serial Su03DTO
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/su030001", method = RequestMethod.PUT)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> updateSu030001Faq(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> updateData) throws Exception {
		Su03DTO su03DTO = new Su03DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);
		su03DTO = objMapper.convertValue(updateData.get("faqDetail"), Su03DTO.class);
		su03DTO.setSearchFaqId(su03DTO.getFaq_id());

		String selectUsr = (String) su03Service.selectSu030001Detail(su03DTO).get("FAQ_USR_NO");
		Map<String, Object> result = CommonUtil.checkIN(session, selectUsr, "U");

		if ((Boolean) result.get("ok")) {
			String[] reqDataArr = {"", "", "", "", "", "", "", "", "", ""};
			String requestDataTemp = su03DTO.getFaq_cnts();
			int idx = 0;
			while (requestDataTemp.length() > 0) {
				if (requestDataTemp.length() > 30000) {
					reqDataArr[idx] = requestDataTemp.substring(0, 30000);
					requestDataTemp = requestDataTemp.substring(30000);
				} else {
					reqDataArr[idx] = requestDataTemp.substring(0, requestDataTemp.length());
					requestDataTemp = "";
				}
				idx++;
				if (idx > reqDataArr.length -1) {
					break;
				}
			}
			if (requestDataTemp.length() > 0) {
				reqDataArr[reqDataArr.length - 1] += "...";
			}

			su03DTO.setFaq_cont1(reqDataArr[0]);
			su03DTO.setFaq_cont2(reqDataArr[1]);
			su03DTO.setFaq_cont3(reqDataArr[2]);
			su03DTO.setFaq_cont4(reqDataArr[3]);
			su03DTO.setFaq_cont5(reqDataArr[4]);
			su03DTO.setFaq_cont6(reqDataArr[5]);
			su03DTO.setFaq_cont7(reqDataArr[6]);
			su03DTO.setFaq_cont8(reqDataArr[7]);
			su03DTO.setFaq_cont9(reqDataArr[8]);
			su03DTO.setFaq_cont10(reqDataArr[9]);

			Arrays.fill(reqDataArr, "");
			requestDataTemp = su03DTO.getRslt_cnts();
			idx = 0;
			while (requestDataTemp.length() > 0) {
				if (requestDataTemp.length() > 30000) {
					reqDataArr[idx] = requestDataTemp.substring(0, 30000);
					requestDataTemp = requestDataTemp.substring(30000);
				} else {
					reqDataArr[idx] = requestDataTemp.substring(0, requestDataTemp.length());
					requestDataTemp = "";
				}
				idx++;
				if (idx > reqDataArr.length -1) {
					break;
				}
			}
			if (requestDataTemp.length() > 0) {
				reqDataArr[reqDataArr.length - 1] += "...";
			}

			su03DTO.setRslt_cont1(reqDataArr[0]);
			su03DTO.setRslt_cont2(reqDataArr[1]);
			su03DTO.setRslt_cont3(reqDataArr[2]);
			su03DTO.setRslt_cont4(reqDataArr[3]);
			su03DTO.setRslt_cont5(reqDataArr[4]);
			su03DTO.setRslt_cont6(reqDataArr[5]);
			su03DTO.setRslt_cont7(reqDataArr[6]);
			su03DTO.setRslt_cont8(reqDataArr[7]);
			su03DTO.setRslt_cont9(reqDataArr[8]);
			su03DTO.setRslt_cont10(reqDataArr[9]);

			su03DTO.setSchemaName("09");
			su03Service.updateSu030001Faq(su03DTO);
			su03Service.updateSu030001State(null, su03DTO);
		}
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 기술지원 요청 삭제
	 * 
	 * @author 노소라
	 * @since 2022-04-01
	 * @serial Su03DTO
	 * @return 기술지원 요청 삭제
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/su030001", method = RequestMethod.DELETE)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> deleteSu030001Faq(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> deleteData) throws Exception {
		Su03DTO su03DTO = new Su03DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);
		su03DTO = objMapper.convertValue(deleteData.get("faqDetail"), Su03DTO.class);
		su03DTO.setSearchFaqId(su03DTO.getFaq_id());

		String selectUsr = (String) su03Service.selectSu030001Detail(su03DTO).get("FAQ_USR_NO");
		Map<String, Object> result = CommonUtil.checkIN(session, selectUsr, "D");

		if ((Boolean) result.get("ok")) {
			su03DTO.setSchemaName("09");
			su03Service.deleteSu030001Faq(su03DTO);
		}

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 기술지원 요청 작업 상태 수정
	 * 
	 * @author 노소라
	 * @since 2022-04-01
	 * @serial Su03DTO
	 * @return 기술지원 요청 작없 상태 수정
	 * @throws Exception
	 * @version 1.0.0
	 * @contents 01 : 작업 대기, 02 : 작업중, 03 : 완료, 04 : 보류 처리, 05 : 불가 처리 2022-10-19
	 *           jgs 추가 -> 06 : 완료 요청
	 *           jgs 추가 -> 00 : 감독관 확인 2024-02-13
	 */
	@RequestMapping(value = "/su030001-state", method = RequestMethod.PUT)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> updateWorkState(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> updateData) throws Exception {
		Su03DTO su03DTO = new Su03DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);
		su03DTO = objMapper.convertValue(updateData.get("faqDetail"), Su03DTO.class);
		su03DTO.setSearchFaqId(su03DTO.getFaq_id());

		String selectUsr = (String) su03Service.selectSu030001Detail(su03DTO).get("FAQ_USR_NO");
		Map<String, Object> result = CommonUtil.checkIN(session, selectUsr, "U");

		if ((Boolean) result.get("ok")) {
			String[] reqDataArr = {"", "", "", "", "", "", "", "", "", ""};
			String requestDataTemp = su03DTO.getRslt_cnts();
			int idx = 0;
			while (requestDataTemp.length() > 0) {
				if (requestDataTemp.length() > 30000) {
					reqDataArr[idx] = requestDataTemp.substring(0, 30000);
					requestDataTemp = requestDataTemp.substring(30000);
				} else {
					reqDataArr[idx] = requestDataTemp.substring(0, requestDataTemp.length());
					requestDataTemp = "";
				}
				idx++;
				if (idx > reqDataArr.length -1) {
					break;
				}
			}
			if (requestDataTemp.length() > 0) {
				reqDataArr[reqDataArr.length - 1] += "...";
			}

			su03DTO.setRslt_cont1(reqDataArr[0]);
			su03DTO.setRslt_cont2(reqDataArr[1]);
			su03DTO.setRslt_cont3(reqDataArr[2]);
			su03DTO.setRslt_cont4(reqDataArr[3]);
			su03DTO.setRslt_cont5(reqDataArr[4]);
			su03DTO.setRslt_cont6(reqDataArr[5]);
			su03DTO.setRslt_cont7(reqDataArr[6]);
			su03DTO.setRslt_cont8(reqDataArr[7]);
			su03DTO.setRslt_cont9(reqDataArr[8]);
			su03DTO.setRslt_cont10(reqDataArr[9]);

			su03DTO.setSchemaName("09");

			su03Service.updateSu030001State(session, su03DTO);
		}

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 기술지원 요청 작업 완료처리 요청
	 * 
	 * @author 최범석
	 * @since 2022-07-02
	 * @serial Su03DTO
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/su030001-confirm", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> insertSu030001FaqConfirm(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> registData) throws Exception {
		String empNo = (String) session.getAttribute("emp_no");
		Su03DTO su03DTO = new Su03DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);
		su03DTO = objMapper.convertValue(registData.get("faqDetail"), Su03DTO.class);
		su03DTO.setSearchFaqId(su03DTO.getFaq_id());

		String selectUsr = (String) su03Service.selectSu030001Detail(su03DTO).get("FAQ_USR_NO");
		Map<String, Object> result = CommonUtil.checkIN(session, selectUsr, "U");

		if ((Boolean) result.get("ok")) {
			su03DTO.setUsr_id(empNo);

			String[] reqDataArr = {"", "", "", "", "", "", "", "", "", ""};
			String requestDataTemp = su03DTO.getFaq_cnts();
			int idx = 0;
			while (requestDataTemp.length() > 0) {
				if (requestDataTemp.length() > 30000) {
					reqDataArr[idx] = requestDataTemp.substring(0, 30000);
					requestDataTemp = requestDataTemp.substring(30000);
				} else {
					reqDataArr[idx] = requestDataTemp.substring(0, requestDataTemp.length());
					requestDataTemp = "";
				}
				idx++;
				if (idx > reqDataArr.length -1) {
					break;
				}
			}
			if (requestDataTemp.length() > 0) {
				reqDataArr[reqDataArr.length - 1] += "...";
			}

			su03DTO.setFaq_cont1(reqDataArr[0]);
			su03DTO.setFaq_cont2(reqDataArr[1]);
			su03DTO.setFaq_cont3(reqDataArr[2]);
			su03DTO.setFaq_cont4(reqDataArr[3]);
			su03DTO.setFaq_cont5(reqDataArr[4]);
			su03DTO.setFaq_cont6(reqDataArr[5]);
			su03DTO.setFaq_cont7(reqDataArr[6]);
			su03DTO.setFaq_cont8(reqDataArr[7]);
			su03DTO.setFaq_cont9(reqDataArr[8]);
			su03DTO.setFaq_cont10(reqDataArr[9]);

			Arrays.fill(reqDataArr, "");
			requestDataTemp = su03DTO.getRslt_cnts();
			idx = 0;
			while (requestDataTemp.length() > 0) {
				if (requestDataTemp.length() > 30000) {
					reqDataArr[idx] = requestDataTemp.substring(0, 30000);
					requestDataTemp = requestDataTemp.substring(30000);
				} else {
					reqDataArr[idx] = requestDataTemp.substring(0, requestDataTemp.length());
					requestDataTemp = "";
				}
				idx++;
				if (idx > reqDataArr.length -1) {
					break;
				}
			}
			if (requestDataTemp.length() > 0) {
				reqDataArr[reqDataArr.length - 1] += "...";
			}

			su03DTO.setRslt_cont1(reqDataArr[0]);
			su03DTO.setRslt_cont2(reqDataArr[1]);
			su03DTO.setRslt_cont3(reqDataArr[2]);
			su03DTO.setRslt_cont4(reqDataArr[3]);
			su03DTO.setRslt_cont5(reqDataArr[4]);
			su03DTO.setRslt_cont6(reqDataArr[5]);
			su03DTO.setRslt_cont7(reqDataArr[6]);
			su03DTO.setRslt_cont8(reqDataArr[7]);
			su03DTO.setRslt_cont9(reqDataArr[8]);
			su03DTO.setRslt_cont10(reqDataArr[9]);

			su03Service.updateSu030001Faq(su03DTO);
			su03Service.insertSu030001FaqConfirm(su03DTO); //처리요청 이메일 보내는 service
			// 2022-10-19 jgs 추가 완료 요청시 stat 완료 요청으로 변경
			su03DTO.setWrk_fnl_gbn_cd("06");
			su03Service.updateSu030001State(null, su03DTO);
		}

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 기술지원 요청 요청/결과 파일 삭제
	 * 
	 * @author 김유빈
	 * @since 2022-11-03
	 * @serial Su03DTO
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/su030001-file-delete", method = RequestMethod.PUT)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> insertSu030001FaqFileDelete(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> registData) throws Exception {
		Su03DTO su03DTO = new Su03DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);
		su03DTO = objMapper.convertValue(registData.get("faqDetail"), Su03DTO.class);
		su03DTO.setSearchFaqId(su03DTO.getFaq_id());

		String selectUsr = (String) su03Service.selectSu030001Detail(su03DTO).get("FAQ_USR_NO");
		Map<String, Object> result = CommonUtil.checkIN(session, selectUsr, "D");

		if ((Boolean) result.get("ok")) {
			su03Service.updateSu030001FaqFile(su03DTO);
		}

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}
}