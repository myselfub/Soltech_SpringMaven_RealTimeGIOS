package or.kwater.gios.mn.mn01;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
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

import egovframework.rte.fdl.property.EgovPropertyService;
import or.kwater.gios.mn.dto.Mn01DTO;
import or.kwater.gios.mn.mn01.service.Mn01Service;
import or.kwater.gios.web.utils.CommonUtil;

@Controller
@RequestMapping("/mn")
public class Mn01Controller {
	@Resource(name = "mn01Service")
	private Mn01Service mn01Service;
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/*******************************************************************************
	 * 일반메뉴얼 목록 조회
	 * 
	 * @author 송한솔
	 * @since 2022-06-27
	 * @serial Mn01DTO
	 * @param searchMenualName
	 *            : 조회 메뉴얼 이름
	 * @param searchFromDate
	 *            : 조회 시작일
	 * @param searchToDate
	 *            : 조회 종료일
	 * @param searchDtType
	 *            : 조회 날짜 타입
	 * @return 일반메뉴얼 목록 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/mn010000", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectMn010000List(
			@RequestParam(required = false) String searchMenualName,
			@RequestParam(required = false) String searchFromDate, @RequestParam(required = false) String searchToDate,
			@RequestParam("searchDtType") String searchDtType) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Mn01DTO mn01dto = new Mn01DTO();
		mn01dto.setSearchMenualName(searchMenualName);
		if ((searchFromDate == null || "".equals(searchFromDate.trim()))
				&& (searchToDate == null || "".equals(searchToDate.trim()))) {
			searchDtType = "all";
		} else if (searchFromDate == null || "".equals(searchFromDate.trim())) {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
			searchFromDate = sdf.format(new Date());
		} else if (searchToDate == null || "".equals(searchToDate.trim())) {
			searchToDate = searchFromDate;
		}
		mn01dto.setSearchFromDate(searchFromDate);
		mn01dto.setSearchToDate(searchToDate);
		mn01dto.setSearchDtType(searchDtType);
		mn01dto.setSchemaName("09");
		result.put("menualList", mn01Service.selectMn01DataList(mn01dto));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 일반메뉴얼 상세 조회
	 * 
	 * @author 상세조회
	 * @since 2022-01-21
	 * @serial Gr01DTO
	 * @param cd_idx
	 *            : 메뉴얼ID
	 * @return 일반메뉴얼 상세
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/mn010200", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectMn010000(@RequestParam("cd_idx") Integer cd_idx) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Mn01DTO mn01DTO = new Mn01DTO();
		mn01DTO.setCd_idx(cd_idx);
		mn01DTO.setSchemaName("09");
		result.put("menualDetail", mn01Service.selectMn01Data(mn01DTO).get(0));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 일반메뉴얼 등록
	 * 
	 * @author 송한솔
	 * @since 2022-01-21
	 * @serial Mn01DTO
	 * @param Mn01DTO
	 * @return 일반메뉴얼 등록
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/mn010100", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> insertMn01(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> registData) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Mn01DTO mn01DTO = new Mn01DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);
		mn01DTO = objMapper.convertValue(registData.get("menualRegist"), Mn01DTO.class);
		mn01DTO.setSchemaName("09");
		String usrName = mn01DTO.getC_upload_user();

		result = CommonUtil.checkAU(session);
		if ((Boolean) result.get("ok")) {
			result = CommonUtil.checkIA(session, usrName);
			if ((Boolean) result.get("ok")) {
				mn01Service.insertMn01(mn01DTO);

				return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
			}
		}

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 일반메뉴얼 수정
	 * 
	 * @author 송한솔
	 * @since 2022-01-21
	 * @serial Mn01DTO
	 * @param Mn01DTO
	 * @return 일반메뉴얼 수정
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/mn010200", method = RequestMethod.PUT)
	@ResponseBody
	public synchronized ResponseEntity<Map<String, Object>> updateMn01(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> registData) throws Exception {
		Mn01DTO mn01DTO = new Mn01DTO();
		ObjectMapper mapper = new ObjectMapper();
		mn01DTO = mapper.convertValue(registData.get("menualDetail"), Mn01DTO.class);
		mn01DTO.setSchemaName("09");
		Mn01DTO data = mn01Service.selectMn01Data(mn01DTO).get(0);

		String selectUsr = data.getC_upload_user();
		Map<String, Object> result = CommonUtil.checkIN(session, selectUsr, "U");

		if ((Boolean) result.get("ok")) {
			if (mn01DTO.getC_filename() != "" || mn01DTO.getC_filename() != null) {
				String dirPath = propertiesService.getString("mnFilePath");
				if (dirPath == null || "".equals(dirPath)) {
					dirPath = "C:\\websquare_home\\upload\\mn\\";
				}
				String fileName = data.getC_filename().replaceAll("\r", "").replaceAll("\n", "").replaceAll("/", "")
						.replace("\\", "").replaceAll("&", "");
				File file = new File(dirPath + fileName);
				mn01Service.updateMn01(mn01DTO);
				if (file != null) {
					synchronized (file) {
						if (file.exists()) {
							file.delete();
						}
					}
				}
			} else {
				mn01Service.updateMn01(mn01DTO);
			}
		}

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 일반메뉴얼 삭제
	 * 
	 * @author 송한솔
	 * @since 2022-01-21
	 * @serial Mn01DTO
	 * @param Mn01DTO
	 * @return 일반메뉴얼 삭제
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/mn010200", method = RequestMethod.DELETE)
	@ResponseBody
	public synchronized ResponseEntity<Map<String, Object>> deleteMn01(HttpSession session,
			@RequestBody Map<String, Object> param) throws Exception {
		Mn01DTO mn01DTO = new Mn01DTO();
		Map<String, Object> reqData = (Map<String, Object>) param.get("reqData");
		mn01DTO.setSchemaName("09");
		mn01DTO.setCd_idx((int) reqData.get("cd_idx"));
		Mn01DTO data = mn01Service.selectMn01Data(mn01DTO).get(0);

		String selectUsr = data.getC_upload_user();
		Map<String, Object> result = CommonUtil.checkIN(session, selectUsr, "D");

		if ((Boolean) result.get("ok")) {
			String dirPath = propertiesService.getString("mnFilePath");
			if (dirPath == null || "".equals(dirPath)) {
				dirPath = "C:\\websquare_home\\upload\\mn\\";
			}
			String fileName = data.getC_filename().replaceAll("\r", "").replaceAll("\n", "").replaceAll("/", "")
					.replace("\\", "").replaceAll("&", "");
			File file = new File(dirPath + fileName);
			mn01Service.deleteMn01(mn01DTO);
			if (file != null) {
				synchronized (file) {
					if (file.exists()) {
						file.delete();
					}
				}
			}
		}

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/mn010000/delete", method = RequestMethod.DELETE)
	@ResponseBody
	public synchronized ResponseEntity<Map<String, Object>> deleteMn010000(@RequestBody Map<String, Object> param) throws Exception {
		Mn01DTO mn01DTO = new Mn01DTO();
		Map<String, Object> reqData = (Map<String, Object>) param.get("reqData");
		mn01DTO.setCd_idx((int) reqData.get("cd_idx"));
		mn01DTO.setSchemaName("09");
		Mn01DTO data = mn01Service.selectMn01Data(mn01DTO).get(0);

		String dirPath = propertiesService.getString("mnFilePath");
		if (dirPath == null || "".equals(dirPath)) {
			dirPath = "C:\\websquare_home\\upload\\mn\\";
		}
		String fileName = data.getC_filename().replaceAll("\r", "").replaceAll("\n", "").replaceAll("/", "")
				.replace("\\", "").replaceAll("&", "");
		File file = new File(dirPath + fileName);
		mn01Service.deleteMn01(mn01DTO);
		if (file != null) {
			synchronized (file) {
				if (file.exists()) {
					file.delete();
				}
			}
		}

		return new ResponseEntity<Map<String, Object>>(HttpStatus.OK);
	}

	@RequestMapping(value = "/mn-file-down", method = RequestMethod.GET)
	@ResponseBody
	public void attachFileDownload(HttpServletRequest req, HttpServletResponse res) throws Exception {
		String browser = req.getHeader("User-Agent");
		String encodedFileName = "";
		String fileName = req.getParameter("fileName");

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

			String dirPath = propertiesService.getString("mnFilePath");
			if (dirPath == null || "".equals(dirPath)) {
				dirPath = "C:\\websquare_home\\upload\\mn\\";
			}
			encodedFileName = encodedFileName.replaceAll("\r", "").replaceAll("\n", "").replaceAll("/", "")
					.replace("\\", "").replaceAll("&", "");
			String filePath = dirPath + encodedFileName;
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
	}
}