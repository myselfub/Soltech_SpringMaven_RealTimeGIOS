package or.kwater.gios.common.menu;

import java.util.HashMap;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import egovframework.rte.fdl.property.EgovPropertyService;
import or.kwater.gios.common.menu.service.MenuService;
import or.kwater.gios.web.common.dto.GiosMenuDTO;

@Controller
public class MenuController {
	@Resource(name = "menuService")
	private MenuService menuService;
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/*******************************************************************************
	 * 상단 메뉴 목록 조회
	 * 
	 * @author SoltechSystem 김유빈
	 * @since 2021-12-13
	 * @serial {@link GiosMenuDTO}
	 * @return 상단 메뉴 목록
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/top-menu", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getTopMenu(HttpSession session) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		String roll_code = (String) session.getAttribute("roll_grp_id");
		GiosMenuDTO giosMenuDTO = new GiosMenuDTO();
		if (roll_code == null || "".equals(roll_code)) {
			roll_code = "00";
		}
		giosMenuDTO.setRoll_code(roll_code);
		result.put("menuList", menuService.selectTopMenuList(giosMenuDTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 서브 메뉴 목록 조회
	 * 
	 * @author SoltechSystem 김유빈
	 * @since 2021-12-13
	 * @serial {@link GiosMenuDTO}
	 * @param menuId:
	 *            메뉴 ID
	 * @return 서브 메뉴 목록
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/sub-menu", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getSubMenu(HttpSession session,
			@RequestParam(required = false) String menuId) throws Exception {
		if (menuId == null || "".equals(menuId)) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		Map<String, Object> result = new HashMap<String, Object>();
		GiosMenuDTO giosMenuDTO = new GiosMenuDTO();
		giosMenuDTO.setMenu_id(menuId);
		String usr_id = (String) session.getAttribute("usr_id");
		usr_id = usr_id == null || "".equals(usr_id) ? "" : usr_id;
		giosMenuDTO.setUsr_id(usr_id);

		result.put("subList", menuService.selectSubMenuList(giosMenuDTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 메인 하위 메뉴 목록 조회
	 * 
	 * @author SoltechSystem 김유빈
	 * @since 2021-12-13
	 * @serial {@link GiosMenuDTO}
	 * @param menuId:
	 *            메뉴 ID
	 * @return 메인 하위 메뉴 목록
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/get-first-child-by-menu-id", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getFirstChildByMenuId(@RequestParam("menu_id") String menu_id)
			throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		GiosMenuDTO giosMenuDTO = new GiosMenuDTO();
		giosMenuDTO.setMenu_id(menu_id);
		result.put("firstChildMenu", menuService.selectFirstChildByMenuId(giosMenuDTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 자동로그아웃 시간 조회
	 * 
	 * @author SoltechSystem 정기석
	 * @since 2023-02-20
	 * @return Web 세션만료 Time
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/get-timer", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, String>> getTimer() throws Exception {
		Map<String, String> result = new HashMap<String, String>();
		result.put("Time", propertiesService.getString("sessionOutTimer"));
		return new ResponseEntity<Map<String, String>>(result, HttpStatus.OK);
	}
}