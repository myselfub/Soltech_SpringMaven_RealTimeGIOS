package or.kwater.gios.mp.mp00;

import java.util.HashMap;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import or.kwater.gios.mp.mp00.service.Mp00Service;

@Controller
@RequestMapping("/mp")
public class Mp00Controller {
	@Resource(name = "mp00Service")
	private Mp00Service mp00Service;

	@RequestMapping(value = "/site-map", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getSiteMap() throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		result.put("siteMapList", mp00Service.selectSiteMapList());

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}
}