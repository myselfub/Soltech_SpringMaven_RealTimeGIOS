package or.kwater.gios.su.su07;

import java.util.HashMap;
import java.util.Map;

import javax.annotation.Resource;

import org.codehaus.jackson.map.ObjectMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import or.kwater.gios.su.dto.Su07DTO;
import or.kwater.gios.su.su07.service.Su07Service;

@Controller
@RequestMapping("/su")
public class Su07Controller {
	@Resource(name = "su07Service")
	private Su07Service su07Service;

	/*******************************************************************************
	 * 수문조작 내역 조회
	 * 
	 * @author 정기석
	 * @since 2022-06-29
	 * @serial Su07DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/su070000-damList", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectDamList(@RequestParam("radGbn") String radGbn) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Su07DTO su07DTO = new Su07DTO();
		su07DTO.setRadGbn(radGbn);
		result.put("damList", su07Service.selectDamList(su07DTO));
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 수문조작 내역 조회
	 * 
	 * @author 정기석
	 * @since 2022-06-29
	 * @serial Su07DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/su070000", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> select(@RequestParam("searchFrom") String searchFrom,
			@RequestParam("searchTo") String searchTo, @RequestParam("searchDam") String searchDam,
			@RequestParam("damGbn") String damGbn) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Su07DTO su07DTO = new Su07DTO();
		su07DTO.setSearchFrom(searchFrom);
		su07DTO.setSearchTo(searchTo);
		su07DTO.setSearchDam(searchDam);

		if ("09".equals(damGbn)) { // 9개댐 조회
			result.put("dataList", su07Service.select(su07DTO));
		} else { // 중소규모댐 조회
			result.put("dataList", su07Service.selectSo(su07DTO));
		}
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 수문조작 내역 등록
	 * 
	 * @author 정기석
	 * @since 2022-06-30
	 * @serial Su07DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/su070100-insert", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Object> insertSu07(@RequestBody Map<String, Map<String, Object>> registData)
			throws Exception {
		ObjectMapper mapper = new ObjectMapper();
		Su07DTO su07DTO = mapper.convertValue(registData.get("dataList"), Su07DTO.class);
		su07Service.insert(su07DTO);

		return new ResponseEntity<Object>(HttpStatus.CREATED);
	}
}