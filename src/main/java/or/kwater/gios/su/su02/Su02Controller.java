package or.kwater.gios.su.su02;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import or.kwater.gios.su.dto.Su02DTO;
import or.kwater.gios.su.su02.service.Su02Service;
import or.kwater.gios.web.utils.CommonUtil;
import or.kwater.gios.web.utils.Su02Utils;

@Controller
@RequestMapping("/su")
public class Su02Controller {
	@Resource(name = "su02Service")
	private Su02Service su02Service;

	private Su02Utils su02Utils = new Su02Utils();

	/*******************************************************************************
	 * 예측수위 조회
	 * 
	 * @author 노소라
	 * @since 2022-04-15
	 * @serial SU02DTO
	 * @param searchDate
	 *            : 조회일자
	 * @param searchPlantCode
	 *            : 조회댐구분코드
	 * @return 예측수위 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/su020100-gridList1", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectGridDataList1(HttpSession session,
			@RequestParam("searchDate") String searchDate, @RequestParam("searchPlantCode") String searchPlantCode)
			throws Exception {
		Su02DTO su02dto = new Su02DTO();
		Map<String, Object> result = new HashMap<String, Object>();
		su02dto.setSearchDate(searchDate);
		su02dto.setSearchPlantCode(searchPlantCode);

		// result.put("gridDataList1",
		// su02Service.selectGridDataList1(su02dto));
		List<Su02DTO> data = su02Service.selectGridDataList1(su02dto);

		// 20240304 jgs 미래데이터를 가공을 전수비 데이터 저장
		if (data.size() > 0) {
			session.setAttribute(searchPlantCode + "Wsr", data.get(0).getC());
		} else {
			session.setAttribute(searchPlantCode + "Wsr", null);
		}

		result.put("gridDataList1", data);
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 예측수위 값 저장
	 * 
	 * @author 노소라
	 * @since 2022-04-15
	 * @serial SU02DTO
	 * @param ymd
	 *            : 일자(년월일)
	 * @param saveData
	 *            : 저장데이터
	 * @param plantCode
	 *            : 조회댐구분코드
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/su020100-gridList1-edit", method = RequestMethod.GET)
	@ResponseBody
	public void gridDataList1_edit(HttpServletRequest req, @RequestParam("ymd") String ymd,
			@RequestParam("saveData") String saveData, @RequestParam("plantCode") String plantCode) throws Exception {
		req.getSession().setAttribute(plantCode + ymd + "var1", saveData);
	}

	/*******************************************************************************
	 * 보정계수 조회
	 * 
	 * @author 노소라
	 * @since 2022-04-15
	 * @serial SU02DTO
	 * @param searchPlantCode
	 *            : 조회댐구분코드
	 * @return 보정계수 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/su020100-gridList2", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectGridDataList2(HttpServletRequest req,
			@RequestParam("searchPlantCode") String searchPlantCode) throws Exception {
		Su02DTO su02dto = new Su02DTO();
		Map<String, Object> result = new HashMap<String, Object>();
		List<Su02DTO> resultList = new ArrayList<Su02DTO>();
		HttpSession session = req.getSession();
		String usr_id = (String) session.getAttribute("usr_id");

		if (session.getAttribute(searchPlantCode + "var2") != null) {
			resultList.add(new Su02DTO());
			resultList.add(new Su02DTO());
			resultList.add(new Su02DTO());

			resultList.get(0).setFact_su((String) session.getAttribute(searchPlantCode + "var2"));
			resultList.get(1).setFact_su((String) session.getAttribute(searchPlantCode + "var3"));
			resultList.get(2).setFact_su((String) session.getAttribute(searchPlantCode + "var4"));

			if (searchPlantCode.indexOf("CJ") > -1) {
				resultList.add(new Su02DTO());
				resultList.get(3).setFact_su((String) session.getAttribute(searchPlantCode + "var5"));
			}
		} else {
			su02dto.setSearchUsrId(usr_id);
			su02dto.setSearchPlantCode(searchPlantCode);
			su02dto.setSchemaName("09");
			resultList = su02Service.selectGridDataList2(su02dto);

			if (resultList.size() < 3) {
				resultList.add(new Su02DTO());
				resultList.add(new Su02DTO());
				resultList.add(new Su02DTO());

				resultList.get(0).setFact_su("0");
				resultList.get(1).setFact_su("0");
				resultList.get(2).setFact_su("0");

				if (searchPlantCode.indexOf("CJ") > -1) {
					resultList.add(new Su02DTO());
					resultList.get(3).setFact_su("0");
				}
			}
		}

		result.put("gridDataList2", resultList);

		session.setAttribute(searchPlantCode + "var2", resultList.get(0).getFact_su());
		session.setAttribute(searchPlantCode + "var3", resultList.get(1).getFact_su());
		session.setAttribute(searchPlantCode + "var4", resultList.get(2).getFact_su());

		if (searchPlantCode.indexOf("CJ") > -1) {
			session.setAttribute(searchPlantCode + "var5", resultList.get(3).getFact_su());
		}

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 보정계수 값 저장
	 * 
	 * @author 노소라
	 * @since 2022-04-15
	 * @serial SU02DTO
	 * @param saveIdx
	 *            : 보정계수 인덱스
	 * @param saveData
	 *            : 저장데이터
	 * @param plantCode
	 *            : 조회댐구분코드
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/su020100-gridList2-edit", method = RequestMethod.GET)
	@ResponseBody
	public void gridDataList2_edit(HttpServletRequest req, @RequestParam("saveIdx") int idx,
			@RequestParam("saveData") String saveData, @RequestParam("plantCode") String plantCode) throws Exception {
		req.getSession().setAttribute(plantCode + "var" + (idx + 1), saveData);
	}

	/*******************************************************************************
	 * 조정지수위예측 목록 조회
	 * 
	 * @author 노소라
	 * @since 2022-04-15
	 * @serial SU02DTO
	 * @param searchDate
	 *            : 조회일자
	 * @param searchPlantCode
	 *            : 조회댐구분코드
	 * @param searchNextData
	 *            : 조회익일포함
	 * @return 조정지수위예측 목록 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/su020100-gridList3", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectGridDataList3(HttpServletRequest req,
			@RequestParam("searchDate") String searchDate, @RequestParam("searchPlantCode") String searchPlantCode,
			@RequestParam("searchNextData") String searchNextData) throws Exception {
		Su02DTO su02dto = new Su02DTO();
		Map<String, Object> result = new HashMap<String, Object>();
		HttpSession session = req.getSession();
		String usr_id = (String) session.getAttribute("usr_id");

		su02dto.setSearchDate(searchDate);
		su02dto.setSearchUsrId(usr_id);
		su02dto.setSchemaName("09");
		su02dto.setSearchPlantCode(searchPlantCode);

		List<Su02DTO> resultList = su02Service.selectGridDataList3(su02dto);

		List<Su02DTO> returnList = su02Utils.calcGridList3Data(session, searchPlantCode, searchDate, searchNextData,
				resultList);

		result.put("gridDataList3", returnList);

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 조정지수위예측 목록 저장
	 * 
	 * @author 노소라
	 * @since 2022-04-15
	 * @serial SU02DTO
	 * @param saveData
	 *            : 저장데이터
	 * @param includeNext
	 *            : 익일포함여부
	 * @param searchDate
	 *            : 조회일자
	 * @param plantCode
	 *            : 조회댐구분코드
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/su020100-gridList3-edit", method = RequestMethod.GET)
	@ResponseBody
	public void gridDataList3_edit(HttpServletRequest req, @RequestParam("saveData") String saveData,
			@RequestParam("includeNext") String includeNext, @RequestParam("searchDate") String searchDate,
			@RequestParam("plantCode") String plantCode) throws Exception {
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);
		String jsonData = saveData.replaceAll("&quot;", "\"");

		JsonNode jsonNode = objMapper.readTree(jsonData);
		if (jsonNode.isObject()) {
			Su02DTO su02DTO = objMapper.readValue(jsonData, Su02DTO.class);
			this.su02Utils.saveGridEdit(req.getSession(), plantCode, searchDate, su02DTO);
		} else if (jsonNode.isArray()) {
			List<Su02DTO> su02DTOList = objMapper.readValue(jsonData, new TypeReference<List<Su02DTO>>() {
			});
			for (Su02DTO su02DTO : su02DTOList) {
				this.su02Utils.saveGridEdit(req.getSession(), plantCode, searchDate, su02DTO);
			}
		}
	}

	@RequestMapping(value = "/su020100-gridList2", method = RequestMethod.PUT)
	@ResponseBody
	public ResponseEntity<Object> updateGridDataList2(HttpServletRequest req,
			@RequestBody Map<String, Map<String, Object>> updateData) throws Exception {
		Su02DTO su02dto = new Su02DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);
		su02dto = objMapper.convertValue(updateData.get("updateData"), Su02DTO.class);
		HttpSession session = req.getSession();
		String usr_id = (String) session.getAttribute("usr_id");
		String plant_code = su02dto.getSearchPlantCode();
		int cntLoopEnd = 3;

		if (plant_code.indexOf("CJ") > -1) {
			cntLoopEnd = 4;
		}

		for (int i = 1; i <= cntLoopEnd; i++) {
			su02dto.setUsr_id(usr_id);
			su02dto.setFact_code("0" + i);
			su02dto.setSeq("01" + "^");
			su02dto.setPlant_code(su02dto.getSearchPlantCode());
			su02dto.setSchemaName("09");
			switch (i) {
			case 1:
				su02dto.setFact_su(su02dto.getFact_su1() + "^");
				break;
			case 2:
				su02dto.setFact_su(su02dto.getFact_su2() + "^");
				break;
			case 3:
				su02dto.setFact_su(su02dto.getFact_su3() + "^");
				break;
			case 4:
				su02dto.setFact_su(su02dto.getFact_su4() + "^");
				break;
			default:
				break;
			}

			su02Service.updateGridDataList3(su02dto);
		}

		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
	}

	/*******************************************************************************
	 * 조정지수위예측 목록 변경사항 저장
	 * 
	 * @author 노소라
	 * @since 2022-04-15
	 * @serial SU02DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/su020100-gridList3", method = RequestMethod.PUT)
	@ResponseBody
	public ResponseEntity<Object> updateGridDataList3(HttpServletRequest req,
			@RequestBody Map<String, Map<String, Object>> updateData) throws Exception {
		Su02DTO su02dto = new Su02DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);
		su02dto = objMapper.convertValue(updateData.get("updateData"), Su02DTO.class);
		HttpSession session = req.getSession();
		String usr_id = (String) session.getAttribute("usr_id");
		String plant_code = su02dto.getSearchPlantCode();

		Map<String, Su02DTO> map = (Map<String, Su02DTO>) session
				.getAttribute(su02dto.getSearchPlantCode() + su02dto.getSearchDate() + "grid_edit");
		if (map == null) {
			return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
		}

		Iterator<String> iter = map.keySet().iterator();
		int cntLoopStart = 2;
		int cntLoopEnd = 7;

		if (plant_code.indexOf("DC") > -1) {
			cntLoopEnd = 8;
		} else if (plant_code.indexOf("HC") > -1) {
			cntLoopEnd = 9;
		} else if (plant_code.indexOf("CJ") > -1) {
			cntLoopStart = 3;
			cntLoopEnd = 28;
		}

		while (iter.hasNext()) {
			String key = iter.next();
			Integer k = 0;

			for (int i = cntLoopStart; i <= cntLoopEnd; i++) {
				// k = 0,1,2 && CJ는 4까지 보정계수
				// k = 53 사용수량, 54 기타유입
				k = i;
				String dataVal = "";

				if (plant_code.indexOf("DC") > -1) {
					switch (i) {
					case 2:
						dataVal = map.get(key).getC();
						k = 53;
						break;
					case 3:
						dataVal = map.get(key).getOther();
						k = 54;
						break;
					case 4:
						dataVal = map.get(key).getD();
						break;
					case 5:
						dataVal = map.get(key).getE();
						break;
					case 6:
						dataVal = map.get(key).getF();
						break;
					case 7:
						dataVal = map.get(key).getG();
						break;
					case 8:
						dataVal = map.get(key).getS();
						break;
					default:
						break;
					}

				} else if (plant_code.indexOf("AD") > -1 || plant_code.indexOf("IH") > -1) {
					switch (i) {
					case 2:
						dataVal = map.get(key).getC();
						k = 53;
						break;
					case 3:
						dataVal = map.get(key).getOther();
						k = 54;
						break;
					case 4:
						dataVal = map.get(key).getD();
						break;
					case 5:
						dataVal = map.get(key).getE();
						break;
					case 6:
						dataVal = map.get(key).getF();
						break;
					case 7:
						dataVal = map.get(key).getQ();
						break;
					default:
						break;
					}

				} else if (plant_code.indexOf("HC") > -1) {
					switch (i) {
					case 2:
						dataVal = map.get(key).getC();
						k = 53;
						break;
					case 3:
						dataVal = map.get(key).getOther();
						k = 54;
						break;
					case 4:
						dataVal = map.get(key).getD();
						break;
					case 5:
						dataVal = map.get(key).getE();
						break;
					case 6:
						dataVal = map.get(key).getF();
						break;
					case 7:
						dataVal = map.get(key).getG();
						break;
					case 8:
						dataVal = map.get(key).getH();
						break;
					case 9:
						dataVal = map.get(key).getS();
						break;
					default:
						break;
					}

				} else if (plant_code.indexOf("JA") > -1) {
					switch (i) {
					case 2:
						dataVal = map.get(key).getC();
						k = 53;
						break;
					case 3:
						dataVal = map.get(key).getOther();
						k = 54;
						break;
					case 4:
						dataVal = map.get(key).getD();
						break;
					case 5:
						dataVal = map.get(key).getE();
						break;
					case 6:
						dataVal = map.get(key).getF();
						break;
					case 7:
						dataVal = map.get(key).getG();
						break;
					case 8:
						dataVal = map.get(key).getR();
						break;
					default:
						break;
					}

				} else if (plant_code.indexOf("CJ") > -1) {
					switch (i) {
					case 3:
						dataVal = map.get(key).getC();
						k = 53;
						break;
					case 4:
						dataVal = map.get(key).getOther();
						k = 54;
						break;
					case 5:
						dataVal = map.get(key).getD();
						break;
					case 6:
						dataVal = map.get(key).getE();
						break;
					case 7:
						dataVal = map.get(key).getF();
						break;
					case 8:
						dataVal = map.get(key).getG();
						break;
					case 9:
						dataVal = map.get(key).getH();
						break;
					case 10:
						dataVal = map.get(key).getI();
						break;
					case 11:
						dataVal = map.get(key).getJ();
						break;
					case 12:
						dataVal = map.get(key).getK();
						break;
					case 13:
						dataVal = map.get(key).getL();
						break;
					case 14:
						dataVal = map.get(key).getM();
						break;
					case 15:
						dataVal = map.get(key).getN();
						break;
					case 16:
						dataVal = map.get(key).getO();
						break;
					case 17:
						dataVal = map.get(key).getP();
						break;
					case 18:
						dataVal = map.get(key).getQ();
						break;
					case 19:
						dataVal = map.get(key).getR();
						break;
					case 20:
						dataVal = map.get(key).getS();
						break;
					case 21:
						dataVal = map.get(key).getT();
						break;
					case 22:
						dataVal = map.get(key).getU();
						break;
					case 23:
						dataVal = map.get(key).getV();
						break;
					case 24:
						dataVal = map.get(key).getW();
						break;
					case 25:
						dataVal = map.get(key).getX();
						break;
					case 26:
						dataVal = map.get(key).getY();
						break;
					case 27:
						dataVal = map.get(key).getAb();
						break;
					case 28:
						dataVal = map.get(key).getAc();
						break;
					default:
						break;
					}

				}

				su02dto.setSchemaName("09");

				if (k < 10) {
					su02dto.setFact_code("0" + k);
				} else {
					su02dto.setFact_code("" + k);
				}
				su02dto.setFact_su(dataVal + "^");
				su02dto.setUsr_id(usr_id);
				su02dto.setSeq(map.get(key).getKey().substring(1) + "^");
				su02dto.setPlant_code(su02dto.getSearchPlantCode());

				su02Service.updateGridDataList3(su02dto);
			}
		}

		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
	}

	/*******************************************************************************
	 * 보정계수 계산
	 * 
	 * @author 최범석
	 * @since 2022-07-14
	 * @serial SU02DTO
	 * @param searchPlantCode
	 *            : 조회댐구분코드
	 * @return 보정계수 계산
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/su020100-gridList2-calc", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectGridDataList2_calc(HttpServletRequest req,
			@RequestParam("searchDate") String searchDate, @RequestParam("calcCondition") String calcCondition,
			@RequestParam("searchPlantCode") String searchPlantCode) throws Exception {
		Su02DTO su02dto = new Su02DTO();
		Map<String, Object> result = new HashMap<String, Object>();
		List<Su02DTO> resultList = new ArrayList<Su02DTO>();
		List<Su02DTO> returnList = new ArrayList<Su02DTO>();
		HttpSession session = req.getSession();
		String usr_id = (String) session.getAttribute("usr_id");

		su02dto.setSearchDate(searchDate);
		su02dto.setSearchUsrId(usr_id);
		su02dto.setSchemaName("09");
		su02dto.setSearchPlantCode(searchPlantCode);
		su02dto.setCalcCondition(CommonUtil.isValid(calcCondition) ? calcCondition : "1");

		resultList = su02Service.selectGridCalcDataList(su02dto);

		double dblFact[] = { 1.0, 1.0, 1.0 };

		if (searchPlantCode.indexOf("DC") > -1) {
			su02Utils.calculate1(session, resultList, resultList, searchPlantCode);
			dblFact = su02Utils.factCalc1(resultList, calcCondition);
		} else if (searchPlantCode.indexOf("AD") > -1) {
			su02Utils.calculate2(session, resultList, resultList, searchPlantCode);
			dblFact = su02Utils.factCalc2(resultList, calcCondition);
		} else if (searchPlantCode.indexOf("IH") > -1) {
			su02Utils.calculate3(session, resultList, resultList, searchPlantCode);
			dblFact = su02Utils.factCalc3(resultList, calcCondition);
		} else if (searchPlantCode.indexOf("HC") > -1) {
			su02Utils.calculate4(session, resultList, resultList, searchPlantCode);
			dblFact = su02Utils.factCalc4(resultList, calcCondition);
		} else if (searchPlantCode.indexOf("JA") > -1) {
			su02Utils.calculate5(session, resultList, resultList, searchPlantCode);
			dblFact = su02Utils.factCalc5(resultList, calcCondition);
		} else if (searchPlantCode.indexOf("CJ") > -1) {
			su02Utils.calculate6(session, resultList, resultList, searchPlantCode);
			dblFact = su02Utils.factCalc6(session, resultList, calcCondition);
		}

		if (dblFact == null) {
			System.err.println(this.getClass().getName() + " : dblFact Exception");
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}

		returnList.add(new Su02DTO());
		returnList.add(new Su02DTO());
		returnList.add(new Su02DTO());
		returnList.get(0).setFact_su(String.format("%.2f", dblFact[0]));
		returnList.get(1).setFact_su(String.format("%.2f", dblFact[1]));
		returnList.get(2).setFact_su(String.format("%.2f", dblFact[2]));
		session.setAttribute(searchPlantCode + "var2", returnList.get(0).getFact_su());
		session.setAttribute(searchPlantCode + "var3", returnList.get(1).getFact_su());
		session.setAttribute(searchPlantCode + "var4", returnList.get(2).getFact_su());

		if (searchPlantCode.indexOf("CJ") > -1) {
			returnList.add(new Su02DTO());
			returnList.get(3).setFact_su(String.format("%.2f", dblFact[3]));
			session.setAttribute(searchPlantCode + "var5", returnList.get(3).getFact_su());
		}

		result.put("gridDataList2", returnList);

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 조정지수위예측 목록 삭제
	 * 
	 * @author 정기석
	 * @since 2024-03-15
	 * @serial SU02DTO
	 * @param
	 * @return 목록 삭제
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/su020100-delete-save-data", method = RequestMethod.DELETE)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> deleteSaveData(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> updateData) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Su02DTO su02dto = new Su02DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);
		su02dto = objMapper.convertValue(updateData.get("updateData"), Su02DTO.class);

		String searchPlantCode = su02dto.getSearchPlantCode();
		String searchDate = su02dto.getSearchDate();

		su02dto.setUsr_id((String) session.getAttribute("usr_id"));
		su02dto.setPlant_code(searchPlantCode);

		su02Service.deleteSaveData(su02dto);
		session.setAttribute(searchPlantCode + searchDate + "grid_edit", null);

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.NO_CONTENT);
	}
}