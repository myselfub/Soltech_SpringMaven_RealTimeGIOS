package or.kwater.gios.rt.rt05;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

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

import or.kwater.gios.common.menu.service.MenuService;
import or.kwater.gios.rt.dto.Rt05DTO;
import or.kwater.gios.rt.rt05.service.Rt05Service;
import or.kwater.gios.web.common.dto.GiosMenuDTO;

@Controller
@RequestMapping("/rt")
public class Rt05Controller {
	private final String PREFIX = "/rt";

	@Resource(name = "rt05Service")
	private Rt05Service rt05Service;

	@Resource(name = "menuService")
	private MenuService menuService;

	@RequestMapping(value = PREFIX + "050100", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectRt05Menu(
			@RequestParam(value = "upperMenu", defaultValue = "RT000000") String upperMenu) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		GiosMenuDTO giosMenuDTO = new GiosMenuDTO();
		giosMenuDTO.setMenu_id("RT050100");
		giosMenuDTO.setUpp_menu_id(upperMenu);
		result.put("sbxList", rt05Service.selectRt05MenuNGbnList(giosMenuDTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = PREFIX + "050{customNo:[2-9]{1}}00", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectRt05Data(HttpSession session,
			@PathVariable(value = "customNo") String custom_no) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Rt05DTO rt05DTO = new Rt05DTO();
		String usr_id = (String) session.getAttribute("usr_id");
		if (usr_id == null || "".equals(usr_id)) {
			usr_id = "";
		}
		rt05DTO.setUsr_id(usr_id);
		custom_no = String.valueOf(Integer.parseInt(custom_no) - 1);
		rt05DTO.setCustom_no(custom_no);
		result.put("customList", rt05Service.selectRt05CustomList(rt05DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = PREFIX + "050{customNo:[1-9]{1}}00", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectRt05Save(HttpSession session,
			@PathVariable("customNo") String custom_no, @RequestBody Map<String, List<Object>> param) throws Exception {
		List<Rt05DTO> rt05DTOList = new ArrayList<Rt05DTO>();
		ObjectMapper mapper = new ObjectMapper();
		String usr_id = (String) session.getAttribute("usr_id");
		custom_no = String.valueOf(Integer.parseInt(custom_no) - 1);
		if (Integer.parseInt(custom_no) < 1) {
			custom_no = "";
		}
		for (Object obj : param.get("customList")) {
			Rt05DTO rt05DTO = mapper.convertValue(obj, Rt05DTO.class);
			rt05DTO.setUsr_id(usr_id);
			rt05DTO.setCustom_no(custom_no);
			if (rt05DTO.getCustom_name() != null && "사용자 정의 실시간 감시".equals(rt05DTO.getCustom_name())) {
				rt05DTO.setCustom_name(rt05DTO.getCustom_name() + rt05DTO.getCustom_no());
			} else if (rt05DTO.getCustom_name() == null || "".equals(rt05DTO.getCustom_name())) {
				rt05DTO.setCustom_name("사용자 정의 실시간 감시");
			}
			rt05DTOList.add(rt05DTO);
		}
		if (usr_id == null || "".equals(usr_id)) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.UNAUTHORIZED);
		} else if ("0".equals(rt05DTOList.get(0).getCustom_no())
				&& Integer.valueOf(rt05Service.selectRt05CustomCount(rt05DTOList.get(0)).getCustom_no()) + 1 > 3) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.ACCEPTED);
		}
		rt05Service.deleteInsertRt05(rt05DTOList);

		return new ResponseEntity<Map<String, Object>>(HttpStatus.CREATED);
	}
}