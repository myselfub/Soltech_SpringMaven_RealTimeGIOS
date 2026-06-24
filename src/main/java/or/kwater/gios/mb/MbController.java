package or.kwater.gios.mb;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mobile.device.Device;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import or.kwater.gios.common.menu.service.MenuService;
import or.kwater.gios.mb.mb02to03.service.Mb02To03Service;
import or.kwater.gios.mb.mb04.service.Mb04Service;
import or.kwater.gios.web.common.dto.GiosMenuDTO;

@Controller
@RequestMapping("/m")
public class MbController {
	private final String PREFIX = "/mb";
	private final String GI_PREFIX = "/gi";

	@Resource(name = "menuService")
	private MenuService menuService;
	@Resource(name = "mb02To03Service")
	private Mb02To03Service mb02To03Service;
	@Resource(name = "mb04Service")
	private Mb04Service mb04Service;

	/*******************************************************************************
	 * 모바일 URL 확인
	 * 
	 * @author SoltechSystem 김유빈
	 * @since 2022-06-10
	 * @return JSP페이지명
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = PREFIX + "{url:[0-9]{6}}", method = RequestMethod.GET)
	public String mb(Device device, Model model, @PathVariable("url") String url) throws Exception {
		List<GiosMenuDTO> urlList = menuService.selectMenuListByUrl(PREFIX + url);
		if (urlList == null || urlList.isEmpty()) {
			return "redirect:/error";
		}
		String jspPage = "m_gios";
		if (device.isMobile() || device.isTablet()) {
			String viewName = urlList.get(0).getView_name();
			String[] viewNameSplit = viewName.split("/");
			viewName = "./" + viewNameSplit[viewName.split("/").length - 1];
			model.addAttribute("movePage", "/resources/views/ws/mb/mb_layout.xml");
			model.addAttribute("xmlPath", viewName);
			String upperMenu = urlList.get(0).getUpp_menu_id();
			upperMenu = "TOPMENU".equalsIgnoreCase(upperMenu) ? " " : upperMenu;
			model.addAttribute("upperMenu", upperMenu);
		} else {
			jspPage = "redirect:/";
		}
		return jspPage;
	}

	/*******************************************************************************
	 * 모바일 상단 메뉴 목록 조회
	 * 
	 * @author SoltechSystem 김유빈
	 * @since 2022-06-08
	 * @serial {@link GiosMenuDTO}
	 * @return 상단 메뉴 목록
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/top-menu", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getMTopMenu(HttpSession session) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		String roll_code = (String) session.getAttribute("roll_grp_id");
		GiosMenuDTO giosMenuDTO = new GiosMenuDTO();
		if (roll_code == null || "".equals(roll_code)) {
			roll_code = "00";
		}
		giosMenuDTO.setRoll_code(roll_code);
		result.put("menuList", menuService.selectMTopMenuList(giosMenuDTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 모바일 상단 메뉴 목록 조회
	 * 
	 * @author 송한솔
	 * @since 2022-06-09
	 * @serial {@link GiosMenuDTO}
	 * @return 상단 메뉴 목록
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/sub-menu", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getMSubMenu(@RequestParam("menuId") String menuId) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		GiosMenuDTO giosMenuDTO = new GiosMenuDTO();
		giosMenuDTO.setMenu_id(menuId);
		result.put("subList", menuService.selectMSubMenuList(giosMenuDTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * mb02, mb03 메뉴 조회
	 * 
	 * @author SoltechSystem 김유빈
	 * @since 2022-06-11
	 * @return JSP페이지명
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = PREFIX + "0{gbn:[2-3]{1}}{plant:[0-9]{2}}00-menu", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> mb02To03Menu(@PathVariable("gbn") String gbn,
			@PathVariable("plant") String plant) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		GiosMenuDTO giosMenuDTO = new GiosMenuDTO();
		giosMenuDTO.setUpp_menu_id("0" + gbn + plant);
		result.put("menuLvl3", mb02To03Service.selectMb02To03MenuList(giosMenuDTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * mb04 화면 조회
	 * 
	 * @author SoltechSystem 김유빈
	 * @since 2022-06-16
	 * @return JSP페이지명
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = PREFIX + "04{gbn:[0-9]{2}}{plantNmenu:[0-9]{4}}", method = RequestMethod.GET)
	public String mb04(Device device, Model model, @PathVariable("gbn") String gbn_code,
			@PathVariable("plantNmenu") String plantNmenu_code) throws Exception {
		GiosMenuDTO giosMenuDTO = new GiosMenuDTO();
		giosMenuDTO.setMenu_id(PREFIX.toUpperCase().substring(PREFIX.indexOf("/") + 1) + "04");
		giosMenuDTO.setUpp_menu_id(GI_PREFIX + gbn_code + plantNmenu_code);
		giosMenuDTO.setUrl(PREFIX + "04" + gbn_code);
		List<GiosMenuDTO> urlList = mb04Service.selectMb04MenuListByUrl(giosMenuDTO);
		if (urlList == null || urlList.isEmpty() || urlList.get(0).getMenu_id() == null
				|| "".equals(urlList.get(0).getMenu_id())) {
			return "redirect:/error";
		}
		String jspPage = "m_gios";
		if (device.isMobile() || device.isTablet()) {
			String viewName = urlList.get(0).getView_name();
			String[] viewNameSplit = viewName.split("/");
			viewName = "./" + viewNameSplit[viewName.split("/").length - 1];
			model.addAttribute("movePage", "/resources/views/ws/mb/mb_layout.xml");
			model.addAttribute("xmlPath", viewName);
			String upperMenu = urlList.get(0).getUpp_menu_id();
			upperMenu = "TOPMENU".equalsIgnoreCase(upperMenu) ? " " : upperMenu;
			model.addAttribute("upperMenu", upperMenu);
		} else {
			jspPage = "redirect:/";
		}
		return jspPage;
	}

	/*******************************************************************************
	 * mb04 메뉴 조회
	 * 
	 * @author SoltechSystem 김유빈
	 * @since 2022-06-16
	 * @return JSP페이지명
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = PREFIX + "04{gbnNplant:[0-9]{4}}00-menu", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectMenu(@PathVariable("gbnNplant") String gbnNplant_code)
			throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		String gbn = null;
		String plant = null;
		if (gbnNplant_code != null) {
			gbn = gbnNplant_code.substring(0, 2);
			plant = gbnNplant_code.substring(2);
		} else {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		GiosMenuDTO giosMenuDTO = new GiosMenuDTO();
		giosMenuDTO.setMenu_id(PREFIX.toUpperCase().substring(PREFIX.indexOf("/") + 1) + "04");
		giosMenuDTO.setUpp_menu_id(GI_PREFIX.toUpperCase().substring(GI_PREFIX.indexOf("/") + 1) + gbnNplant_code);
		giosMenuDTO.setUrl(PREFIX + "04" + gbn);

		List<GiosMenuDTO> menuList = mb04Service.selectMb04MenuList(giosMenuDTO);
		String mapKey = "menuLvl";
		if ("00".equals(plant)) {
			mapKey += "3";
			for (GiosMenuDTO menu : menuList) {
				if (!"01".equals(gbn)) {
					menu.setUrl(menu.getUrl().substring(0, menu.getUrl().length() - 2) + "01");
				}
			}
		} else {
			mapKey += "4";
		}
		result.put(mapKey, menuList);

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

}