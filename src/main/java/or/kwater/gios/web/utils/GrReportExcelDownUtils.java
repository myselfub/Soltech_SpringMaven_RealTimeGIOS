package or.kwater.gios.web.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.time.LocalDate;
import java.util.ArrayList;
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

import or.kwater.gios.gr.dto.Gr03DTO;

public class GrReportExcelDownUtils {
	final String EXTENSION = ".xlsx";

	protected HttpServletRequest request;
	protected HttpServletResponse response;
	protected String templateServer;
	protected String fileName;
	protected String downFileName;
	protected String userName;
	protected String searchDate;
	protected String unit;

	public GrReportExcelDownUtils(HttpServletRequest request, HttpServletResponse response, String templateServer,
			String fileName, String downFileName, String userName, String searchDate, String unit) {
		this.request = request;
		this.response = response;
		this.templateServer = templateServer;
		this.fileName = fileName;
		this.downFileName = downFileName;
		this.userName = userName;
		this.searchDate = searchDate;
		this.unit = unit;
	}

	public void readXlsxData(String filePath, String excelFileName, List<String> dataAList, List<String> dataBList,
			List<String> otherList) throws Exception {
		try (XSSFWorkbook wb = new XSSFWorkbook(new FileInputStream(new File(filePath)))) {
			if (otherList == null) {
				otherList = new ArrayList<String>();
			}
			if (excelFileName.indexOf("GR070101") > -1) {
				setXlsxData070101(wb, dataAList, dataBList, otherList);
			} else if (excelFileName.indexOf("GR070102") > -1) {
				setXlsxData070102(wb, dataAList, dataBList);
			} else if (excelFileName.indexOf("GR070103") > -1) {
				setXlsxData070103(wb, dataAList, dataBList);
			} else if (excelFileName.indexOf("GR070104") > -1) {
				setXlsxData070104(wb, dataAList, dataBList);
			} else if (excelFileName.indexOf("GR070105") > -1) {
				setXlsxData070101(wb, dataAList, dataBList, otherList);
			} else if (excelFileName.indexOf("GR070107") > -1) {
				setXlsxData070101(wb, dataAList, dataBList, otherList);
			} else if (excelFileName.indexOf("GR070108") > -1) {
				setXlsxData070108(wb, dataAList, dataBList, otherList);
			} else if (excelFileName.indexOf("GR070109") > -1) {
				setXlsxData070108(wb, dataAList, dataBList, otherList);
			} else if (excelFileName.indexOf("GR070201") > -1) {
				setXlsxData070201(wb, dataAList);
			} else if (excelFileName.indexOf("GR070202") > -1) {
				setXlsxData070202(wb, dataAList, dataBList);
			} else if (excelFileName.indexOf("GR070203") > -1) {
				setXlsxData070203(wb, dataAList);
			} else if (excelFileName.indexOf("GR070204") > -1) {
				setXlsxData070204(wb, dataAList);
			} else if (excelFileName.indexOf("GR070205") > -1) {
				setXlsxData070205(wb, dataAList);
			} else if (excelFileName.indexOf("GR070206") > -1) {
				setXlsxData070206(wb, dataAList);
			} else if (excelFileName.indexOf("GR070207") > -1) {
				setXlsxData070207(wb, dataAList);
			} else if (excelFileName.indexOf("GR070208") > -1) {
				setXlsxData070208(wb, dataAList);
			} else if (excelFileName.indexOf("GR070301") > -1) {
				setXlsxData070301(wb, dataAList);
			} else if (excelFileName.indexOf("GR070302") > -1) {
				setXlsxData070302(wb, dataAList);
			} else if (excelFileName.indexOf("GR070303") > -1) {
				setXlsxData070303(wb, dataAList);
			} else if (excelFileName.indexOf("GR070304") > -1) {
				setXlsxData070304(wb, dataAList);
			} else if (excelFileName.indexOf("GR070305") > -1) {
				setXlsxData070304(wb, dataAList);
			} else if (excelFileName.indexOf("GR070306") > -1) {
				setXlsxData070306(wb, dataAList);
			} else if (excelFileName.indexOf("GR070307") > -1) {
				setXlsxData070307(wb, dataAList);
			} else if (excelFileName.indexOf("GR070308") > -1) {
				setXlsxData070307(wb, dataAList);
			} else if (excelFileName.indexOf("GR070401") > -1) {
				setXlsxData070401(wb, dataAList);
			} else if (excelFileName.indexOf("GR070402") > -1) {
				setXlsxData070402(wb, dataAList, dataBList);
			} else if (excelFileName.indexOf("GR070403") > -1) {
				setXlsxData070403(wb, dataAList, dataBList);
			}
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

	public void readXlsxDataGr03(String filePath, String excelFileName, List<Gr03DTO> excelDataList) throws Exception {
		try (XSSFWorkbook wb = new XSSFWorkbook(new FileInputStream(new File(filePath)))) {
			if (excelFileName.indexOf("GR030000") > -1) {
				setXlsxData030000(wb, excelDataList);
			}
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

	public void setXlsxData030000(XSSFWorkbook wb, List<Gr03DTO> excelDataList) throws Exception {
		XSSFSheet sheet = wb.getSheetAt(0);
		XSSFCellStyle style3 = getStyle3(wb);
		XSSFCellStyle style4 = getStyle4(wb);
		int rowStartNum = 7;
		int colStartNum = 1;
		int col = 0;
		String beforeContents = "";
		String contents = "";

		for (int i = 0; i < sheet.getLastRowNum(); i++) {
			if (i == 3) {
				setData(sheet, i, 1, excelDataList.get(0).getF_work_date(), null);
			} else if (i == rowStartNum) {
				for (int k = 0; k < excelDataList.size(); k++) {
					col = colStartNum;
					beforeContents = "";
					contents = "";

					if (CommonUtil.isValid(excelDataList.get(k).getF_before_subject())) {
						beforeContents += "☐ (제목) " + excelDataList.get(k).getF_before_subject();
					}
					if (CommonUtil.isValid(excelDataList.get(k).getF_before_requestor())) {
						beforeContents += "\n ◦ 요청자 : " + excelDataList.get(k).getF_before_requestor();
					}
					if (CommonUtil.isValid(excelDataList.get(k).getF_before_contents())) {
						beforeContents += "\n " + excelDataList.get(k).getF_before_contents().replaceAll("&nbsp;", " ")
								.replaceAll("<[^>]*>", "");
					}

					if (CommonUtil.isValid(excelDataList.get(k).getF_subject())) {
						contents += "☐ (제목) " + excelDataList.get(k).getF_subject();
					}
					if (CommonUtil.isValid(excelDataList.get(k).getF_requestor())) {
						contents += "\n ◦ 요청자 : " + excelDataList.get(k).getF_requestor();
					}
					if (CommonUtil.isValid(excelDataList.get(k).getF_contents())) {
						contents += "\n " + excelDataList.get(k).getF_contents().replaceAll("&nbsp;", " ")
								.replaceAll("<[^>]*>", "");
					}

					setData(sheet, rowStartNum + k, col++, excelDataList.get(k).getF_site_name(), style3);
					setData(sheet, rowStartNum + k, col++, beforeContents, style4);
					setData(sheet, rowStartNum + k, col++, excelDataList.get(k).getF_before_worker_name(), style3);
					setData(sheet, rowStartNum + k, col++, contents, style4);
					setData(sheet, rowStartNum + k, col++, excelDataList.get(k).getF_worker_name(), style3);
				}
			}
		}
	}

	public void setXlsxData070101(XSSFWorkbook wb, List<String> dataAList, List<String> dataBList,
			List<String> otherList) throws Exception {
		XSSFSheet sheet = wb.getSheetAt(0);
		XSSFCellStyle style1 = wb.createCellStyle();
		XSSFCellStyle style2 = getStyle2(wb);
		XSSFCellStyle style3 = getStyle3(wb);
		int cntA = 0;
		int cntB = 0;
		int cntOther = 0;

		for (int i = 0; i < sheet.getLastRowNum(); i++) {
			if (i == 0) {
				setData(sheet, i, 1, "수차발전기 상태진단시스템 운영기록 (" + unit + "호기)", null);
			} else if (i == 1) {
				setData(sheet, i, 1, "• " + downFileName.substring(0, 3), null);
			} else if (i == 2) {
				setData(sheet, i, 1,
						"• 대상호기 : 제 " + unit + " 호기                             ( 기간 : " + searchDate + " )", style1);
			} else if (i == 5) {
				setData(sheet, i, 1, "작 성 자 : " + userName, null);
				setData(sheet, i, 9, searchDate, null);
				setData(sheet, i, 15, "출력 : " + otherList.get(cntOther) + " MW", null);
				cntOther++;
			} else if (i == 10 || i == 11) {
				if (dataAList.size() > cntA) {
					setData(sheet, i, 16, dataAList.get(cntA), style2);
					cntA++;
				}
			} else if (i > 11 && i < 16) {
				for (int j = 5; j < 15; j++) {
					if (dataAList.size() <= cntA) {
						break;
					}
					if (j == 8 || j == 9 || j == 14) { // 총진동 추이, 위상각 추이
						setData(sheet, i, j, otherList.get(cntOther), style3);
						cntOther++;
					} else if (j == 5 || j == 6 || j == 7 || j == 13) {
						setData(sheet, i, j, dataAList.get(cntA), style2);
						cntA++;
					}
				}
			} else if (i == 16 || i == 18 || i == 20) {
				if (dataAList.size() > cntA) {
					setData(sheet, i, 5, dataAList.get(cntA), style2);
					cntA++;
					setData(sheet, i, 8, otherList.get(cntOther), style3);
					cntOther++;
					setData(sheet, i, 14, otherList.get(cntOther), style3);
					cntOther++;
				}
			} else if (i == 22) {
				if (dataAList.size() > cntA) {
					setData(sheet, i, 5, dataAList.get(cntA), style2);
					cntA++;
				}
			} else if (i == 25) {
				setData(sheet, i, 1, "작 성 자 : " + userName, null);
				setData(sheet, i, 8, LocalDate.now().toString(), null);
				setData(sheet, i, 11, searchDate, null);
			} else if (i > 29 && i < 40) {
				if (dataBList.size() > cntB) {
					setData(sheet, i, 5, dataBList.get(cntB), style3);
					cntB++;
				}
			} else {
				continue;
			}
		}
	}

	public void setXlsxData070102(XSSFWorkbook wb, List<String> dataAList, List<String> dataBList) throws Exception {
		XSSFSheet sheet = wb.getSheetAt(0);
		XSSFCellStyle style1 = wb.createCellStyle();
		XSSFCellStyle style2 = getStyle2(wb);
		XSSFCellStyle style3 = getStyle3(wb);
		int cntA = 0;
		int cntB = 0;

		for (int i = 0; i < sheet.getLastRowNum(); i++) {
			if (i == 2) {
				setData(sheet, i, 1, "- 대상호기 : 제 " + unit + "호기", style1);
			} else if (i == 5) {
				setData(sheet, i, 1, "작 성 자 : " + userName, null);
				setData(sheet, i, 11, "측 정 일 시 : " + searchDate, null);
			} else if (i > 6 && i < 29) {
				for (int j = 6; j <= 18; j++) {
					if (dataAList.size() <= cntA) {
						break;
					}
					if (i == 13 || i == 18 || i == 23 || i == 28) {
						setData(sheet, i, j, "-", style3);
					} else if (j == 18 || i == 11 || i == 12 || i == 16 || i == 17 || i == 21 || i == 22 || i == 26
							|| i == 27) {
						setData(sheet, i, j, dataAList.get(cntA), style3);
						cntA++;
					} else {
						setData(sheet, i, j, dataAList.get(cntA).replaceAll("&lt;", ">").replaceAll("&gt;", "<"),
								style2);
						cntA++;
					}
				}
			} else if (i == 31) {
				setData(sheet, i, 1, "작 성 자 : " + userName, null);
				setData(sheet, i, 11, "측 정 일 시 : " + searchDate, null);
			} else if (i > 32 && i < 52) {
				for (int j = 6; j <= 18; j++) {
					if (dataBList.size() <= cntB) {
						break;
					}
					if (j == 18) {
						setData(sheet, i, j, dataBList.get(cntB), style3);
					} else if (i == 37) {
						setData(sheet, i, j, dataBList.get(cntB).replaceAll("&lt;", ">").replaceAll("&gt;", "<"),
								style2);
					} else {
						setData(sheet, i, j, dataBList.get(cntB), style2);
					}
					cntB++;
				}
			} else {
				continue;
			}
		}
	}

	public void setXlsxData070103(XSSFWorkbook wb, List<String> dataAList, List<String> dataBList) throws Exception {
		XSSFSheet sheet = wb.getSheetAt(0);
		XSSFCellStyle style1 = wb.createCellStyle();
		XSSFCellStyle style2 = getStyle2(wb);
		XSSFCellStyle style3 = getStyle3(wb);
		int cntA = 0;
		int cntB = 0;

		for (int i = 0; i < sheet.getLastRowNum(); i++) {
			if (i == 2) {
				setData(sheet, i, 1, "- 대상호기 : 제 " + unit + "호기", style1);
			} else if (i == 5) {
				setData(sheet, i, 1, "작 성 자 : " + userName, null);
				setData(sheet, i, 11, "측 정 일 시 : " + searchDate, null);
			} else if (i > 6 && i < 29) {
				for (int j = 6; j <= 18; j++) {
					if (dataAList.size() <= cntA) {
						break;
					}
					if (i == 13 || i == 18 || i == 23 || i == 28) {
						setData(sheet, i, j, "-", style3);
					} else if (j == 18 || i == 11 || i == 12 || i == 16 || i == 17 || i == 21 || i == 22 || i == 26
							|| i == 27) {
						setData(sheet, i, j, dataAList.get(cntA), style3);
						cntA++;
					} else {
						setData(sheet, i, j, dataAList.get(cntA).replaceAll("&lt;", ">").replaceAll("&gt;", "<"),
								style2);
						cntA++;
					}
				}
			} else if (i == 31) {
				setData(sheet, i, 1, "작 성 자 : " + userName, null);
				setData(sheet, i, 11, "측 정 일 시 : " + searchDate, null);
			} else if (i > 32 && i < 42) {
				for (int j = 6; j <= 18; j++) {
					if (dataBList.size() <= cntB) {
						break;
					}
					if (j == 18) {
						setData(sheet, i, j, dataBList.get(cntB), style3);
					} else {
						setData(sheet, i, j, dataBList.get(cntB).replaceAll("&lt;", ">").replaceAll("&gt;", "<"),
								style2);
					}
					cntB++;
				}
			} else {
				continue;
			}
		}
	}

	public void setXlsxData070104(XSSFWorkbook wb, List<String> dataAList, List<String> dataBList) throws Exception {
		XSSFSheet sheet = wb.getSheetAt(0);
		XSSFCellStyle style1 = wb.createCellStyle();
		XSSFCellStyle style2 = getStyle2(wb);
		XSSFCellStyle style3 = getStyle3(wb);
		int cntA = 0;
		int cntB = 0;

		for (int i = 0; i < sheet.getLastRowNum(); i++) {
			if (i == 2) {
				setData(sheet, i, 1, "- 대상호기 : 제 " + unit + "호기", style1);
			} else if (i == 5) {
				setData(sheet, i, 1, "작 성 자 : " + userName, null);
				setData(sheet, i, 11, "측 정 일 시 : " + searchDate, null);
			} else if (i > 6 && i < 29) {
				for (int j = 6; j <= 18; j++) {
					if (dataAList.size() <= cntA) {
						break;
					}
					if (j == 18 || i == 11 || i == 12 || i == 16 || i == 17 || i == 17 || i == 21 || i == 22 || i == 26
							|| i == 27) {
						setData(sheet, i, j, dataAList.get(cntA), style3);
					} else {
						setData(sheet, i, j, dataAList.get(cntA).replaceAll("&lt;", ">").replaceAll("&gt;", "<"),
								style2);
					}
					cntA++;
				}
			} else if (i == 31) {
				setData(sheet, i, 1, "작 성 자 : " + userName, null);
				setData(sheet, i, 11, "측 정 일 시 : " + searchDate, null);
			} else if (i > 32 && i < 48) {
				for (int j = 6; j <= 18; j++) {
					if (dataBList.size() <= cntB) {
						break;
					}
					if (j == 18) {
						setData(sheet, i, j, dataBList.get(cntB), style3);
					} else {
						setData(sheet, i, j, dataBList.get(cntB), style2);
					}
					cntB++;
				}
			} else {
				continue;
			}
		}
	}

	// 상태진단 용담, 주암
	public void setXlsxData070108(XSSFWorkbook wb, List<String> dataAList, List<String> dataBList,
			List<String> otherList) throws Exception {
		XSSFSheet sheet = wb.getSheetAt(0);
		XSSFCellStyle style1 = wb.createCellStyle();
		XSSFCellStyle style2 = getStyle2(wb);
		XSSFCellStyle style3 = getStyle3(wb);
		int cntA = 0;
		int cntB = 0;
		int cntOther = 0;
		String mw = "";

		for (int i = 0; i < sheet.getLastRowNum(); i++) {
			if (i == 0) {
				setData(sheet, i, 1, "수차발전기 상태진단시스템 운영기록 (" + unit + "호기)", null);
			} else if (i == 1) {
				setData(sheet, i, 1, "• " + downFileName.substring(0, 3), null);
			} else if (i == 2) {
				setData(sheet, i, 1,
						"• 대상호기 : 제 " + unit + " 호기                             ( 기간 : " + searchDate + " )", style1);
			} else if (i == 5) {
				setData(sheet, i, 1, "작 성 자 : " + userName, null);
				setData(sheet, i, 9, searchDate, null);
				mw = otherList.get(cntOther);
				setData(sheet, i, 15, "출력 : " + mw + " MW", null);
				cntOther++;
			} else if (i == 10) {
				if (dataAList.size() > cntA) {
					setData(sheet, i, 16, dataAList.get(cntA), style2);
					cntA++;
				}
			} else if (i == 11) {
				if (dataAList.size() > cntA) {
					setData(sheet, i, 16, dataAList.get(cntA), style2);
					cntA++;
					setData(sheet, 10, 5, dataAList.get(cntA), style2);
					cntA++;
				}
			} else if (i > 11 && i < 18) {
				// 총진동, 1X, 위상각, METAL
				for (int j = 5; j < 8; j++) {
					if (dataAList.size() <= cntA) {
						break;
					}
					setData(sheet, i, j, dataAList.get(cntA), style2);
					cntA++;
					if (j == 7 && (i == 12 || i == 14 || i == 16)) {
						// if (cntA == 7 || cntA == 14 || cntA == 21) {
						setData(sheet, i, 12, dataAList.get(cntA), style2);
						cntA++;
						// }
					}
				}
				// 총진동 추이, 위상각 추이, 종합판정
				for (int j = 8; j < 15; j++) {
					if (j == 8) {
						setData(sheet, i, j, otherList.get(cntOther), style3);
						cntOther++;
					} else if (j == 9) {
						setData(sheet, i, j, otherList.get(cntOther), style3);
						cntOther++;
					} else if (j == 14) {
						setData(sheet, i, j, otherList.get(cntOther), style3);
						cntOther++;
					}
				}
			} else if (i > 17 && i < 27) {
				if (i == 18 || i == 20 || i == 22 || i == 24 || i == 26) {
					if (dataAList.size() > cntA) {
						setData(sheet, i, 5, dataAList.get(cntA), style2);
						cntA++;
						setData(sheet, i, 8, otherList.get(cntOther), style3);
						cntOther++;
						setData(sheet, i, 14, otherList.get(cntOther), style3);
						cntOther++;
					}
				}
			} else if (i == 29) {
				setData(sheet, i, 1, "작 성 자 : " + userName, null);
				setData(sheet, i, 8, mw, null);
				setData(sheet, i, 11, searchDate, null);
			} else if (i > 33 && i < 42) {
				if (i == 34 || i == 36 || i > 37) {
					if (dataBList.size() > cntB) {
						setData(sheet, i, 5, dataBList.get(cntB), style3);
						cntB++;
						setData(sheet, i, 6, dataBList.get(cntB), style3);
						cntB++;
						setData(sheet, i, 9, dataBList.get(cntB), style3);
						cntB++;
					}
				}
			} else {
				continue;
			}
		}
	}

	public void setXlsxData070201(XSSFWorkbook wb, List<String> dataAList) throws Exception {
		XSSFSheet sheet = wb.getSheetAt(0);
		XSSFCellStyle style1 = wb.createCellStyle();
		XSSFCellStyle style2 = getStyle2(wb);
		XSSFCellStyle style3 = getStyle3(wb);
		int cntA = 0;

		for (int i = 0; i < sheet.getLastRowNum(); i++) {
			if (i == 2) {
				setData(sheet, i, 1, "• 대상호기 : 제 " + unit + "호기", style1);
			} else if (i == 4) {
				setData(sheet, i, 1, "작 성 자 : " + userName, null);
				setData(sheet, i, 9, "점 검 일 시 : " + searchDate, null);
			} else if (i == 7 || i == 12 || i == 16 || i == 22) {
				if (dataAList.size() <= cntA) {
					break;
				}
				if (i == 7 || i == 12 || i == 16 || i == 22) {
					setData(sheet, i, 14, dataAList.get(cntA), style2);
					cntA++;
					setData(sheet, i, 15, dataAList.get(cntA), style3);
					cntA++;
				}
			} else {
				continue;
			}
		}
	}

	public void setXlsxData070202(XSSFWorkbook wb, List<String> dataAList, List<String> dataBList) throws Exception {
		XSSFSheet sheet = wb.getSheetAt(0);
		XSSFCellStyle style1 = wb.createCellStyle();
		XSSFCellStyle style2 = getStyle2(wb);
		XSSFCellStyle style3 = getStyle3(wb);
		int cntA = 0;
		int cntB = 0;

		for (int i = 0; i < sheet.getLastRowNum(); i++) {
			if (i == 2) {
				setData(sheet, i, 1, "- 대상호기 : 제 " + unit + "호기", style1);
			} else if (i == 5) {
				setData(sheet, i, 1, "작 성 자 : " + userName, null);
				setData(sheet, i, 5, "측 정 일 시 : " + searchDate, null);
			} else if (i > 6 && i < 22) {
				if (i == 7 || i == 11 || i == 15 || i == 19) {
					for (int j = 5; j <= 8; j++) {
						if (dataAList.size() <= cntA) {
							break;
						}
						if (j == 8) {
							setData(sheet, i, j, dataAList.get(cntA), style3);
						} else {
							setData(sheet, i, j, dataAList.get(cntA), style2);
						}
						cntA++;
					}
				}
			} else if (i == 32) {
				setData(sheet, i, 1, "작 성 자 : " + userName, null);
				setData(sheet, i, 5, "측 정 일 시 : " + searchDate, null);
			} else if (i > 33 && i < 41) {
				if (i == 34 || i == 38) {
					for (int j = 5; j <= 8; j++) {
						if (dataBList.size() <= cntB) {
							break;
						}
						if (j == 8) {
							setData(sheet, i, j, dataBList.get(cntB), style3);
						} else {
							setData(sheet, i, j, dataBList.get(cntB), style2);
						}
						cntB++;
					}
				}
			} else {
				continue;
			}
		}
	}

	public void setXlsxData070203(XSSFWorkbook wb, List<String> dataAList) throws Exception {
		XSSFSheet sheet = wb.getSheetAt(0);
		XSSFCellStyle style1 = wb.createCellStyle();
		XSSFCellStyle style2 = getStyle2(wb);
		XSSFCellStyle style3 = getStyle3(wb);
		int cntA = 0;

		for (int i = 0; i < sheet.getLastRowNum(); i++) {
			if (i == 2) {
				setData(sheet, i, 1, "- 대상호기 : 제 " + unit + "호기", style1);
			} else if (i == 4) {
				setData(sheet, i, 1, "작 성 자 : " + userName, null);
				setData(sheet, i, 5, "측 정 일 시 : " + searchDate, null);
			} else if (i > 5 && i < 12) {
				if (i == 6 || i == 10) {
					for (int j = 5; j <= 8; j++) {
						if (dataAList.size() <= cntA) {
							break;
						}
						if (j == 8) {
							setData(sheet, i, j, dataAList.get(cntA), style3);
						} else {
							setData(sheet, i, j, dataAList.get(cntA), style2);
						}
						cntA++;
					}
				}
			} else {
				continue;
			}
		}
	}

	// 유중가스 안동
	public void setXlsxData070204(XSSFWorkbook wb, List<String> dataAList) throws Exception {
		XSSFSheet sheet = wb.getSheetAt(0);
		XSSFCellStyle style1 = wb.createCellStyle();
		XSSFCellStyle style2 = getStyle2(wb);
		XSSFCellStyle style3 = getStyle3(wb);
		int cntA = 0;

		for (int i = 0; i < sheet.getLastRowNum(); i++) {
			if (i == 2) {
				setData(sheet, i, 1, "• 대상호기 : 제 " + unit + "호기", style1);
			} else if (i == 4) {
				setData(sheet, i, 1, "작 성 자 : " + userName, null);
				setData(sheet, i, 9, "점 검 일 시 : " + searchDate, null);
			} else if (i == 7 || i == 11 || i == 14) {
				if (dataAList.size() <= cntA) {
					break;
				}
				if (i == 7 || i == 11 || i == 14) {
					setData(sheet, i, 14, dataAList.get(cntA), style2);
					cntA++;
					setData(sheet, i, 15, dataAList.get(cntA), style3);
					cntA++;
				}
			} else {
				continue;
			}
		}
	}

	// 유중가스 임하
	public void setXlsxData070205(XSSFWorkbook wb, List<String> dataAList) throws Exception {
		XSSFSheet sheet = wb.getSheetAt(0);
		XSSFCellStyle style1 = wb.createCellStyle();
		XSSFCellStyle style2 = getStyle2(wb);
		XSSFCellStyle style3 = getStyle3(wb);
		int cntA = 0;

		for (int i = 0; i < sheet.getLastRowNum(); i++) {
			if (i == 2) {
				setData(sheet, i, 1, "• 대상호기 : 제 " + unit + "호기", style1);
			} else if (i == 4) {
				setData(sheet, i, 1, "작 성 자 : " + userName, null);
				setData(sheet, i, 9, "점 검 일 시 : " + searchDate, null);
			} else if (i == 7 || i == 12 || i == 16 || i == 22) {
				if (dataAList.size() <= cntA) {
					break;
				}
				if (i == 7 || i == 12 || i == 16 || i == 22) {
					setData(sheet, i, 14, dataAList.get(cntA), style2);
					cntA++;
					setData(sheet, i, 15, dataAList.get(cntA), style3);
					cntA++;
				}
			} else {
				continue;
			}
		}
	}

	// 유중가스 대청
	public void setXlsxData070206(XSSFWorkbook wb, List<String> dataAList) throws Exception {
		XSSFSheet sheet = wb.getSheetAt(0);
		XSSFCellStyle style1 = wb.createCellStyle();
		XSSFCellStyle style2 = getStyle2(wb);
		XSSFCellStyle style3 = getStyle3(wb);
		int cntA = 0;

		for (int i = 0; i < sheet.getLastRowNum(); i++) {
			if (i == 2) {
				setData(sheet, i, 1, "• 대상호기 : 제 " + unit + "호기", style1);
			} else if (i == 4) {
				setData(sheet, i, 1, "작 성 자 : " + userName, null);
				setData(sheet, i, 9, "점 검 일 시 : " + searchDate, null);
			} else if (i == 7 || i == 11 || i == 15 || i == 20 || i == 22) {
				if (dataAList.size() <= cntA) {
					break;
				}
				if (i == 7 || i == 11 || i == 15 || i == 20 || i == 22) {
					for (int j = 14; j < 17; j++) {
						setData(sheet, i, j, dataAList.get(cntA), style2);
						cntA++;
					}
					setData(sheet, i, 17, dataAList.get(cntA), style3);
					cntA++;
				}
			} else {
				continue;
			}
		}
	}

	// 유중가스 용담, 주암
	public void setXlsxData070207(XSSFWorkbook wb, List<String> dataAList) throws Exception {
		XSSFSheet sheet = wb.getSheetAt(0);
		XSSFCellStyle style1 = wb.createCellStyle();
		XSSFCellStyle style2 = getStyle2(wb);
		XSSFCellStyle style3 = getStyle3(wb);
		int cntA = 0;

		for (int i = 0; i < sheet.getLastRowNum(); i++) {
			if (i == 2) {
				setData(sheet, i, 1, "• 대상호기 : 제 " + unit + "호기", style1);
			} else if (i == 4) {
				setData(sheet, i, 1, "작 성 자 : " + userName, null);
				setData(sheet, i, 9, "점 검 일 시 : " + searchDate, null);
			} else if (i == 7 || i == 11 || i == 15 || i == 20 || i == 22) {
				if (dataAList.size() <= cntA) {
					break;
				}
				if (i == 7 || i == 11 || i == 15 || i == 20) {
					setData(sheet, i, 14, dataAList.get(cntA), style2);
					cntA++;
					setData(sheet, i, 15, dataAList.get(cntA), style3);
					cntA++;
				}
			} else {
				continue;
			}
		}
	}

	// 유중가스 용담, 주암
	public void setXlsxData070208(XSSFWorkbook wb, List<String> dataAList) throws Exception {
		XSSFSheet sheet = wb.getSheetAt(0);
		XSSFCellStyle style1 = wb.createCellStyle();
		XSSFCellStyle style2 = getStyle2(wb);
		XSSFCellStyle style3 = getStyle3(wb);
		int cntA = 0;
		
		for (int i = 0; i < sheet.getLastRowNum(); i++) {
			if (i == 2) {
				setData(sheet, i, 1, "• 대상호기 : 제 " + unit + "호기", style1);
			} else if (i == 4) {
				setData(sheet, i, 1, "작 성 자 : " + userName, null);
				setData(sheet, i, 9, "점 검 일 시 : " + searchDate, null);
			} else if (i == 7 || i == 11 || i == 15 || i == 20 || i == 23) {
				if (dataAList.size() <= cntA) {
					break;
				}
				if (i == 7 || i == 11 || i == 15 || i == 20 || i == 23) {
					setData(sheet, i, 14, dataAList.get(cntA), style2);
					cntA++;
					setData(sheet, i, 15, dataAList.get(cntA), style3);
					cntA++;
				}
			} else {
				continue;
			}
		}
	}

	public void setXlsxData070301(XSSFWorkbook wb, List<String> dataAList) throws Exception {
		XSSFSheet sheet = wb.getSheetAt(0);
		XSSFCellStyle style1 = wb.createCellStyle();
		XSSFCellStyle style2 = getStyle2(wb);
		XSSFCellStyle style3 = getStyle3(wb);
		int cntA = 0;

		for (int i = 0; i < sheet.getLastRowNum(); i++) {
			if (i == 2) {
				setData(sheet, i, 1, "• 대상호기 : 제 " + unit + "호기", style1);
			} else if (i == 4) {
				setData(sheet, i, 1, "작 성 자 : " + userName, null);
				setData(sheet, i, 9, "점 검 일 시 : " + searchDate, null);
			} else if (i == 7 || i == 10 || i == 13 || i == 16 || i == 19 || i == 22) {
				if (dataAList.size() <= cntA) {
					break;
				}
				setData(sheet, i, 15, dataAList.get(cntA), style3);
				cntA++;
				setData(sheet, i, 14, dataAList.get(cntA), style2);
				cntA++;
				setData(sheet, i, 13, dataAList.get(cntA), style2);
				cntA++;
				setData(sheet, i, 12, dataAList.get(cntA), style2);
				cntA++;
			} else {
				continue;
			}
		}
	}

	public void setXlsxData070302(XSSFWorkbook wb, List<String> dataAList) throws Exception {
		XSSFSheet sheet = wb.getSheetAt(0);
		XSSFCellStyle style1 = wb.createCellStyle();
		XSSFCellStyle style2 = getStyle2(wb);
		XSSFCellStyle style3 = getStyle3(wb);
		int cntA = 0;

		for (int i = 0; i < sheet.getLastRowNum(); i++) {
			if (i == 2) {
				setData(sheet, i, 1, "- 대상호기 : 제 " + unit + "호기", style1);
			} else if (i == 4) {
				setData(sheet, i, 1, "작 성 자 : " + userName, null);
				setData(sheet, i, 5, "측 정 일 시 : " + searchDate, null);
			} else if (i > 5 && i < 18) {
				if (i == 7 || i == 9 || i == 11 || i == 13 || i == 15 || i == 17) {
					for (int j = 4; j <= 7; j++) {
						if (dataAList.size() <= cntA) {
							break;
						}
						if (j == 7) {
							setData(sheet, i, j, dataAList.get(cntA), style3);
						} else {
							setData(sheet, i, j, dataAList.get(cntA), style2);
						}
						cntA++;
					}
				}
			} else {
				continue;
			}
		}
	}

	public void setXlsxData070303(XSSFWorkbook wb, List<String> dataAList) throws Exception {
		XSSFSheet sheet = wb.getSheetAt(0);
		XSSFCellStyle style1 = wb.createCellStyle();
		XSSFCellStyle style2 = getStyle2(wb);
		XSSFCellStyle style3 = getStyle3(wb);
		int cntA = 0;

		for (int i = 0; i < sheet.getLastRowNum(); i++) {
			if (i == 2) {
				setData(sheet, i, 1, "- 대상호기 : 제 " + unit + "호기", style1);
			} else if (i == 4) {
				setData(sheet, i, 1, "작 성 자 : " + userName, null);
				setData(sheet, i, 5, "측 정 일 시 : " + searchDate, null);
			} else if (i > 5 && i < 18) {
				if (i == 7 || i == 9 || i == 11 || i == 13 || i == 15 || i == 17) {
					for (int j = 4; j <= 7; j++) {
						if (dataAList.size() <= cntA) {
							break;
						}
						if (j == 7) {
							setData(sheet, i, j, dataAList.get(cntA), style3);
						} else {
							setData(sheet, i, j, dataAList.get(cntA), style2);
						}
						cntA++;
					}
				}
			} else {
				continue;
			}
		}
	}

	// 부분방전 안동, 안동
	public void setXlsxData070304(XSSFWorkbook wb, List<String> dataAList) throws Exception {
		XSSFSheet sheet = wb.getSheetAt(0);
		XSSFCellStyle style1 = wb.createCellStyle();
		XSSFCellStyle style2 = getStyle2(wb);
		XSSFCellStyle style3 = getStyle3(wb);
		int cntA = 3;
		for (int i = 0; i < sheet.getLastRowNum(); i++) {
			if (i == 2) {
				setData(sheet, i, 1, "- 대상호기 : 제 " + unit + "호기", style1);
			} else if (i == 4) {
				setData(sheet, i, 1, "작 성 자 : " + userName, null);
				setData(sheet, i, 9, "측 정 일 시 : " + searchDate, null);
			} else if (i > 5 && i < 23) {
				if (i == 7 || i == 10 || i == 13 || i == 16 || i == 19 || i == 22) {
					for (int j = 12; j <= 15; j++) {
						if (dataAList.size() <= cntA) {
							break;
						}
						if (j == 15) {
							setData(sheet, i, j, dataAList.get(cntA), style3);
							cntA = cntA + 7;
						} else {
							setData(sheet, i, j, dataAList.get(cntA), style2);
							cntA--;
						}
					}
				}
			} else {
				continue;
			}
		}
	}

	// 부분방전 대청
	public void setXlsxData070306(XSSFWorkbook wb, List<String> dataAList) throws Exception {
		XSSFSheet sheet = wb.getSheetAt(0);
		XSSFCellStyle style1 = wb.createCellStyle();
		XSSFCellStyle style2 = getStyle2(wb);
		XSSFCellStyle style3 = getStyle3(wb);
		int cntA = 3;
		for (int i = 0; i < sheet.getLastRowNum(); i++) {
			if (i == 10) {
				System.out.println("hi");
			}
			if (i == 2) {
				setData(sheet, i, 1, "- 대상호기 : 제 " + unit + "호기", style1);
			} else if (i == 4) {
				setData(sheet, i, 1, "작 성 자 : " + userName, null);
				setData(sheet, i, 9, "점 검 기 간 : " + searchDate, null);
			} else if (i > 5 && i < 23) {
				if (i == 7 || i == 10 || i == 13 || i == 16 || i == 19 || i == 22) {
					for (int j = 11; j <= 14; j++) {
						if (dataAList.size() <= cntA) {
							break;
						}
						if (j == 14) {
							setData(sheet, i, j, dataAList.get(cntA), style3);
							cntA = cntA + 7;
						} else {
							setData(sheet, i, j, dataAList.get(cntA), style2);
							cntA--;
						}
					}
				}
			} else {
				continue;
			}
		}
	}

	// 부분방전 용담, 주암
	public void setXlsxData070307(XSSFWorkbook wb, List<String> dataAList) throws Exception {
		XSSFSheet sheet = wb.getSheetAt(0);
		XSSFCellStyle style1 = wb.createCellStyle();
		XSSFCellStyle style2 = getStyle2(wb);
		XSSFCellStyle style3 = getStyle3(wb);
		int cntA = 0;
		for (int i = 0; i < sheet.getLastRowNum(); i++) {
			if (i == 2) {
				setData(sheet, i, 1, "- 대상호기 : 제 " + unit + "호기", style1);
			} else if (i == 4) {
				setData(sheet, i, 1, "작 성 자 : " + userName, null);
				setData(sheet, i, 9, "점 검 기 간 : " + searchDate, null);
			} else if (i > 5 && i < 23) {
				if (i == 7 || i == 10 || i == 13 || i == 16 || i == 19 || i == 22) {
					for (int j = 15; j > 11; j--) {
						if (dataAList.size() <= cntA) {
							break;
						}
						if (j == 15) {
							setData(sheet, i, j, dataAList.get(cntA), style3);
							cntA++;
						} else {
							setData(sheet, i, j, dataAList.get(cntA), style2);
							cntA++;
						}
					}
				}
			} else {
				continue;
			}
		}
	}

	public void setXlsxData070401(XSSFWorkbook wb, List<String> dataAList) throws Exception {
		XSSFSheet sheet = wb.getSheetAt(0);
		XSSFCellStyle style1 = wb.createCellStyle();
		XSSFCellStyle style2 = getStyle2(wb);
		XSSFCellStyle style3 = getStyle3(wb);
		int cntA = 0;

		for (int i = 0; i < sheet.getLastRowNum(); i++) {
			if (i == 2) {
				setData(sheet, i, 1, "- 대상호기 : 제 " + unit + "호기", style1);
			} else if (i == 4) {
				setData(sheet, i, 1, "작 성 자 : " + userName, null);
				setData(sheet, i, 6, "측 정 일 시 : " + searchDate, null);
			} else if (i > 5 && i < 23) {
				if (i != 14 && i != 17) {
					for (int j = 6; j <= 9; j++) {
						if (dataAList.size() <= cntA) {
							break;
						}
						if (j == 9) {
							setData(sheet, i, j, dataAList.get(cntA), style3);
						} else {
							setData(sheet, i, j, dataAList.get(cntA), style2);
						}
						cntA++;
					}
				}
			} else {
				continue;
			}
		}
	}

	// 송변전 안동댐
	/*
	 * public void setXlsxData070402(XSSFWorkbook wb, List<String> dataAList,
	 * List<String> dataBList) throws Exception { XSSFSheet sheet =
	 * wb.getSheetAt(0); XSSFCellStyle style1 = wb.createCellStyle();
	 * XSSFCellStyle style2 = getStyle2(wb); XSSFCellStyle style3 =
	 * getStyle3(wb); int cntA = 0; int cntB = 0;
	 * 
	 * for (int i = 0; i < sheet.getLastRowNum(); i++) { if (i == 2) {
	 * setData(sheet, i, 1, "- 대상호기 : 제 " + unit + "호기", style1); } else if (i
	 * == 4) { setData(sheet, i, 1, "작 성 자 : " + userName, null); setData(sheet,
	 * i, 6, "측 정 일 시 : " + searchDate, null); } else if (i > 5 && i < 23) { if
	 * (i != 14 && i != 17) { for (int j = 6; j <= 9; j++) { if
	 * (dataAList.size() <= cntA) { break; } if (j == 9) { setData(sheet, i, j,
	 * dataAList.get(cntA), style3); } else { setData(sheet, i, j,
	 * dataAList.get(cntA), style2); } cntA++; } } } else { continue; } } }
	 */
	public void setXlsxData070402(XSSFWorkbook wb, List<String> dataAList, List<String> dataBList) throws Exception {
		XSSFSheet sheet = wb.getSheetAt(0);
		XSSFCellStyle style1 = wb.createCellStyle();
		XSSFCellStyle style2 = getStyle2(wb);
		XSSFCellStyle style3 = getStyle3(wb);
		int cntA = 0;
		int cntB = 0;

		for (int i = 0; i < sheet.getLastRowNum(); i++) {
			if (i == 2) {
				setData(sheet, i, 1, "- 대상호기 : 제 " + unit + "호기", style1);
			} else if (i == 4) {
				setData(sheet, i, 1, "작 성 자 : " + userName, null);
				setData(sheet, i, 6, "측 정 일 시 : " + searchDate, null);
			} else if (i > 5 && i < 23) {
				if (i < 12 || i > 13) {
					if (dataAList.size() <= cntA || dataBList.size() <= cntB) {
						break;
					}
					setData(sheet, i, 9, dataBList.get(cntB++), style3);
					if (i < 12) {
						setData(sheet, i, 7, dataAList.get(cntA++), style2);
					} else if (i > 13) {
						for (int j = 3; j <= 7; j += 2) {
							setData(sheet, i, j, dataAList.get(cntA++), style2);
							if (j == 7) {
								cntA += -6;
							} else {
								cntA += 2;
							}
						}
					}
				}
			} else {
				continue;
			}
		}
	}

	// 송변전 대청댐
	public void setXlsxData070403(XSSFWorkbook wb, List<String> dataAList, List<String> dataBList) throws Exception {
		XSSFSheet sheet = wb.getSheetAt(0);
		XSSFCellStyle style1 = wb.createCellStyle();
		XSSFCellStyle style2 = getStyle2(wb);
		XSSFCellStyle style3 = getStyle3(wb);
		int cntA = 0;
		int cntB = 0;

		for (int i = 0; i < sheet.getLastRowNum(); i++) {
			if (i == 2) {
				setData(sheet, i, 1, "- 대상호기 : 제 " + unit + "호기", style1);
			} else if (i == 4) {
				setData(sheet, i, 1, "작 성 자 : " + userName, null);
				setData(sheet, i, 8, "측 정 일 시 : " + searchDate, null);
			} else if (i > 6 && i < 19) {
				if (i < 13 || i > 15) {
					if (dataAList.size() <= cntA || dataBList.size() <= cntB) {
						break;
					}

					setData(sheet, i, 12, dataBList.get(cntB++), style3);
					if (i < 13) {
						for (int j = 9; j < 12; j++) {
							setData(sheet, i, j, dataAList.get(cntA++), style2);
						}
					} else if (i > 15) {
						for (int j = 3; j < 12; j++) {
							setData(sheet, i, j, dataAList.get(cntA++), style2);
							if (j == 11) {
								cntA += -18;
							} else if (j % 3 == 2) {
								cntA += 6;
							}
						}
					}
				}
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

	public XSSFCellStyle getStyle4(XSSFWorkbook wb) {
		XSSFCellStyle style = wb.createCellStyle();
		style.setWrapText(true);
		style.setVerticalAlignment(VerticalAlignment.CENTER);
		style.setBorderLeft(BorderStyle.THIN);
		style.setBorderBottom(BorderStyle.THIN);
		style.setBorderRight(BorderStyle.THIN);
		style.setBorderTop(BorderStyle.THIN);
		style.setAlignment(HorizontalAlignment.LEFT);

		return style;
	}

}