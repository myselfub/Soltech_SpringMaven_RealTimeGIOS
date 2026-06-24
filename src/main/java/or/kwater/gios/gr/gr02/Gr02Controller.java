package or.kwater.gios.gr.gr02;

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

import or.kwater.gios.gr.dto.Gr0202DTO;
import or.kwater.gios.gr.dto.Gr02DTO;
import or.kwater.gios.gr.gr02.service.Gr02Service;
import or.kwater.gios.web.utils.CommonUtil;

@Controller
@RequestMapping("/gr")
public class Gr02Controller {
	@Resource(name = "gr02Service")
	private Gr02Service gr02Service;

	/*******************************************************************************
	 * 소프트웨어 목록 조회
	 * 
	 * @author 노소라
	 * @since 2022-01-21
	 * @serial Gr02DTO
	 * @param searchGbn
	 *            : 발전구분
	 * @param searchPlant
	 *            : 사업장
	 * @param searchSystem
	 *            : 설치시스템
	 * @param searchName
	 *            : 소프트웨어명
	 * @param searchDateType
	 *            : 조회일자구분
	 * @param searchFrom
	 *            : 조회일자(From)
	 * @param searchTo
	 *            : 조회일자(To)
	 * @return 소프트웨어 목록
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr020100", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getGr02List(
			@RequestParam(value = "searchGbn", required = false) String searchGbn,
			@RequestParam(value = "searchPlant", required = false) String searchPlant,
			@RequestParam(value = "searchSystem", required = false) String searchSystem,
			@RequestParam(value = "searchName", required = false) String searchName,
			@RequestParam(value = "searchDateType", required = false) String searchDateType,
			@RequestParam(value = "searchFrom", required = false) String searchFrom,
			@RequestParam(value = "searchTo", required = false) String searchTo) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Gr02DTO gr02dto = new Gr02DTO();

		gr02dto.setSearchGbn(searchGbn);
		gr02dto.setSearchPlant(searchPlant);
		gr02dto.setSearchSystem(searchSystem);
		gr02dto.setSearchName(searchName);
		gr02dto.setSearchDateType(searchDateType);
		gr02dto.setSearchFromDate(searchFrom);
		gr02dto.setSearchToDate(searchTo);
		gr02dto.setSchemaName("09");

		result.put("swList", gr02Service.getGr02List(gr02dto));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 소프트웨어 상세 조회
	 * 
	 * @author 노소라
	 * @since 2022-01-21
	 * @serial Gr02DTO
	 * @param swId
	 *            : 소프트웨어ID
	 * @return 소프트웨어 상세
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr020100/detail", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getGr02Detail(@RequestParam("swId") String swId) throws Exception {
		Map<String, Object> result = new HashMap<>();
		Gr02DTO gr02dto = new Gr02DTO();

		gr02dto.setSw_id(swId);
		gr02dto.setSchemaName("09");
		result.put("swDetail", gr02Service.getGr02Detail(gr02dto));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 소프트웨어 등록
	 * 
	 * @author 노소라
	 * @since 2022-01-21
	 * @serial Gr02DTO
	 * @param Gr02DTO
	 * @return 소프트웨어 등록
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr020100", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> registGr02(HttpSession session,
			@RequestBody Map<String, Object> registData) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Gr02DTO gr02dto = new Gr02DTO();
		ObjectMapper objMapper = new ObjectMapper();

		gr02dto = objMapper.convertValue(registData.get("swRegist"), Gr02DTO.class);
		gr02dto.setSchemaName("09");

		result = CommonUtil.checkAU(session);
		if ((Boolean) result.get("ok")) {
			gr02Service.registGr02(gr02dto);
			return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
		}

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 소프트웨어 수정
	 * 
	 * @author 노소라
	 * @since 2022-01-21
	 * @serial Gr02DTO
	 * @param Gr02DTO
	 * @return 소프트웨어 수정
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr020100", method = RequestMethod.PUT)
	@ResponseBody
	public ResponseEntity<Object> modifyGr02(@RequestBody Map<String, Object> modifyData) throws Exception {
		Gr02DTO gr02dto = new Gr02DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);

		gr02dto = objMapper.convertValue(modifyData.get("swDetail"), Gr02DTO.class);
		gr02dto.setSchemaName("09");

		gr02Service.modifyGr02(gr02dto);

		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
	}

	/*******************************************************************************
	 * 소프트웨어 삭제
	 * 
	 * @author 정기석
	 * @since 2022-07-19
	 * @serial Gr02DTO
	 * @param Gr02DTO
	 * @return 소프트웨어 삭제
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr020100", method = RequestMethod.DELETE)
	@ResponseBody
	public ResponseEntity<Object> deleteGr02(@RequestBody Map<String, Object> deleteData) throws Exception {
		Gr02DTO gr02dto = new Gr02DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);

		gr02dto = objMapper.convertValue(deleteData.get("swDetail"), Gr02DTO.class);
		gr02dto.setSchemaName("09");

		gr02Service.deleteGr02(gr02dto);

		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
	}

	/*******************************************************************************
	 * 라이센스 키 목록 조회
	 * 
	 * @author 노소라
	 * @since 2022-01-24
	 * @serial Gr0202DTO
	 * @param searchPrjName
	 *            : 프로젝트명
	 * @param searchSvrName
	 *            : 서버명
	 * @param searchFrom
	 *            : 조회시작일자
	 * @param searchTo
	 *            : 조회종료일자
	 * @return 라이센스 키 목록 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr020200", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getGr0202List(
			@RequestParam(value = "searchPrjName", required = false) String searchPrjName,
			@RequestParam(value = "searchSvrName", required = false) String searchSvrName,
			@RequestParam(value = "searchFrom", required = false) String searchFrom,
			@RequestParam(value = "searchTo", required = false) String searchTo) throws Exception {
		Map<String, Object> result = new HashMap<>();
		Gr0202DTO gr0202dto = new Gr0202DTO();

		gr0202dto.setSearchPrjName(searchPrjName);
		gr0202dto.setSearchSvrName(searchSvrName);
		gr0202dto.setSearchFromDate(searchFrom);
		gr0202dto.setSearchToDate(searchTo);
		gr0202dto.setSchemaName("09");

		result.put("lcsKeyList", gr02Service.getGr0202List(gr0202dto));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 라이센스 키 등록
	 * 
	 * @author 노소라
	 * @since 2022-01-25
	 * @serial Gr0202DTO
	 * @param Gr0202DTO
	 * @return 라이센스 키
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr020200", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> registGr0202(HttpSession session,
			@RequestBody Map<String, Object> registData) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Gr0202DTO gr0202dto = new Gr0202DTO();
		ObjectMapper mapper = new ObjectMapper();

		gr0202dto = mapper.convertValue(registData.get("lcsKeyRegist"), Gr0202DTO.class);

		// 2022.01.25 노소라
		// 로그인 기능 확인 후 USR_ID 세션으로 받아서 백단으로 넘기는 부분 추가 필요
		//gr0202dto.setIns_usr("TEST");
		// 2024.02.06 정기석
		gr0202dto.setIns_usr((String) session.getAttribute("usr_id"));
		gr0202dto.setSchemaName("09");

		result = CommonUtil.checkAU(session);
		if ((Boolean) result.get("ok")) {
			gr02Service.registGr0202(gr0202dto);
			return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
		}

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}
}