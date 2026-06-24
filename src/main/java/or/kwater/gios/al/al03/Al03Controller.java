package or.kwater.gios.al.al03;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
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

import or.kwater.gios.al.al03.service.Al03Service;
import or.kwater.gios.al.dto.Al03DTO;
import or.kwater.gios.web.utils.CommonUtil;

@Controller
@RequestMapping("/al")
public class Al03Controller {
	@Resource(name = "al03Service")
	private Al03Service al03Service;

	/*******************************************************************************
	 * 알람 발생현황 조회
	 * 
	 * @author 정기석
	 * @since 2022-04-20
	 * @serial Al03DTO
	 * @param searchFrom
	 *            : 검색 시작 날짜
	 * @param searchTo
	 *            : 검색 끝 날짜
	 * @param radGbn
	 *            : 댐,보,중소 선택
	 * @param damlist
	 *            : 리스트
	 * @param rank
	 *            : 순위
	 * @return 알람 발생현황 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "al030100", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectAl03ArmList(@RequestParam("searchFrom") String from,
			@RequestParam("searchTo") String to, @RequestParam("radGbn") String radGbn,
			@RequestParam("damlist") String damlist, @RequestParam("rank") String rank) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Al03DTO al03DTO = new Al03DTO();
		if (radGbn != null) {
			if ("DAM".equals(radGbn)) {
				al03DTO.setSchemaName("SGIOS");
				al03DTO.setSchemaName2("RGIOS");
				al03DTO.setTableName("T_ALARM_HIST");
			} else if ("BO".equals(radGbn)) {
				al03DTO.setSchemaName("SGIOS_F");
				al03DTO.setSchemaName2("RGIOS_F");
				al03DTO.setTableName("T_ALARM_HIST");
			} else {
				al03DTO.setSchemaName("SGIOS_F");
				al03DTO.setSchemaName2("RGIOS_F");
				al03DTO.setTableName("T_ALARM_HIST_SO");
			}
		} else {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		al03DTO.setSearchFrom1(from);
		al03DTO.setSearchTo1(to);
		al03DTO.setSearchRadGbn(radGbn);
		al03DTO.setSearchDamlist(damlist);
		al03DTO.setSearchRank(rank);

		result.put("armList", al03Service.selectAl03ArmList(al03DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
	}

	/*******************************************************************************
	 * 알람 발생현황 조회
	 * 
	 * @author 정기석
	 * @since 2022-06-15
	 * @serial Al03DTO
	 * @param searchFrom
	 *            : 검색 시작 날짜
	 * @param searchTo
	 *            : 검색 끝 날짜
	 * @param radGbn
	 *            : 댐,보,중소 선택
	 * @param damlist
	 *            : 리스트
	 * @param rank
	 *            : 순위
	 * @return 알람 발생현황 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "al030200", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectAl03MonArmList(@RequestParam("searchFrom") String from,
			@RequestParam("radGbn") String radGbn, @RequestParam("damlist") String damlist,
			@RequestParam("rank") String rank) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Al03DTO al03DTO = new Al03DTO();
		if (radGbn != null) {
			if ("DAM".equals(radGbn)) {
				al03DTO.setSchemaName("SGIOS");
				al03DTO.setSchemaName2("RGIOS");
				al03DTO.setTableName("T_ALARM_HIST");
			} else if ("BO".equals(radGbn)) {
				al03DTO.setSchemaName("SGIOS_F");
				al03DTO.setSchemaName2("RGIOS_F");
				al03DTO.setTableName("T_ALARM_HIST");
			} else {
				al03DTO.setSchemaName("SGIOS_F");
				al03DTO.setSchemaName2("RGIOS_F");
				al03DTO.setTableName("T_ALARM_HIST_SO");
			}
		} else {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		al03DTO.setSearchFrom1(from);
		al03DTO.setSearchRadGbn(radGbn);
		al03DTO.setSearchDamlist(damlist);
		al03DTO.setSearchRank(rank);

		result.put("armList", al03Service.selectAl03MonArmList(al03DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
	}

	/*******************************************************************************
	 * 알람 발생현황 통계 저장
	 * 
	 * @author 정기석
	 * @since 2022-06-16
	 * @serial Al03DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/al030200-update", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> updateAl03MonArmList(HttpSession session,
			@RequestBody HashMap<String, Object> param) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		ObjectMapper mapper = new ObjectMapper();
		List<Object> objList = (List<Object>) param.get("armList");

		result = CommonUtil.checkAU(session);
		if ((Boolean) result.get("ok")) {
			Integer flag = 0;
			String from = "";
			String radGbn = "";
			String rank = "";
			for (Object obj : objList) {
				Al03DTO al03DTO = mapper.convertValue(obj, Al03DTO.class);
				if (flag != null && flag.equals(0)) {
					radGbn = al03DTO.getSearchRadGbn();
					from = al03DTO.getSearchFrom1();
					rank = al03DTO.getSearchRank();
					flag++;
				}
				String chk = al03DTO.getChk();
				if (chk != null && "1".equals(chk)) {
					al03DTO.setSearchFrom1(from);
					al03DTO.setSearchRadGbn(radGbn);
					al03DTO.setSearchRank(rank);

					if (radGbn != null) {
						if ("DAM".equals(radGbn)) {
							al03DTO.setSchemaName("RGIOS");
						} else {
							al03DTO.setSchemaName("RGIOS_F");
						}
					} else {
						result.put("ok", false);
						result.put("msg", "오류가 발생했습니다.");
						return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
					}

					al03Service.updateAl03MonArmList(al03DTO);
					return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
				}
			}
		}
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 알람 발생현황 통계 조회
	 * 
	 * @author 정기석
	 * @since 2022-06-17
	 * @serial Al03DTO
	 * @param searchFrom
	 *            : 검색 시작 날짜
	 * @param searchTo
	 *            : 검색 끝 날짜
	 * @param radGbn
	 *            : 댐,보,중소 선택
	 * @param damlist
	 *            : 리스트
	 * @return 알람 발생현황 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "al030300", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectAl03StatsArmList(@RequestParam("searchFrom") String from,
			@RequestParam("searchTo") String to, @RequestParam("radGbn") String radGbn,
			@RequestParam("damlist") String damlist) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Al03DTO al03DTO = new Al03DTO();
		if (radGbn != null) {
			if ("DAM".equals(radGbn)) {
				al03DTO.setSchemaName("RGIOS");
			} else if ("BO".equals(radGbn)) {
				al03DTO.setSchemaName("RGIOS_F");
			} else {
				al03DTO.setSchemaName("RGIOS_F");
			}
		} else {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		al03DTO.setSearchFrom(from);
		al03DTO.setSearchTo(to);
		al03DTO.setSearchRadGbn(radGbn);
		al03DTO.setSearchDamlist(damlist);

		result.put("armList", al03Service.selectAl03StatsArmList(al03DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
	}

	/*******************************************************************************
	 * 알람 발생현황 통계 상세조회
	 * 
	 * @author 정기석
	 * @since 2022-06-17
	 * @serial Al03DTO
	 * @param searchFrom
	 *            : 검색 시작 날짜
	 * @param radGbn
	 *            : 댐,보,중소 선택
	 * @param damlist
	 *            : 리스트
	 * @return 알람 발생현황 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "al030300-select", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectAl03SelectArmList(@RequestParam("radGbn") String radGbn,
			@RequestParam("t_date") String t_date, @RequestParam("dam") String dam, @RequestParam("rank") String rank)
			throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Al03DTO al03DTO = new Al03DTO();
		if (radGbn != null) {
			if ("DAM".equals(radGbn)) {
				al03DTO.setSchemaName("RGIOS");
			} else if ("BO".equals(radGbn)) {
				al03DTO.setSchemaName("RGIOS_F");
			} else {
				al03DTO.setSchemaName("RGIOS_F");
			}
		} else {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		al03DTO.setSearchFrom(t_date);
		al03DTO.setDam_gb(dam);
		al03DTO.setSearchRank(rank);

		result.put("selectList", al03Service.selectAl03SelectArmList(al03DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
	}

	/*******************************************************************************
	 * 알람 발생현황 통계 삭제
	 * 
	 * @author 정기석
	 * @since 2022-06-21
	 * @serial Al03DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "al030300-delete", method = RequestMethod.DELETE)
	@ResponseBody
	public ResponseEntity<Object> deleteAl03ArmList(@RequestBody Map<String, Object> param) throws Exception {
		Al03DTO al03DTO = new Al03DTO();
		Map<String, Object> deleteData = null;
		if (param.get("deleteData") != null) {
			deleteData = (Map<String, Object>) param.get("deleteData");
		} else {
			return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);
		}
		al03DTO.setSearchFrom((String) (deleteData.get("t_date") != null ? deleteData.get("t_date") : ""));
		al03DTO.setDam_gb((String) (deleteData.get("dam_gb") != null ? deleteData.get("dam_gb") : ""));
		al03DTO.setSearchRank((String) (deleteData.get("searchRank") != null ? deleteData.get("searchRank") : ""));

		if (deleteData.get("radGbn") != null && "DAM".equals(deleteData.get("radGbn"))) {
			al03DTO.setSchemaName("RGIOS");
		} else if (deleteData.get("t_date") != null && "BO".equals(deleteData.get("t_date"))) {
			al03DTO.setSchemaName("RGIOS_F");
		} else {
			al03DTO.setSchemaName("RGIOS_F");
		}

		al03Service.deleteAl03ArmList(al03DTO);

		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
	}
}