package or.kwater.gios.mn.mn02;

import java.util.HashMap;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import or.kwater.gios.mn.dto.Mn02DTO;
import or.kwater.gios.mn.mn02.service.Mn02Service;
import or.kwater.gios.web.utils.CommonUtil;

@Controller
@RequestMapping("/mn")
public class Mn02Controller {
	// private final long MAX_BYTE = 3 * 1024 * 1024 * 1024; // 3GB
	@Resource(name = "mn02Service")
	private Mn02Service mn02Service;

	@RequestMapping(value = "/mn020000", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectMn020000List(@RequestParam("searchMenualName") String mn_title,
			@RequestParam("searchCondition") String condition, @RequestParam("searchFromDate") String searchFrom,
			@RequestParam("searchToDate") String searchTo) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Mn02DTO mn02dto = new Mn02DTO();
		if (mn_title != null && !"".equals(mn_title.trim())) {
			mn02dto.setMn_title(mn_title);
			mn02dto.setMn_desc(mn_title);
			mn02dto.setMn_content(mn_title);
		}
		if (condition == null || "".equals(condition.trim())) {
			condition = "1";
		}
		mn02dto.setCondition(condition);
		mn02dto.setSearchFrom(searchFrom);
		mn02dto.setSearchTo(searchTo);
		result.put("menualList", mn02Service.selectMn02List(mn02dto));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = "/mn020100", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectMn020100(@RequestParam("mn_no") int mn_no,
			@RequestParam("mn_version") String mn_version) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Mn02DTO mn02dto = new Mn02DTO();
		if (mn_version == null || "".equals(mn_version.trim())) {
			mn_version = "1";
		}
		mn02dto.setMn_no(mn_no);
		mn02dto.setMn_version(mn_version);
		result.put("selectMenual", mn02Service.selectMn02(mn02dto));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = "/mn020100", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> insertMn02(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> registData,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Mn02DTO mn02DTO = new Mn02DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);
		mn02DTO = objMapper.convertValue(registData.get("menualRegist"), Mn02DTO.class);

		String usr_id = (String) session.getAttribute("usr_id");
		if (usr_id == null) {
			usr_id = "";
		}
		mn02DTO.setUpd_usr_id(usr_id);

		result = CommonUtil.checkAU(session);
		if ((Boolean) result.get("ok")) {
			if (mn02DTO.getMn_no() > 0) {
				String selectUsr = mn02Service.selectMn02(mn02DTO).get(0).getIns_usr_id();
				result = CommonUtil.checkIN(session, selectUsr, "U");

				if ((Boolean) result.get("ok")) {
					result.put("msg", "새 버전이 저장되었습니다.");
					mn02Service.insertNewVersionMn02(mn02DTO);
				}
			} else {
				mn02Service.insertMn02(mn02DTO);

				result.put("reqData", mn02Service.selectMn02NewVersion(mn02DTO));
			}
			return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
		}

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = "/mn020100", method = RequestMethod.PUT)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> updateMn02(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> registData) throws Exception {
		Mn02DTO mn02DTO = new Mn02DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);
		mn02DTO = objMapper.convertValue(registData.get("menualRegist"), Mn02DTO.class);

		String selectUsr = mn02Service.selectMn02(mn02DTO).get(0).getIns_usr_id();
		Map<String, Object> result = CommonUtil.checkIN(session, selectUsr, "U");

		if ((Boolean) result.get("ok")) {
			String usr_id = (String) session.getAttribute("usr_id");
			if (usr_id == null) {
				usr_id = "";
			}
			mn02DTO.setUpd_usr_id(usr_id);

			mn02Service.updateMn02(mn02DTO);
		}

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/mn020000/delete", method = RequestMethod.DELETE)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> deleteMn020000(HttpSession session,
			@RequestBody Map<String, Object> param) throws Exception {
		Mn02DTO mn02DTO = new Mn02DTO();
		Map<String, Object> reqData = (Map<String, Object>) param.get("reqData");
		mn02DTO.setMn_no((int) reqData.get("mn_no"));

		String selectUsr = mn02Service.selectMn02(mn02DTO).get(0).getIns_usr_id();
		Map<String, Object> result = CommonUtil.checkIN(session, selectUsr, "D");

		if ((Boolean) result.get("ok")) {
			mn02Service.deleteMn02(mn02DTO);
		}

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/mn020100/delete", method = RequestMethod.DELETE)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> deleteMn020100(HttpSession session,
			@RequestBody Map<String, Object> param) throws Exception {
		Mn02DTO mn02DTO = new Mn02DTO();
		Map<String, Object> reqData = (Map<String, Object>) param.get("reqData");
		mn02DTO.setMn_no((int) reqData.get("mn_no"));
		mn02DTO.setMn_version((String) reqData.get("mn_version"));

		String selectUsr = mn02Service.selectMn02(mn02DTO).get(0).getIns_usr_id();
		Map<String, Object> result = CommonUtil.checkIN(session, selectUsr, "D");

		if ((Boolean) result.get("ok")) {
			mn02Service.deleteMn02Version(mn02DTO);
		}

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = "/mn020100/version", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectMn020100VersionList(@RequestParam("mn_no") int mn_no)
			throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Mn02DTO mn02DTO = new Mn02DTO();
		mn02DTO.setMn_no(mn_no);
		result.put("versionList", mn02Service.selectMn02VersionList(mn02DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}
}