package or.kwater.gios.ts.ts01to07;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang3.StringUtils;
import org.codehaus.jackson.map.ObjectMapper;
import org.json.JSONObject;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import egovframework.rte.fdl.property.EgovPropertyService;
import or.kwater.gios.ts.dto.TsAlarmDTO;
import or.kwater.gios.ts.dto.TsGiosMntnDTO;
import or.kwater.gios.ts.dto.TsMemoDTO;
import or.kwater.gios.ts.dto.TsWorkBoardDTO;
import or.kwater.gios.ts.dto.TsWorkChgHistoryDTO;
import or.kwater.gios.ts.dto.TsWorkSetDTO;
import or.kwater.gios.ts.ts01to07.service.Ts01To07Service;
import or.kwater.gios.web.utils.CommonUtil;
import or.kwater.gios.web.utils.TsReportExcelDownUtils;

@Controller
@RequestMapping("/ts")
public class Ts01To07Controller {
	private final String PREFIX = "/ts";
	private final Map<String, Map<String, Object>> downloadMap = new HashMap<String, Map<String, Object>>();
	@Resource(name = "ts01To07Service")
	private Ts01To07Service ts01To07Service;
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/*******************************************************************************
	 * 인수인계 일지 타이틀
	 * 
	 * @author SoltechSystem 김유빈
	 * @since 2021-12-20
	 * @param gbn:
	 *            업무구분
	 * @return 인수인계 일지 타이틀명
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = PREFIX + "{gbn}0000", method = RequestMethod.GET)
	public ResponseEntity<Map<String, Object>> ts01To070000(@PathVariable("gbn") String gbn_code) throws Exception {
		Map<String, Object> result = new HashMap<>();
		String areaCode = ts01To07Service.selectTs01To07AreaCode(gbn_code);
		if (StringUtils.isEmpty(areaCode)) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.NOT_FOUND);
		}
		List<Object> list = new ArrayList<>();
		Map<String, String> map = new HashMap<>();
		String titlePrefix = propertiesService.getString("titlePrefix");
		map.put("title", titlePrefix + ts01To07Service.selectTs01To07Title(gbn_code));
		list.add(map);
		result.put("titleName", list);

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = PREFIX + "{gbn}0000-member", method = RequestMethod.GET)
	public ResponseEntity<Map<String, Object>> ts000000WorkGrpMember(HttpSession session,
			@PathVariable("gbn") String gbn_code, @RequestParam("work_grp_id") String work_grp_id) throws Exception {
		String areaCode = ts01To07Service.selectTs01To07AreaCode(gbn_code);
		if (StringUtils.isEmpty(areaCode)) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}

		TsMemoDTO tsMemoDTO = new TsMemoDTO();
		String usr_id = (String) session.getAttribute("usr_id");
		tsMemoDTO.setMemo_user(usr_id);
		tsMemoDTO.setSchemaName("09");

		Map<String, Object> result = new HashMap<String, Object>();
		result.put("memoList", ts01To07Service.selectMemoList(tsMemoDTO));
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 인수인계 일지 조회
	 * 
	 * @author SoltechSystem 김유빈
	 * @since 2021-12-20
	 * @serial {@link TsWorkChgHistoryDTO}
	 * @param gbn:
	 *            업무구분
	 * @param ymd:
	 *            작성년월일
	 * @return 인수인계 일지 목록
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = PREFIX + "{gbn}0000-history", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getTs01To070000(@PathVariable("gbn") String gbn_code,
			@RequestParam(defaultValue = "") String ymd) throws Exception {
		String areaCode = ts01To07Service.selectTs01To07AreaCode(gbn_code);
		if (StringUtils.isEmpty(areaCode)) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}

		TsWorkChgHistoryDTO tsWorkChgHistoryDTO = new TsWorkChgHistoryDTO();
		tsWorkChgHistoryDTO.setPart_gbn(areaCode);
		tsWorkChgHistoryDTO.setIns_ymd(ymd);
		tsWorkChgHistoryDTO.setSchemaName("09");
		Map<String, Object> result = new HashMap<String, Object>();
		result.put("historyList", ts01To07Service.selectTs01To07History(tsWorkChgHistoryDTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 인수인계 일지 작성
	 * 
	 * @author SoltechSystem 김유빈
	 * @since 2021-12-20
	 * @serial {@link TsWorkChgHistoryDTO}
	 * @param gbn:
	 *            업무구분
	 * @param tsWorkChgHistoryDTO:
	 *            작성년월일, 근무조그룹ID, 교대구분 등
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = PREFIX + "{gbn}0000-history", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> insertTs01To070000(@PathVariable("gbn") String gbn_code,
			@RequestBody Map<String, Map<String, Object>> registData) throws Exception {
		String areaCode = ts01To07Service.selectTs01To07AreaCode(gbn_code);
		if (StringUtils.isEmpty(areaCode)) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}

		TsWorkChgHistoryDTO tsWorkChgHistoryDTO = new TsWorkChgHistoryDTO();
		ObjectMapper mapper = new ObjectMapper();
		tsWorkChgHistoryDTO = mapper.convertValue(registData.get("historyList"), TsWorkChgHistoryDTO.class);

		if (tsWorkChgHistoryDTO.getIns_date() == null) {
			tsWorkChgHistoryDTO.setIns_date(new Date());
		}
		tsWorkChgHistoryDTO.setPart_gbn(areaCode);
		tsWorkChgHistoryDTO.setSchemaName("09");
		ts01To07Service.upsertTs01To07History(tsWorkChgHistoryDTO);

		int resultNum = ts01To07Service.upsertTs01To07History(tsWorkChgHistoryDTO);
		if (resultNum == 0) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}

		return new ResponseEntity<Map<String, Object>>(HttpStatus.CREATED);
	}

	/*******************************************************************************
	 * 운영자 알림판 조회
	 * 
	 * @author SoltechSystem 김유빈
	 * @since 2021-12-20
	 * @serial {@link TsWorkBoardDTO}
	 * @param ymd:
	 *            작성년월일
	 * @return 운영자 알림판 목록
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = PREFIX + "01to070000-board", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getTs01To070000Board(@RequestParam(defaultValue = "") String ymd)
			throws Exception {
		TsWorkBoardDTO tsWorkBoardDTO = new TsWorkBoardDTO();
		tsWorkBoardDTO.setIns_ymd(ymd);
		tsWorkBoardDTO.setSchemaName("09");
		Map<String, Object> result = new HashMap<String, Object>();
		result.put("boardList", ts01To07Service.selectTs01To07Board(tsWorkBoardDTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 운영자 알림판 작성
	 * 
	 * @author SoltechSystem 김유빈
	 * @since 2021-12-20
	 * @serial {@link TsWorkBoardDTO}
	 * @param tsWorkBoardDTO:
	 *            작성년월일, 대수력, 소수력 및 수문 등
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = PREFIX + "01to070000-board", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> insertTs01To070000Board(
			@RequestBody Map<String, Map<String, Object>> registData) throws Exception {
		TsWorkBoardDTO tsWorkBoardDTO = new TsWorkBoardDTO();
		ObjectMapper mapper = new ObjectMapper();
		tsWorkBoardDTO = mapper.convertValue(registData.get("boardRegist"), TsWorkBoardDTO.class);
		tsWorkBoardDTO.setSchemaName("09");
		int resultNum = ts01To07Service.upsertTs01To07Board(tsWorkBoardDTO);
		if (resultNum == 0) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}

		return new ResponseEntity<Map<String, Object>>(HttpStatus.CREATED);
	}

	/*******************************************************************************
	 * 유지보수 계획 조회
	 * 
	 * @author SoltechSystem 김유빈
	 * @since 2021-12-20
	 * @serial {@link TsGiosMntnDTO}
	 * @param gbn:
	 *            업무구분
	 * @param ymd:
	 *            작성년월일
	 * @return 유지보수 계획 목록
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = PREFIX + "{gbn}0000-mntn", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getTs01To070000Mntn(@PathVariable("gbn") String gbn_code,
			@RequestParam(defaultValue = "") String ymd) throws Exception {
		String areaCode = ts01To07Service.selectTs01To07AreaCode(gbn_code);
		if (StringUtils.isEmpty(areaCode)) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}

		TsGiosMntnDTO tsGiosMntnDTO = new TsGiosMntnDTO();
		tsGiosMntnDTO.setPart_gbn(areaCode);
		tsGiosMntnDTO.setFr_ymd(ymd);
		tsGiosMntnDTO.setSchemaName("09");
		Map<String, Object> result = new HashMap<String, Object>();
		result.put("mntnList", ts01To07Service.selectTs01To07Mntn(tsGiosMntnDTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 유지보수 계획 작성
	 * 
	 * @author SoltechSystem 김유빈
	 * @since 2021-12-20
	 * @serial {@link TsGiosMntnDTO}
	 * @param gbn:
	 *            작성년월일
	 * @param tsGiosMntnDTO:
	 *            유지보수명, 유지보수내용, 시작일 등
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = PREFIX + "{gbn}0000-mntn", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> insertTs01To070000Mntn(@PathVariable("gbn") String gbn_code,
			@RequestBody TsGiosMntnDTO tsGiosMntnDTO) throws Exception {
		String areaCode = ts01To07Service.selectTs01To07AreaCode(gbn_code);
		if (StringUtils.isEmpty(areaCode)) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}

		tsGiosMntnDTO.setPart_gbn(areaCode);
		tsGiosMntnDTO.setSchemaName("09");
		if (tsGiosMntnDTO.getIns_date() == null) {
			tsGiosMntnDTO.setIns_date(new Date());
		}

		int resultNum = ts01To07Service.upsertTs01To07Mntn(tsGiosMntnDTO);
		if (resultNum == 0) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}

		return new ResponseEntity<Map<String, Object>>(HttpStatus.CREATED);
	}

	/*******************************************************************************
	 * 유지보수 계획 수정
	 * 
	 * @author SoltechSystem 김유빈
	 * @since 2021-12-20
	 * @serial {@link TsGiosMntnDTO}
	 * @param gbn:
	 *            작성년월일
	 * @param tsGiosMntnDTO:
	 *            유지보수명, 유지보수내용, 시작일 등
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = PREFIX + "{gbn}0000-mntn", method = RequestMethod.PUT)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> updateTs01To070000Mmntn(@PathVariable("gbn") String gbn_code,
			@RequestBody TsGiosMntnDTO tsGiosMntnDTO) throws Exception {
		String areaCode = ts01To07Service.selectTs01To07AreaCode(gbn_code);
		if (StringUtils.isEmpty(areaCode)) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}

		tsGiosMntnDTO.setPart_gbn(areaCode);
		tsGiosMntnDTO.setSchemaName("09");
		if (tsGiosMntnDTO.getUpd_date() == null) {
			tsGiosMntnDTO.setUpd_date(new Date());
		}

		int resultNum = ts01To07Service.upsertTs01To07Mntn(tsGiosMntnDTO);
		if (resultNum == 0) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}

		return new ResponseEntity<Map<String, Object>>(HttpStatus.NO_CONTENT);
	}

	@RequestMapping(value = PREFIX + "{gbn}0000-memo", method = RequestMethod.GET)
	public ResponseEntity<Map<String, Object>> ts010000Memolist(@PathVariable("gbn") String gbn_code, Model model,
			@RequestParam("usr_id") String usr_id) throws Exception {
		String areaCode = ts01To07Service.selectTs01To07AreaCode(gbn_code);
		if (StringUtils.isEmpty(areaCode)) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}

		TsMemoDTO tsMemoDTO = new TsMemoDTO();
		tsMemoDTO.setMemo_user(usr_id);
		tsMemoDTO.setSchemaName("09");
		Map<String, Object> result = new HashMap<String, Object>();
		result.put("memoList", ts01To07Service.selectMemoList(tsMemoDTO));
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = PREFIX + "{gbn}0000-memodetail", method = RequestMethod.GET)
	public ResponseEntity<Map<String, Object>> ts010000MemoDetail(@PathVariable("gbn") String gbn_code, Model model,
			@RequestParam(defaultValue = "memo_id") String memo_id, @RequestParam("memo_user") String memo_user)
			throws Exception {
		String areaCode = ts01To07Service.selectTs01To07AreaCode(gbn_code);
		if (StringUtils.isEmpty(areaCode)) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}

		TsMemoDTO tsMemoDTO = new TsMemoDTO();
		tsMemoDTO.setMemo_user(memo_user);
		tsMemoDTO.setSchemaName("09");
		tsMemoDTO.setMemo_id(memo_id);
		Map<String, Object> result = new HashMap<String, Object>();
		result.put("memoDetail", ts01To07Service.selectMemoDetail(tsMemoDTO));
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = PREFIX + "{gbn}0000-memo", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> insertTs010000Memo(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> registData) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		TsMemoDTO tsMemoDTO = new TsMemoDTO();
		ObjectMapper mapper = new ObjectMapper();
		tsMemoDTO = mapper.convertValue(registData.get("memoRegist"), TsMemoDTO.class);
		tsMemoDTO.setSchemaName("09");

		// 메모가 다건으로 저장되는 로직.. 처리 보류
		//result = CommonUtil.checkAU(session);
		//if ((Boolean) result.get("ok")) {
			tsMemoDTO.setMemo_id(ts01To07Service.selectMemoId().getMemo_id());

			// tsMemoDTO.setMemo_groupmember(ts01To07Service.selectTsMember());
			if (tsMemoDTO.getIns_date() == null) {
				tsMemoDTO.setIns_date(new Date());
			}
			int resultNum = ts01To07Service.insertMemo(tsMemoDTO);
			if (resultNum == 0) {
				result.put("ok", false);
				result.put("msg", "오류가 발생했습니다.");
				return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
			}

			return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
		//}

		//return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = PREFIX + "{gbn}0000-memo", method = RequestMethod.PUT)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> updateTs010000Memo(
			@RequestBody Map<String, Map<String, Object>> registData) throws Exception {
		TsMemoDTO tsMemoDTO = new TsMemoDTO();
		ObjectMapper mapper = new ObjectMapper();
		tsMemoDTO = mapper.convertValue(registData.get("memoDetail"), TsMemoDTO.class);

		if (tsMemoDTO.getUpd_date() == null) {
			tsMemoDTO.setUpd_date(new Date());
		}
		int resultNum = ts01To07Service.updateMemo(tsMemoDTO);
		if (resultNum == 0) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}

		return new ResponseEntity<Map<String, Object>>(HttpStatus.CREATED);
	}

	@RequestMapping(value = PREFIX + "{gbn}0000-workgroupmember", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> ts010000WorkGroupMember(@PathVariable("gbn") String gbn_code,
			@RequestParam(required = false, value = "work_grp_id") String work_grp_id) throws Exception {
		String areaCode = ts01To07Service.selectTs01To07AreaCode(gbn_code);
		if (StringUtils.isEmpty(areaCode)) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		TsMemoDTO tsMemoDTO = new TsMemoDTO();
		tsMemoDTO.setPart_gbn("09");
		tsMemoDTO.setWork_grp_id(work_grp_id.trim());
		Map<String, Object> result = new HashMap<String, Object>();
		result.put("workGroupMember", ts01To07Service.selectWorkGroupMember(tsMemoDTO));
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = PREFIX + "{gbn}0000-memocheckupdate", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> checkUpdateTs010000Memo(
			@RequestBody Map<String, Map<String, Object>> registData) throws Exception {
		TsMemoDTO tsMemoDTO = new TsMemoDTO();
		ObjectMapper mapper = new ObjectMapper();
		tsMemoDTO = mapper.convertValue(registData.get("memoDetail"), TsMemoDTO.class);

		int resultNum = ts01To07Service.checkupdateMemo(tsMemoDTO);
		if (resultNum == 0) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}

		return new ResponseEntity<Map<String, Object>>(HttpStatus.NO_CONTENT);
	}

	@RequestMapping(value = PREFIX + "{gbn}0000-memo", method = RequestMethod.DELETE)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> insertTs010000MemoDelete(
			@RequestBody Map<String, Map<String, Object>> registData) throws Exception {
		TsMemoDTO tsMemoDTO = new TsMemoDTO();
		ObjectMapper mapper = new ObjectMapper();
		tsMemoDTO = mapper.convertValue(registData.get("memoDetail"), TsMemoDTO.class);

		int resultNum = ts01To07Service.deleteMemo(tsMemoDTO);
		if (resultNum == 0) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}

		return new ResponseEntity<Map<String, Object>>(HttpStatus.NO_CONTENT);
	}

	@RequestMapping(value = PREFIX + "{gbn}0000-history-pn", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getTs01To070000PN(@PathVariable("gbn") String gbn_code,
			@RequestParam("ymd") String ymd, @RequestParam("work_grp_id") String work_grp_id,
			@RequestParam("chg_gb") int chg_gb, @RequestParam("chg_trm") String chg_trm,
			@RequestParam("flag") String flag) throws Exception {
		String areaCode = ts01To07Service.selectTs01To07AreaCode(gbn_code);
		if (StringUtils.isEmpty(areaCode)) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		TsWorkSetDTO tsWorkSetDTO = new TsWorkSetDTO();
		Map<String, Object> result = new HashMap<String, Object>();
		tsWorkSetDTO.setPart_gbn(areaCode);
		tsWorkSetDTO.setIns_ymd(ymd);
		tsWorkSetDTO.setWork_grp_id(work_grp_id);
		tsWorkSetDTO.setChg_gbn(chg_gb);
		tsWorkSetDTO.setChg_trm(chg_trm);
		tsWorkSetDTO.setFlag(flag);
		switch (flag) {
		case "P":
			result.put("workSet", ts01To07Service.selectTsHistoryPrev(tsWorkSetDTO));
			// result.put("historyList",
			// ts01To07Service.selectHistory(tsWorkSetDTO2));
			break;
		case "N":
			result.put("workSet", ts01To07Service.selectTsHistoryNext(tsWorkSetDTO));
			// result.put("historyList",
			// ts01To07Service.selectHistory(tsWorkSetDTO2));
			break;
		}

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = PREFIX + "-fileDownLoad-history", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Object> downloadTs(HttpServletRequest req, HttpServletResponse res,
			@RequestParam("fName") String fName) throws Exception {
		String browser = req.getHeader("User-Agent");
		String encodedFileName = "";
		String fileName = fName;

		req.setCharacterEncoding("UTF-8");
		res.setCharacterEncoding("UTF-8");

		String encode = StandardCharsets.UTF_8.toString();
		if (encode == null) {
			encode = "UTF-8";
		}
		if (fileName != null && fileName.length() > 0) {
			if (browser.indexOf("MSIE") > -1 || browser.indexOf("Trident") > -1) {
				encodedFileName = URLEncoder.encode(fileName, encode).replaceAll("\\+", "%20");
			} else if (browser.indexOf("Chrome") > -1) {
				StringBuffer sb = new StringBuffer();

				for (int i = 0; i < fileName.length(); i++) {
					char c = fileName.charAt(i);
					if (c > '~') {
						sb.append(URLEncoder.encode("" + c, encode));
					} else {
						sb.append(c);
					}
				}
				encodedFileName = sb.toString();
				encodedFileName = URLDecoder.decode(encodedFileName, encode);
			} else if (browser.indexOf("Opera") > -1) {
				encodedFileName = "\"" + new String(fileName.getBytes("UTF-8"), StandardCharsets.ISO_8859_1) + "\"";
			} else if (browser.indexOf("Firefox") > -1 || browser.indexOf("Safari") > -1) {
				encodedFileName = "\"" + new String(fileName.getBytes("UTF-8"), StandardCharsets.ISO_8859_1) + "\"";
				encodedFileName = URLDecoder.decode(encodedFileName, encode);
			}

			String dirPath = propertiesService.getString("tsFilePath");
			if (dirPath == null || "".equals(dirPath)) {
				dirPath = "C:\\websquare_home\\upload\\ts\\";
			}
			encodedFileName = encodedFileName.replaceAll("\r", "").replaceAll("\n", "").replaceAll("/", "")
					.replace("\\", "").replaceAll("&", "");
			String filePath = dirPath + encodedFileName;
			// 경로에 접근할 때 역슬래시('\') 사용
			File file = new File(filePath);
			if (file != null && file.exists()) {
				String attachFileName = file.getName().replaceAll("\r", "").replaceAll("\n", "").replaceAll("/", "")
						.replace("\\", "").replaceAll("&", "");
				res.setHeader("Content-Disposition",
						"attachment; filename=\"" + URLEncoder.encode(attachFileName, encode) + "\"");
				res.setHeader("Content-Type", "application/json;charset=UTF-8");

				filePath = dirPath + encodedFileName;

				try (FileInputStream fileInputStream = new FileInputStream(filePath);
						OutputStream outputStream = res.getOutputStream();) {
					if (fileInputStream != null && fileInputStream.available() > 0) {
						int read = 0;
						byte[] buffer = new byte[1024];
						while ((read = fileInputStream.read(buffer)) != -1) {
							outputStream.write(buffer, 0, read);
						}
					}
				} catch (IOException ioe) {
					System.err.println(this.getClass().getName() + " : FileStream Exception");
					throw ioe;
				}
			} else {
				System.err.println(this.getClass().getName() + " : File Not Exists");
				throw new IOException("File Not Exists");
			}
		}
		return new ResponseEntity<Object>(HttpStatus.CREATED);
	}

	@RequestMapping(value = PREFIX + "{gbn}0000-excel-file-down", method = RequestMethod.POST)
	@ResponseBody
	public void excelFileDownload(@PathVariable("gbn") String gbn_code, HttpSession session,
			@RequestBody Map<String, Map<String, Object>> registData) throws Exception {
		TsWorkChgHistoryDTO tsWorkChgHistoryDTO = new TsWorkChgHistoryDTO();
		ObjectMapper mapper = new ObjectMapper();
		tsWorkChgHistoryDTO = mapper.convertValue(registData.get("historyList"), TsWorkChgHistoryDTO.class);

		Map<String, Object> downInfoMap = new HashMap<String, Object>();
		downInfoMap.put("searchDate1", tsWorkChgHistoryDTO.getPre_ins_ymd_dis());
		downInfoMap.put("searchDate2", tsWorkChgHistoryDTO.getIns_ymd_dis());
		downInfoMap.put("excelFileName", "TS000000_ko_KR");
		String downFileName = "";
		if ("01".equals(gbn_code)) {
			downFileName = "한강유역 발전통합운영 인수인계일지";
		} else if ("02".equals(gbn_code)) {
			downFileName = "금영섬유역 발전통합운영 인수인계일지";
		} else if ("03".equals(gbn_code)) {
			downFileName = "낙동강유역 발전통합운영 인수인계일지";
		} else if ("04".equals(gbn_code)) {
			downFileName = "시화유역 발전통합운영 인수인계일지";
		} else {
			downFileName = "발전통합운영 인수인계일지";
		}
		downInfoMap.put("downFileName", downFileName);

		List<String> dataList = new ArrayList<String>();
		List<String> fileList = new ArrayList<String>();
		dataList.add(downFileName);
		dataList.add(tsWorkChgHistoryDTO.getPre_work_nm());
		//dataList.add(CommonUtil.ckEditorTextRemoveHtmlTag(tsWorkChgHistoryDTO.getPre_task_cont()));
		String preTaskCont = CommonUtil.ckEditorTextRemoveHtmlTag(tsWorkChgHistoryDTO.getPre_task_cont());
		//dataList.add(CommonUtil.ckEditorTextRemoveN(preTaskCont));
		dataList.add(CommonUtil.ckEditorTextRemoveHtmlTagToExcel(tsWorkChgHistoryDTO.getPre_task_cont()));
		dataList.add(tsWorkChgHistoryDTO.getWork_nm());
		//dataList.add(CommonUtil.ckEditorTextRemoveHtmlTag(tsWorkChgHistoryDTO.getTask_cont()));
		String taskCont = CommonUtil.ckEditorTextRemoveHtmlTag(tsWorkChgHistoryDTO.getTask_cont());
		//dataList.add(CommonUtil.ckEditorTextRemoveN(taskCont));
		dataList.add(CommonUtil.ckEditorTextRemoveHtmlTagToExcel(tsWorkChgHistoryDTO.getTask_cont()));
		fileList.add(tsWorkChgHistoryDTO.getPre_add_file_1());
		fileList.add(tsWorkChgHistoryDTO.getPre_add_file_2());
		fileList.add(tsWorkChgHistoryDTO.getPre_add_file_3());
		fileList.add(tsWorkChgHistoryDTO.getAdd_file_1());
		fileList.add(tsWorkChgHistoryDTO.getAdd_file_2());
		fileList.add(tsWorkChgHistoryDTO.getAdd_file_3());
		downInfoMap.put("dataList", dataList);
		downInfoMap.put("fileList", fileList);
		downloadMap.put(session.getId(), downInfoMap);
	}

	@SuppressWarnings("unchecked")
	@RequestMapping(value = PREFIX + "{gbn}0000-excel-file-down", method = RequestMethod.GET)
	@ResponseBody
	public void excelFileDownload2(@PathVariable("gbn") String gbn_code, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		if (downloadMap != null) {
			Map<String, Object> downMap = downloadMap.get(request.getSession().getId());
			if (downMap != null) {
				if (downMap.get("excelFileName") == null || downMap.get("downFileName") == null
						|| downMap.get("searchDate1") == null || downMap.get("searchDate2") == null
						|| downMap.get("dataList") == null || downMap.get("fileList") == null) {
					System.err.println(this.getClass().getName() + " : ExcelDownload Exception");
				} else {
					String excelFileName = (String) downMap.get("excelFileName");
					String downFileName = (String) downMap.get("downFileName");
					String searchDate1 = (String) downMap.get("searchDate1");
					String searchDate2 = (String) downMap.get("searchDate2");
					List<String> dataList = (List<String>) downMap.get("dataList");
					List<String> fileList = (List<String>) downMap.get("fileList");

					String filePath = request.getSession().getServletContext().getResource("/").getPath()
							+ "\\resources\\templates\\ts\\" + excelFileName + ".xlsx";
					new TsReportExcelDownUtils(request, response, filePath, excelFileName, downFileName, searchDate1,
							searchDate2).readXlsxData(filePath, excelFileName, dataList, fileList);
				}
			} else {
				System.err.println(this.getClass().getName() + " : ExcelDownload Exception");
			}
			downloadMap.remove(request.getSession().getId());
		}
	}

	@RequestMapping(value = PREFIX + "{gbn}0000-board-excel-file-down", method = RequestMethod.POST)
	@ResponseBody
	public void boardExcelFileDownload(@PathVariable("gbn") String gbn_code, HttpSession session,
			@RequestBody Map<String, Map<String, Object>> registData) throws Exception {
		TsWorkBoardDTO tsWorkBoardDTO = new TsWorkBoardDTO();
		ObjectMapper mapper = new ObjectMapper();
		tsWorkBoardDTO = mapper.convertValue(registData.get("boardList"), TsWorkBoardDTO.class);

		Map<String, Object> downInfoMap = new HashMap<String, Object>();
		downInfoMap.put("searchDate1", tsWorkBoardDTO.getIns_ymd());
		downInfoMap.put("searchDate2", tsWorkBoardDTO.getIns_ymd());
		downInfoMap.put("excelFileName", "TS000000Board_ko_KR");
		downInfoMap.put("downFileName", "운영자 알림판");

		List<String> dataList = new ArrayList<String>();
		dataList.add(CommonUtil.ckEditorTextRemoveHtmlTag(tsWorkBoardDTO.getBig_note()));
		dataList.add(CommonUtil.ckEditorTextRemoveHtmlTag(tsWorkBoardDTO.getSml_note()));
		dataList.add(CommonUtil.ckEditorTextRemoveHtmlTag(tsWorkBoardDTO.getSlu_note()));
		dataList.add(CommonUtil.ckEditorTextRemoveHtmlTag(tsWorkBoardDTO.getEtc_note()));

		downInfoMap.put("dataList", dataList);
		downloadMap.put(session.getId(), downInfoMap);
	}

	@SuppressWarnings("unchecked")
	@RequestMapping(value = PREFIX + "{gbn}0000-board-excel-file-down", method = RequestMethod.GET)
	@ResponseBody
	public void boardExcelFileDownload2(@PathVariable("gbn") String gbn_code, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		if (downloadMap != null) {
			Map<String, Object> downMap = downloadMap.get(request.getSession().getId());
			if (downMap != null) {
				if (downMap.get("excelFileName") == null || downMap.get("downFileName") == null
						|| downMap.get("searchDate1") == null || downMap.get("searchDate2") == null
						|| downMap.get("dataList") == null) {
					System.err.println(this.getClass().getName() + " : ExcelDownload Exception");
				} else {
					String excelFileName = (String) downMap.get("excelFileName");
					String downFileName = (String) downMap.get("downFileName");
					String searchDate1 = (String) downMap.get("searchDate1");
					String searchDate2 = (String) downMap.get("searchDate2");
					List<String> dataList = (List<String>) downMap.get("dataList");

					String filePath = request.getSession().getServletContext().getResource("/").getPath()
							+ "\\resources\\templates\\ts\\" + excelFileName + ".xlsx";
					new TsReportExcelDownUtils(request, response, filePath, excelFileName, downFileName, searchDate1,
							searchDate2).readXlsxData2(filePath, excelFileName, dataList);
				}
			} else {
				System.err.println(this.getClass().getName() + " : ExcelDownload Exception");
			}
			downloadMap.remove(request.getSession().getId());
		}
	}

	@RequestMapping(value = PREFIX + "{gbn}0000-countdata", method = RequestMethod.GET)
	public ResponseEntity<Map<String, Object>> ts010000CountData(@PathVariable("gbn") String gbn_code,
			@RequestParam("search_date") String search_date) throws Exception {
		TsWorkChgHistoryDTO tsWorkChgHistoryDTO = new TsWorkChgHistoryDTO();
		String areaCode = ts01To07Service.selectTs01To07AreaCode(gbn_code);
		if (StringUtils.isEmpty(areaCode)) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		tsWorkChgHistoryDTO.setSearch_date(search_date);
		tsWorkChgHistoryDTO.setPart_gbn(areaCode);

		Map<String, Object> result = new HashMap<String, Object>();
		result.put("countData", ts01To07Service.selectCountData(tsWorkChgHistoryDTO));
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = PREFIX + "{gbn}0000-countdata1", method = RequestMethod.GET)
	public ResponseEntity<Map<String, Object>> ts010000CountData1(@PathVariable("gbn") String gbn_code,
			@RequestParam("search_date") String search_date, @RequestParam(required = false, value = "ymd") String ymd,
			@RequestParam(required = false, value = "work_grp_id") String work_grp_id,
			@RequestParam(required = false, value = "chg_gb") int chg_gb,
			@RequestParam(required = false, value = "chg_trm") String chg_trm) throws Exception {
		TsWorkChgHistoryDTO tsWorkChgHistoryDTO = new TsWorkChgHistoryDTO();
		String areaCode = ts01To07Service.selectTs01To07AreaCode(gbn_code);
		if (StringUtils.isEmpty(areaCode)) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		tsWorkChgHistoryDTO.setSearch_date(search_date);
		tsWorkChgHistoryDTO.setPart_gbn(areaCode);
		tsWorkChgHistoryDTO.setIns_ymd(ymd);
		tsWorkChgHistoryDTO.setChg_gb(chg_gb);
		tsWorkChgHistoryDTO.setChg_trm(chg_trm);
		tsWorkChgHistoryDTO.setWork_grp_id(work_grp_id);

		Map<String, Object> result = new HashMap<String, Object>();
		result.put("countData", ts01To07Service.selectCountData(tsWorkChgHistoryDTO));
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = PREFIX + "{gbn}0000-data2", method = RequestMethod.GET)
	public ResponseEntity<Map<String, Object>> ts010000Data2(@PathVariable("gbn") String gbn_code,
			@RequestParam("search_date") String search_date) throws Exception {
		String areaCode = ts01To07Service.selectTs01To07AreaCode(gbn_code);
		if (StringUtils.isEmpty(areaCode)) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		TsWorkChgHistoryDTO tsWorkChgHistoryDTO = new TsWorkChgHistoryDTO();
		tsWorkChgHistoryDTO.setSearch_date(search_date);
		tsWorkChgHistoryDTO.setPart_gbn(areaCode);
		Map<String, Object> result = new HashMap<String, Object>();
		result.put("historyList", ts01To07Service.selectTsData2(tsWorkChgHistoryDTO));
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = PREFIX + "{gbn}0000-data3", method = RequestMethod.GET)
	public ResponseEntity<Map<String, Object>> ts010000Data3(@PathVariable("gbn") String gbn_code,
			@RequestParam("search_date") String search_date) throws Exception {
		String areaCode = ts01To07Service.selectTs01To07AreaCode(gbn_code);
		if (StringUtils.isEmpty(areaCode)) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		TsWorkChgHistoryDTO tsWorkChgHistoryDTO = new TsWorkChgHistoryDTO();
		tsWorkChgHistoryDTO.setSearch_date(search_date);
		tsWorkChgHistoryDTO.setPart_gbn(areaCode);
		Map<String, Object> result = new HashMap<String, Object>();
		result.put("historyList", ts01To07Service.selectTsData3(tsWorkChgHistoryDTO));
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = PREFIX + "{gbn}0000-data4", method = RequestMethod.GET)
	public ResponseEntity<Map<String, Object>> ts010000Data4(@PathVariable("gbn") String gbn_code,
			@RequestParam("search_date") String search_date,
			@RequestParam(required = false, value = "flag") String flag) throws Exception {
		String areaCode = ts01To07Service.selectTs01To07AreaCode(gbn_code);
		if (StringUtils.isEmpty(areaCode)) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		TsWorkChgHistoryDTO tsWorkChgHistoryDTO = new TsWorkChgHistoryDTO();
		tsWorkChgHistoryDTO.setSearch_date(search_date);
		tsWorkChgHistoryDTO.setPart_gbn(areaCode);
		tsWorkChgHistoryDTO.setFlag("");

		if ("D".equals(flag)) {
			tsWorkChgHistoryDTO.setFlag(flag);
		}

		Map<String, Object> result = new HashMap<String, Object>();
		result.put("historyList", ts01To07Service.selectTsData4(tsWorkChgHistoryDTO));
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = PREFIX + "{gbn}0000-data5", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> ts010000Data5(@PathVariable("gbn") String gbn_code,
			@RequestParam("ins_ymd") String ins_ymd, @RequestParam("work_grp_id") String work_grp_id,
			@RequestParam("chg_gb") int chg_gb, @RequestParam("chg_trm") String chg_trm,
			@RequestParam("pre_ins_ymd") String pre_ins_ymd, @RequestParam("pre_work_grp_id") String pre_work_grp_id,
			@RequestParam("pre_chg_gb") int pre_chg_gb, @RequestParam("pre_chg_trm") String pre_chg_trm)
			throws Exception {
		String areaCode = ts01To07Service.selectTs01To07AreaCode(gbn_code);
		if (StringUtils.isEmpty(areaCode)) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}
		TsWorkSetDTO tsWorkSetDTO = new TsWorkSetDTO();
		Map<String, Object> result = new HashMap<String, Object>();
		tsWorkSetDTO.setPart_gbn(areaCode);
		tsWorkSetDTO.setIns_ymd(ins_ymd);
		tsWorkSetDTO.setWork_grp_id(work_grp_id);
		tsWorkSetDTO.setChg_gbn(chg_gb);
		tsWorkSetDTO.setChg_trm(chg_trm);
		tsWorkSetDTO.setPre_ins_ymd(pre_ins_ymd);
		tsWorkSetDTO.setPre_work_grp_id(pre_work_grp_id);
		tsWorkSetDTO.setPre_chg_gbn(pre_chg_gb);
		tsWorkSetDTO.setPre_chg_trm(pre_chg_trm);
		result.put("historyList", ts01To07Service.selectHistory(tsWorkSetDTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@RequestMapping(value = PREFIX + "{gbn}0000-alarmlist", method = RequestMethod.GET)
	public ResponseEntity<Map<String, Object>> ts000000AlarmList(@PathVariable("gbn") String gbn_code,
			@RequestParam("search_date") String search_date, @RequestParam("pageNo") int pageNo) throws Exception {
		String areaCode = ts01To07Service.selectTs01To07AreaCode(gbn_code);
		if (StringUtils.isEmpty(areaCode)) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.NOT_FOUND);
		}
		Map<String, Object> result = new HashMap<String, Object>();
		TsAlarmDTO tsAlarmDTO = new TsAlarmDTO();
		tsAlarmDTO.setArea_code(areaCode);
		tsAlarmDTO.setSearch_date(search_date);
		tsAlarmDTO.setPageNo(pageNo);
		tsAlarmDTO.setRowPerPage(propertiesService.getInt("rowPerPage25"));
		tsAlarmDTO.setPagePerPage(propertiesService.getInt("pagePerPage"));
		result.put("alarmList", ts01To07Service.selectAlarmList(tsAlarmDTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * CKEditor4 fileUpload
	 * 
	 * @author SoltechSystem 정기석
	 * @since 2024-04-26
	 * @return null
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "ckFileUpload", method = RequestMethod.POST)
	@ResponseBody
	public String fileUpload(HttpServletRequest req, HttpServletResponse res,
			MultipartHttpServletRequest multiFile) throws Exception {
		JSONObject json = new JSONObject();
		PrintWriter printWriter = null;
		OutputStream out = null;
		MultipartFile file = multiFile.getFile("upload");
		if (file != null) {
			if(file.getSize() > 0 && StringUtils.isNotBlank(file.getName())) {
				if(file.getContentType().toLowerCase().startsWith("image/")) {
					try {
						String fileName = file.getName();
						byte[] bytes = file.getBytes();
						String uploadPath = req.getServletContext().getRealPath("/img");
						File uploadFile = new File(uploadPath);
						if (!uploadFile.exists()) {
							uploadFile.mkdirs();
						}
						fileName = UUID.randomUUID().toString();
						uploadPath = uploadPath + "/" + fileName;
						out = new FileOutputStream(new File(uploadPath));
						out.write(bytes);

						printWriter = res.getWriter();
						res.setContentType("text/html");
						String fileUrl = req.getContextPath() + "/img/" + fileName;

						json.append("uploaded", 1);
						json.append("fileName", fileName);
						json.append("url", fileUrl);

						printWriter.println(json);
					} catch (IOException e) {
						e.printStackTrace();
					} finally {
						if (out != null) {
							out.close();
						}
						if (printWriter != null) {
							printWriter.close();
						}
					}
				}
			}
		}
		return null;
	}
}