package or.kwater.gios.al.al02;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.codehaus.jackson.map.ObjectMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import egovframework.rte.fdl.property.EgovPropertyService;
import or.kwater.gios.al.al02.service.Al02Service;
import or.kwater.gios.al.dto.Al02DTO;

@Controller
@RequestMapping("/al")
public class Al02Controller {
	@Resource(name = "al02Service")
	private Al02Service al02Service;
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/*******************************************************************************
	 * 알람 과거이력 조회
	 * 
	 * @author 정기석
	 * @since 2022-04-07
	 * @serial Al02DTO
	 * @param searchFrom
	 *            : 검색 시작 날짜
	 * @param searchTo
	 *            : 검색 끝 날짜
	 * @param radGbn
	 *            : 댐 선택
	 * @param tag_no
	 *            : 태그네임
	 * @param state
	 *            : 상태
	 * @param msg
	 *            : 메시지
	 * @param high
	 *            : HIGH
	 * @param mid
	 *            : MID
	 * @param low
	 *            : LOW
	 * @return 과거이력 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "al020100", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectAl02ArmList(@RequestParam("searchFrom") String from,
			@RequestParam("searchTo") String to, @RequestParam("radGbn") String radGbn,
			@RequestParam("tag_no") String tag, @RequestParam("state") String state, @RequestParam("msg") String msg,
			@RequestParam("high") String high, @RequestParam("mid") String mid, @RequestParam("low") String low,
			@RequestParam("pageNo") Integer pageNo, @RequestParam("sort") String sort,
			@RequestParam("damlist") String damlist, @RequestParam("type") String type, @RequestParam("ok") String ok)
			throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Al02DTO al02DTO = new Al02DTO();
		if (radGbn != null) {
			if ("09".equals(radGbn)) {
				al02DTO.setSchemaName("SGIOS");
				al02DTO.setSchemaName2("RGIOS");
				al02DTO.setTableName("T_ALARM_HIST");
			} else if ("04".equals(radGbn)) {
				al02DTO.setSchemaName("SGIOS_F");
				al02DTO.setSchemaName2("RGIOS_F");
				al02DTO.setTableName("T_ALARM_HIST");
			} else {
				al02DTO.setSchemaName("SGIOS_F");
				al02DTO.setSchemaName2("RGIOS_F");
				al02DTO.setTableName("T_ALARM_HIST_SO");
			}
		} else {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		al02DTO.setRowPerPage(propertiesService.getInt("rowPerPage25"));
		al02DTO.setPagePerPage(propertiesService.getInt("pagePerPage"));
		al02DTO.setSearchFrom(from);
		al02DTO.setSearchTo(to);
		al02DTO.setSearchTagName(tag);
		al02DTO.setSearchState(state);
		al02DTO.setSearchMsg(msg);
		al02DTO.setHigh(high);
		al02DTO.setMid(mid);
		al02DTO.setLow(low);
		al02DTO.setPageNo(pageNo);
		al02DTO.setSort(sort);
		al02DTO.setDamlist(damlist);
		al02DTO.setType(type);
		al02DTO.setOk(ok);

		result.put("armList", al02Service.selectAl02ArmList(al02DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
	}

	/*******************************************************************************
	 * 알람 과거이력 전체 조회
	 * 
	 * @author 정기석
	 * @since 2022-04-13
	 * @serial Al02DTO
	 * @return 과거이력 전체조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "excelArm", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectAl02ArmAllList(@RequestParam("searchFrom") String from,
			@RequestParam("searchTo") String to, @RequestParam("radGbn") String radGbn,
			@RequestParam("tag_no") String tag, @RequestParam("state") String state, @RequestParam("msg") String msg,
			@RequestParam("high") String high, @RequestParam("mid") String mid, @RequestParam("low") String low,
			@RequestParam("sort") String sort, @RequestParam("damlist") String damlist,
			@RequestParam("type") String type, @RequestParam("ok") String ok) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Al02DTO al02DTO = new Al02DTO();
		if (radGbn != null) {
			if ("09".equals(radGbn)) {
				al02DTO.setSchemaName("SGIOS");
				al02DTO.setSchemaName2("RGIOS");
				al02DTO.setTableName("T_ALARM_HIST");
			} else if ("04".equals(radGbn)) {
				al02DTO.setSchemaName("SGIOS_F");
				al02DTO.setSchemaName2("RGIOS_F");
				al02DTO.setTableName("T_ALARM_HIST");
			} else {
				al02DTO.setSchemaName("SGIOS_F");
				al02DTO.setSchemaName2("RGIOS_F");
				al02DTO.setTableName("T_ALARM_HIST_SO");
			}
		} else {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		al02DTO.setSearchFrom(from);
		al02DTO.setSearchTo(to);
		al02DTO.setSearchTagName(tag);
		al02DTO.setSearchState(state);
		al02DTO.setSearchMsg(msg);
		al02DTO.setHigh(high);
		al02DTO.setMid(mid);
		al02DTO.setLow(low);
		al02DTO.setSort(sort);
		al02DTO.setDamlist(damlist);
		al02DTO.setType(type);
		al02DTO.setOk(ok);

		result.put("excelList", al02Service.selectAl02ArmAllList(al02DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
	}

	/*******************************************************************************
	 * 알람 과거이력 원인, 조치 수정
	 * 
	 * @author 정기석
	 * @since 2022-04-07
	 * @serial Al02DTO
	 * @param <map> upsertData
	 *            : date_last,
	 *              tag_no,
	 *              reason,
	 *              action
	 * @return 알람 과거이력 원인, 조치 수정
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "al02rs-at-upsert", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Object> upsertAl02ArmList(@RequestBody Map<String, Map<String, Object>> upsertData) throws Exception {
		Al02DTO al02DTO = new Al02DTO();
		ObjectMapper mapper = new ObjectMapper();
		al02DTO = mapper.convertValue(upsertData.get("upsertData"), Al02DTO.class);

		al02Service.upsertAl02RsAt(al02DTO);

		return new ResponseEntity<Object>(HttpStatus.CREATED);
	}

	/*******************************************************************************
	 * 이벤트 과거이력 조회
	 * 
	 * @author 정기석
	 * @since 2022-04-12
	 * @serial Al02DTO
	 * @param searchFrom
	 *            : 검색 시작 날짜
	 * @param searchTo
	 *            : 검색 끝 날짜
	 * @param radGbn
	 *            : 댐 선택
	 * @param tag_no
	 *            : 태그네임
	 * @param state
	 *            : 상태
	 * @param msg
	 *            : 메시지
	 * @param high
	 *            : HIGH
	 * @param mid
	 *            : MID
	 * @param low
	 *            : LOW
	 * @return 이벤트 과거이력 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "al020200", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectAl02EventList(@RequestParam("searchFrom") String from,
			@RequestParam("searchTo") String to, @RequestParam("radGbn") String radGbn, @RequestParam("msg") String msg,
			@RequestParam("pageNo") Integer pageNo) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Al02DTO al02DTO = new Al02DTO();
		if (radGbn != null) {
			if ("09".equals(radGbn)) {
				al02DTO.setSchemaName("SGIOS");
				al02DTO.setTableName("T_EVENT_HIST");
			} else if ("04".equals(radGbn)) {
				al02DTO.setSchemaName("SGIOS_F");
				al02DTO.setTableName("T_EVENT_HIST");
			} else {
				al02DTO.setSchemaName("SGIOS_F");
				al02DTO.setTableName("T_EVENT_HIST_SO");
			}
		} else {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		al02DTO.setSearchFrom(from);
		al02DTO.setSearchTo(to);
		al02DTO.setSearchRadGbn(radGbn);
		al02DTO.setSearchMsg(msg);
		al02DTO.setPageNo(pageNo);
		al02DTO.setRowPerPage(propertiesService.getInt("rowPerPage25"));
		al02DTO.setPagePerPage(propertiesService.getInt("pagePerPage"));
		al02DTO.setRadGbn(radGbn);

		result.put("eventList", al02Service.selectAl02EventList(al02DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
	}

	/*******************************************************************************
	 * 이벤트 과거이력 전체 조회
	 * 
	 * @author 정기석
	 * @since 2022-04-14
	 * @serial Al02DTO
	 * @return 이벤트 과거이력 전체 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "excelEvent", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectAl02EventAllList(@RequestParam("searchFrom") String from,
			@RequestParam("searchTo") String to, @RequestParam("radGbn") String radGbn, @RequestParam("msg") String msg)
			throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Al02DTO al02DTO = new Al02DTO();
		if (radGbn != null) {
			if ("09".equals(radGbn)) {
				al02DTO.setSchemaName("SGIOS");
				al02DTO.setTableName("T_EVENT_HIST");
			} else if ("04".equals(radGbn)) {
				al02DTO.setSchemaName("SGIOS_F");
				al02DTO.setTableName("T_EVENT_HIST");
			} else {
				al02DTO.setSchemaName("SGIOS_F");
				al02DTO.setTableName("T_EVENT_HIST_SO");
			}
		} else {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		al02DTO.setSearchFrom(from);
		al02DTO.setSearchTo(to);
		al02DTO.setSearchRadGbn(radGbn);
		al02DTO.setSearchMsg(msg);
		al02DTO.setRadGbn(radGbn);

		result.put("excelList", al02Service.selectAl02EventAllList(al02DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
	}

	/*******************************************************************************
	 * 알람 과거이력 개수 조회
	 * 
	 * @author 정기석
	 * @since 2022-04-12
	 * @serial Al02DTO
	 * @return 조회 개수
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/alEventCount", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectAlEventCount(@RequestParam("searchFrom") String from,
			@RequestParam("searchTo") String to, @RequestParam("radGbn") String radGbn, @RequestParam("msg") String msg)
			throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Al02DTO al02DTO = new Al02DTO();
		if (radGbn != null) {
			if ("09".equals(radGbn)) {
				al02DTO.setSchemaName("SGIOS");
				al02DTO.setTableName("T_EVENT_HIST");
			} else if ("04".equals(radGbn)) {
				al02DTO.setSchemaName("SGIOS_F");
				al02DTO.setTableName("T_EVENT_HIST");
			} else {
				al02DTO.setSchemaName("SGIOS_F");
				al02DTO.setTableName("T_EVENT_HIST_SO");
			}
		} else {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		al02DTO.setRowPerPage(propertiesService.getInt("rowPerPage25"));
		al02DTO.setPagePerPage(propertiesService.getInt("pagePerPage"));
		al02DTO.setSearchFrom(from);
		al02DTO.setSearchTo(to);
		al02DTO.setSearchRadGbn(radGbn);
		al02DTO.setSearchMsg(msg);

		result.put("paging", al02Service.selectAlEventCount(al02DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
	}

	/*******************************************************************************
	 * SMS 과거이력 조회
	 * 
	 * @author 정기석
	 * @since 2022-04-20
	 * @serial Al02DTO
	 * @param From
	 *            : 검색 시작 날짜
	 * @param To
	 *            : 검색 끝 날짜
	 * @param radGbn
	 *            : 댐 선택
	 * @param damlist
	 *            : 댐, 보, 중소규모댐 선택
	 * @param msg
	 *            : 메시지 상태
	 * @param send
	 *            : 전송 결과
	 * @return SMS 전송이력 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "al020300", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectAl02SmsList(@RequestParam("From") String from,
			@RequestParam("To") String to, @RequestParam("radGbn") String radGbn,
			@RequestParam("damlist") String damlist, @RequestParam("msg") String msg, @RequestParam("send") String send,
			@RequestParam("sender") String sender, @RequestParam("pageNo") Integer pageNo) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Al02DTO al02DTO = new Al02DTO();
		if (radGbn != null) {
			if ("DAM".equals(radGbn)) {
				al02DTO.setSchemaName("ARREO_HO");
			} else if ("BO".equals(radGbn)) {
				al02DTO.setSchemaName("ARREO_FO");
			} else {
				al02DTO.setSchemaName("ARREO_FO");
			}
		} else {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		String[] damlistSplit = null;
		if (damlist != null) {
			damlistSplit = damlist.split(",");
		} else {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		List<String> list = Arrays.asList(damlistSplit);
		String[] sendSplit = null;
		if (send != null) {
			sendSplit = send.split(",");
		} else {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		List<String> sendList = Arrays.asList(sendSplit);
		al02DTO.setRowPerPage(30);
		al02DTO.setPagePerPage(propertiesService.getInt("pagePerPage"));
		al02DTO.setSearchFrom(from);
		al02DTO.setSearchTo(to);
		al02DTO.setRadGbn(radGbn);
		al02DTO.setDamlist_(list);
		al02DTO.setSearchMsg(msg);
		al02DTO.setSms_sendnm(sender);
		if (!"".equals(send)) {
			al02DTO.setSend(sendList);
		}
		al02DTO.setPageNo(pageNo);

		result.put("smsList", al02Service.selectAl02SmsList(al02DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
	}

	/*******************************************************************************
	 * SMS 과거이력 엑셀 다운
	 * 
	 * @author 정기석
	 * @since 2022-04-25
	 * @serial Al02DTO
	 * @param From
	 *            : 검색 시작 날짜
	 * @param To
	 *            : 검색 끝 날짜
	 * @param radGbn
	 *            : 댐 선택
	 * @param damlist
	 *            : 댐, 보, 중소규모댐 선택
	 * @param msg
	 *            : 메시지 상태
	 * @param send
	 *            : 전송 결과
	 * @return SMS 전송이력 엑셀 다운
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "excelSms", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectAl02SmsAllList(@RequestParam("From") String from,
			@RequestParam("To") String to, @RequestParam("radGbn") String radGbn,
			@RequestParam("damlist") String damlist, @RequestParam("msg") String msg, @RequestParam("send") String send,
			@RequestParam("sender") String sender)
			throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Al02DTO al02DTO = new Al02DTO();
		if (radGbn != null) {
			if ("DAM".equals(radGbn)) {
				al02DTO.setSchemaName("ARREO_HO");
			} else if ("BO".equals(radGbn)) {
				al02DTO.setSchemaName("ARREO_FO");
			} else {
				al02DTO.setSchemaName("ARREO_FO");
			}
		} else {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}

		String[] damlistSplit = null;
		if (damlist != null) {
			damlistSplit = damlist.split(",");
		} else {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		List<String> list = Arrays.asList(damlistSplit);
		String[] sendSplit = null;
		if (send != null) {
			sendSplit = send.split(",");
		} else {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		List<String> sendList = Arrays.asList(sendSplit);
		al02DTO.setSearchFrom(from);
		al02DTO.setSearchTo(to);
		al02DTO.setRadGbn(radGbn);
		al02DTO.setDamlist_(list);
		al02DTO.setSearchMsg(msg);
		al02DTO.setSms_sendnm(sender);
		if (!"".equals(send)) {
			al02DTO.setSend(sendList);
		}

		result.put("excelList", al02Service.selectAl02SmsAllList(al02DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
	}
}