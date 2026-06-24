package or.kwater.gios.rt.rt01to04;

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
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.json.MappingJackson2JsonView;

import or.kwater.gios.common.menu.service.MenuService;
import or.kwater.gios.rt.rt01to04.service.Rt01To04Service;
import or.kwater.gios.web.common.dto.GiosMenuDTO;

@Controller
@RequestMapping("/rt")
public class Rt01To04Controller {
	private final String PREFIX = "/rt";

	@Resource(name = "rt01To04Service")
	private Rt01To04Service rt01To04Service;

	@Resource(name = "menuService")
	private MenuService menuService;

	@RequestMapping(value = PREFIX + "{gbn:[0-9]{6}}", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> rt01To04(@PathVariable("gbn") String gbn_code) throws Exception {
		List<GiosMenuDTO> urlList = menuService.selectMenuListByUrl(PREFIX + gbn_code);
		if (urlList == null || urlList.isEmpty()) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.NOT_FOUND);
		}

		return new ResponseEntity<Map<String, Object>>(HttpStatus.OK);
	}

	@RequestMapping(value = PREFIX + "{gbn:[0-9]{2}}{plant:[0-9]{2}}00-menu", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectMenu(@PathVariable("gbn") String gbn_code,
			@PathVariable("plant") String plant_code) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		result.put("menuLvl4", rt01To04Service.selectRt01To04MenuList(gbn_code + plant_code));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@Deprecated
	public ModelAndView rt01To04(@PathVariable("gbn") String gbn, ModelAndView modelAndView) throws Exception {
		List<GiosMenuDTO> urlList = menuService.selectMenuListByUrl(PREFIX + gbn);
		if (urlList == null || urlList.isEmpty()) {
			modelAndView.setViewName("redirect:/error");

			return modelAndView;
		} else if (urlList != null && "4".equals(urlList.get(0).getMenu_lvl())) {
			String[] descs = urlList.get(0).getMenu_desc().split("-", 4);
			descs[0] = descs[0].substring(descs[0].indexOf("lvl") + "lvl".length(), descs[0].length());
			for (int i = 0; i < descs.length; i++) {
				descs[i] = descs[i].trim();
			}

			modelAndView = new ModelAndView(new MappingJackson2JsonView());
			List<Object> list = new ArrayList<>();
			Map<String, String> map = new HashMap<>();
			map.put("plantName", descs[descs.length - 1]);
			map.put("gbnName", descs[descs.length - 2]);
			list.add(map);
			modelAndView.addObject("titleName", list);

			return modelAndView;
		}
		String url = urlList.get(0).getUrl();
		if (url.endsWith("00")) {
			url = url.substring(0, url.length() - 2) + "01";
			modelAndView.addObject("initUrl", url);
		}

		String movePage = "/resources/views/ws/common/layout.xml";
		modelAndView.setViewName("gios");
		modelAndView.addObject("xmlSrc", "/resources/views/ws/rt/rt000000.xml");
		modelAndView.addObject("movePage", movePage);
		return modelAndView;
	}
}