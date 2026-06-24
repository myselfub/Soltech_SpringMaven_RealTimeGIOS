package or.kwater.gios.tm.tm01to04;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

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

import egovframework.rte.fdl.property.EgovPropertyService;
import or.kwater.gios.common.menu.service.MenuService;
import or.kwater.gios.tm.dto.TmTagListDTO;
import or.kwater.gios.tm.tm01to04.service.Tm01To04Service;
import or.kwater.gios.web.common.dto.GiosMenuDTO;

@Controller
@RequestMapping("/tm")
public class Tm01To04Controller {
	private final String PREFIX = "/tm";

	@Resource(name = "tm01To04Service")
	private Tm01To04Service tm01To04Service;
	@Resource(name = "menuService")
	private MenuService menuService;
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	@RequestMapping(value = PREFIX + "{gbn:[0-9]{2}}0000", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> tm01To04(@PathVariable("gbn") String gbn_code) throws Exception {
		List<GiosMenuDTO> urlList = menuService.selectUrlValid(PREFIX + gbn_code);
		Map<String, Object> result = new HashMap<String, Object>();
		if (urlList == null || urlList.isEmpty()) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.NOT_FOUND);
		}
		List<Object> list = new ArrayList<>();
		Map<String, String> map = new HashMap<>();
		String[] menu_descs = urlList.get(0).getMenu_desc().split("-", 4);
		String menu_lvl = urlList.get(0).getMenu_lvl();
		if ("2".equals(menu_lvl)) {
			menu_descs[0] = menu_descs[0].substring(menu_descs[0].indexOf("lvl") + "lvl".length(),
					menu_descs[0].length());
			for (int i = 0; i < menu_descs.length; i++) {
				menu_descs[i] = menu_descs[i].trim();
			}
			String titlePrefix = propertiesService.getString("titlePrefix");
			map.put("gbnName", titlePrefix + "Trend Manager");
		}

		list.add(map);
		result.put("titleName", list);

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = PREFIX + "{gbn:[0-9]{2}}0000-tags", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectTags(@PathVariable("gbn") String gbn_code) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		TmTagListDTO tmTagListDTO = new TmTagListDTO();

		int gbnCode;
		try {
			gbnCode = Integer.parseInt(gbn_code);
		} catch (NumberFormatException e) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		switch (gbnCode) {
		case 1:
			gbn_code = "09";
			break;
		case 2:
			gbn_code = "04";
			break;
		case 3:
			gbn_code = "06";
			break;
		case 4:
			gbn_code = "01";
			break;
		default:
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		result.put("tagLists", tm01To04Service.selectTm01To04TagList(tmTagListDTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = PREFIX + "{gbn:[0-9]{2}}0000-groups", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectGroup(@PathVariable("gbn") String gbn_code,
			@RequestParam(value = "root", required = false, defaultValue = "") String root,
			@RequestParam(value = "group", required = false, defaultValue = "") String group_name) throws Exception {
		int gbnCode;
		try {
			gbnCode = Integer.parseInt(gbn_code);
		} catch (NumberFormatException e) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		switch (gbnCode) {
		case 1:
			gbn_code = "09";
			break;
		case 2:
			gbn_code = "04";
			break;
		case 3:
			gbn_code = "06";
			break;
		case 4:
			gbn_code = "01";
			break;
		default:
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		Map<String, Object> result = new HashMap<String, Object>();
		TmTagListDTO tmTagListDTO = new TmTagListDTO();
		tmTagListDTO.setRoot(root);
		tmTagListDTO.setGroup_name(group_name);
		/*
		 * if (StringUtils.isEmpty(tmTagListDTO.getRoot()) ||
		 * StringUtils.isEmpty(tmTagListDTO.getGroup_name())) {
		 * result.put("tagGroups",
		 * tm01To04Service.selectTm01To04GroupList(tmTagListDTO)); } else {
		 * result.put("tagGroups",
		 * tm01To04Service.selectTm01To04GroupTag(tmTagListDTO)); }
		 */
		result.put("tagGroups", tm01To04Service.selectTm01To04TagGroup(tmTagListDTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = PREFIX + "{gbn:[0-9]{2}}0000-group-root", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectGrpRoot(@PathVariable("gbn") String gbn_code) throws Exception {
		int gbnCode;
		try {
			gbnCode = Integer.parseInt(gbn_code);
		} catch (NumberFormatException e) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		switch (gbnCode) {
		case 1:
			gbn_code = "09";
			break;
		case 2:
			gbn_code = "04";
			break;
		case 3:
			gbn_code = "06";
			break;
		case 4:
			gbn_code = "01";
			break;
		default:
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		Map<String, Object> result = new HashMap<String, Object>();
		result.put("groups", tm01To04Service.selectTmGrpRoot());

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = PREFIX + "{gbn:[0-9]{2}}0000-group-group", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectGrpGroupTag(@PathVariable("gbn") String gbn_code,
			@RequestParam(value = "root", required = false, defaultValue = "") String root,
			@RequestParam(value = "group", required = false, defaultValue = "") String group_name) throws Exception {
		int gbnCode;
		try {
			gbnCode = Integer.parseInt(gbn_code);
		} catch (NumberFormatException e) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		switch (gbnCode) {
		case 1:
			gbn_code = "09";
			break;
		case 2:
			gbn_code = "04";
			break;
		case 3:
			gbn_code = "06";
			break;
		case 4:
			gbn_code = "01";
			break;
		default:
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		Map<String, Object> result = new HashMap<String, Object>();
		TmTagListDTO tmTagListDTO = new TmTagListDTO();
		tmTagListDTO.setRoot(root);
		tmTagListDTO.setGroup_name(group_name);
		result.put("groupTags", tm01To04Service.selectTmGrpGroupTag(tmTagListDTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@SuppressWarnings("unchecked")
	@RequestMapping(value = PREFIX + "{gbn:[0-9]{2}}0000-group-group", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> upsertGroup(@PathVariable("gbn") String gbn_code,
			@RequestBody HashMap<String, Object> param) throws Exception {
		int gbnCode;
		try {
			gbnCode = Integer.parseInt(gbn_code);
		} catch (NumberFormatException e) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		switch (gbnCode) {
		case 1:
			gbn_code = "09";
			break;
		case 2:
			gbn_code = "04";
			break;
		case 3:
			gbn_code = "06";
			break;
		case 4:
			gbn_code = "01";
			break;
		default:
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		ObjectMapper mapper = new ObjectMapper();
		List<Object> groupTagsList = (List<Object>) param.get("groupTags");
		List<TmTagListDTO> tmTagListDTOList = new ArrayList<TmTagListDTO>();
		for (Object obj : groupTagsList) {
			TmTagListDTO tmTagListDTO = mapper.convertValue(obj, TmTagListDTO.class);
			tmTagListDTOList.add(tmTagListDTO);
		}
		tm01To04Service.upsertTmGrp(tmTagListDTOList);

		return new ResponseEntity<Map<String, Object>>(HttpStatus.CREATED);
	}

	@SuppressWarnings("unchecked")
	@RequestMapping(value = PREFIX + "{gbn:[0-9]{2}}0000-group-group", method = RequestMethod.DELETE)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> deleteGroup(@PathVariable("gbn") String gbn_code,
			@RequestBody HashMap<String, Object> param) throws Exception {
		int gbnCode;
		try {
			gbnCode = Integer.parseInt(gbn_code);
		} catch (NumberFormatException e) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		switch (gbnCode) {
		case 1:
			gbn_code = "09";
			break;
		case 2:
			gbn_code = "04";
			break;
		case 3:
			gbn_code = "06";
			break;
		case 4:
			gbn_code = "01";
			break;
		default:
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		List<Map<String, String>> groups = (List<Map<String, String>>) param.get("groups");
		TmTagListDTO tmTagListDTO = new TmTagListDTO();
		tmTagListDTO.setRoot((String) groups.get(0).get("root"));
		tmTagListDTO.setGroup_name((String) groups.get(0).get("group_name"));
		tmTagListDTO.setSchemaName((String) groups.get(0).get("schemaName"));
		tm01To04Service.deleteTmGrp(tmTagListDTO);

		return new ResponseEntity<Map<String, Object>>(HttpStatus.NO_CONTENT);
	}

	@RequestMapping(value = PREFIX + "{gbn:[0-9]{2}}0000-group-tag", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectGrpTag(@PathVariable("gbn") String gbn_code,
			@RequestParam(value = "type") String type,
			@RequestParam(value = "tag", required = false, defaultValue = "") String tagname,
			@RequestParam(value = "desc", required = false, defaultValue = "") String description) throws Exception {
		int gbnCode;
		try {
			gbnCode = Integer.parseInt(gbn_code);
		} catch (NumberFormatException e) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		switch (gbnCode) {
		case 1:
			gbn_code = "09";
			break;
		case 2:
			gbn_code = "04";
			break;
		case 3:
			gbn_code = "06";
			break;
		case 4:
			gbn_code = "01";
			break;
		default:
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		Map<String, Object> result = new HashMap<String, Object>();
		TmTagListDTO tmTagListDTO = new TmTagListDTO();
		tmTagListDTO.setCondition(type);
		tmTagListDTO.setTagname(tagname);
		tmTagListDTO.setDescription(description);

		result.put("tags", tm01To04Service.selectTmGrpTag(tmTagListDTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}
}