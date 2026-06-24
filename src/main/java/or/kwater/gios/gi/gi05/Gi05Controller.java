package or.kwater.gios.gi.gi05;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang3.StringEscapeUtils;
import org.codehaus.jackson.map.ObjectMapper;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import or.kwater.gios.common.menu.service.MenuService;
import or.kwater.gios.gi.dto.GridCustomDTO;
import or.kwater.gios.gi.gi01to04.service.Gi01To04Service;
import or.kwater.gios.gi.gi05.service.Gi05Service;
import or.kwater.gios.web.common.dto.GiosMenuDTO;
import or.kwater.gios.web.utils.CommonUtil;
import or.kwater.gios.web.utils.MapMergeUtil;

@Controller
@RequestMapping("/gi")
public class Gi05Controller {
	private final String PREFIX = "/gi";
	@Resource(name = "gi05Service")
	private Gi05Service gi05Service;
	@Resource(name = "gi01To04Service")
	private Gi01To04Service gi01To04Service;
	@Resource(name = "menuService")
	private MenuService menuService;
	@Autowired
	private MapMergeUtil mapMergeUtil;

	@RequestMapping(value = PREFIX + "050100", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> gi050100Menu(
			@RequestParam(value = "gbnCode", required = false) String gbn_code,
			@RequestParam(value = "plantCode", required = false) String plant_code,
			@RequestParam(value = "menuCode", required = false) String menu_code,
			@RequestParam(value = "tableCode", required = false) String table_code) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		List<GiosMenuDTO> urlList = menuService.selectMenuListByUrl(PREFIX + "050100");
		if (urlList == null || urlList.isEmpty()) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.NOT_FOUND);
		}

		if (!StringUtils.isEmpty(gbn_code) && !StringUtils.isEmpty(plant_code) && !StringUtils.isEmpty(menu_code)
				&& !StringUtils.isEmpty(table_code)) {
			GridCustomDTO gridCustomDTO = new GridCustomDTO();
			gridCustomDTO.setGbn_code(gbn_code);
			gridCustomDTO.setPlant_code(plant_code);
			gridCustomDTO.setMenu_code(menu_code);
			gridCustomDTO.setTable_code(table_code);
			List<GridCustomDTO> gridCustomDTOList = gi05Service.selectGi05GridColumnList(gridCustomDTO);
			for (GridCustomDTO dto : gridCustomDTOList) {
				dto.setDsp_names(dto.getDsp_names().replace("&lt;br/&gt;", " "));
				dto.setDsp_names(dto.getDsp_names().replace("&lt;", ""));
				dto.setDsp_names(dto.getDsp_names().replace("&gt;", ""));
				dto.setDsp_names(dto.getDsp_names().replace("br/", " "));
			}
			result.put("cbxList", gridCustomDTOList);
		} else {
			if (StringUtils.isEmpty(gbn_code)) {
				gbn_code = "%";
			}
			if (StringUtils.isEmpty(plant_code)) {
				plant_code = "%";
			}
			if (StringUtils.isEmpty(menu_code)) {
				menu_code = "%";
			}
			GridCustomDTO gridCustomDTO = new GridCustomDTO();
			gridCustomDTO.setGbn_code(gbn_code);
			gridCustomDTO.setPlant_code(plant_code);
			gridCustomDTO.setMenu_code(menu_code);
			result.put("sbxList", gi05Service.selectGi05SbxList(gridCustomDTO));
		}

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = PREFIX + "050{customNo:[2-9]{1}}00", method = RequestMethod.GET)
	public ResponseEntity<Map<String, Object>> gi050000CustomColumn(HttpSession session,
			@PathVariable(value = "customNo") String custom_no) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		GridCustomDTO gridCustomDTO = new GridCustomDTO();
		String usr_id = (String) session.getAttribute("usr_id");
		if (usr_id == null || "".equals(usr_id)) {
			usr_id = "";
		}
		gridCustomDTO.setUsr_id(usr_id);
		custom_no = String.valueOf(Integer.parseInt(custom_no) - 1);
		gridCustomDTO.setCustom_no(custom_no);
		result.put("gridColumnList", gi05Service.selectGi05CustomList(gridCustomDTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = PREFIX + "050100-column", method = RequestMethod.GET)
	public ResponseEntity<Map<String, Object>> gi050000Column(@RequestParam(value = "gbnCode") String gbn_code,
			@RequestParam(value = "plantCode") String plant_code, @RequestParam(value = "menuCode") String menu_code,
			@RequestParam(value = "tableCode") String table_code, @RequestParam(value = "columnId") String column_id)
			throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		GridCustomDTO gridCustomDTO = new GridCustomDTO();
		gridCustomDTO.setGbn_code(gbn_code);
		gridCustomDTO.setPlant_code(plant_code);
		gridCustomDTO.setMenu_code(menu_code);
		gridCustomDTO.setTable_code(table_code);
		gridCustomDTO.setColumn_id(column_id.toLowerCase());
		String[] columnIdSplit = column_id.split("_");
		gridCustomDTO.setColumn_srt_x(columnIdSplit[columnIdSplit.length - 1]);
		gridCustomDTO.setColumn_srt_y(columnIdSplit[columnIdSplit.length - 2]);

		result.put("gridColumnList", gi05Service.selectGi05GridColumnSubList(gridCustomDTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@SuppressWarnings("unchecked")
	@RequestMapping(value = PREFIX + "050100-data", method = RequestMethod.GET)
	public ResponseEntity<Map<String, Object>> gi050000Data(HttpServletRequest request,
			@RequestParam(value = "ymd", defaultValue = "") String ymd,
			@RequestParam(value = "searchTo", defaultValue = "") String searchTo) throws Exception {
		final String quot = "\''";
		Map<String, Object> result = new HashMap<String, Object>();
		JSONObject jsonObject = null;

		if (ymd == null || "".equals(ymd)) {
			Date today = new Date();
			SimpleDateFormat ymdFormat = new SimpleDateFormat("yyyyMMdd");
			ymd = ymdFormat.format(today);
		}

		try {
			String columnList = StringEscapeUtils.unescapeHtml4(URLDecoder.decode(
					request.getHeader("x-grid-column-list").replaceAll(URLEncoder.encode("&quot;", "UTF-8"), quot),
					"UTF-8"));
			JSONParser jsonParser = new JSONParser();
			jsonObject = (JSONObject) jsonParser.parse(columnList);
		} catch (ParseException | UnsupportedEncodingException e) {
			System.err.println(this.getClass().getName() + " : JSON Parse Exception");
		}

		Map<String, List<Map<String, String>>> giDataList = new HashMap<String, List<Map<String, String>>>();
		Set<String> jsonGbnKeys = (Set<String>) jsonObject.keySet();
		for (String gbn : jsonGbnKeys) {
			JSONObject jsonPlant = (JSONObject) jsonObject.get(gbn);
			Set<String> jsonPlantKeys = (Set<String>) jsonPlant.keySet();
			for (String plant : jsonPlantKeys) {
				JSONObject jsonMenu = (JSONObject) jsonPlant.get(plant);
				Set<String> jsonMenuKeys = (Set<String>) jsonMenu.keySet();
				for (String menu : jsonMenuKeys) {
					JSONObject jsonTable = (JSONObject) jsonMenu.get(menu);
					Set<String> jsonTableKeys = (Set<String>) jsonTable.keySet();
					for (String table : jsonTableKeys) {
						JSONObject jsonColumn = (JSONObject) jsonTable.get(table);
						Map<String, String> columnMapping = new ObjectMapper().readValue(jsonColumn.toString(),
								Map.class);
						giDataList.put(gbn + "_" + plant + "_" + menu + "_" + table,
								gi05Service.selectGi05Data(PREFIX.replace("/", "").toUpperCase(), ymd, searchTo, gbn,
										plant, menu, table, columnMapping));
					}
				}
			}
		}

		Map<String, String> firstColumn = new HashMap<String, String>();
		firstColumn.put("gi_0_0", "gi_0_0");
		List<Map<String, String>> resultInnerList = gi05Service.selectGi05Data(PREFIX.replace("/", "").toUpperCase(),
				ymd, searchTo, "09", "01", "01", "01", firstColumn);
		if (giDataList != null) {
			for (String key : giDataList.keySet()) {
				if (resultInnerList != null) {
					resultInnerList = mapMergeUtil != null
							? mapMergeUtil.mergeNotEmptyKeysMapList(resultInnerList, giDataList.get(key)) : null;
				}
			}
		}
		result.put("gridColumnData", resultInnerList);

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);

	}

	@RequestMapping(value = PREFIX + "050{customNo:[1-9]{1}}00", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> gi050100Save(HttpSession session,
			@PathVariable(value = "customNo") String custom_no, @RequestBody Map<String, List<Object>> param)
			throws Exception {
		Map<String, Object> result = CommonUtil.checkAU(session);
		if ((Boolean) result.get("ok")) {
			List<GridCustomDTO> gridCustomDTOList = new ArrayList<GridCustomDTO>();
			ObjectMapper mapper = new ObjectMapper();
			String usr_id = (String) session.getAttribute("usr_id");
			custom_no = String.valueOf(Integer.parseInt(custom_no) - 1);
			if (Integer.parseInt(custom_no) < 1) {
				custom_no = "";
			}
			for (Object obj : param.get("gridColumnList")) {
				GridCustomDTO gridCustomDTO = mapper.convertValue(obj, GridCustomDTO.class);
				gridCustomDTO.setUsr_id(usr_id);
				gridCustomDTO.setCustom_no(custom_no);
				if (gridCustomDTO.getCustom_name() != null && "사용자 정의 운영자료".equals(gridCustomDTO.getCustom_name())) {
					gridCustomDTO.setCustom_name(gridCustomDTO.getCustom_name() + gridCustomDTO.getCustom_no());
				} else if (gridCustomDTO.getCustom_name() == null || "".equals(gridCustomDTO.getCustom_name())) {
					gridCustomDTO.setCustom_name("사용자 정의 운영자료" + gridCustomDTO.getCustom_no());
				}
				gridCustomDTOList.add(gridCustomDTO);
			}

			if (usr_id == null || "".equals(usr_id)) {
				return new ResponseEntity<Map<String, Object>>(HttpStatus.UNAUTHORIZED);
			} else if ("".equals(gridCustomDTOList.get(0).getCustom_no())
					&& Integer.valueOf(gi05Service.selectGi05CustomCount(gridCustomDTOList.get(0)).getCustom_no())
							+ 1 > 3) {
				return new ResponseEntity<Map<String, Object>>(HttpStatus.ACCEPTED);
			}
			gi05Service.deleteInsertGi05(gridCustomDTOList);
			result.put("msg", "저장되었습니다.");
			return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
		}
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}
}