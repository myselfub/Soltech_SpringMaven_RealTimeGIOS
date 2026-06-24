package or.kwater.gios.gr.gr00;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import egovframework.rte.fdl.property.EgovPropertyService;
import or.kwater.gios.gr.dto.Gr00DTO;
import or.kwater.gios.gr.gr00.service.Gr00Service;
import or.kwater.gios.web.utils.GrReportExcelDownUtils;

@Controller
@RequestMapping("/gr")
public class Gr00Controller {
	@Resource(name = "gr00Service")
	private Gr00Service gr00Service;
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/*******************************************************************************
	 * 발전관리코드 목록 조회
	 * 
	 * @author 노소라
	 * @since 2022-01-14
	 * @serial Gr00DTO
	 * @param menuId
	 *            : 메뉴ID
	 * @return 발전관리코드 목록 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr-plant-code", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getPlantCode(@RequestParam("menuId") String menuId) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Gr00DTO gr00DTO = new Gr00DTO();

		gr00DTO.setMenuId(menuId);
		gr00DTO.setSchemaName("09");
		result.put("grPlantCode", gr00Service.selectGr00PlantCodeList(gr00DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 발전관리코드 목록 조회
	 * 
	 * @author 노소라
	 * @since 2022-01-14
	 * @serial Gr00DTO
	 * @param menuId
	 *            : 메뉴ID
	 * @return 발전관리코드 목록 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr-gbn-code", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getGbnCode(@RequestParam("menuId") String menuId) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Gr00DTO gr00DTO = new Gr00DTO();

		gr00DTO.setMenuId(menuId);
		gr00DTO.setSchemaName("09");
		result.put("grGbnCode", gr00Service.selectGr00GbnCodeList(gr00DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 발전관리코드 목록 조회(선택시 해당하는 목록 조회)
	 * 
	 * @author 노소라
	 * @since 2022-01-21
	 * @serial Gr00DTO
	 * @param menuId
	 *            : 메뉴ID
	 * @param gbnCode
	 *            : 코드구분
	 * @return 발전관리코드 목록 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr-gbn-code-detail", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getInstDetailCd(
			@RequestParam(value = "menuId", required = false) String menuId,
			@RequestParam(value = "gbnCode", required = false) String instGbn) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Gr00DTO gr00DTO = new Gr00DTO();

		gr00DTO.setMenuId(menuId);
		gr00DTO.setInstGbn(instGbn);
		gr00DTO.setSchemaName("09");
		result.put("grGbnCodeDetail", gr00Service.selectGr00GbnCodeDetailCode(gr00DTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 현장분류(댐/보) 목록 조회
	 * 
	 * @author 노소라
	 * @since 2022-01-21
	 * @serial Gr00DTO
	 * @param searchType
	 *            : 조회구분 (1: 장비 테이블 / 2: 예비품 테이블 / 3: 설비 테이블)
	 * @return 현장분류(댐/보) 목록 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr-site-gbn", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getSiteGbn(
			@RequestParam(value = "searchType", required = false) String searchType) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Gr00DTO gr00dto = new Gr00DTO();

		// searchType: 1 => 장비 테이블 조회
		// searchType: 2 => 예비품 테이블 조회
		// searchType: 3 => 설비 테이블 조회
		gr00dto.setDel_yn(searchType);
		gr00dto.setSchemaName("09");
		result.put("grSiteGbn", gr00Service.selectGr00SiteGbn(gr00dto));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 현장분류 / 장비분류 목록 조회(선택시 해당하는 목록 조회)
	 * 
	 * @author 노소라
	 * @since 2022-01-27
	 * @serial Gr00DTO
	 * @param :
	 * @return 현장분류 / 장비분류 목록 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr-changed-gbn-code", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getChangedGbCd(
			@RequestParam(value = "searchGbn", required = false) String searchGbn,
			@RequestParam(value = "searchArea", required = false) String searchArea,
			@RequestParam(value = "searchPwPlant", required = false) String searchPwPlant,
			@RequestParam(value = "searchMjCategory", required = false) String searchMjCategory,
			@RequestParam(value = "searchSbCategory", required = false) String searchSbCategory,
			@RequestParam(value = "searchHost", required = false) String searchHost,
			@RequestParam(value = "searchType", required = false) String searchType) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Gr00DTO gr00dto = new Gr00DTO();

		// searchType: 1 => 장비 테이블 조회
		// searchType: 2 => 예비품 테이블 조회
		// searchType: 3 => 설비 테이블 조회
		gr00dto.setF_site_gbn(searchGbn);
		gr00dto.setF_site_area(searchArea);
		gr00dto.setF_site_plant(searchPwPlant);
		gr00dto.setF_equip_major_category(searchMjCategory);
		gr00dto.setF_equip_sub_category(searchSbCategory);
		gr00dto.setF_equip_host(searchHost);
		gr00dto.setDel_yn(searchType);
		gr00dto.setSchemaName("09");

		result.put("grChangedGbnAreaCode", gr00Service.selectGr00ChangedAreaCode(gr00dto));
		result.put("grChangedGbnPwPltCode", gr00Service.selectGr00ChangedPwPltCode(gr00dto));
		result.put("grChangedGbnMjCatCode", gr00Service.selectGr00ChangedMjCatCode(gr00dto));
		result.put("grChangedGbnSbCatCode", gr00Service.selectGr00ChangedSbCatCode(gr00dto));
		result.put("grChangedGbnHostCode", gr00Service.selectGr00ChangedHostCode(gr00dto));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 파일 다운로드
	 * 
	 * @author 노소라
	 * @since 2022-02-15
	 * @serial Gr00DTO
	 * @param :
	 * @return 파일 다운로드
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr-file-down", method = RequestMethod.GET)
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

			String dirPath = propertiesService.getString("grFilePath");
			if (dirPath == null || "".equals(dirPath)) {
				dirPath = "C:\\websquare_home\\upload\\gr\\";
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

	/*******************************************************************************
	 * 테이블 레이아웃 엑셀 파일 다운로드
	 * 
	 * @author 노소라
	 * @since 2022-03-16
	 * @serial Gr00DTO
	 * @param :
	 * @return 테이블 레이아웃 엑셀 파일 다운로드
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr-excel-file-down", method = RequestMethod.GET)
	@ResponseBody
	public void excelFileDownload(HttpServletRequest request, HttpServletResponse response,
			@RequestParam("dataAList") List<String> dataAList, @RequestParam("dataBList") List<String> dataBList,
			@RequestParam(name = "otherList", required = false) List<String> otherList,
			@RequestParam("excelFileName") String excelFileName, @RequestParam("downFileName") String downFileName,
			@RequestParam("searchDate") String searchDate, @RequestParam("unit") String unit) throws Exception {
		HttpSession session = request.getSession();
		String userName = (String) session.getAttribute("usr_id");
		String filePath = request.getSession().getServletContext().getResource("/").getPath()
				+ "\\resources\\templates\\gr\\" + excelFileName + ".xlsx";
		new GrReportExcelDownUtils(request, response, filePath, excelFileName, downFileName, userName, searchDate, unit)
				.readXlsxData(filePath, excelFileName, dataAList, dataBList, otherList);
	}

	/*******************************************************************************
	 * 이미지 파일 미리보기
	 * 
	 * @author 노소라
	 * @since 2022-03-29
	 * @serial Gr00DTO
	 * @param :
	 * @return 이미지 파일 미리보기
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr-file-show", method = RequestMethod.GET)
	@ResponseBody
	public void attachFileShow(HttpServletRequest req, HttpServletResponse res) throws Exception {
		String browser = req.getHeader("User-Agent");
		String encodedFilename = "";
		String fileName = req.getParameter("fileName");

		req.setCharacterEncoding("UTF-8");
		res.setCharacterEncoding("UTF-8");

		String encode = StandardCharsets.UTF_8.toString();
		if (encode == null) {
			encode = "UTF-8";
		}
		if (fileName != null && fileName.length() > 0) {
			if (browser.indexOf("MSIE") > -1 || browser.indexOf("Trident") > -1) {
				encodedFilename = URLEncoder.encode(fileName, encode).replaceAll("\\+", "%20");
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
				encodedFilename = sb.toString();
				encodedFilename = URLDecoder.decode(encodedFilename, encode);
			} else if (browser.indexOf("Opera") > -1) {
				encodedFilename = "\"" + new String(fileName.getBytes("UTF-8"), StandardCharsets.ISO_8859_1) + "\"";
			} else if (browser.indexOf("Firefox") > -1 || browser.indexOf("Safari") > -1) {
				encodedFilename = "\"" + new String(fileName.getBytes("UTF-8"), StandardCharsets.ISO_8859_1) + "\"";
				encodedFilename = URLDecoder.decode(encodedFilename, encode);
			}

			String dirPath = propertiesService.getString("grFilePath");
			if (dirPath == null || "".equals(dirPath)) {
				dirPath = "C:\\websquare_home\\upload\\gr\\";
			}
			encodedFilename = encodedFilename.replaceAll("\r", "").replaceAll("\n", "").replaceAll("/", "")
					.replace("\\", "").replaceAll("&", "");
			String filePath = dirPath + encodedFilename;
			File file = new File(filePath);
			if (file != null && file.exists()) {
				String attachFileName = file.getName().replaceAll("\r", "").replaceAll("\n", "").replaceAll("/", "")
						.replace("\\", "").replaceAll("&", "");
				res.setHeader("Content-Disposition",
						"attachment; filename=\"" + URLEncoder.encode(attachFileName, encode) + "\"");
				res.setHeader("Content-Type", "image/jpeg");

				filePath = dirPath + encodedFilename;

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