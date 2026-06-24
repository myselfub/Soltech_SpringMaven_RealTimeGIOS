package or.kwater.gios.gr.gr06;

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

import or.kwater.gios.gr.dto.Gr06DTO;
import or.kwater.gios.gr.gr06.service.Gr06Service;

@Controller
@RequestMapping("/gr")
public class Gr06Controller {
	@Resource(name = "gr06Service")
	private Gr06Service gr06Service;

	/*******************************************************************************
	 * 계량정보 설비현황 목록 조회
	 * 
	 * @author 노소라
	 * @since 2022-04-12
	 * @serial Gr06DTO
	 * @param searchPerspot
	 *            : 발전원별
	 * @param searchGroup
	 *            : 관리단
	 * @param searchPlant
	 *            : 발전소
	 * @param searchMethod
	 *            : 통신방식
	 * @param searchRegion
	 *            : 지역
	 * @param searchLevel
	 *            : 계기계급
	 * @param searchModel
	 *            : 계량기모델
	 * @param searchDivision
	 *            : 주/비교
	 * @return 계량정보 설비현황 목록 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr060100", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectGr060100List(@RequestParam("searchPerspot") String searchPerspot,
			@RequestParam("searchGroup") String searchGroup, @RequestParam("searchPlant") String searchPlant,
			@RequestParam("searchMethod") String searchMethod, @RequestParam("searchRegion") String searchRegion,
			@RequestParam("searchLevel") String searchLevel, @RequestParam("searchModel") String searchModel,
			@RequestParam("searchDivision") String searchDivision) throws Exception {
		Gr06DTO gr06dto = new Gr06DTO();
		Map<String, Object> result = new HashMap<String, Object>();

		gr06dto.setSearchPerspot(searchPerspot);
		gr06dto.setSearchGroup(searchGroup);
		gr06dto.setSearchPlant(searchPlant);
		gr06dto.setSearchMethod(searchMethod);
		gr06dto.setSearchRegion(searchRegion);
		gr06dto.setSearchLevel(searchLevel);
		gr06dto.setSearchModel(searchModel);
		gr06dto.setSearchDivision(searchDivision);

		result.put("dataList", gr06Service.selectGr060100List(gr06dto));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 모뎀 목록 조회
	 * 
	 * @author 노소라
	 * @since 2022-04-12
	 * @serial Gr06DTO
	 * @param searchPerspot
	 *            : 발전원별
	 * @param searchGroup
	 *            : 관리단
	 * @param searchPlant
	 *            : 발전소
	 * @return 모뎀 목록 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr060200", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectGr060200List(@RequestParam("searchPerspot") String searchPerspot,
			@RequestParam("searchGroup") String searchGroup, @RequestParam("searchPlant") String searchPlant)
			throws Exception {
		Gr06DTO gr06dto = new Gr06DTO();
		Map<String, Object> result = new HashMap<String, Object>();

		gr06dto.setSearchPerspot(searchPerspot);
		gr06dto.setSearchGroup(searchGroup);
		gr06dto.setSearchPlant(searchPlant);

		result.put("dataList", gr06Service.selectGr060200List(gr06dto));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 계량정보 송전 실적
	 * 
	 * @author 노소라
	 * @since 2022-04-13
	 * @serial Gr06DTO
	 * @param searchFromDate
	 *            : 조회시작일자
	 * @param searchToDate
	 *            : 조회종료일자
	 * @param searchMeterId
	 *            : 발전기id
	 * @return 계량정보 송전 실적
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr060300", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectGr060300List(@RequestParam("searchFromDate") String searchFromDate,
			@RequestParam("searchToDate") String searchToDate, @RequestParam("searchMeterId") String searchMeterId,
			@RequestParam("searchType") String searchType) throws Exception {
		Gr06DTO gr06dto = new Gr06DTO();
		Map<String, Object> result = new HashMap<String, Object>();

		gr06dto.setSearchFromDate(searchFromDate);
		gr06dto.setSearchToDate(searchToDate);
		gr06dto.setSearchMeterId(searchMeterId);
		gr06dto.setSearchType(searchType);

		result.put("dataList", gr06Service.selectGr060300List(gr06dto));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 관리단 목록 조회
	 * 
	 * @author 노소라
	 * @since 2022-04-13
	 * @serial Gr06DTO
	 * @param searchPerspot
	 *            : 발전원별
	 * @return 관리단 목록 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr-group-list", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectGroupList(@RequestParam("searchPerspot") String searchPerspot)
			throws Exception {
		Gr06DTO gr06dto = new Gr06DTO();
		Map<String, Object> result = new HashMap<String, Object>();

		gr06dto.setSearchPerspot(searchPerspot);

		result.put("groupList", gr06Service.selectGroupList(gr06dto));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 발전소 목록 조회
	 * 
	 * @author 노소라
	 * @since 2022-04-13
	 * @serial Gr06DTO
	 * @param searchPerspot
	 *            : 발전원별
	 * @param searchGroup
	 *            : 관리단
	 * @return 발전소 목록 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr-plant-list", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectPlantList(@RequestParam("searchPerspot") String searchPerspot,
			@RequestParam("searchGroup") String searchGroup) throws Exception {
		Gr06DTO gr06dto = new Gr06DTO();
		Map<String, Object> result = new HashMap<String, Object>();

		gr06dto.setSearchPerspot(searchPerspot);
		gr06dto.setSearchGroup(searchGroup);

		result.put("plantList", gr06Service.selectPlantList(gr06dto));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 발전기 목록 조회
	 * 
	 * @author 노소라
	 * @since 2022-04-13
	 * @serial Gr06DTO
	 * @param searchPerspot
	 *            : 발전원별
	 * @param searchGroup
	 *            : 관리단
	 * @param searchPlant
	 *            : 발전소
	 * @return 발전기 목록 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr-category-list", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectCategoryList(@RequestParam("searchPerspot") String searchPerspot,
			@RequestParam("searchGroup") String searchGroup, @RequestParam("searchPlant") String searchPlant)
			throws Exception {
		Gr06DTO gr06dto = new Gr06DTO();
		Map<String, Object> result = new HashMap<String, Object>();

		gr06dto.setSearchPerspot(searchPerspot);
		gr06dto.setSearchGroup(searchGroup);
		gr06dto.setSearchPlant(searchPlant);

		result.put("categoryList", gr06Service.selectCategoryList(gr06dto));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}
}