package or.kwater.gios.sy.sy01;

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

import or.kwater.gios.sy.dto.Sy01DTO;
import or.kwater.gios.sy.sy01.service.Sy01Service;
import or.kwater.gios.web.common.dto.GbnCodeDTO;
import or.kwater.gios.web.utils.CommonUtil;

@Controller
@RequestMapping("/sy")
public class Sy01Controller {
	@Resource(name = "sy01Service")
	private Sy01Service sy01Service;

	/*******************************************************************************
	 * 사용자 목록 조회
	 * 
	 * @author 정기석
	 * @since 2022-02-09
	 * @serial Sy01DTO
	 * @param searchName
	 *            : 사용자명
	 * @param searchId
	 *            : 사용자ID
	 * @param searchWork
	 *            : 근무지
	 * @param searchDel
	 *            : 삭제여부
	 * @param searchArm
	 *            : 지원요청알림여부
	 * @return 사용자 목록 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/sy010000", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectSy01to010000List(@RequestParam("searchName") String name,
			@RequestParam("searchId") String id, @RequestParam("searchDuty") String duty,
			@RequestParam("searchDel") String del, @RequestParam("searchArm") String arm) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		if (name == null || "".equals(name)) {
			name = "%";
		}
		if (id == null || "".equals(id)) {
			id = "%";
		}
		if (duty == null || "".equals(duty)) {
			duty = "%";
		}
		if (del == null || "".equals(del)) {
			del = "%";
		}
		if (arm == null || "".equals(arm)) {
			arm = "%";
		}
		Sy01DTO sy01DTO = new Sy01DTO();
		sy01DTO.setSearchName(name);
		sy01DTO.setSearchId(id);
		sy01DTO.setSearchDuty(duty);
		sy01DTO.setSearchDel(del);
		sy01DTO.setSearchArm(arm);

		result.put("userList", sy01Service.selectSy01to010000List(sy01DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 사용자 목록 조회
	 * 
	 * @author 정기석
	 * @since 2022-02-09
	 * @serial Sy01DTO
	 * @param searchName
	 *            : 사용자명
	 * @param searchId
	 *            : 사용자ID
	 * @param searchWork
	 *            : 근무지
	 * @param searchDel
	 *            : 삭제여부
	 * @param searchArm
	 *            : 지원요청알림여부
	 * @return 사용자 목록 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/sbDuty", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectBoxList() throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		GbnCodeDTO gbncodeDTO = new GbnCodeDTO();
		result.put("sbList", sy01Service.selectBoxList(gbncodeDTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 사용자 등록
	 * 
	 * @author 정기석
	 * @since 2022-02-11
	 * @serial Sy01DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/sy010100", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> insertSy01(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> registData) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		ObjectMapper mapper = new ObjectMapper();
		Sy01DTO sy01DTO = mapper.convertValue(registData.get("userRegist"), Sy01DTO.class);

		String pw = sy01DTO.getUsr_pw();

		if (!"".equals(pw) && pw.matches("^(?=.*?[#?!@$%^&*-]).{9,}$")) {
			result = CommonUtil.checkAU(session);
			if ((Boolean) result.get("ok")) {
				sy01DTO.setUsr_pw(CommonUtil.getSHA512(sy01DTO.getUsr_pw()));
				sy01Service.insertSy01(sy01DTO);
				return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
			}
		} else {
			result.put("ok", false);
			result.put("msg", "비밀번호 형식이 올바르지 않습니다.");
			return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
		}

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 사용자정보 체크 삭제
	 * 
	 * @author 정기석
	 * @since 2022-02-15
	 * @serial Sy01DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/syChkDelete", method = RequestMethod.DELETE)
	@ResponseBody
	public ResponseEntity<Object> deleteSy01(@RequestBody HashMap<String, Object> param) throws Exception {
		ObjectMapper mapper = new ObjectMapper();
		List<Object> objList = (List<Object>) param.get("userList");
		for (Object obj : objList) {
			Sy01DTO sy01DTO = mapper.convertValue(obj, Sy01DTO.class);
			String chk = sy01DTO.getChk();
			if ("1".equals(chk)) {
				sy01Service.deleteSy01(sy01DTO);
			}
		}

		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
	}

	/*******************************************************************************
	 * 사용자정보 수정
	 * 
	 * @author 정기석
	 * @since 2022-02-14
	 * @serial Sy01DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/sy010200", method = RequestMethod.PUT)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> updateSy01(@RequestBody Map<String, Map<String, Object>> param) throws Exception {
		ObjectMapper mapper = new ObjectMapper();
		Map<String, Object> result = new HashMap<String, Object>();
		Sy01DTO sy01DTO = mapper.convertValue(param.get("lineDetail"), Sy01DTO.class);

		String pw = sy01DTO.getUsr_pw();

		if (!"".equals(pw) && pw.matches("^(?=.*?[#?!@$%^&*-]).{9,}$")) {
			sy01DTO.setUsr_pw(CommonUtil.getSHA512(sy01DTO.getUsr_pw()));
			sy01Service.updateSy01(sy01DTO);
			result.put("ok", true);
			result.put("msg", "수정되었습니다.");
		} else {
			result.put("ok", false);
			result.put("msg", "비밀번호 형식이 올바르지 않습니다.");
		}
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 로그인 -> 사용자 90일 경과 패스워드 변경
	 * 
	 * @author 정기석
	 * @since 2023-05-10
	 * @serial Sy01DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/sy010290", method = RequestMethod.PUT)
	@ResponseBody
	public ResponseEntity<Object> updateSyPw(@RequestBody Map<String, Map<String, Object>> param) throws Exception {
		ObjectMapper mapper = new ObjectMapper();
		Sy01DTO sy01DTO = mapper.convertValue(param.get("updatePass"), Sy01DTO.class);

		sy01DTO.setUsr_pw(CommonUtil.getSHA512(sy01DTO.getUsr_pw()));
		sy01Service.updateSyPw(sy01DTO);

		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
	}

	/*******************************************************************************
	 * 사용자정보 삭제
	 * 
	 * @author 정기석
	 * @since 2022-02-15
	 * @serial Sy01DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/sy010201", method = RequestMethod.DELETE)
	@ResponseBody
	public ResponseEntity<Object> deleteSy01(@RequestBody Map<String, Map<String, Object>> param) throws Exception {
		ObjectMapper mapper = new ObjectMapper();
		Sy01DTO sy01DTO = mapper.convertValue(param.get("lineDetail"), Sy01DTO.class);
		sy01Service.deleteSy01(sy01DTO);

		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
	}

	/*******************************************************************************
	 * 사용자아이디 중복 확인
	 * 
	 * @author 김유빈
	 * @since 2022-10-14
	 * @serial Sy01DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/sy01-dupl-check", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Object> checkDuplicateSy01(@RequestParam("usrId") String usr_id) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Sy01DTO sy01DTO = new Sy01DTO();
		sy01DTO.setEmp_no(usr_id);
		int count = sy01Service.checkDuplicateSy01(sy01DTO);
		result.put("idCheck", count);

		return new ResponseEntity<Object>(result, HttpStatus.OK);
	}
}