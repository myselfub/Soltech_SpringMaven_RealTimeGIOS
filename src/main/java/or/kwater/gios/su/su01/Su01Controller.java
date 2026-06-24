package or.kwater.gios.su.su01;

import java.util.HashMap;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;
import javax.transaction.Transactional;

import org.codehaus.jackson.map.ObjectMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import or.kwater.gios.su.dto.Su01DTO;
import or.kwater.gios.su.su01.service.Su01Service;

@Controller
@RequestMapping("/su")
public class Su01Controller {
	@Resource(name = "su01Service")
	private Su01Service su01Service;

	/*******************************************************************************
	 * 날짜조회
	 * 
	 * @author 정기석
	 * @since 2022-04-29
	 * @serial Su01DTO
	 * @return 현재시간
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/now-time", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectNowTime() throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		result.put("nowTime", su01Service.setNowTime());

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
	}

	/*******************************************************************************
	 * 알람조회
	 * 
	 * @author 정기석
	 * @since 2022-05-02
	 * @serial Su01DTO
	 * @return 알람
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/get-alarm", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getArm(HttpSession session) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Su01DTO su01DTO = new Su01DTO();
		String emp_no = (String) session.getAttribute("emp_no");
		if (emp_no == null) {
			emp_no = "";
		}
		su01DTO.setUpd_usr(emp_no);
		result.put("alarm", su01Service.getArm(su01DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
	}

	/*******************************************************************************
	 * Grid 조회
	 * 
	 * @author 정기석
	 * @since 2022-05-02
	 * @serial Su01DTO
	 * @return Grid
	 * @throws Exception
	 * @version 1.0.0
	 * @return Grid
	 * @contents
	 */
	@RequestMapping(value = "/get-grid-data", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getGrid() throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		result.put("gridData", su01Service.getGridData());

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
	}

	/*******************************************************************************
	 * Chart(Hist) 조회
	 * 
	 * @author 정기석
	 * @since 2022-06-23
	 * @serial Su01DTO
	 * @return Chart
	 * @throws Exception
	 * @version 1.0.0
	 * @return Grid
	 * @contents
	 */
	@RequestMapping(value = "/get-hist-data", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getHist() throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		result.put("histData", su01Service.getHistoryData());

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
	}

	/*******************************************************************************
	 * 알람 설정
	 * 
	 * @author 정기석
	 * @since 2022-05-02
	 * @serial Su01DTO
	 * @return 알람 설정
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/set-alarm", method = RequestMethod.POST)
	@ResponseBody
	@Transactional
	public ResponseEntity<Object> setArm(HttpSession session, @RequestBody Map<String, Map<String, Object>> armData)
			throws Exception {
		ObjectMapper mapper = new ObjectMapper();
		Su01DTO su01DTO = mapper.convertValue(armData.get("armData"), Su01DTO.class);
		String emp_no = (String) session.getAttribute("emp_no");
		if (emp_no == null) {
			emp_no = "";
		}
		su01DTO.setUpd_usr(emp_no);
		su01Service.setArm(su01DTO);

		return new ResponseEntity<Object>(HttpStatus.CREATED);
	}

}