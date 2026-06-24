package or.kwater.gios.gi.gi01to04;

import java.net.URLDecoder;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringEscapeUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import or.kwater.gios.common.menu.service.MenuService;
import or.kwater.gios.gi.dto.GridCustomDTO;
import or.kwater.gios.gi.dto.GridDataDTO;
import or.kwater.gios.gi.gi01to04.service.Gi01To04Service;
import or.kwater.gios.web.common.dto.GiosMenuDTO;
import or.kwater.gios.web.utils.GiReportExcelDownUtil;

@Controller
@RequestMapping("/gi")
public class Gi01To04Controller {
	private final String PREFIX = "/gi";
	@Resource(name = "gi01To04Service")
	private Gi01To04Service gi01To04Service;
	@Resource(name = "menuService")
	private MenuService menuService;
	@Resource(name = "giReportExcelDownUtil")
	private GiReportExcelDownUtil giReportExcelDownUtil;

	/*******************************************************************************
	 * 운영자료 URL 검증
	 * 
	 * @author SoltechSystem 김유빈
	 * @since 2022-02-01
	 * @return Menu
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = PREFIX + "{gbn:[0-9]{2}}{plantNmenu:[0-9]{4}}", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> gi01to04(@PathVariable("gbn") String gbn_code,
			@PathVariable("plantNmenu") String plantNmenu_code) throws Exception {
		Map<String, Object> result = new HashMap<>();
		List<GiosMenuDTO> urlList = menuService.selectMenuListByUrl(PREFIX + gbn_code + plantNmenu_code);
		if (urlList == null || urlList.isEmpty()) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.NOT_FOUND);
		}

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 운영자료 메뉴
	 * 
	 * @author SoltechSystem 김유빈
	 * @since 2022-03-02
	 * @return Menu
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = PREFIX + "{gbnNplant:[0-9]{4}}00-menu", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectMenu(@PathVariable("gbnNplant") String gbnNplant_code)
			throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		result.put("menuLvl4", gi01To04Service
				.selectGi01To04MenuList(PREFIX.toUpperCase().substring(PREFIX.indexOf("/") + 1) + gbnNplant_code));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 운영자료 그리드 헤더
	 * 
	 * @author SoltechSystem 김유빈
	 * @since 2022-03-02
	 * @return Map 그리드뷰 헤더
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = PREFIX
			+ "{gbn:[0-9]{2}}{plant:[0-9]{2}}{menu:[0-9]{2}}-grid-view", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getGridColumnDTO(@PathVariable("gbn") String gbn_code,
			@PathVariable("plant") String plant_code, @PathVariable("menu") String menu_code,
			@RequestParam(value = "ymd", defaultValue = "") String ymd) throws Exception {
		String gbnCode = gi01To04Service
				.selectGi01To04GbnCode(PREFIX.toUpperCase().substring(PREFIX.indexOf("/") + 1) + gbn_code);
		if (StringUtils.isEmpty(gbnCode)) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.NOT_FOUND);
		}
		Map<String, Object> result = new HashMap<String, Object>();

		if (ymd == null || "".equals(ymd)) {
			Date today = new Date();
			SimpleDateFormat ymdFormat = new SimpleDateFormat("yyyyMMdd");
			ymd = ymdFormat.format(today);
		}

		GridCustomDTO gridCustomDTO = new GridCustomDTO();
		gridCustomDTO.setGbn_code(gbnCode);
		gridCustomDTO.setPlant_code(plant_code);
		gridCustomDTO.setMenu_code(menu_code);
		result.put("dataColumnMap", gi01To04Service.selectGi01To04GridColumnList(gridCustomDTO, ymd));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 운영자료 그리드 데이터
	 * 
	 * @author SoltechSystem 김유빈
	 * @since 2022-03-02
	 * @return Map 그리드뷰 데이터
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = PREFIX + "{gbn:[0-9]{2}}{plant:[0-9]{2}}{menu:[0-9]{2}}-data", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectData(@PathVariable("gbn") String gbn_code,
			@PathVariable("plant") String plant_code, @PathVariable("menu") String menu_code,
			@RequestParam(value = "ymd", defaultValue = "") String ymd,
			@RequestParam(value = "searchTo", defaultValue = "") String searchTo) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();

		if (ymd == null || "".equals(ymd)) {
			Date today = new Date();
			SimpleDateFormat ymdFormat = new SimpleDateFormat("yyyyMMdd");
			ymd = ymdFormat.format(today);
		}

		GridDataDTO gridDataDTO = new GridDataDTO();
		gridDataDTO.setSearchDate(ymd);
		if (searchTo != null && !"".equals(searchTo)) {
			gridDataDTO.setSearchFrom(ymd);
			gridDataDTO.setSearchTo(searchTo);
		} else {
			gridDataDTO.setSearchFrom(ymd);
			gridDataDTO.setSearchTo(ymd);
		}

		gridDataDTO.setPrefix(PREFIX.replace("/", "").toUpperCase());
		gridDataDTO.setGbn_code(gbn_code);
		gridDataDTO.setPlant_code(plant_code);
		gridDataDTO.setMenu_code(menu_code);
		result.put("dataMap", gi01To04Service.selectGiData(gridDataDTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 운영자료 엑셀 다운로드
	 * 
	 * @author SoltechSystem 김유빈
	 * @since 2022-06-01
	 * @return 엑셀 다운로드
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = PREFIX + "-excel-download", method = RequestMethod.GET)
	@ResponseBody
	public void excelDownload(HttpServletResponse response, HttpServletRequest request) throws Exception {
		String quot = giReportExcelDownUtil.getQUOT();
		String plantName = URLDecoder.decode(
				request.getHeader("x-plant-name").replaceAll(URLEncoder.encode("&quot;", "UTF-8"), quot), "UTF-8");
		String menuName = URLDecoder.decode(
				request.getHeader("x-menu-name").replaceAll(URLEncoder.encode("&quot;", "UTF-8"), quot), "UTF-8");
		String ymd = URLDecoder
				.decode(request.getHeader("x-ymd").replaceAll(URLEncoder.encode("&quot;", "UTF-8"), quot), "UTF-8");
		String fileName = ymd + "_" + plantName;
		if (menuName != null && !"".equals(menuName.trim()) && !"null".equals(menuName.trim())) {
			fileName += "_" + menuName + "(운영자료)";
		} else {
			fileName += "(운영자료)";
		}
		String tableHtmlCodeListString = StringEscapeUtils.unescapeHtml4(URLDecoder.decode(
				request.getHeader("x-table-html-code-list").replaceAll(URLEncoder.encode("&quot;", "UTF-8"), quot),
				"UTF-8"));
		String tableDataListString = StringEscapeUtils.unescapeHtml4(URLDecoder.decode(
				request.getHeader("x-table-data-list").replaceAll(URLEncoder.encode("&quot;", "UTF-8"), quot),
				"UTF-8"));

		giReportExcelDownUtil.createExcel(request, response, plantName, menuName, ymd, fileName, tableHtmlCodeListString,
				tableDataListString);
	}
}