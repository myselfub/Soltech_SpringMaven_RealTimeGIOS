package or.kwater.gios.ts.ts09;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.commons.lang3.StringUtils;
import org.codehaus.jackson.map.ObjectMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import or.kwater.gios.ts.dto.TsDemandResponseDTO;
import or.kwater.gios.ts.ts01to07.service.Ts01To07Service;
import or.kwater.gios.ts.ts09.service.Ts09Service;

@Controller
@RequestMapping("/ts")
public class Ts09Controller {
	private final String PREFIX = "/ts";

	@Resource(name = "ts01To07Service")
	private Ts01To07Service ts01To07Service;

	@Resource(name = "ts09Service")
	private Ts09Service ts09Service;

	@RequestMapping(value = PREFIX + "{gbn}0000-demandresponse", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getTs090000(@PathVariable("gbn") String gbn_code,
			@RequestParam("dr_date") String dr_date) throws Exception {
		String areaCode = ts01To07Service.selectTs01To07AreaCode(gbn_code);
		if (StringUtils.isEmpty(areaCode)) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}

		TsDemandResponseDTO tsDemandResponseDTO = new TsDemandResponseDTO();
		tsDemandResponseDTO.setGbn_code(areaCode);
		tsDemandResponseDTO.setDr_date(dr_date);
		tsDemandResponseDTO.setSchemaName("09");
		Map<String, Object> result = new HashMap<String, Object>();
		result.put("demandResponseData", ts09Service.selectTs09(tsDemandResponseDTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = PREFIX + "{gbn}0000-getPlant", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getPlant(@PathVariable("gbn") String gbn_code) throws Exception {
		TsDemandResponseDTO tsDemandResponseDTO = new TsDemandResponseDTO();
		tsDemandResponseDTO.setGbn_code(gbn_code);
		tsDemandResponseDTO.setSchemaName("09");
		Map<String, Object> result = new HashMap<String, Object>();
		result.put("demandGetPlant", ts09Service.getPlant(tsDemandResponseDTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = PREFIX + "090000", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getTs090000List(@RequestParam("gbn_code") String gbn_code,
			@RequestParam("searchFromDate") String searchFromDate, @RequestParam("searchToDate") String searchToDate)
			throws Exception {
		String searchDtType = "";
		String areaCode = ts01To07Service.selectTs01To07AreaCode(gbn_code);
		TsDemandResponseDTO tsDemandResponseDTO = new TsDemandResponseDTO();
		if (StringUtils.isEmpty(areaCode)) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		if ((searchFromDate == null || "".equals(searchFromDate.trim()))
				&& (searchToDate == null || "".equals(searchToDate.trim()))) {
			searchDtType = "all";
		} else if (searchFromDate == null || "".equals(searchFromDate.trim())) {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
			searchFromDate = sdf.format(new Date());
		} else if (searchToDate == null || "".equals(searchToDate.trim())) {
			searchToDate = searchFromDate;
		}

		tsDemandResponseDTO.setGbn_code(areaCode);
		tsDemandResponseDTO.setSearchDtType(searchDtType);
		tsDemandResponseDTO.setSearchFromDate(searchFromDate);
		tsDemandResponseDTO.setSearchToDate(searchToDate);
		tsDemandResponseDTO.setSchemaName("09");
		Map<String, Object> result = new HashMap<String, Object>();
		result.put("demandResponseList", ts09Service.selectTs09List(tsDemandResponseDTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = PREFIX + "{gbn}0000-demandresponse", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> upsertTs090000(@PathVariable("gbn") String gbn_code,
			@RequestBody Map<String, Map<String, Object>> registData) throws Exception {
		String areaCode = ts01To07Service.selectTs01To07AreaCode(gbn_code);
		if (StringUtils.isEmpty(areaCode)) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}

		TsDemandResponseDTO tsDemandResponseDTO = new TsDemandResponseDTO();
		ObjectMapper mapper = new ObjectMapper();
		tsDemandResponseDTO = mapper.convertValue(registData.get("demandResponseData"), TsDemandResponseDTO.class);

		if (tsDemandResponseDTO.getIns_date() == null) {
			tsDemandResponseDTO.setIns_date(new Date().toString());
		}
		tsDemandResponseDTO.setGbn_code(areaCode);
		tsDemandResponseDTO.setSchemaName("09");
		ts09Service.upsertTs09(tsDemandResponseDTO);

		int resultNum = ts09Service.upsertTs09(tsDemandResponseDTO);
		if (resultNum == 0) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}

		return new ResponseEntity<Map<String, Object>>(HttpStatus.CREATED);
	}

	@RequestMapping(value = PREFIX + "090000-cnt", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectTs090000Cnt(@RequestParam("searchFrom") String searchFrom,
			@RequestParam("searchTo") String searchTo, @RequestParam("searchType") String searchType,
			@RequestParam("dateType") String dateType, @RequestParam("plantList") String plantList) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		TsDemandResponseDTO tsDemandResponseDTO = new TsDemandResponseDTO();
		tsDemandResponseDTO.setGbn_code("09");
		tsDemandResponseDTO.setSchemaName("09");
		tsDemandResponseDTO.setSearchFromDate(searchFrom);
		tsDemandResponseDTO.setSearchToDate(searchTo);

		if (searchType.equals("date")) {
			switch (dateType) {
			case "day":
				result.put("demandResponseCntList", ts09Service.selectTs09Day(tsDemandResponseDTO));
				break;
			case "month":
				result.put("demandResponseCntList", ts09Service.selectTs09Month(tsDemandResponseDTO));
				break;

			default:
				break;
			}
		} else {
			tsDemandResponseDTO.setPlant_list(Arrays.asList(plantList.split(",")));
			result.put("demandResponseCntList", ts09Service.selectTs09Plant(tsDemandResponseDTO));
		}

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}
}