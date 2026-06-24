package or.kwater.gios.rt.rtdb;

import java.util.HashMap;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import or.kwater.gios.rt.dto.RtDbDTO;
import or.kwater.gios.rt.rtdb.service.RtDbService;

@Controller
@RequestMapping("/rt")
public class RtDbController {
	@Resource(name = "rtDbService")
	private RtDbService rtDbService;

	@RequestMapping(value = "/rt-db-tag", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectDbTag(@RequestBody Map<String, Object> datas) throws Exception {
		Integer gubun = (Integer) datas.get("gubun");

		RtDbDTO rtDbDTO = new RtDbDTO();
		rtDbDTO.setKind("D");
		rtDbDTO.setReg_code("");

		Map<String, Object> result = new HashMap<>();
		switch (gubun) {
		case 1: // 전체발전설비현황
			rtDbDTO.setReg_code((String) datas.get("reg_code")); 
			result.put("Q1", rtDbService.main_query1_1(rtDbDTO));
			result.put("Q2", rtDbService.main_query1_2());
			result.put("Q3", rtDbService.main_query1_3(rtDbDTO));
			result.put("Q4", rtDbService.main_query1_4(rtDbDTO));
			break;
		case 2: // 전체발전운영현황
			rtDbDTO.setKind("");
			rtDbDTO.setReg_code("");
			result.put("Q1", rtDbService.main_query8_1(rtDbDTO));
			result.put("Q2", rtDbService.main_query2_2(rtDbDTO));
			result.put("Q3", rtDbService.main_query1_4(rtDbDTO));
			result.put("Q4", rtDbService.main_query10_1(rtDbDTO));
			result.put("Q5", rtDbService.main_query1_2());
			break;
		case 3: // 대수력 발전현황
			rtDbDTO.setKind("D");
			rtDbDTO.setReg_code("");
			result.put("Q1", rtDbService.main_query8_1(rtDbDTO));
			result.put("Q2", rtDbService.main_query3_2(rtDbDTO));
			result.put("Q3", rtDbService.main_query3_3(rtDbDTO));
			result.put("Q4", rtDbService.main_query1_4(rtDbDTO));
			break;
		case 4:// 보수력 발전현황
			rtDbDTO.setKind("B");
			rtDbDTO.setReg_code("");
			result.put("Q1", rtDbService.main_query8_1(rtDbDTO));
			result.put("Q2", rtDbService.main_query3_2(rtDbDTO));
			result.put("Q3", rtDbService.main_query3_3(rtDbDTO));
			break;
		case 5: // 일반소수력 발전현황
			rtDbDTO.setKind("G");
			rtDbDTO.setReg_code("");
			result.put("Q1", rtDbService.main_query8_1(rtDbDTO));
			result.put("Q2", rtDbService.main_query3_2(rtDbDTO));
			result.put("Q3", rtDbService.main_query3_5(rtDbDTO));
			result.put("Q4", rtDbService.main_query3_4(rtDbDTO));
			break;
		case 6: // 신재생 발전현황
			rtDbDTO.setKind("P");
			rtDbDTO.setReg_code("");
			result.put("Q1", rtDbService.main_query8_1(rtDbDTO));
			result.put("Q2", rtDbService.main_query3_2(rtDbDTO));
			result.put("Q3", rtDbService.main_query3_3(rtDbDTO));
			result.put("Q4", rtDbService.main_query3_4(rtDbDTO));
			break;
		case 7: // 시화조력 발전현황
			rtDbDTO.setKind("T");
			rtDbDTO.setReg_code("");
			result.put("Q1", rtDbService.main_query8_1(rtDbDTO));
			result.put("Q2", rtDbService.main_query3_2(rtDbDTO));
			result.put("Q3", rtDbService.main_query4_1());
			result.put("Q4", rtDbService.main_query4_2());
			result.put("Q5", rtDbService.main_query4_3());
			result.put("Q6", rtDbService.main_query9_1());
			break;
		case 8: // 한강유역
			rtDbDTO.setKind("");
			rtDbDTO.setReg_code("H");
			result.put("Q1", rtDbService.main_query8_1(rtDbDTO)); //2-1 로 통합
			result.put("Q2", rtDbService.main_query8_2(rtDbDTO));
			result.put("Q3", rtDbService.main_query4_2());
			result.put("Q4", rtDbService.main_query4_3());
			result.put("Q5", rtDbService.main_query1_4(rtDbDTO));
			result.put("Q6", rtDbService.main_query10_1(rtDbDTO));
			break;
		case 9: // 금강유역
			rtDbDTO.setKind("");
			rtDbDTO.setReg_code("G");
			result.put("Q1", rtDbService.main_query8_1(rtDbDTO));
			result.put("Q2", rtDbService.main_query8_2(rtDbDTO));
			result.put("Q3", rtDbService.main_query1_4(rtDbDTO));
			result.put("Q4", rtDbService.main_query10_1(rtDbDTO));
			break;
		case 10: // 영섬강유역
			rtDbDTO.setKind("");
			rtDbDTO.setReg_code("Y");
			result.put("Q1", rtDbService.main_query8_1(rtDbDTO));
			result.put("Q2", rtDbService.main_query8_2(rtDbDTO));
			result.put("Q3", rtDbService.main_query1_4(rtDbDTO));
			result.put("Q4", rtDbService.main_query10_1(rtDbDTO));
			break;
		case 11: // 낙동강유역
			rtDbDTO.setReg_code("N");
			rtDbDTO.setKind("");
			result.put("Q1", rtDbService.main_query8_1(rtDbDTO));
			result.put("Q2", rtDbService.main_query8_2(rtDbDTO));
			result.put("Q3", rtDbService.main_query1_4(rtDbDTO));
			result.put("Q4", rtDbService.main_query10_1(rtDbDTO));
			break;
		case 12: // 한강유역 세부 발전현황
			rtDbDTO.setReg_code("H");
			result.put("Q1", rtDbService.main_query9_1());
			result.put("Q2", rtDbService.main_query8_2(rtDbDTO));
			result.put("Q3", rtDbService.main_query4_2());
			result.put("Q4", rtDbService.main_query4_1());
			break;
		case 13: // 금강유역 세부 발전현황
			rtDbDTO.setReg_code("G");
			result.put("Q1", rtDbService.main_query9_1());
			result.put("Q2", rtDbService.main_query8_2(rtDbDTO));
			break;
		case 14: // 영섬강유역 세부 발전현황
			rtDbDTO.setReg_code("Y");
			result.put("Q1", rtDbService.main_query9_1());
			result.put("Q2", rtDbService.main_query8_2(rtDbDTO));
			break;
		case 15: // 낙동강유역 세부 발전현황
			rtDbDTO.setReg_code("N");
			result.put("Q1", rtDbService.main_query9_1());
			result.put("Q2", rtDbService.main_query8_2(rtDbDTO));
			break;
		}

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = "/rt-db-alarm", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectDbAlarm() throws Exception {
		Map<String, Object> result = new HashMap<>();
		result.put("FLAG", rtDbService.rt_db_alarm());

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}
}