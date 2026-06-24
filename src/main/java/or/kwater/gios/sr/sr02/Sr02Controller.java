package or.kwater.gios.sr.sr02;

import java.util.HashMap;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import or.kwater.gios.sr.dto.Sr00DTO;
import or.kwater.gios.sr.dto.Sr02DTO;
import or.kwater.gios.sr.sr02.service.Sr02Service;

@Controller
@RequestMapping("/sr")
public class Sr02Controller {
	@Resource(name = "sr02Service")
	private Sr02Service sr02Service;

	@RequestMapping(value = "/sr020000", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getSr02List(
			@RequestParam(value = "tagType", required = false) String tagType,
			@RequestParam(value = "damList", required = false) String damList,
			@RequestParam(value = "gbnCode", required = false) String gbnCode,
			@RequestParam(value = "tagName", required = false) String tagName,
			@RequestParam(value = "description", required = false) String description,
			@RequestParam(value = "page", required = false) int page) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Sr02DTO sr02dto = new Sr02DTO();
		int start = page * 30 - 29;
		if (start > Integer.MAX_VALUE || start < Integer.MIN_VALUE) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
		if (start < 0) {
			start *= -1;
		}
		int end = page * 30;
		if (end > Integer.MAX_VALUE || end < Integer.MIN_VALUE) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
		if (end < 0) {
			end *= -1;
		}
		int excelDown = 0;

		sr02dto.setDamlist(damList);
		sr02dto.setGbncode(gbnCode);
		sr02dto.setTagname(tagName);
		sr02dto.setDescription(description);
		sr02dto.setStartnum(start);
		sr02dto.setEndnum(end);
		sr02dto.setSchemaName(gbnCode);
		sr02dto.setExcelDown(excelDown);

		switch (tagType) {
		case "AI":
			result.put("tagDataList", sr02Service.getSr02_AI(sr02dto));
			break;
		case "AO":
			result.put("tagDataList", sr02Service.getSr02_AO(sr02dto));
			break;
		case "DI":
			result.put("tagDataList", sr02Service.getSr02_DI(sr02dto));
			break;
		case "DO":
			result.put("tagDataList", sr02Service.getSr02_DO(sr02dto));
			break;
		case "CA":
			result.put("tagDataList", sr02Service.getSr02_CA(sr02dto));
			break;
		}
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 태그 과거이력 전체 조회
	 * 
	 * @author 이종민
	 * @since 2022-07-25
	 * @serial Sr02DTO
	 * @return 과거이력 전체조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */

	@RequestMapping(value = "/sr020000-excelTag", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectSr02TagAllList(
			@RequestParam(value = "tagType", required = false) String tagType,
			@RequestParam(value = "damList", required = false) String damList,
			@RequestParam(value = "gbnCode", required = false) String gbnCode,
			@RequestParam(value = "tagName", required = false) String tagName,
			@RequestParam(value = "description", required = false) String description) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Sr02DTO sr02dto = new Sr02DTO();
		int excelDown = 1;
		sr02dto.setDamlist(damList);
		sr02dto.setGbncode(gbnCode);
		sr02dto.setTagname(tagName);
		sr02dto.setDescription(description);
		sr02dto.setSchemaName(gbnCode);
		sr02dto.setExcelDown(excelDown);
		switch (tagType) {

		case "AI":
			result.put("excelDataList", sr02Service.getSr02_AI(sr02dto));
			break;

		case "AO":
			result.put("excelDataList", sr02Service.getSr02_AO(sr02dto));
			break;

		case "DI":
			result.put("excelDataList", sr02Service.getSr02_DI(sr02dto));
			break;

		case "DO":
			result.put("excelDataList", sr02Service.getSr02_DO(sr02dto));
			break;

		case "CA":
			result.put("excelDataList", sr02Service.getSr02_CA(sr02dto));
			break;
		}
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = "/sr020000-plantList", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getlantList(
			@RequestParam(value = "gbnCode", required = false) String gbnCode) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Sr00DTO sr00dto = new Sr00DTO();
		sr00dto.setGbn_code(gbnCode);
		sr00dto.setSchemaName("09");
		result.put("plantList", sr02Service.selectPlantList(sr00dto));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}
}
