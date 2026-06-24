package or.kwater.gios.al.al01;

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

import or.kwater.gios.al.al01.service.Al01Service;
import or.kwater.gios.al.dto.Al01DTO;

@Controller
@RequestMapping("/al")
public class Al01Controller {
	private final String PREFIX = "/al";
	@Resource(name = "al01Service")
	private Al01Service al01Service;

	/*******************************************************************************
	 * 최신 알람 조회
	 * 
	 * @author 정기석
	 * @since 2022-06-14
	 * @serial Al01DTO
	 * @return 최신 알람 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = PREFIX + "010000", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectAl01ArmList() throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Al01DTO al01DTO = new Al01DTO();

		result.put("armList", al01Service.selectAl01ArmList(al01DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
	}

	/*******************************************************************************
	 * 최신 알람 조회2
	 * 
	 * @author 정기석
	 * @since 2022-06-14
	 * @serial Al01DTO
	 * @return 최신 알람 조회2
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = PREFIX + "010001", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectAl01ArmList2(@RequestParam("searchFrom") String from,
			@RequestParam("searchTo") String to) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Al01DTO al01DTO = new Al01DTO();
		al01DTO.setSearchFrom(from);
		al01DTO.setSearchTo(to);
		result.put("armList2", al01Service.selectAl01ArmList2(al01DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
	}
}