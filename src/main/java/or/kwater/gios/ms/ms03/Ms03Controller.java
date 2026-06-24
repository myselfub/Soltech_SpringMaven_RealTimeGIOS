package or.kwater.gios.ms.ms03;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.codehaus.jackson.map.ObjectMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import or.kwater.gios.ms.dto.Ms03DTO;
import or.kwater.gios.ms.dto.Ms03DqtyDTO;
import or.kwater.gios.ms.dto.Ms03RecDTO;
import or.kwater.gios.ms.dto.Ms03RemarkDTO;
import or.kwater.gios.ms.ms03.service.Ms03Service;
import or.kwater.gios.web.utils.StateReportExcelUtil;

@Controller
@RequestMapping("/ms")
public class Ms03Controller {
	@Resource(name = "ms03Service")
	private Ms03Service ms03Service;
	@Resource(name = "stateReportExcelUtil")
	private StateReportExcelUtil stateReportExcelUtil;

	@RequestMapping(value = "/ms030000", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getMs03State(@RequestParam("searchTo") String searchTo,
			@RequestParam("floodFrom") String floodFrom, @RequestParam("floodTo") String floodTo,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Map<String, Object> innerResult = new HashMap<String, Object>();

		Ms03DTO ms03DTO = new Ms03DTO();
		ms03DTO.setFloodFrom(floodFrom);
		ms03DTO.setFloodTo(floodTo);
		ms03DTO.setSearchTo(searchTo);
		List<Ms03DTO> ms03DTOList = ms03Service.selectMs03DataList(ms03DTO);

		Ms03DqtyDTO ms03DqtyDTO = new Ms03DqtyDTO();
		ms03DqtyDTO.setSearchTo(searchTo);
		List<Ms03DqtyDTO> ms03DqtyDTOList = ms03Service.selectMs03DqtyDataList(ms03DqtyDTO);

		Ms03RecDTO ms03RecDTO = new Ms03RecDTO();
		ms03RecDTO.setSearchTo(searchTo);
		List<Ms03RecDTO> ms03RecDTOList = ms03Service.selectMs03RecDataList(ms03RecDTO);

		Ms03RemarkDTO ms03RemarkDTOParam = new Ms03RemarkDTO();
		ms03RemarkDTOParam.setInqire_ym(searchTo.substring(0, 6));
		Ms03RemarkDTO ms03RemarkDTO = ms03Service.selectMs03StateRemark(ms03RemarkDTOParam);

		String filePath = request.getSession().getServletContext().getResource("/").getPath()
				+ "\\resources\\templates\\ms\\State.xlsx";

		innerResult.put("xml", stateReportExcelUtil.convertExcelToHtml(filePath, searchTo, "발전사업총괄현황", ms03DTOList,
				ms03DqtyDTOList, ms03RecDTOList, ms03RemarkDTO, response, false).get(0));
		result.put("stateData", innerResult);

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/***
	 * 엑셀 다운
	 * 
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/ms030000/down", method = RequestMethod.GET)
	@ResponseBody
	public String downMs03State(@RequestParam("searchTo") String searchTo, @RequestParam("floodFrom") String floodFrom,
			@RequestParam("floodTo") String floodTo, @RequestParam("fileName") String fileName,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		Ms03DTO ms03DTO = new Ms03DTO();
		ms03DTO.setFloodFrom(floodFrom);
		ms03DTO.setFloodTo(floodTo);
		ms03DTO.setSearchTo(searchTo);
		List<Ms03DTO> ms03DTOList = ms03Service.selectMs03DataList(ms03DTO);

		Ms03DqtyDTO ms03DqtyDTO = new Ms03DqtyDTO();
		ms03DqtyDTO.setSearchTo(searchTo);
		List<Ms03DqtyDTO> ms03DqtyDTOList = ms03Service.selectMs03DqtyDataList(ms03DqtyDTO);

		Ms03RecDTO ms03RecDTO = new Ms03RecDTO();
		ms03RecDTO.setSearchTo(searchTo);
		List<Ms03RecDTO> ms03RecDTOList = ms03Service.selectMs03RecDataList(ms03RecDTO);

		Ms03RemarkDTO ms03RemarkDTOParam = new Ms03RemarkDTO();
		ms03RemarkDTOParam.setInqire_ym(searchTo.substring(0, 6));
		Ms03RemarkDTO ms03RemarkDTO = ms03Service.selectMs03StateRemark(ms03RemarkDTOParam);

		String filePath = request.getSession().getServletContext().getResource("/").getPath()
				+ "\\resources\\templates\\ms\\State.xlsx";

		return stateReportExcelUtil.convertExcelToHtml(filePath, searchTo, fileName, ms03DTOList, ms03DqtyDTOList,
				ms03RecDTOList, ms03RemarkDTO, response, true).get(0);
	}

	/***
	 * 엑셀 비고란 등록
	 * 
	 * @param remarks
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/ms030000/register", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> registerMs03State(@RequestBody Map<String, Map<String, String>> remarks,
			HttpSession session) throws Exception {
		String usr_id = (String) session.getAttribute("usr_id");
		if (ObjectUtils.isEmpty(usr_id)) {
			return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
		}
		Map<String, Object> result = new HashMap<>();
		ObjectMapper mapper = new ObjectMapper();
		Ms03RemarkDTO ms03RemarkDTO = mapper.convertValue(remarks.get("remarkData"), Ms03RemarkDTO.class);
		ms03RemarkDTO.setInqire_ym(ms03RemarkDTO.getInqire_ym().substring(0, 6));

		LocalDateTime nowDate = LocalDateTime.now();
		String formattedDate = nowDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS"));

		ms03RemarkDTO.setFrst_regist_dt(formattedDate);
		ms03RemarkDTO.setLast_updt_dt(formattedDate);
		ms03RemarkDTO.setFrst_rgstr_id(usr_id);
		ms03RemarkDTO.setLast_updusr_id(usr_id);
		ms03Service.upsertMs03StateRemark(ms03RemarkDTO);

		return new ResponseEntity<>(result, HttpStatus.OK);
	}
}