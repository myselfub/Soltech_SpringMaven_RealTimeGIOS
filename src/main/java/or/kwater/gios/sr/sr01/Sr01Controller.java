package or.kwater.gios.sr.sr01;

import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.codehaus.jackson.map.ObjectMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import or.kwater.gios.sr.dto.Sr00DTO;
import or.kwater.gios.sr.dto.Sr01DTO;
import or.kwater.gios.sr.sr01.service.Sr01Service;

@Controller
@RequestMapping("/sr")
public class Sr01Controller {
	@Resource(name = "sr01Service")
	private Sr01Service sr01Service;

	@RequestMapping(value = "/sr01{gb:[0-9]{2}}00-plant-code", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getPlantCode(@PathVariable("gb") String gb) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Sr00DTO sr00DTO = new Sr00DTO();
		switch (gb) {
		case "01":
			sr00DTO.setGb_code("09");
			sr00DTO.setSchemaName("09");
			break;
		case "02":
			sr00DTO.setGb_code("04");
			sr00DTO.setSchemaName("04");
			break;
		case "03":
			sr00DTO.setGb_code("06");
			sr00DTO.setSchemaName("06");
			break;
		}

		result.put("plantList", sr01Service.selectSr00PlantCodeList(sr00DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = "/sr01{gb:[0-9]{2}}00-tab-list", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getTabList(@PathVariable("gb") String gb,
			@RequestParam(value = "plant_code_char", required = false) String plant_code_char) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Sr00DTO sr00DTO = new Sr00DTO();
		switch (gb) {
		case "01":
			sr00DTO.setGb_code("09");
			sr00DTO.setSchemaName("09");
			break;
		case "02":
			sr00DTO.setGb_code("04");
			sr00DTO.setSchemaName("04");
			break;
		case "03":
			sr00DTO.setGb_code("06");
			sr00DTO.setSchemaName("06");
			break;
		}
		sr00DTO.setPlant_code_char(plant_code_char);
		result.put("tabList", sr01Service.selectSr00TabList(sr00DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = "/sr01{gb:[0-9]{2}}00-list", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getSr01List(@PathVariable("gb") String gb,
			@RequestParam(value = "tab_code", required = false) String tab_code,
			@RequestParam(value = "plant_code_char", required = false) String plant_code_char,
			@RequestParam(value = "time", required = false) String time) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Sr00DTO sr00DTO = new Sr00DTO();

		sr00DTO.setTab_code(tab_code);
		sr00DTO.setPlant_code_char(plant_code_char);
		switch (gb) {
		case "01":
			sr00DTO.setGb_code("09");
			sr00DTO.setSchemaName("09");
			if ("min".equals(time)) {
				result.put("sr01List", sr01Service.selectSr0101MList(sr00DTO));
			} else if ("hour".equals(time)) {
				result.put("sr01List", sr01Service.selectSr0101HList(sr00DTO));
			} else if ("day".equals(time)) {
				result.put("sr01List", sr01Service.selectSr0101DList(sr00DTO));
			}
			break;
		case "02":
			sr00DTO.setGb_code("04");
			sr00DTO.setSchemaName("04");
			if ("min".equals(time)) {
				sr00DTO.setTime("MN");
			} else if ("hour".equals(time)) {
				sr00DTO.setTime("HR");
			} else if ("day".equals(time)) {
				sr00DTO.setTime("DY");
			}
			result.put("sr01List", sr01Service.selectSr0102List(sr00DTO));
			break;
		case "03":
			sr00DTO.setGb_code("06");
			sr00DTO.setSchemaName("06");
			if ("min".equals(time)) {
				sr00DTO.setTime("MN");
			} else if ("hour".equals(time)) {
				sr00DTO.setTime("HR");
			} else if ("day".equals(time)) {
				sr00DTO.setTime("DY");
			}
			result.put("sr01List", sr01Service.selectSr0102List(sr00DTO));
			break;
		}

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/sr01{gb:[0-9]{2}}00-data-list", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getSr01DataList(HttpServletRequest request,
			@PathVariable("gb") String gb, @RequestParam(value = "searchFrom", required = false) String searchFrom,
			@RequestParam(value = "searchTo", required = false) String searchTo,
			@RequestParam(value = "searchTime", required = false) String searchTime,
			@RequestParam(value = "pageNo", required = false) int pageNo,
			@RequestParam(value = "cell", required = false) boolean cell) throws Exception {
		// searchFrom, searchTo, searchTime, plant, tag, plantChar
		try {
			final String QUOT = "\''";
			String reqObj = URLDecoder.decode(
					request.getHeader("x-req-data").replaceAll(URLEncoder.encode("&quot;", "UTF-8"), QUOT), "UTF-8");
			String reqObjAdditional = URLDecoder.decode(
					request.getHeader("x-req-data-additional").replaceAll(URLEncoder.encode("&quot;", "UTF-8"), QUOT),
					"UTF-8");
			Sr01DTO sr01DTO = new Sr01DTO();
			if (reqObj != null && !"".equals(reqObj)) {
				Map<String, Object> unitMap = new ObjectMapper().readValue(reqObj, Map.class);
				sr01DTO.setDataMap(unitMap);
				if (reqObjAdditional != null && !"".equals(reqObjAdditional)) {
					Map<String, Object> addMap = new ObjectMapper().readValue(reqObjAdditional, Map.class);
					sr01DTO.setDataAddMap(addMap);
				}
			} else {
				return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
			}
			Map<String, Object> result = new HashMap<String, Object>();

			sr01DTO.setSearchFrom(searchFrom);
			sr01DTO.setSearchTo(searchTo);
			sr01DTO.setSearchTime(searchTime);
			sr01DTO.setPageNo(pageNo);

			switch (gb) {
			case "01":
				sr01DTO.setSchemaName("SGIOS");
				break;
			case "02":
				sr01DTO.setSchemaName("SGIOS_F");
				break;
			case "03":
				sr01DTO.setSchemaName("SGIOS_F");
				break;
			}
			switch (searchTime) {
			case "min":
				break;
			case "hour":
				result.put("data", sr01Service.selectSr0101HourList(sr01DTO, cell));
				break;
			case "day":
				sr01DTO.setSearchFrom(searchFrom.substring(0, 8));
				sr01DTO.setSearchTo(searchTo.substring(0, 8));
				result.put("data", sr01Service.selectSr0101DayList(sr01DTO, cell));
				break;
			}
			return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
	}
}