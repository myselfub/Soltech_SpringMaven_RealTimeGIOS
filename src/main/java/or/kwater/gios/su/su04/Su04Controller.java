package or.kwater.gios.su.su04;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang3.StringUtils;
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
import or.kwater.gios.su.dto.Su04DTO;
import or.kwater.gios.su.su04.service.Su04Service;
import or.kwater.gios.web.utils.CommonUtil;

@Controller
@RequestMapping("/su")
public class Su04Controller {
	@Resource(name = "su04Service")
	private Su04Service su04Service;
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/*******************************************************************************
	 * 공지사항 조회
	 * 
	 * @author 정기석
	 * @since 2022-02-21
	 * @serial Su04DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/su040000", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectSu04List(@RequestParam("condition") String condition,
			@RequestParam("keyword") String keyword, @RequestParam("pageNo") Integer pageNo) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		if (StringUtils.isEmpty(condition)) {
			condition = "";
		}
		if (keyword == null || "".equals(keyword)) {
			keyword = "%";
		}
		Su04DTO su04DTO = new Su04DTO();
		su04DTO.setPageNo(pageNo);
		su04DTO.setCondition(condition);
		su04DTO.setKeyword(keyword);

		List<Su04DTO> su04List = su04Service.selectSu04List(su04DTO);
		for (Su04DTO su04Result : su04List) {
			su04Result.setTitle(CommonUtil.html2specialchars2(su04Result.getTitle()));
		}
		result.put("noticeList", su04List);

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
	}

	/*******************************************************************************
	 * 공지사항 수정내용 조회
	 * 
	 * @author 정기석
	 * @since 2022-02-21
	 * @serial Su04DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/su040101", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectSu04(@RequestParam("no") String no) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Su04DTO su04DTO = new Su04DTO();
		su04DTO.setNo(Integer.parseInt(no));

		result.put("registNotice", su04Service.selectSu04(su04DTO));
		su04Service.updateViewsSu04(su04DTO);

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
	}

	/*******************************************************************************
	 * 공지사항 수정내용 조회
	 * 
	 * @author 김유빈
	 * @since 2024-09-23
	 * @serial Su04DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents 240923 보안취약점
	 */
	@RequestMapping(value = "/su04-token", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> tokenSu04(HttpSession session) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();

		long ms = System.currentTimeMillis();
		String hexMs = Long.toHexString(ms);
		String suToken = Base64.getEncoder().encodeToString(hexMs.getBytes());

		Map<String, String> suTokenMap = new HashMap<String, String>();
		suTokenMap.put("suToken", suToken);

		session.setAttribute("su_token", suToken);
		result.put("suToken", suTokenMap);

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
	}

	/*******************************************************************************
	 * 공지사항 등록
	 * 
	 * @author 정기석
	 * @since 2022-02-20
	 * @serial Su04DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/su04-regist", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> insertSu04(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> registData) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		String suToken = (String) session.getAttribute("su_token");
		boolean hasToken = true;
		if (StringUtils.isNotEmpty(suToken)) {
			session.removeAttribute("su_token");
			String decodeToken = new String(Base64.getDecoder().decode(suToken.getBytes()), StandardCharsets.UTF_8);
			long difMs = System.currentTimeMillis() - Long.parseLong(decodeToken, 16);
			if (difMs > 60 * 60 * 1000) {
				hasToken = false;
			}
		} else {
			hasToken = false;
		}

		if (!hasToken) {
			return new ResponseEntity<Map<String, Object>>(result, HttpStatus.BAD_REQUEST);
		}

		ObjectMapper mapper = new ObjectMapper();
		String empNo = (String) session.getAttribute("emp_no");
		Su04DTO su04DTO = mapper.convertValue(registData.get("registNotice"), Su04DTO.class);
		String usrName = su04DTO.getUsr_name();
		String notice = su04DTO.getNotice();

		if (notice == null || "".equals(notice)) {
			su04DTO.setNotice("N");
		}
		su04DTO.setUsr_emp_no(empNo);

		result = CommonUtil.checkAU(session);
		if ((Boolean) result.get("ok")) {
			result = CommonUtil.checkIA(session, usrName);
			if ((Boolean) result.get("ok")) {
				su04Service.insertSu04(su04DTO);
				return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
			}
		}

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 공지사항 수정
	 * 
	 * @author 정기석
	 * @since 2022-02-22
	 * @serial Su04DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/su04-modify", method = RequestMethod.PUT)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> updateSu04(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> modify) throws Exception {
		ObjectMapper mapper = new ObjectMapper();
		Su04DTO su04DTO = mapper.convertValue(modify.get("registNotice"), Su04DTO.class);
		String notice = su04DTO.getNotice();

		String selectUsr = su04Service.selectSu04(su04DTO).getUsr_name();
		Map<String, Object> result = CommonUtil.checkIN(session, selectUsr, "U");
		if ((Boolean) result.get("ok")) {
			if (notice == null || "".equals(notice)) {
				su04DTO.setNotice("N");
			}
			su04Service.updateSu04(su04DTO);
		}
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 공지사항 삭제
	 * 
	 * @author 정기석
	 * @since 2022-02-22
	 * @serial Su04DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/su04-delete", method = RequestMethod.DELETE)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> deleteSy04(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> delete) throws Exception {
		ObjectMapper mapper = new ObjectMapper();
		Su04DTO su04DTO = mapper.convertValue(delete.get("no"), Su04DTO.class);

		String selectUsr = su04Service.selectSu04(su04DTO).getUsr_name();
		Map<String, Object> result = CommonUtil.checkIN(session, selectUsr, "D");

		if ((Boolean) result.get("ok")) {
			su04Service.deleteSu04(su04DTO);
		}
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 파일 다운로드
	 * 
	 * @author SoltechSystem 정기석
	 * @since 2022-03-29
	 * @serial {}
	 * @param fileName
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/su04-file-download", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Object> downloadSu(HttpServletRequest req, HttpServletResponse res,
			@RequestParam("fileName") String name) throws Exception {
		String browser = req.getHeader("User-Agent");
		String encodedFileName = "";
		String fileName = name;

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

			String dirPath = propertiesService.getString("suFilePath");
			if (dirPath == null || "".equals(dirPath)) {
				dirPath = "C:\\websquare_home\\upload\\su\\";
			}
			encodedFileName = encodedFileName.replaceAll("\r", "").replaceAll("\n", "").replaceAll("/", "")
					.replace("\\", "").replaceAll("&", "");
			String filePath = dirPath + encodedFileName;
			File file = new File(filePath);
			if (file != null & file.exists()) {
				String attachFileName = file.getName().replaceAll("\r", "").replaceAll("\n", "").replaceAll("/", "")
						.replace("\\", "").replaceAll("&", "");
				res.setHeader("Content-Disposition",
						"attachment; filename=\"" + URLEncoder.encode(attachFileName, encode) + "\"");
				res.setHeader("Content-Type", "application/json;charset=UTF-8");

				filePath = dirPath + encodedFileName;

				try (FileInputStream fileInputStream = new FileInputStream(filePath);
						ServletOutputStream out = res.getOutputStream();) {
					if (fileInputStream != null && fileInputStream.available() > 0) {
						int read = 0;
						byte[] buffer = new byte[1024];
						while ((read = fileInputStream.read(buffer)) != -1) {
							out.write(buffer, 0, read);
						}
					}
				} catch (IOException ioe) {
					System.err.println(this.getClass().getName() + " : FileStream Exception");
					throw ioe;
				}
			}
		}

		return new ResponseEntity<Object>(HttpStatus.CREATED);
	}

	/*******************************************************************************
	 * 공지사항 게시물 개수 조회
	 * 
	 * @author 정기석
	 * @since 2022-03-31
	 * @serial Su04DTO
	 * @return 조회 게시물 개수
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/su040000-count", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectSyCount(@RequestParam("condition") String condition,
			@RequestParam("keyword") String keyword) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Su04DTO su04DTO = new Su04DTO();
		su04DTO.setCondition(condition);
		su04DTO.setKeyword(keyword);

		result.put("paging", su04Service.selectSuCount(su04DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
	}
}