package or.kwater.gios.sy.sy04;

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

import or.kwater.gios.sy.dto.Sy04DTO;
import or.kwater.gios.sy.sy04.service.Sy04Service;

@Controller
@RequestMapping("/sy")
public class Sy04Controller {
	private final String PREFIX = "/sy";

	@Resource(name = "sy04Service")
	private Sy04Service sy04Service;

	/*******************************************************************************
	 * 사이트 통계 유저 목록 조회
	 * 
	 * @author 정기석
	 * @since 2022-12-01
	 * @serial Sy04DTO
	 * @param
	 * @return 유저 목록
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = PREFIX + "040000-userList", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectSy04userList() throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();

		result.put("userList", sy04Service.selectSy04User());

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 사이트 통계 조회
	 * 
	 * @author 정기석
	 * @since 2022-02-25
	 * @serial Sy04DTO
	 * @param searchFrom
	 *            : 시작날짜
	 * @param searchTo
	 *            : 끝날짜
	 * @return 사이트 통계 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = PREFIX + "040000-visitor", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectSy04Visitor(@RequestParam("searchFrom") String from,
			@RequestParam("searchTo") String to, @RequestParam("dateType") String dateType,
			@RequestParam("searchType") String searchType,
			@RequestParam(required = false, value = "searchUser") String searchName) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Sy04DTO sy04DTO = new Sy04DTO();
		sy04DTO.setSearch_From(from);
		sy04DTO.setSearch_To(to);
		sy04DTO.setDate_Type(dateType);
		sy04DTO.setSearch_Type(searchType);
		sy04DTO.setSearch_Name(searchName);

		result.put("visitorList", sy04Service.selectSy04Day(sy04DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);

	}

	@RequestMapping(value = PREFIX + "040000-pageview", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectSy04PageView(@RequestParam("searchFrom") String from,
			@RequestParam("searchTo") String to, @RequestParam("dateType") String dateType,
			@RequestParam("searchType") String searchType,
			@RequestParam(required = false, value = "searchUser") String searchName) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Sy04DTO sy04DTO = new Sy04DTO();
		sy04DTO.setSearch_From(from);
		sy04DTO.setSearch_To(to);
		sy04DTO.setDate_Type(dateType);
		sy04DTO.setSearch_Type(searchType);
		sy04DTO.setSearch_Name(searchName);

		result.put("pageViewList", sy04Service.selectSy04PageView(sy04DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = "/sy040000-device", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectSy04Device(@RequestParam("searchFrom") String from,
			@RequestParam("searchTo") String to, @RequestParam("dateType") String dateType,
			@RequestParam("searchType") String searchType,
			@RequestParam(required = false, value = "searchUser") String searchName) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Sy04DTO sy04DTO = new Sy04DTO();
		sy04DTO.setSearch_From(from);
		sy04DTO.setSearch_To(to);
		sy04DTO.setDate_Type(dateType);
		sy04DTO.setSearch_Type(searchType);
		sy04DTO.setSearch_Name(searchName);

		result.put("deviceList", sy04Service.selectSy04Device(sy04DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = "/sy040000-browser", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectSy04Browser(@RequestParam("searchFrom") String from,
			@RequestParam("searchTo") String to, @RequestParam("dateType") String dateType,
			@RequestParam("searchType") String searchType,
			@RequestParam(required = false, value = "searchUser") String searchName) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Sy04DTO sy04DTO = new Sy04DTO();
		sy04DTO.setSearch_From(from);
		sy04DTO.setSearch_To(to);
		sy04DTO.setDate_Type(dateType);
		sy04DTO.setSearch_Type(searchType);
		sy04DTO.setSearch_Name(searchName);

		result.put("browserList", sy04Service.selectSy04Browser(sy04DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = "/sy040000-data", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectSy04(@RequestParam("searchFrom") String from,
			@RequestParam("searchTo") String to, @RequestParam("dateType") String dateType,
			@RequestParam("searchType") String searchType,
			@RequestParam(required = false, value = "searchUser") String searchName) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Sy04DTO sy04DTO = new Sy04DTO();
		sy04DTO.setSearch_From(from);
		sy04DTO.setSearch_To(to);
		sy04DTO.setDate_Type(dateType);
		sy04DTO.setSearch_Type(searchType);
		sy04DTO.setSearch_Name(searchName);

		result.put("visitorList", sy04Service.selectSy04Day(sy04DTO));
		result.put("pageViewList", sy04Service.selectSy04PageView(sy04DTO));
		result.put("deviceList", sy04Service.selectSy04Device(sy04DTO));
		result.put("browserList", sy04Service.selectSy04Browser(sy04DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

}