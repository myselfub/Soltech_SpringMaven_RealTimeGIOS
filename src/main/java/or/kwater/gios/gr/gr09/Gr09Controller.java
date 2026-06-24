package or.kwater.gios.gr.gr09;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.ServletOutputStream;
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
import or.kwater.gios.gr.dto.Gr09DTO;
import or.kwater.gios.gr.gr09.service.Gr09Service;
import or.kwater.gios.web.utils.CommonUtil;

@Controller
@RequestMapping("/gr")
public class Gr09Controller {
	@Resource(name = "gr09Service")
	private Gr09Service gr09Service;
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/*******************************************************************************
	 * 작업의뢰 목록 조회
	 * 
	 * @author 최범석
	 * @since 2022-08-22
	 * @serial Gr09DTO
	 * @param searchWorkNo
	 *            : 작업의뢰 코드
	 * @param searchCondition
	 *            : 작업의뢰 제목&내용 검색 구분
	 * @param searchValue
	 *            : 작업의뢰 검색할 값
	 * @param searchFromDate
	 *            : 작업의뢰 작업 시작일자
	 * @param searchToDate
	 *            : 작업의뢰 작업 종료일자
	 * @param searchDtType
	 *            : 작업의뢰 일자 검색 구분
	 * @return 작업의뢰 목록 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr090000", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectGr090000WorkReqList(
			@RequestParam("searchWorkNo") String searchWorkNo, @RequestParam("searchValue") String searchValue,
			@RequestParam("searchFromDate") String searchFromDate, @RequestParam("searchToDate") String searchToDate,
			@RequestParam("searchDtType") String searchDtType, @RequestParam("searchCondition") String searchCondition)
			throws Exception {
		Gr09DTO gr09dto = new Gr09DTO();
		Map<String, Object> result = new HashMap<String, Object>();

		gr09dto.setSearchWorkNo(searchWorkNo);
		gr09dto.setSearchCondition(searchCondition);
		gr09dto.setSearchValue(searchValue);
		gr09dto.setSearchFromDate(searchFromDate);
		gr09dto.setSearchToDate(searchToDate);
		gr09dto.setSearchDtType(searchDtType);

		result.put("workReqList", gr09Service.selectGr090000WorkReqList(gr09dto));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 작업의뢰 번호 중복 조회
	 * 
	 * @author 최범석
	 * @since 2022-08-23
	 * @serial Gr09DTO
	 * @param searchWorkNo
	 *            : 작업의뢰 코드
	 * @return 작업의뢰 번호
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr090001-workno", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectGr090000WorkReqWorkNo(
			@RequestParam("searchWorkNo") String searchWorkNo) throws Exception {
		Gr09DTO gr09dto = new Gr09DTO();
		Map<String, Object> result = new HashMap<String, Object>();

		gr09dto.setSearchWorkNo(searchWorkNo);

		result.put("workReqWorkNo", gr09Service.selectGr090001WorkReqWorkNo(gr09dto));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 작업의뢰 상세 조회
	 * 
	 * @author 최범석
	 * @since 2022-08-22
	 * @serial Gr09DTO
	 * @param searchEquipNo
	 *            : 장비 번호
	 * @param searchSeq
	 *            : 작업의뢰 번호
	 * @return 작업의뢰 상세 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr090002", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectGr090002WorkReqDetail(
			@RequestParam("searchWorkNo") String searchWorkNo) throws Exception {
		Map<String, Object> result = new HashMap<>();
		Gr09DTO gr09dto = new Gr09DTO();

		gr09dto.setSearchWorkNo(searchWorkNo);

		result.put("workReqDetail", gr09Service.selectGr090002WorkReqDetail(gr09dto));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 작업의뢰 등록
	 * 
	 * @author 최범석
	 * @since 2022-08-22
	 * @serial Gr09DTO
	 * @return 작업의뢰 등록
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr090001", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> insertGr090001WorkReq(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> registData) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Gr09DTO gr09dto = new Gr09DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);

		gr09dto = objMapper.convertValue(registData.get("workReqRegist"), Gr09DTO.class);

		result = CommonUtil.checkAU(session);
		if ((Boolean) result.get("ok")) {
			gr09Service.insertGr090001WorkReq(gr09dto);

			return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
		}

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 작업의뢰 수정
	 * 
	 * @author 최범석
	 * @since 2022-08-22
	 * @serial Gr09DTO
	 * @return 작업의뢰 수정
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr090002", method = RequestMethod.PUT)
	@ResponseBody
	public ResponseEntity<Object> updateGr090002WorkReq(@RequestBody Map<String, Object> updateData) throws Exception {
		Gr09DTO gr09dto = new Gr09DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);

		gr09dto = objMapper.convertValue(updateData.get("workReqDetail"), Gr09DTO.class);
		gr09Service.updateGr090002WorkReq(gr09dto);

		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
	}

	/*******************************************************************************
	 * 작업의뢰 삭제
	 * 
	 * @author 최범석
	 * @since 2022-08-22
	 * @serial Gr09DTO
	 * @return 작업의뢰 삭제
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr090002", method = RequestMethod.DELETE)
	@ResponseBody
	public ResponseEntity<Object> deleteGr090002WorkReq(@RequestBody Map<String, Object> deleteData) throws Exception {
		Gr09DTO gr09dto = new Gr09DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);

		gr09dto = objMapper.convertValue(deleteData.get("workReqDetail"), Gr09DTO.class);
		gr09Service.deleteGr090002WorkReq(gr09dto);

		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
	}

	/*******************************************************************************
	 * 파일 다운로드
	 * 
	 * @author SoltechSystem 최범석
	 * @since 2022-08-22
	 * @serial {}
	 * @param fileName
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr09-file-download", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Object> downloadGr(HttpServletRequest req, HttpServletResponse res,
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

			String dirPath = propertiesService.getString("gr09FilePath");
			if (dirPath == null || "".equals(dirPath)) {
				dirPath = propertiesService.getString("gr09FilePathNew");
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
}