package or.kwater.gios.gr.gr07;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import or.kwater.gios.gr.dto.Gr07DTO;
import or.kwater.gios.gr.gr07.service.Gr07Service;
import or.kwater.gios.web.common.hdr.service.HdrService;

@Controller
@RequestMapping("/gr")
public class Gr07Controller {
	@Resource(name = "hdrService")
	private HdrService hdrService;
	@Resource(name = "gr07Service")
	private Gr07Service gr07Service;

	/*******************************************************************************
	 * 상태진단시스템 조회(합천댐)
	 * 
	 * @author 노소라
	 * @since 2022-03-14
	 * @serial Gr07DTO
	 * @param searchFromDate
	 *            : 조회 시작일자
	 * @param searchToDate
	 *            : 조회 종료일자
	 * @param compFromDate
	 *            : 비교 시작일자
	 * @param compToDate
	 *            : 비교 종료일자
	 * @param mnId
	 *            : 메뉴ID
	 * @param tagList
	 *            : 태그 목록
	 * @return 상태진단시스템 조회(합천댐)
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@SuppressWarnings("unused")
	@RequestMapping(value = "/gr070101", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public String selectGr070101(@RequestBody Map<String, Map<String, Object>> reqData) throws Exception {
		List<String> tagList = new ArrayList<>();
		String str = (String) reqData.get("reqData").get("tagList");
		for (int i = 0; i < str.split(",").length; i++) {
			tagList.add(str.split(",")[i]);
		}
		for (int i = 0; i < tagList.size(); i++) {
			String req = "get process " + reqData.get("reqData").get("mnId") + " "
					+ reqData.get("reqData").get("searchFromDate") + " " + reqData.get("reqData").get("searchToDate")
					+ tagList.get(i);
		}
		// String req = "SR010100 20150101000000 20150101235900 " +
		// tagList.get(2);

		return null;
	}

	/*******************************************************************************
	 * 상태진단시스템 조회(충주댐 1수력 / 충주댐 2수력 / 소양강댐)
	 * 
	 * @author 노소라
	 * @since 2022-03-14
	 * @serial Gr07DTO
	 * @param searchFromDate
	 *            : 조회 시작일자
	 * @param searchToDate
	 *            : 조회 종료일자
	 * @param flagTagName
	 *            : 태그명
	 * @param tagList
	 *            : 태그 목록
	 * @return 상태진단시스템 조회(충주댐 1수력 / 충주댐 2수력 / 소양강댐)
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr070102", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<List<Map<String, Object>>> selectGr070102(
			@RequestParam("searchFromDate") String searchFromDate, @RequestParam("searchToDate") String searchToDate,
			@RequestParam("tagList") List<String> tagList, @RequestParam("flagTagName") String flagTagName)
			throws Exception {

		String tagValue = "";
		Gr07DTO gr07dto = new Gr07DTO();
		List<Gr07DTO> resultList = null;
		Map<String, Gr07DTO> tempMap = new HashMap<>();
		List<Map<String, Object>> returnList = new ArrayList<Map<String, Object>>();

		gr07dto.setSearchFromDate(searchFromDate);
		gr07dto.setSearchToDate(searchToDate);
		gr07dto.setTagList(tagList);
		gr07dto.setFlagTagName(flagTagName);
		gr07dto.setSchemaName("09");

		resultList = gr07Service.selectGr070102List(gr07dto);
		if (!resultList.isEmpty()) {
			for (int i = 0; i < resultList.size(); i++) {
				tempMap.put(resultList.get(i).getF_tagname(), resultList.get(i));
			}
		}

		for (int i = 0; i < tagList.size(); i++) {
			if (tempMap.get(tagList.get(i)) != null) {
				tagValue = tempMap.get(tagList.get(i)).getF_max_value();
			} else {
				tagValue = "-";
			}
			Map<String, Object> resultMap = new HashMap<>();
			resultMap.put("item_value", "" + tagValue);
			returnList.add(resultMap);
		}
		return new ResponseEntity<List<Map<String, Object>>>(returnList, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 상태진단시스템 조회(안동댐 / 임하댐 / 대청댐 / 용담댐 / 주암댐)
	 * 
	 * @author 정기석
	 * @since 2023-09-15
	 * @serial Gr07DTO
	 * @param searchFromDate
	 *            : 조회 시작일자
	 * @param searchToDate
	 *            : 조회 종료일자
	 * @param flagTagName
	 *            : 태그명
	 * @param tagList
	 *            : 태그 목록
	 * @return 상태진단시스템 조회(안동댐 / 임하댐 / 대청댐 / 용담댐 / 주암댐 평균값)
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr070105", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<List<Map<String, Object>>> selectGr070105(
			@RequestParam("searchFromDate") String searchFromDate, @RequestParam("searchToDate") String searchToDate,
			@RequestParam("tagList") List<String> tagList) throws Exception {

		String tagName = "";
		String tagValue = "";
		String tagTime = "";
		Gr07DTO gr07dto = new Gr07DTO();
		List<Gr07DTO> resultList = null;
		Map<String, Gr07DTO> tempMap = new HashMap<>();

		List<Map<String, Object>> returnList = new ArrayList<Map<String, Object>>();
		gr07dto.setSearchFromDate(searchFromDate);
		gr07dto.setSearchToDate(searchToDate);
		gr07dto.setTagList(tagList);
		gr07dto.setSchemaName("09");

		resultList = gr07Service.selectGr070105List(gr07dto);

		if (!resultList.isEmpty()) {
			for (int i = 0; i < resultList.size(); i++) {
				tempMap.put(resultList.get(i).getF_tagname(), resultList.get(i));
			}
		}

		for (int i = 0; i < tagList.size(); i++) {
			if (tempMap.get(tagList.get(i)) != null) {
				tagName = tempMap.get(tagList.get(i)).getF_tagname();
				tagValue = tempMap.get(tagList.get(i)).getAvg_value();
				tagTime = tempMap.get(tagList.get(i)).getF_max_time();
				if ("ADD1AIG01ACTI01".equals(tagName) || "ADD1AIG02ACTI01".equals(tagName)
						|| "IHD1AIG01ACTI01".equals(tagName) || "IHD1AIG02ACTI01".equals(tagName)
						|| "DCD1AIG01ACTI01".equals(tagName) || "DCD1AIG02ACTI01".equals(tagName)
						|| "YDD3AIG01ACTI01".equals(tagName) || "YDD3AIG02ACTI01".equals(tagName)
						|| "JAD2AIG01ACTI01".equals(tagName) || "JAD2AIG02ACTI01".equals(tagName)
					)
					tagValue = tempMap.get(tagList.get(i)).getF_max_value();
			} else {
				tagName = tagList.get(i);
				tagValue = "-";
				tagTime = "-";
			}
			Map<String, Object> resultMap = new HashMap<>();
			resultMap.put("item_name", "" + tagName);
			resultMap.put("item_value", "" + tagValue);
			resultMap.put("item_time", "" + tagTime);
			returnList.add(resultMap);
		}
		return new ResponseEntity<List<Map<String, Object>>>(returnList, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 상태진단시스템 조회(대청댐 / 용담댐 / 주암댐)
	 * 
	 * @author 정기석
	 * @since 2023-09-15
	 * @serial Gr07DTO
	 * @param searchFromDate
	 *            : 조회 시작일자
	 * @param searchToDate
	 *            : 조회 종료일자
	 * @param flagTagName
	 *            : 태그명
	 * @param tagList
	 *            : 태그 목록
	 * @return 상태진단시스템 조회(대청댐 / 용담댐 / 주암댐 평균값)
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr070107", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<List<Map<String, Object>>> selectGr070107(
			@RequestParam("searchFromDate") String searchFromDate, @RequestParam("searchToDate") String searchToDate,
			@RequestParam("tagList") List<String> tagList) throws Exception {

		String tagName = "";
		String tagValue = "";
		String tagTime = "";
		Gr07DTO gr07dto = new Gr07DTO();
		List<Gr07DTO> resultList = null;
		Map<String, Gr07DTO> tempMap = new HashMap<>();

		List<Map<String, Object>> returnList = new ArrayList<Map<String, Object>>();
		gr07dto.setSearchFromDate(searchFromDate);
		gr07dto.setSearchToDate(searchToDate);
		gr07dto.setTagList(tagList);
		gr07dto.setSchemaName("09");

		resultList = gr07Service.selectGr070107List(gr07dto);

		if (!resultList.isEmpty()) {
			for (int i = 0; i < resultList.size(); i++) {
				tempMap.put(resultList.get(i).getF_tagname(), resultList.get(i));
			}
		}

		for (int i = 0; i < tagList.size(); i++) {
			if (tempMap.get(tagList.get(i)) != null) {
				tagName = tempMap.get(tagList.get(i)).getF_tagname();
				tagValue = tempMap.get(tagList.get(i)).getF_max_value();
				tagTime = tempMap.get(tagList.get(i)).getF_max_time();
				if ("DCD1AIG01ACTI01".equals(tagName) || "DCD1AIG02ACTI01".equals(tagName)
						|| "YDD3AIG01ACTI01".equals(tagName) || "YDD3AIG02ACTI01".equals(tagName)
						|| "JAD2AIG01ACTI01".equals(tagName) || "JAD2AIG02ACTI01".equals(tagName)
					)
					tagValue = tempMap.get(tagList.get(i)).getF_max_value();
			} else {
				tagName = tagList.get(i);
				tagValue = "-";
				tagTime = "-";
			}
			Map<String, Object> resultMap = new HashMap<>();
			resultMap.put("item_name", "" + tagName);
			resultMap.put("item_value", "" + tagValue);
			resultMap.put("item_time", "" + tagTime);
			returnList.add(resultMap);
		}
		return new ResponseEntity<List<Map<String, Object>>>(returnList, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 유중가스진단시스템 조회(충주댐 / 소양강댐)
	 * 
	 * @author 노소라
	 * @since 2022-03-23
	 * @serial Gr07DTO
	 * @param searchFromDate
	 *            : 조회 시작일자
	 * @param searchToDate
	 *            : 조회 종료일자
	 * @param flagTagName
	 *            : 태그명
	 * @param tagList
	 *            : 태그 목록
	 * @return 유중가스진단시스템 조회(충주댐 / 소양강댐)
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr070202", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<List<Map<String, Object>>> selectGr070202(
			@RequestParam("searchFromDate") String searchFromDate, @RequestParam("searchToDate") String searchToDate,
			@RequestParam("tagList") List<String> tagList) throws Exception {

		String tagValue = "";
		Gr07DTO gr07dto = new Gr07DTO();
		List<Gr07DTO> resultList = null;
		Map<String, Gr07DTO> tempMap = new HashMap<>();

		List<Map<String, Object>> returnList = new ArrayList<Map<String, Object>>();
		gr07dto.setSearchFromDate(searchFromDate);
		gr07dto.setSearchToDate(searchToDate);
		gr07dto.setTagList(tagList);
		gr07dto.setSchemaName("09");

		resultList = gr07Service.selectGr070202List(gr07dto);

		if (!resultList.isEmpty()) {
			for (int i = 0; i < resultList.size(); i++) {
				tempMap.put(resultList.get(i).getF_tagname(), resultList.get(i));
			}
		}

		for (int i = 0; i < tagList.size(); i++) {
			if (tempMap.get(tagList.get(i)) != null) {
				tagValue = tempMap.get(tagList.get(i)).getF_max_value();
			} else {
				tagValue = "-";
			}
			Map<String, Object> resultMap = new HashMap<>();
			resultMap.put("item_value", "" + tagValue);
			returnList.add(resultMap);

		}
		return new ResponseEntity<List<Map<String, Object>>>(returnList, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 부분방전진단시스템 조회(충주댐 / 소양강댐 / 용담댐 / 주암)
	 * 
	 * @author 노소라
	 * @since 2022-03-24
	 * @serial Gr07DTO
	 * @param searchFromDate
	 *            : 조회 시작일자
	 * @param searchToDate
	 *            : 조회 종료일자
	 * @param flagTagName
	 *            : 태그명
	 * @param tagList
	 *            : 태그 목록
	 * @return 부분방전진단시스템 조회(충주댐 / 소양강댐 / 용담댐 / 주암)
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr070302", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<List<Map<String, Object>>> selectGr070302(
			@RequestParam("searchFromDate") String searchFromDate, @RequestParam("searchToDate") String searchToDate,
			@RequestParam("tagList") List<String> tagList) throws Exception {

		String tagValue = "";
		Gr07DTO gr07dto = new Gr07DTO();
		List<Gr07DTO> resultList = null;
		Map<String, Gr07DTO> tempMap = new HashMap<>();
		List<Map<String, Object>> returnList = new ArrayList<Map<String, Object>>();

		gr07dto.setSearchFromDate(searchFromDate);
		gr07dto.setSearchToDate(searchToDate);
		gr07dto.setTagList(tagList);
		gr07dto.setSchemaName("09");

		resultList = gr07Service.selectGr070302List(gr07dto);

		if (!resultList.isEmpty()) {
			for (int i = 0; i < resultList.size(); i++) {
				tempMap.put(resultList.get(i).getF_tagname(), resultList.get(i));
			}
		}

		for (int i = 0; i < tagList.size(); i++) {
			if (tempMap.get(tagList.get(i)) != null) {
				tagValue = tempMap.get(tagList.get(i)).getAvg_value();
			} else {
				tagValue = "-";
			}
			Map<String, Object> resultMap = new HashMap<>();
			resultMap.put("item_value", "" + tagValue);
			returnList.add(resultMap);
		}

		return new ResponseEntity<List<Map<String, Object>>>(returnList, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 부분방전진단시스템 조회(임시)
	 * 
	 * @author 노소라
	 * @since 2024-10-10
	 * @serial Gr07DTO
	 * @param searchFromDate
	 *            : 조회 시작일자
	 * @param searchToDate
	 *            : 조회 종료일자
	 * @param flagTagName
	 *            : 태그명
	 * @param tagList
	 *            : 태그 목록
	 * @return 부분방전진단시스템 조회(임시)
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr070303", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<List<Map<String, Object>>> selectGr070303(
			@RequestParam("searchFromDate") String searchFromDate, @RequestParam("searchToDate") String searchToDate,
			@RequestParam("tagList") List<String> tagList) throws Exception {

		String tagValue = "";
		Gr07DTO gr07dto = new Gr07DTO();
		List<Gr07DTO> resultList = null;
		Map<String, Gr07DTO> tempMap = new HashMap<>();
		List<Map<String, Object>> returnList = new ArrayList<Map<String, Object>>();

		gr07dto.setSearchFromDate(searchFromDate);
		gr07dto.setSearchToDate(searchToDate);
		gr07dto.setTagList(tagList);
		gr07dto.setSchemaName("09");

		resultList = gr07Service.selectGr070303List(gr07dto);

		if (!resultList.isEmpty()) {
			for (int i = 0; i < resultList.size(); i++) {
				tempMap.put(resultList.get(i).getF_tagname(), resultList.get(i));
			}
		}

		for (int i = 0; i < tagList.size(); i++) {
			if (tempMap.get(tagList.get(i)) != null) {
				tagValue = tempMap.get(tagList.get(i)).getAvg_value();
			} else {
				tagValue = "-";
			}
			Map<String, Object> resultMap = new HashMap<>();
			resultMap.put("item_value", "" + tagValue);
			returnList.add(resultMap);
		}

		return new ResponseEntity<List<Map<String, Object>>>(returnList, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 소양강댐 송변전설비진단시스템 조회
	 * 
	 * @author 노소라
	 * @since 2022-03-28
	 * @serial Gr07DTO
	 * @param searchFromDate
	 *            : 조회 시작일자
	 * @param searchToDate
	 *            : 조회 종료일자
	 * @param flagTagName
	 *            : 태그명
	 * @param tagList
	 *            : 태그 목록
	 * @return 소양강댐 송변전설비진단시스템 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr070401", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<List<Map<String, Object>>> selectGr070401(
			@RequestParam("searchFromDate") String searchFromDate, @RequestParam("searchToDate") String searchToDate,
			@RequestParam("tagList") List<String> tagList) throws Exception {

		String tagValue = "";
		Gr07DTO gr07dto = new Gr07DTO();
		List<Gr07DTO> resultList = null;
		Map<String, Gr07DTO> tempMap = new HashMap<>();
		List<Map<String, Object>> returnList = new ArrayList<Map<String, Object>>();

		gr07dto.setSearchFromDate(searchFromDate);
		gr07dto.setSearchToDate(searchToDate);
		gr07dto.setTagList(tagList);
		gr07dto.setSchemaName("09");

		resultList = gr07Service.selectGr070401List(gr07dto);

		if (!resultList.isEmpty()) {
			for (int i = 0; i < resultList.size(); i++) {
				tempMap.put(resultList.get(i).getF_tagname(), resultList.get(i));
			}
		}

		for (int i = 0; i < tagList.size(); i++) {
			if (tempMap.get(tagList.get(i)) != null) {
				tagValue = tempMap.get(tagList.get(i)).getF_max_value();
			} else {
				tagValue = "-";
			}
			Map<String, Object> resultMap = new HashMap<>();
			resultMap.put("item_value", "" + tagValue);
			returnList.add(resultMap);
		}

		return new ResponseEntity<List<Map<String, Object>>>(returnList, HttpStatus.OK);
	}
}