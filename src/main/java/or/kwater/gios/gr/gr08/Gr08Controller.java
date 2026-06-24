package or.kwater.gios.gr.gr08;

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

import or.kwater.gios.gr.dto.Gr08DTO;
import or.kwater.gios.gr.gr08.service.Gr08Service;
import or.kwater.gios.web.utils.CommonUtil;

@Controller
@RequestMapping("/gr")
public class Gr08Controller {
	@Resource(name = "gr08Service")
	private Gr08Service gr08Service;

	/*******************************************************************************
	 * 월간/연간 보고서 목록 조회(설비관리)
	 * 
	 * @author 노소라
	 * @since 2022-02-24
	 * @serial Gr08DTO
	 * @param searchSubject
	 *            : 게시글 제목
	 * @param searchReportName
	 *            : 보고서 명
	 * @param searchReportType
	 *            : 보고서 타입
	 * @param searchRegister
	 *            : 작성자
	 * @param searchReportDateType
	 *            : 보고서 일자 타입
	 * @param searchRegistDateType
	 *            : 작성 일자 타입
	 * @param searchReportFromDate
	 *            : 보고서 조회 시작 일자
	 * @param searchReportToDate
	 *            : 보고서 조회 종료 일자
	 * @param searchRegistFromDate
	 *            : 작성 시작 일자
	 * @param searchRegistToDate
	 *            : 작성 종료 일자
	 * @return 월간/연간 보고서 목록 조회(설비관리)
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr080000", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectGr080000ReportList(
			@RequestParam("searchSubject") String searchSubject,
			@RequestParam("searchReportName") String searchReportName,
			@RequestParam("searchReportType") String searchReportType,
			@RequestParam("searchRegister") String searchRegister,
			@RequestParam("searchReportDateType") String searchReportDateType,
			@RequestParam("searchRegistDateType") String searchRegistDateType,
			@RequestParam("searchReportFromDate") String searchReportFromDate,
			@RequestParam("searchReportToDate") String searchReportToDate,
			@RequestParam("searchRegistFromDate") String searchRegistFromDate,
			@RequestParam("searchRegistToDate") String searchRegistToDate) throws Exception {
		Gr08DTO gr08dto = new Gr08DTO();
		Map<String, Object> result = new HashMap<String, Object>();

		gr08dto.setSearchSubject(searchSubject);
		gr08dto.setSearchReportName(searchReportName);
		gr08dto.setSearchReportType(searchReportType);
		gr08dto.setSearchRegister(searchRegister);
		gr08dto.setSearchReportDateType(searchReportDateType);
		gr08dto.setSearchRegistDateType(searchRegistDateType);
		gr08dto.setSearchReportFromDate(searchReportFromDate);
		gr08dto.setSearchReportToDate(searchReportToDate);
		gr08dto.setSearchRegistFromDate(searchRegistFromDate);
		gr08dto.setSearchRegistToDate(searchRegistToDate);
		gr08dto.setSchemaName("09");

		result.put("reportList", gr08Service.selectGr080000ReportList(gr08dto));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 월간/연간 보고서 상세 조회(설비관리)
	 * 
	 * @author 노소라
	 * @since 2022-02-25
	 * @serial Gr08DTO
	 * @param searchSeq
	 *            : 보고서 번호
	 * @return 월간/연간 보고서 상세 조회(설비관리)
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr080001", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectGr080001ReportDetail(@RequestParam("searchSeq") String searchSeq)
			throws Exception {
		Gr08DTO gr08dto = new Gr08DTO();
		Map<String, Object> result = new HashMap<>();

		gr08dto.setSearchSeq(Integer.parseInt(searchSeq));
		gr08dto.setSchemaName("09");
		result.put("reportDetail", gr08Service.selectGr080001ReportDetail(gr08dto));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 월간/연간 보고서 등록(설비관리)
	 * 
	 * @author 노소라
	 * @since 2022-02-25
	 * @serial Gr08DTO
	 * @return 월간/연간 보고서 등록(설비관리)
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr080001", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> insertGr080001Report(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> registData) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Gr08DTO gr08dto = new Gr08DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);
		gr08dto = objMapper.convertValue(registData.get("reportDetail"), Gr08DTO.class);
		gr08dto.setSchemaName("09");
		String usrName = gr08dto.getF_ins_usr_id();

		result = CommonUtil.checkAU(session);
		if ((Boolean) result.get("ok")) {
			result = CommonUtil.checkIA(session, usrName);
			if ((Boolean) result.get("ok")) {
				gr08Service.insertGr080001Report(gr08dto);
				return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
			}
		}
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 월간/연간 보고서 수정(설비관리)
	 * 
	 * @author 노소라
	 * @since 2022-02-25
	 * @serial Gr08DTO
	 * @return 월간/연간 보고서 수정(설비관리)
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr080001", method = RequestMethod.PUT)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> updateGr080001Report(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> modifyData) throws Exception {
		Gr08DTO gr08dto = new Gr08DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);
		gr08dto = objMapper.convertValue(modifyData.get("reportDetail"), Gr08DTO.class);
		gr08dto.setSearchSeq(gr08dto.getF_seq());
		gr08dto.setSchemaName("09");

		String selectUsr = (String) gr08Service.selectGr080001ReportDetail(gr08dto).get("F_INS_USR_ID");
		Map<String, Object> result = CommonUtil.checkIN(session, selectUsr, "U");

		if ((Boolean) result.get("ok")) {
			gr08Service.updateGr080001Report(gr08dto);
		}

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 월간/연간 보고서 삭제(설비관리)
	 * 
	 * @author 노소라
	 * @since 2022-02-25
	 * @serial Gr08DTO
	 * @return 월간/연간 보고서 삭제(설비관리)
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr080001", method = RequestMethod.DELETE)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> deleteGr080001Report(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> deleteData) throws Exception {
		Gr08DTO gr08dto = new Gr08DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);
		gr08dto = objMapper.convertValue(deleteData.get("reportDetail"), Gr08DTO.class);
		gr08dto.setSearchSeq(gr08dto.getF_seq());
		gr08dto.setSchemaName("09");

		String selectUsr = (String) gr08Service.selectGr080001ReportDetail(gr08dto).get("F_INS_USR_ID");
		Map<String, Object> result = CommonUtil.checkIN(session, selectUsr, "D");

		if ((Boolean) result.get("ok")) {
			gr08Service.deleteGr080001Report(gr08dto);
		}

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}
}