package or.kwater.gios.web.common.hdr;

import javax.annotation.Resource;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import or.kwater.gios.web.common.hdr.service.HdrService;

@Controller
public class HdrController {
	@Resource(name = "hdrService")
	private HdrService hdrService;

	@RequestMapping(value = "/req-hdr", produces = "application/json; charset=UTF-8")
	@ResponseBody
	public ResponseEntity<String> requestHdr(@RequestBody String param) throws Exception {
		return new ResponseEntity<String>(hdrService.exec(param), HttpStatus.OK);
	}

	@RequestMapping(value = "/req-hdr-process", produces = "application/json; charset=UTF-8", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<String> requestHdrProcess(@RequestParam("param") String param) throws Exception {
		param = param.replaceAll("&quot;", "\"").toString();
		return new ResponseEntity<String>(hdrService.exec(param), HttpStatus.OK);
	}
}