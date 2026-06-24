package or.kwater.gios.gr.gr01;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import org.codehaus.jackson.map.ObjectMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import or.kwater.gios.gr.dto.Gr01DTO;
import or.kwater.gios.gr.gr01.service.Gr01Service;
import or.kwater.gios.web.utils.CommonUtil;

@Controller
@RequestMapping("/gr")
public class Gr01Controller {
	@Resource(name = "gr01Service")
	private Gr01Service gr01Service;

	/*******************************************************************************
	 * 통신회선 목록 조회
	 * 
	 * @author 노소라
	 * @since 2022-01-13
	 * @serial Gr01DTO
	 * @param searchLine
	 *            : 회선구분
	 * @param searchGbn
	 *            : 발전구분
	 * @param searchPlant
	 *            : 사업장
	 * @return 통신회선 목록 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr010000", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectGr01to010000List(@RequestParam("searchLine") String searchLine,
			@RequestParam("searchGbn") String searchGbn, @RequestParam("searchPlant") String searchPlant)
			throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Gr01DTO gr01DTO = new Gr01DTO();

		gr01DTO.setSearchLine(searchLine);
		gr01DTO.setSearchGbn(searchGbn);
		gr01DTO.setSearchPlant(searchPlant);
		gr01DTO.setSchemaName("09");
		result.put("cmLineDataList", gr01Service.selectGr01to010000List(gr01DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 통신회선 상세 조회
	 * 
	 * @author 노소라
	 * @since 2022-01-18
	 * @serial Gr01DTO
	 * @param lineId
	 *            : 회선ID
	 * @return 통신회선 상세 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr010200", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectGr01to010000(@RequestParam("lineId") Integer lineId)
			throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Gr01DTO gr01dto = new Gr01DTO();
		gr01dto.setLine_id(lineId);
		gr01dto.setSchemaName("09");
		result.put("cmLineDetail", gr01Service.selectGr01to010000(gr01dto).get(0));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 통신회선 등록
	 * 
	 * @author 노소라
	 * @since 2022-01-18
	 * @serial Gr01DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/gr010100", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> insertGr01(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> registData) throws Exception {
		Gr01DTO gr01DTO = new Gr01DTO();
		ObjectMapper mapper = new ObjectMapper();
		gr01DTO = mapper.convertValue(registData.get("cmLineRegist"), Gr01DTO.class);
		gr01DTO.setSchemaName("09");

		Map<String, Object> result = CommonUtil.checkAU(session);
		if ((Boolean) result.get("ok")) {
			gr01Service.insertGr01(gr01DTO);
			return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
		} else {
			return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
		}
	}

	/*******************************************************************************
	 * 통신회선 수정
	 * 
	 * @author 노소라
	 * @since 2022-01-18
	 * @serial Gr01DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/gr010200", method = RequestMethod.PUT)
	@ResponseBody
	public ResponseEntity<Object> updateGr01(@RequestBody Map<String, Map<String, Object>> registData)
			throws Exception {
		Gr01DTO gr01DTO = new Gr01DTO();
		ObjectMapper mapper = new ObjectMapper();
		gr01DTO = mapper.convertValue(registData.get("cmLineDetail"), Gr01DTO.class);
		gr01DTO.setSchemaName("09");
		gr01Service.updateGr01(gr01DTO);

		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
	}

	/*******************************************************************************
	 * 통신회선 체크삭제
	 * 
	 * @author 노소라
	 * @since 2022-01-18
	 * @serial Gr01DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/gr010100", method = RequestMethod.DELETE)
	@ResponseBody
	public ResponseEntity<Object> deleteMultiGr01(@RequestBody HashMap<String, Object> param) throws Exception {
		ObjectMapper mapper = new ObjectMapper();
		List<Object> objList = (List<Object>) param.get("cmLineDataList");
		for (Object obj : objList) {
			Gr01DTO gr01DTO = mapper.convertValue(obj, Gr01DTO.class);
			gr01DTO.setSchemaName("09");
			String chk = gr01DTO.getChk();
			if ("1".equals(chk)) {
				gr01Service.deleteGr01(gr01DTO);
			}
		}

		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
	}

	/*******************************************************************************
	 * 통신회선 삭제
	 * 
	 * @author 노소라
	 * @since 2022-01-18
	 * @serial Gr01DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/gr010200", method = RequestMethod.DELETE)
	@ResponseBody
	public ResponseEntity<Object> deleteGr01(@RequestBody Map<String, Map<String, Object>> registData)
			throws Exception {
		Gr01DTO gr01DTO = new Gr01DTO();
		ObjectMapper mapper = new ObjectMapper();
		gr01DTO = mapper.convertValue(registData.get("cmLineDetail"), Gr01DTO.class);
		gr01DTO.setSchemaName("09");
		gr01Service.deleteGr01(gr01DTO);

		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
	}
}