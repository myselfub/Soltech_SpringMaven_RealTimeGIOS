package or.kwater.gios.su.su00;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import egovframework.rte.fdl.property.EgovPropertyService;

@Controller
@RequestMapping("/su")
public class Su00Controller {
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/*******************************************************************************
	 * 파일 다운로드
	 * 
	 * @author 노소라
	 * @since 2022-04-01
	 * @serial Su00DTO
	 * @param :
	 * @return 파일 다운로드
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/su-file-down", method = RequestMethod.GET)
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

			String dirPath = propertiesService.getString("suFilePath");
			if (dirPath == null || "".equals(dirPath)) {
				dirPath = "C:\\websquare_home\\upload\\su\\";
			}
			encodedFileName = encodedFileName.replaceAll("\r", "").replaceAll("\n", "").replaceAll("/", "")
					.replace("\\", "").replaceAll("&", "");
			String filePath = dirPath + encodedFileName;
			File file = new File(filePath);
			if (file != null && file.exists()) {
				String attachFileName = file.getName().replaceAll("\r", "").replaceAll("\n", "").replaceAll("/", "")
						.replace("\\", "").replaceAll("&", "");

				// 2024.06.28 jgs 수정, 파일 다운로드 시 공백 + 나오는 현상 제거
				attachFileName = URLEncoder.encode(attachFileName, encode).replaceAll("\\+", "%20");
				res.setHeader("Content-Disposition", "attachment; filename=\"" + attachFileName + "\"");
				//

				//res.setHeader("Content-Disposition", "attachment; filename=\"" + URLEncoder.encode(attachFileName, encode) + "\"");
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