package or.kwater.gios.ts.ts08;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.codehaus.jackson.map.ObjectMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import egovframework.rte.fdl.property.EgovPropertyService;
import or.kwater.gios.ts.dto.TsDownloadDTO;
import or.kwater.gios.ts.ts08.service.Ts08Service;

@Controller
@RequestMapping("/ts")
public class Ts08Controller {
	private final String PREFIX = "/ts";
	@Resource(name = "ts08Service")
	private Ts08Service ts08Service;
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/*******************************************************************************
	 * 다운로드 가능한 파일 목록 조회
	 * 
	 * @author SoltechSystem 정기석
	 * @since 2022-03-02
	 * @serial {@link TsDownloadDTO}
	 * @param ymd1:
	 *            검색 시작 날짜
	 * @param ymd2:
	 *            검색 종료 날짜
	 * @param c_filename:
	 *            검색어
	 * @return 파일 목록
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = PREFIX + "080000", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getTs080000(@RequestParam String ymd1, @RequestParam String ymd2,
			@RequestParam(value = "fileName", defaultValue = "") String file_name) throws Exception {
		TsDownloadDTO tsDownloadDTO = new TsDownloadDTO();
		tsDownloadDTO.setC_filename(file_name);
		tsDownloadDTO.setSearchYmd1(ymd1);
		tsDownloadDTO.setSearchYmd2(ymd2);

		Map<String, Object> result = new HashMap<String, Object>();
		result.put("downloadFiles", ts08Service.selectTs08(tsDownloadDTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 파일 정보 조회
	 * 
	 * @author SoltechSystem
	 * @since
	 * @serial
	 * @param idx:
	 *            시퀀스 번호
	 * @return 파일 다운로드 정보
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getTs080000ById(@PathVariable("idx") String idx_no) throws Exception {
		TsDownloadDTO tsDownloadDTO = new TsDownloadDTO();
		try {
			tsDownloadDTO.setCd_idx(Integer.parseInt(idx_no));
		} catch (NumberFormatException e) {
			return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
		}

		Map<String, Object> result = new HashMap<String, Object>();
		result.put("dataList", ts08Service.selectTs08ByIdx(tsDownloadDTO));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 파일 삭제
	 * 
	 * @author SoltechSystem 정기석
	 * @since 2022-03-02
	 * @serial {@link TsDownloadDTO}
	 * @param downloadFiles:
	 *            다운로드 파일 데이터콜렉션
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = PREFIX + "Delete", method = RequestMethod.PUT)
	@ResponseBody
	public ResponseEntity<Object> deleteTs08(@RequestBody HashMap<String, Object> delete) throws Exception {
		ObjectMapper mapper = new ObjectMapper();
		List<Object> objList = (List<Object>) delete.get("downloadFiles");
		for (Object obj : objList) {
			TsDownloadDTO tsDownloadDTO = mapper.convertValue(obj, TsDownloadDTO.class);
			String chk = tsDownloadDTO.getChk();
			if ("1".equals(chk)) {
				ts08Service.deleteTs08(tsDownloadDTO);
			}
		}
		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
	}

	/*******************************************************************************
	 * 파일 업로드
	 * 
	 * @author SoltechSystem 정기석
	 * @since
	 * @serial {@link TsDownloadDTO}
	 * @param
	 * @throws Exception
	 * @version 1.0.0
	 * @contents 2022-04-14 이후 미사용
	 * @ToDo
	 */
	@RequestMapping(value = "/fileUpload", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Object> uploadTs08(@RequestBody Map<String, Map<String, Object>> registData)
			throws Exception {
		ObjectMapper mapper = new ObjectMapper();
		TsDownloadDTO tsDownloadDTO = mapper.convertValue(registData.get("fileUpload"), TsDownloadDTO.class);
		ts08Service.uploadTs08(tsDownloadDTO);

		return new ResponseEntity<Object>(HttpStatus.CREATED);
	}

	/*******************************************************************************
	 * 파일 다운로드
	 * 
	 * @author SoltechSystem 정기석
	 * @since
	 * @serial {@link TsDownloadDTO}
	 * @param
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/fileDownLoad", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Object> downloadTs08(HttpServletRequest req, HttpServletResponse res,
			@RequestParam("fileName") String name, @RequestParam("idx_no") Integer idx,
			@RequestParam("down_id") String id) throws Exception {
		String ip = req.getRemoteAddr(); // -Djava.net.preferIPv4Stack=true
		TsDownloadDTO tsDownloadDTO = new TsDownloadDTO();
		tsDownloadDTO.setDown_ip(ip);
		tsDownloadDTO.setC_filename(name);
		tsDownloadDTO.setCd_idx(idx);
		tsDownloadDTO.setDown_id(id);

		// file download info insert
		// ts08Service.downloadTs08(tsDownloadDTO);
		ts08Service.updateTs08(tsDownloadDTO);

		String browser = req.getHeader("User-Agent");
		String encodedFileName = "";
		String fileName = tsDownloadDTO.getC_filename();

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

			String dirPath = propertiesService.getString("ts08FilePath");
			if (dirPath == null || "".equals(dirPath)) {
				dirPath = "[DOWNLOAD_PATH]";
			}
			encodedFileName = encodedFileName.replaceAll("\r", "").replaceAll("\n", "").replaceAll("/", "")
					.replace("\\", "").replaceAll("&", "").trim();
			String filePath = dirPath + encodedFileName;
			File file = new File(filePath);
			if (file != null & file.exists()) {
				String attachFileName = file.getName().replaceAll("\r", "").replaceAll("\n", "").replaceAll("/", "")
						.replace("\\", "").replaceAll("&", "");

				// 2024.06.28 jgs 수정, 파일 다운로드 시 공백 + 나오는 현상 제거
				attachFileName = URLEncoder.encode(attachFileName, encode).replaceAll("\\+", "%20");
				res.setHeader("Content-Disposition", "attachment; filename=\"" + attachFileName + "\"");
				//

				//res.setHeader("Content-Disposition", "attachment; filename=\"" + URLEncoder.encode(attachFileName, encode) + "\"");
				res.setHeader("Content-Type", "application/json;charset=UTF-8");

				filePath = dirPath + encodedFileName.trim();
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
			} else {
				System.err.println(this.getClass().getName() + " : File Not Exists");
				throw new IOException("File Not Exists");
			}
		}

		return new ResponseEntity<Object>(HttpStatus.CREATED);
	}
}