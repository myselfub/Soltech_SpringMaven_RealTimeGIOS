package or.kwater.gios.web.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.web.util.UriUtils;

public class TsReportExcelDownUtils {
	final String EXTENSION = ".xlsx";

	protected HttpServletRequest request;
	protected HttpServletResponse response;
	protected String templateServer;
	protected String fileName;
	protected String downFileName;
	protected String searchDate1;
	protected String searchDate2;

	public TsReportExcelDownUtils() {
	}

	public TsReportExcelDownUtils(HttpServletRequest request, HttpServletResponse response, String templateServer,
			String fileName, String downFileName, String searchDate1, String searchDate2) {
		this.request = request;
		this.response = response;
		this.templateServer = templateServer;
		this.fileName = fileName;
		this.downFileName = downFileName;
		this.searchDate1 = searchDate1;
		this.searchDate2 = searchDate2;
	}

	public void readXlsxData(String filePath, String excelFileName, List<String> dataList, List<String> fileList)
			throws Exception {
		try (XSSFWorkbook wb = new XSSFWorkbook(new FileInputStream(new File(filePath)))) {
			setXlsxData000000(wb, dataList, fileList);
			try (OutputStream os = response.getOutputStream()) {
				String attachFileName = downFileName.replaceAll("\r", "").replaceAll("\n", "").replaceAll("/", "")
						.replace("\\", "").replaceAll("&", "");
				response.setHeader("Content-Disposition",
						"attachment;filename=\"" + UriUtils.encodeFragment(attachFileName + ".xlsx", "UTF-8") + "\"");
				response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
				response.setHeader("Content-Transfer-Encoding", "binary");
				wb.write(os);
			} catch (IOException ioe) {
				System.err.println(this.getClass().getName() + " : Stream Exception");
				throw ioe;
			}
		} catch (IOException ioe) {
			System.err.println(this.getClass().getName() + " : Excel Exception");
			throw ioe;
		}
	}

	public void readXlsxData2(String filePath, String excelFileName, List<String> dataList) throws Exception {
		try (XSSFWorkbook wb = new XSSFWorkbook(new FileInputStream(new File(filePath)))) {
			setXlsxDataBoard(wb, dataList);
			try (OutputStream os = response.getOutputStream()) {
				String attachFileName = downFileName.replaceAll("\r", "").replaceAll("\n", "").replaceAll("/", "")
						.replace("\\", "").replaceAll("&", "");
				response.setHeader("Content-Disposition",
						"attachment;filename=\"" + UriUtils.encodeFragment(attachFileName + ".xlsx", "UTF-8") + "\"");
				response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
				response.setHeader("Content-Transfer-Encoding", "binary");
			} catch (IOException ioe) {
				System.err.println(this.getClass().getName() + " : Stream Exception");
				throw ioe;
			}
		} catch (IOException ioe) {
			System.err.println(this.getClass().getName() + " : Excel Exception");
			throw ioe;
		}
	}

	public void setXlsxData000000(XSSFWorkbook wb, List<String> dataList, List<String> fileList) throws Exception {
		XSSFSheet sheet = wb.getSheetAt(0);

		for (int i = 0; i < sheet.getLastRowNum(); i++) {
			if (i == 2) {
				setData(sheet, i, 1, dataList.get(0), null);
			} else if (i == 3) {
				setData(sheet, i, 1, searchDate2.substring(0, 10), null);
			} else if (i == 6) {
				setData(sheet, i, 1, searchDate1 + "\n\n" + dataList.get(1).replace(",", "\n"), null);
				setData(sheet, i, 2, dataList.get(2).replaceAll("&lt;", "<").replaceAll("&gt;", ">"), null);
			} else if (i == 9) {
				setData(sheet, i, 1, searchDate2 + "\n\n" + dataList.get(3).replace(",", "\n"), null);
				setData(sheet, i, 2, dataList.get(4).replaceAll("&lt;", "<").replaceAll("&gt;", ">"), null);
			} else if (i == 12) {
				for (int j = 0; j < 1; j++) {
					setData(sheet, i, 2, fileList.get(j), null);
				}
			} else if (i == 13) {
				for (int j = 0; j < 1; j++) {
					setData(sheet, i, 2, fileList.get(j), null);
				}
			} else {
				continue;
			}
		}
	}

	public void setXlsxDataBoard(XSSFWorkbook wb, List<String> dataList) throws Exception {
		XSSFSheet sheet = wb.getSheetAt(0);

		for (int i = 0; i < sheet.getLastRowNum(); i++) {
			if (i == 3) {
				setData(sheet, i, 2, searchDate1, null);
			} else if (i == 6) {
				setData(sheet, i, 1, dataList.get(0), null);
				setData(sheet, i, 2, dataList.get(1), null);
				setData(sheet, i, 3, dataList.get(2), null);
				setData(sheet, i, 4, dataList.get(3), null);
			} else {
				continue;
			}
		}
	}

	public void setData(XSSFSheet sheet, int rowIdx, int cellIdx, String value, XSSFCellStyle style) {
		XSSFRow row = sheet.getRow(rowIdx);
		if (row == null) {
			row = sheet.createRow(rowIdx);
		}

		XSSFCell cell = row.getCell(cellIdx);
		if (cell == null) {
			cell = row.createCell(cellIdx);
		}
		if (style != null) {
			cell.setCellStyle(style);
		}
		cell.setCellValue(value);
	}

	public XSSFCellStyle getStyle2(XSSFWorkbook wb) {
		XSSFCellStyle style = wb.createCellStyle();
		style.setWrapText(true);
		style.setVerticalAlignment(VerticalAlignment.CENTER);
		style.setBorderLeft(BorderStyle.THIN);
		style.setBorderBottom(BorderStyle.THIN);
		style.setBorderRight(BorderStyle.THIN);
		style.setBorderTop(BorderStyle.THIN);
		style.setAlignment(HorizontalAlignment.RIGHT);

		return style;
	}

	public XSSFCellStyle getStyle3(XSSFWorkbook wb) {
		XSSFCellStyle style = wb.createCellStyle();
		style.setWrapText(true);
		style.setVerticalAlignment(VerticalAlignment.CENTER);
		style.setBorderLeft(BorderStyle.THIN);
		style.setBorderBottom(BorderStyle.THIN);
		style.setBorderRight(BorderStyle.THIN);
		style.setBorderTop(BorderStyle.THIN);
		style.setAlignment(HorizontalAlignment.CENTER);

		return style;
	}
}