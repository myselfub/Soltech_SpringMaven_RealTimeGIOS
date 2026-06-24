package or.kwater.gios.sy.sy03;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import egovframework.rte.fdl.property.EgovPropertyService;
import or.kwater.gios.common.menu.service.MenuService;
import or.kwater.gios.sy.dto.Sy03DTO;
import or.kwater.gios.sy.sy03.service.Sy03Service;
import or.kwater.gios.web.common.dto.GiosMenuDTO;

@Controller
@RequestMapping("/sy")
public class Sy03Controller {
	private final String PREFIX = "/sy";

	@Resource(name = "sy03Service")
	private Sy03Service sy03Service;

	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/*******************************************************************************
	 * 로그 목록 조회
	 * 
	 * @author 정기석
	 * @since 2022-02-25
	 * @serial Sy03DTO
	 * @param searchFrom
	 *            : 시작날짜
	 * @param searchTo
	 *            : 끝날짜
	 * @return 로그 목록 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/sy030000", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectSy03List(@RequestParam("searchFrom") String from,
			@RequestParam("searchTo") String to, @RequestParam("searchId") String id,
			@RequestParam("pageNo") Integer no) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Sy03DTO sy03DTO = new Sy03DTO();
		sy03DTO.setRowPerPage(propertiesService.getInt("rowPerPage25"));
		sy03DTO.setPagePerPage(propertiesService.getInt("pagePerPage"));
		sy03DTO.setSearch_From(from);
		sy03DTO.setSearch_To(to);
		sy03DTO.setSearch_Id(id);
		sy03DTO.setPageNo(no);

		result.put("logList", sy03Service.selectSy03List(sy03DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
	}

	/*******************************************************************************
	 * 로그 목록 엑셀 조회
	 * 
	 * @author 정기석
	 * @since 2022-05-27
	 * @serial Sy03DTO
	 * @param searchFrom
	 *            : 시작날짜
	 * @param searchTo
	 *            : 끝날짜
	 * @return 로그 목록 엑셀 다운
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/syLogExcel", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectSyListAll(@RequestParam("searchFrom") String from,
			@RequestParam("searchTo") String to, @RequestParam("searchId") String id) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Sy03DTO sy03DTO = new Sy03DTO();
		sy03DTO.setSearch_From(from);
		sy03DTO.setSearch_To(to);
		sy03DTO.setSearch_Id(id);

		result.put("logListAll", sy03Service.selectSyListAll(sy03DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
	}

	/*******************************************************************************
	 * 로그 조회 게시물 개수 조회
	 * 
	 * @author 정기석
	 * @since 2022-03-04
	 * @serial Sy03DTO
	 * @param searchFrom
	 *            : 시작날짜
	 * @param searchTo
	 *            : 끝날짜
	 * @return 조회 게시물 개수
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/syCount", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectSyCount(@RequestParam("searchFrom") String from,
			@RequestParam("searchTo") String to, @RequestParam("searchId") String id) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Sy03DTO sy03DTO = new Sy03DTO();
		sy03DTO.setRowPerPage(propertiesService.getInt("rowPerPage25"));
		sy03DTO.setPagePerPage(propertiesService.getInt("pagePerPage"));
		sy03DTO.setSearch_From(from);
		sy03DTO.setSearch_To(to);
		sy03DTO.setSearch_Id(id);

		result.put("paging", sy03Service.selectSyCount(sy03DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
	}

	@Resource(name = "menuService")
	private MenuService menuService;

	@RequestMapping(value = PREFIX + "{gbn:[0-9]{2}}{plantNmenu:[0-9]{4}}", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> gi01to04(@PathVariable("gbn") String gbn_code,
			@PathVariable("plantNmenu") String plantNmenu_code) throws Exception {
		Map<String, Object> result = new HashMap<>();
		List<GiosMenuDTO> urlList = menuService.selectMenuListByUrl(PREFIX + gbn_code + plantNmenu_code);
		if (urlList == null || urlList.isEmpty()) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.NOT_FOUND);
		}
		String[] menu_descs = urlList.get(0).getMenu_desc().split("-", 4);
		menu_descs[0] = menu_descs[0].substring(menu_descs[0].indexOf("lvl") + "lvl".length(), menu_descs[0].length());
		for (int i = 0; i < menu_descs.length; i++) {
			menu_descs[i] = menu_descs[i].trim();
		}

		List<Object> list = new ArrayList<>();
		Map<String, String> map = new HashMap<>();
		String titlePrefix = propertiesService.getString("titlePrefix");
		map.put("gbnName", titlePrefix + menu_descs[menu_descs.length - 2]);
		map.put("plantName", menu_descs[menu_descs.length - 1]);
		list.add(map);
		result.put("titleName", list);

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}
}