package or.kwater.gios.gr.gr10;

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

import or.kwater.gios.gr.dto.Gr10DTO;
import or.kwater.gios.gr.gr10.service.Gr10Service;
import or.kwater.gios.web.common.dto.GbnCodeDTO;
import or.kwater.gios.web.utils.CommonUtil;

@Controller
@RequestMapping("/gr")
public class Gr10Controller {
	@Resource(name = "gr10Service")
	private Gr10Service gr10Service;

	@RequestMapping(value = "/gr100000-sbx", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectGr100000SbxList(
			@RequestParam(value = "gbn", defaultValue = "", required = false) String gbn_code) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		GbnCodeDTO gbnCodeDTO = new GbnCodeDTO();
		gbnCodeDTO.setGbn_code(gbn_code);
		result.put("gbnCodeList", gr10Service.selectGr100000GbnCodeList(gbnCodeDTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = "/gr100000", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectGr100000(@RequestParam("gbn") String gbn_code,
			@RequestParam("plant") String plant_code_char, @RequestParam("active") String active) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Gr10DTO gr10DTO = new Gr10DTO();
		gr10DTO.setGbn_code(gbn_code);
		gr10DTO.setPlant_code_char(plant_code_char);
		gr10DTO.setActive(active);
		result.put("recordList", gr10Service.selectGr100000(gr10DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = "/gr100000", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> insertGr100000(HttpSession session,
			@RequestBody Map<String, List<Object>> param) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		ObjectMapper mapper = new ObjectMapper();
		String emp_no = (String) session.getAttribute("emp_no");
		Gr10DTO gr10DTO = null;
		for (Object obj : param.get("recordItem")) {
			gr10DTO = mapper.convertValue(obj, Gr10DTO.class);
			gr10DTO.setEmp_no(emp_no);
		}

		result = CommonUtil.checkAU(session);
		if ((Boolean) result.get("ok")) {
			gr10Service.insertGr100000(gr10DTO);

			return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
		}

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = "/gr100000", method = RequestMethod.DELETE)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> deleteGr100000(HttpSession session,
			@RequestBody Map<String, List<Object>> param) throws Exception {
		ObjectMapper mapper = new ObjectMapper();
		String emp_no = (String) session.getAttribute("emp_no");
		Gr10DTO gr10DTO = null;
		for (Object obj : param.get("recordItem")) {
			gr10DTO = mapper.convertValue(obj, Gr10DTO.class);
			gr10DTO.setEmp_no(emp_no);
		}
		gr10Service.deleteGr100000(gr10DTO);

		return new ResponseEntity<Map<String, Object>>(HttpStatus.NO_CONTENT);
	}
}