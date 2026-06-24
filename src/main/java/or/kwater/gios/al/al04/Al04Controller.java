package or.kwater.gios.al.al04;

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

import or.kwater.gios.al.al04.service.Al04Service;
import or.kwater.gios.al.dto.Al04DTO;

@Controller
@RequestMapping("/al")
public class Al04Controller {
	@Resource(name = "Al04Service")
	private Al04Service al04Service;

	/*******************************************************************************
	 * SMS 수신자 목록 조회
	 * 
	 * @author 정기석
	 * @since 2022-05-11
	 * @serial Al04DTO
	 * @param name
	 *            : 수신자명
	 * @param radGbn
	 *            : 댐,보,중소 선택
	 * @param damlist
	 *            : 리스트
	 * @return SMS 수신자 목록
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "al040100", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectAl04UserSmsList(@RequestParam("name") String name,
			@RequestParam("radGbn") String radGbn, @RequestParam("damlist") String damlist) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Al04DTO al04DTO = new Al04DTO();
		if ("DAM".equals(radGbn)) {
			al04DTO.setSchemaName("SGIOS");
		} else if ("BO".equals(radGbn)) {
			al04DTO.setSchemaName("SGIOS_F");
		} else {
			al04DTO.setSchemaName("SGIOS_F");
		}
		al04DTO.setSearchName(name);
		al04DTO.setSearchRadGbn(radGbn);
		al04DTO.setSearchDamlist(damlist);

		result.put("userSmsList", al04Service.selectAl04UserSmsList(al04DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
	}

}