package or.kwater.gios.gr.gr05;

import java.util.HashMap;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import or.kwater.gios.gr.dto.Gr05DTO;
import or.kwater.gios.gr.gr05.service.Gr05Service;
import or.kwater.gios.web.utils.CommonUtil;

@Controller
@RequestMapping("/gr")
public class Gr05Controller {
	@Resource(name = "gr05Service")
	private Gr05Service gr05Service;

	/*******************************************************************************
	 * 유지보수계획 관리 목록 조회
	 * 
	 * @author 노소라
	 * @since 2022-02-17
	 * @serial Gr04DTO
	 * @param searchFromDt
	 *            : 조회 시작일
	 * @param searchToDt
	 *            : 조회 종료일
	 * @param searchMntnName
	 *            : 유지보수명
	 * @param searchGbnCode
	 *            : 구분코드
	 * @return 유지보수계획 관리 목록 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr050100", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectGr050100MntnList(
			@RequestParam("searchFromDate") String searchFromDate, @RequestParam("searchToDate") String searchToDate,
			@RequestParam("searchMntnName") String searchMntnName, @RequestParam("searchGbnCode") String searchGbnCode)
			throws Exception {

		Gr05DTO gr05dto = new Gr05DTO();
		Map<String, Object> result = new HashMap<String, Object>();

		gr05dto.setSearchFromDate(searchFromDate);
		gr05dto.setSearchToDate(searchToDate);
		gr05dto.setSearchMntnName(searchMntnName);
		gr05dto.setSearchGbnCode(searchGbnCode);
		gr05dto.setSchemaName("09");

		result.put("mntnList", gr05Service.selectGr050100MntnList(gr05dto));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 유지보수계획 관리 상세 조회
	 * 
	 * @author 노소라
	 * @since 2022-02-17
	 * @serial Gr04DTO
	 * @param searchMntnId
	 *            : 유지보수 ID
	 * @param searchGbnCode
	 *            : 구분코드
	 * @return 유지보수계획 관리 상세 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr050101", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectGr050101MntnDetail(
			@RequestParam("searchMntnId") String searchMntnId, @RequestParam("searchGbnCode") String searchGbnCode)
			throws Exception {
		Map<String, Object> result = new HashMap<>();
		Gr05DTO gr05dto = new Gr05DTO();

		gr05dto.setSearchMntnId(searchMntnId);
		gr05dto.setSearchGbnCode(searchGbnCode);
		gr05dto.setSchemaName("09");

		result.put("mntnDetail", gr05Service.selectGr0501010MntnDetail(gr05dto));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 유지보수계획 관리 등록
	 * 
	 * @author 노소라
	 * @since 2022-02-17
	 * @serial Gr04DTO
	 * @param
	 * @return 유지보수계획 관리 등록
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr050101", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> insertGr050101Mntn(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> registData) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Gr05DTO gr05dto = new Gr05DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);

		result = CommonUtil.checkAU(session);
		if ((Boolean) result.get("ok")) {
			gr05dto = objMapper.convertValue(registData.get("mntnDetail"), Gr05DTO.class);
			gr05dto.setSchemaName("09");
			gr05Service.insertGr050101Mntn(gr05dto);

			return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
		}
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 유지보수계획 관리 수정
	 * 
	 * @author 노소라
	 * @since 2022-02-17
	 * @serial Gr04DTO
	 * @param
	 * @return 유지보수계획 관리 수정
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr050101", method = RequestMethod.PUT)
	@ResponseBody
	public ResponseEntity<Object> updateGr050101Mntn(@RequestBody Map<String, Map<String, Object>> updateData)
			throws Exception {
		Gr05DTO gr05dto = new Gr05DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);

		gr05dto = objMapper.convertValue(updateData.get("mntnDetail"), Gr05DTO.class);
		gr05dto.setSchemaName("09");
		gr05Service.updateGr050101Mntn(gr05dto);

		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
	}

	/*******************************************************************************
	 * 유지보수계획 관리 삭제
	 * 
	 * @author 노소라
	 * @since 2022-02-17
	 * @serial Gr04DTO
	 * @param
	 * @return 유지보수계획 관리 삭제
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr050101", method = RequestMethod.DELETE)
	@ResponseBody
	public ResponseEntity<Object> deleteGr050101Mntn(@RequestBody Map<String, Map<String, Object>> deleteData)
			throws Exception {
		Gr05DTO gr05dto = new Gr05DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);

		gr05dto = objMapper.convertValue(deleteData.get("mntnDetail"), Gr05DTO.class);
		gr05dto.setSchemaName("09");
		gr05Service.deleteGr050101Mntn(gr05dto);

		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
	}
}