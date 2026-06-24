package or.kwater.gios.ms.ms01to02;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import or.kwater.gios.gr.dto.Gr10DTO;
import or.kwater.gios.gr.gr10.service.Gr10Service;
import or.kwater.gios.rt.rtdb.service.RtDbService;
import or.kwater.gios.web.utils.CommonUtil;

@Controller
@RequestMapping("/ms")
public class Ms01To02Controller {
	private final String PREFIX = "/ms";
	@Resource(name = "rtDbService")
	private RtDbService rtDbService;
	@Resource(name = "gr10Service")
	private Gr10Service gr10Service;

	@RequestMapping(value = PREFIX + "{gbn}0000", method = RequestMethod.GET)
	public ResponseEntity<Map<String, Object>> ms01To020000(@PathVariable("gbn") String gbn, Model model)
			throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		/*
		 * String gbn_code = ENUM_SUFFIX + gbn; if
		 * (!EnumUtils.isValidEnum(Ms01To07Enum.class, (gbn_code))) { return
		 * "redirect:/error"; }
		 */

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = PREFIX + "020000-chart", method = RequestMethod.GET)
	public ResponseEntity<Map<String, Object>> ms020000Chart(@RequestParam MultiValueMap<String, String> params)
			throws Exception {
		List<String> datas = params.get("data");

		Map<String, Object> result = null;
		if (datas != null) {
			result = new HashMap<String, Object>();
			Map<String, Object> innerResult = new HashMap<String, Object>();
			for (String data : datas) {
				if (data.contains("msChart020000_0") || data.contains("mbChart010210_0")) {
					innerResult.put(data, rtDbService.main_query2_3());
				} else if ("msChart020000_1".equals(data) || data.contains("mbChart010210_1")) {
					innerResult.put(data, rtDbService.main_query2_4());
				} else if ("msChart020005_0".equals(data) || data.contains("mbChart010205_0")) {
					innerResult.put(data, rtDbService.main_query4_4());
				}
			}
			result.put("chartData", innerResult);
		}

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = PREFIX + "-gj-record", method = RequestMethod.GET)
	public ResponseEntity<Map<String, Object>> msGjRecord() throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		List<Gr10DTO> gr10DTOList = gr10Service.selectMsGJReport();
		for (Gr10DTO gr10DTO : gr10DTOList) {
			gr10DTO.setContents(CommonUtil.html2specialchars2(gr10DTO.getContents()));
		}
		result.put("gjRecord", gr10DTOList);

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}
}