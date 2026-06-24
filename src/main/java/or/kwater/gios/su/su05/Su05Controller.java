package or.kwater.gios.su.su05;

import java.io.File;
import java.util.HashMap;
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

import egovframework.rte.fdl.property.EgovPropertyService;
import or.kwater.gios.su.dto.Su05DTO;
import or.kwater.gios.su.su05.service.Su05Service;
import or.kwater.gios.web.utils.CommonUtil;

@Controller
@RequestMapping("/su")
public class Su05Controller {
	@Resource(name = "su05Service")
	private Su05Service su05Service;
	@Resource(name = "propertiesService")
	private EgovPropertyService propertiesService;

	@RequestMapping(value = "/su050000", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectSu050000List() throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		result.put("scheduleDataList", su05Service.selectSu05DataList());
		result.put("scheduleList", su05Service.selectSu05List());
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = "/su050200", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectSu05Data(@RequestParam("schedule_id") Integer schedule_id)
			throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Su05DTO su05dto = new Su05DTO();
		su05dto.setSchedule_id(schedule_id);
		su05dto.setSchemaName("09");
		result.put("scheduleDetail", su05Service.selectSu05Data(su05dto).get(0));
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = "/su050300", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectSu050300Data(@RequestParam("schedule_id") Integer schedule_id)
			throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Su05DTO su05dto = new Su05DTO();
		su05dto.setSchedule_id(schedule_id);
		su05dto.setSchemaName("09");
		result.put("scheduleDetail", su05Service.selectSu050300Data(su05dto).get(0));
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = "/su050100", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> insertSu05(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> registData) throws Exception {
		Su05DTO su05dto = new Su05DTO();
		su05dto.setSchemaName("09");
		ObjectMapper mapper = new ObjectMapper();
		su05dto = mapper.convertValue(registData.get("scheduleRegist"), Su05DTO.class);

		Map<String, Object> result = CommonUtil.checkAU(session);
		if ((Boolean) result.get("ok")) {
			su05Service.insertSu05(su05dto);
			return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
		} else {
			return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
		}
	}

	@RequestMapping(value = "/su050200", method = RequestMethod.PUT)
	@ResponseBody
	public synchronized ResponseEntity<Object> updateSu05(@RequestBody Map<String, Map<String, Object>> registData)
			throws Exception {
		Su05DTO su05dto = new Su05DTO();
		ObjectMapper mapper = new ObjectMapper();
		su05dto = mapper.convertValue(registData.get("scheduleDetail"), Su05DTO.class);
		su05dto.setSchemaName("09");
		if (su05dto.getFile_name() != "" && su05dto.getFile_name() != null) {
			Su05DTO data = su05Service.selectSu05Data(su05dto).get(0);
			String dirPath = propertiesService.getString("suFilePath");
			if (dirPath == null || "".equals(dirPath)) {
				dirPath = "C:\\websquare_home\\upload\\su\\";
			}
			String fileName = data.getFile_name().replaceAll("\r", "").replaceAll("\n", "").replaceAll("/", "")
					.replace("\\", "").replaceAll("&", "");
			File file = new File(dirPath + fileName);
			su05Service.updateSu05(su05dto);
			if (file != null) {
				synchronized (file) {
					if (file.exists()) {
						file.delete();
					}
				}
			}
		} else {
			su05Service.updateSu05(su05dto);
		}

		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
	}

	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/su050200/delete", method = RequestMethod.DELETE)
	@ResponseBody
	public synchronized ResponseEntity<Map<String, Object>> deleteSu050200(@RequestBody Map<String, Object> param) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Su05DTO su05dto = new Su05DTO();
		Map<String, Object> scheduleDetail = (Map<String, Object>) param.get("scheduleDetail");
		su05dto.setSchedule_id((int) scheduleDetail.get("schedule_id"));
		su05dto.setSchemaName("09");
		Su05DTO data = su05Service.selectSu05Data(su05dto).get(0);
		String dirPath = propertiesService.getString("suFilePath");
		if (dirPath == null || "".equals(dirPath)) {
			dirPath = "C:\\websquare_home\\upload\\su\\";
		}
		String fileName = data.getFile_name();
		if (fileName != null && !"".equals(fileName)) {
			fileName  = data.getFile_name().replaceAll("\r", "").replaceAll("\n", "").replaceAll("/", "")
					.replace("\\", "").replaceAll("&", "");
			File file = new File(dirPath + fileName);
			try {
				if (file != null) {
					synchronized (file) {
						if (file.exists()) {
							file.delete();
						}
					}
				}
			} catch (Exception e) {
				e.printStackTrace();
				result.put("ok", "false");
				result.put("msg", "첨부파일 삭제에 실패하였습니다.");
				return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
			}
		}
		su05Service.deleteSu05(su05dto);
		result.put("ok", true);
		result.put("msg", "일정이 삭제되었습니다.");
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}
}