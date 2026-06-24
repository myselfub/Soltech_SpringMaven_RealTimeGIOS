package or.kwater.gios.as.as01.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.ResourceAccessException;

import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import egovframework.rte.fdl.property.EgovPropertyService;
import or.kwater.gios.as.as01.service.As01Service;
import or.kwater.gios.su.dto.Su02DTO;
import or.kwater.gios.su.su02.service.Su02Service;
import or.kwater.gios.web.utils.Su02Utils;

@Controller
@RequestMapping("/as")
public class As01Controller {
	@Resource(name = "propertiesService")
	private EgovPropertyService propertiesService;

	@Resource(name = "as01Service")
	private As01Service as01Service;

	@Resource(name = "su02Service")
	private Su02Service su02Service;

	private Su02Utils su02Utils = new Su02Utils();

	/*******************************************************************************
	 * 조정지수위예측 목록 조회
	 * 
	 * @author 김유빈
	 * @since 2025-11-05
	 * @serial SU02DTO
	 * @param searchDate
	 *            : 조회일자
	 * @param searchPlantCode
	 *            : 조회댐구분코드
	 * @return 조정지수위예측 목록 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/as010100-gridList", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectGridDataList(HttpServletRequest req,
			@RequestParam("searchDate") String searchDate, @RequestParam("searchPlantCode") String searchPlantCode)
			throws Exception {
		try {
			Su02DTO su02DTO = new Su02DTO();
			String searchNextData = "N";
			Map<String, Object> result = new HashMap<String, Object>();
			HttpSession session = req.getSession();
			String usr_id = (String) session.getAttribute("usr_id");

			su02DTO.setSearchDate(searchDate);
			su02DTO.setSearchUsrId(usr_id);
			su02DTO.setSchemaName("09");
			su02DTO.setSearchPlantCode(searchPlantCode);

			List<Su02DTO> resultList = as01Service.selectWLPDataList(su02DTO);
			/*
			 * List<Double> lwEtciqtyList =
			 * resultList.stream().map(Su02DTO::getOther2).map(str -> { try {
			 * return Double.parseDouble(str); } catch (Exception e) { return
			 * 0.0d; } }).collect(Collectors.toList());
			 */

			List<Su02DTO> returnList = su02Utils.calcGridList3Data(session, searchPlantCode, searchDate, searchNextData,
					resultList);

			DateTimeFormatter inputDateTimeFormatter = DateTimeFormatter.ofPattern("yyyyMMdd");
			LocalDateTime fromDate = LocalDate.parse(searchDate, inputDateTimeFormatter).atStartOfDay();
			LocalDateTime toDate = fromDate.plusDays(1);
			DateTimeFormatter outputDateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

			String searchFromDate = fromDate.format(outputDateTimeFormatter);
			String searchToDate = toDate.format(outputDateTimeFormatter);

			List<Double> upEdqtyList = new ArrayList<Double>();
			List<Double> lwEtciqtyList = new ArrayList<Double>();
			List<Double> lwTdqtyList = new ArrayList<Double>();
			returnList.forEach(returnSu02DTO -> {
				// if (returnSu02DTO.getHh().matches("\\d+") &&
				// !"24".equals(returnSu02DTO.getHh())) {
				if (searchDate.equals(returnSu02DTO.getYmd())) {
					/* 대청댐 사용수량 */
					upEdqtyList.add(Double.parseDouble(returnSu02DTO.getC()));
					/* 조정지 소수력방류량 */
					// lwEdqtyList.add(Double.parseDouble(returnSu02DTO.getF()));
					/* 조정지 기타유입 */
					lwEtciqtyList.add(Double.parseDouble(returnSu02DTO.getOther2()));
					/* 조정지 총방류량 */
					lwTdqtyList.add(Double.parseDouble(returnSu02DTO.getH()));
				}
			});
			Su02DTO preSu02DTO = returnList.get(0);
			if (preSu02DTO != null) {
				String r = preSu02DTO.getR();
				if (ObjectUtils.isEmpty(r)) {
					r = "0";
				}
				upEdqtyList.add(0, Double.parseDouble(r));

				String other = preSu02DTO.getOther2();
				if (ObjectUtils.isEmpty(other)) {
					other = "0";
				}
				lwEtciqtyList.add(0, Double.parseDouble(other));

				String m = preSu02DTO.getM();
				if (ObjectUtils.isEmpty(m)) {
					m = "0";
				}
				lwTdqtyList.add(0, Double.parseDouble(m));
			} else {
				upEdqtyList.add(0, 0.0d);
				lwEtciqtyList.add(0, 0.0d);
				lwTdqtyList.add(0, 0.0d);
			}

			Map<String, Object> wlpBodys = new HashMap<String, Object>();
			wlpBodys.put("from_date", searchFromDate);
			wlpBodys.put("to_date", searchToDate);
			wlpBodys.put("up_edqty", upEdqtyList);
			// wlpBodys.put("lw_edqty", lwEdqtyList);
			wlpBodys.put("lw_etciqty", lwEtciqtyList);
			wlpBodys.put("lw_tdqty", lwTdqtyList);

			List<Double> initRwlList = new ArrayList<Double>();
			String l = preSu02DTO.getL();
			if (ObjectUtils.isEmpty(l)) {
				l = "0";
			}
			initRwlList.add(Double.parseDouble(l));
			wlpBodys.put("init_rwl", initRwlList);
			String destinationPath = propertiesService.getString("as01WlpApiUrlPath");
			wlpBodys.put("url", destinationPath + searchPlantCode);

			Map<String, Object> wlpResultData = as01Service.callWlpApiPost(wlpBodys);

			List<Double> wlpResultList = (List<Double>) wlpResultData.get("data");
			double avg = wlpResultList.stream().mapToDouble(d -> Math.round(d * 100.0d) / 100.0d).average().orElse(0.0);
			for (int idx = 0; idx < returnList.size(); idx++) {
				if (idx == 0) {
					returnList.get(idx).setJ(String.valueOf(initRwlList.get(0)));
				} else if (idx == (returnList.size() - 1)) {
					returnList.get(idx).setJ(String.valueOf(Math.round(avg * 100.0d) / 100.0d));
				} else {
					double value = Math.round(wlpResultList.get(idx - 1) * 100.0d) / 100.0d;
					returnList.get(idx).setJ(String.valueOf(value));
					if (value < 26.0d || value > 29.3d) {
						resultList.get(idx).setDataCheck("Y");
					} else {
						resultList.get(idx).setDataCheck("N");
					}
				}
			}

			result.put("gridDataList", returnList);

			return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
		} catch (ResourceAccessException e) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.SERVICE_UNAVAILABLE);
		} catch (Exception e) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
	}

	/*******************************************************************************
	 * 예측수위 API 조회
	 * 
	 * @author 김유빈
	 * @since 2025-11-05
	 * @serial SU02DTO
	 * @return 예측수위 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/as010100-predict", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectPredictData(HttpSession session,
			@RequestBody Map<String, Object> bodys) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		ObjectMapper objMapper = new ObjectMapper();
		Map<String, Object> dmaWLPData = objMapper.convertValue(bodys.get("dmaWLPData"), Map.class);

		String searchFromDate = (String) dmaWLPData.get("searchFromDate");
		String searchToDate = (String) dmaWLPData.get("searchToDate");
		String searchPlantCode = (String) dmaWLPData.get("searchPlantCode");
		Object upEdqty = dmaWLPData.get("up_edqty");
		// Object lwEdqty = dmaWLPData.get("lw_edqty");
		Object lwEtciqty = dmaWLPData.get("lw_etciqty");
		Object lwTdqty = dmaWLPData.get("lw_tdqty");
		Object initRwl = dmaWLPData.get("init_rwl");

		Map<String, Object> wlpBodys = new HashMap<String, Object>();
		if (!ObjectUtils.isEmpty(searchFromDate)) {
			wlpBodys.put("from_date", searchFromDate);
		}
		if (!ObjectUtils.isEmpty(searchToDate)) {
			wlpBodys.put("to_date", searchToDate);
		}

		Su02DTO su02DTO = new Su02DTO();
		su02DTO.setSearchDate(searchFromDate);
		su02DTO.setSearchPlantCode(searchPlantCode);
		List<Su02DTO> wlpDataList = as01Service.selectWLPDataList(su02DTO);
		List<Double> upEdqtyList = (List<Double>) upEdqty;
		if (ObjectUtils.isEmpty(wlpDataList) || wlpDataList.size() < 1) {
			Su02DTO su02DTOTemp = new Su02DTO();
			su02DTOTemp.setC(String.valueOf(upEdqtyList.get(0)));
			wlpDataList.add(su02DTOTemp);
			su02DTOTemp = new Su02DTO();
			su02DTOTemp.setJ("0");
			wlpDataList.add(su02DTOTemp);
			su02DTOTemp = new Su02DTO();
			su02DTOTemp.setJ("0");
			wlpDataList.add(su02DTOTemp);
			// return new ResponseEntity<Map<String,
			// Object>>(HttpStatus.BAD_REQUEST);
		}
		upEdqtyList.add(0, Double.parseDouble(wlpDataList.get(0).getC()));
		wlpBodys.put("up_edqty", upEdqtyList);
		// wlpBodys.put("lw_edqty", lwEdqty);
		wlpBodys.put("lw_etciqty", lwEtciqty);
		wlpBodys.put("lw_tdqty", lwTdqty);

		if (ObjectUtils.isEmpty(initRwl)) {
			List<Double> initRwlList = new ArrayList<Double>();
			initRwlList.add(Double.parseDouble(wlpDataList.get(1).getJ()));
			initRwlList.add(Double.parseDouble(wlpDataList.get(2).getJ()));
			wlpBodys.put("init_rwl", initRwlList);
		}
		String destinationPath = propertiesService.getString("as01WlpApiUrlPath");
		wlpBodys.put("url", destinationPath + searchPlantCode);

		result.put("predictDataList", as01Service.callWlpApiPost(wlpBodys));
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 조정지수위예측 세션 삭제
	 * 
	 * @author 김유빈
	 * @since 2025-11-17
	 * @serial SU02DTO
	 * @param
	 * @return 세션 삭제
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/as010100-clear-data", method = RequestMethod.DELETE)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> deleteSaveData(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> updateData) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Su02DTO su02dto = new Su02DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);
		su02dto = objMapper.convertValue(updateData.get("updateData"), Su02DTO.class);

		String searchPlantCode = su02dto.getSearchPlantCode();
		String searchDate = su02dto.getSearchDate();

		session.setAttribute(searchPlantCode + searchDate + "grid_edit", null);

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.NO_CONTENT);
	}
}