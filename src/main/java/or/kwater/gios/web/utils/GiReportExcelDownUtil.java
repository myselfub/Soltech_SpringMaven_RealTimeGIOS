package or.kwater.gios.web.utils;

import java.awt.Color;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.codehaus.jackson.map.ObjectMapper;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Component;
import org.springframework.web.util.UriUtils;

@Component
public class GiReportExcelDownUtil {
	private final double CALC_WIDTH = 21.3;
	private final int START_DATA_ROWNUM = 5;
	private final String EXTENSION = ".xlsx";
	private final String REPLACE_QUOT = "\''";
	private final String[] ROW_HEADER_TEXT_EQUALS = { "시간", "발전소명" };
	private final String[] ROW_HEADER_TEXT_CONTAINS = { "구분" };
	private final String[][] FILE_NAME = { { "GI020107", "GI020108" }, { "GI020210", "GI020211" },
			{ "GI020308", "GI020309" }, { "GI020408", "GI020409" }, { "GI020509", "GI020510" },
			{ "GI020606", "GI020607" }, { "GI020708", "GI020709" }, { "GI020808", "GI020809" },
			{ "GI020908", "GI020909" } };

	public String getQUOT() {
		return REPLACE_QUOT;
	}

	@SuppressWarnings("unchecked")
	public void createExcel(HttpServletRequest request, HttpServletResponse response, String plantName, String menuName,
			String ymd, String fileName, String tableHtmlCodeListString, String tableDataListString) throws Exception {
		ObjectMapper mapper = new ObjectMapper();
		ArrayList<String> tableHtmlCodeList = null;
		ArrayList<List<Map<String, String>>> tableDataList = null;
		try {
			tableHtmlCodeList = mapper.readValue(tableHtmlCodeListString, ArrayList.class);
			tableDataList = mapper.readValue(tableDataListString, ArrayList.class);
		} catch (IOException e) {
			System.err.println(
					this.getClass().getName() + " : Excel Download Fail. Cause, tableCode or tableData Is Null");
			return;
		}
		// 엑셀 템플릿 사용
		// (9개댐만 작업하여서 9개댐만 처리되도록 함.)
		if ("발전속보".equals(menuName) || "발전마감".equals(menuName)) {
			int plantIndex = 0; // 발전소 구분
			int menuIndex = 0; // 메뉴 구분
			String filePath = "";
			// 9개댐
			if ("소양강댐".equals(plantName) || "충주댐".equals(plantName) || "안동댐".equals(plantName)
					|| "합천댐".equals(plantName) || "임하댐".equals(plantName) || "남강댐".equals(plantName)
					|| "대청댐".equals(plantName) || "용담댐".equals(plantName) || "주암댐".equals(plantName)) {
				if ("충주댐".equals(plantName)) {
					plantIndex = 1;
				} else if ("안동댐".equals(plantName)) {
					plantIndex = 2;
				} else if ("합천댐".equals(plantName)) {
					plantIndex = 3;
				} else if ("임하댐".equals(plantName)) {
					plantIndex = 4;
				} else if ("남강댐".equals(plantName)) {
					plantIndex = 5;
				} else if ("대청댐".equals(plantName)) {
					plantIndex = 6;
				} else if ("용담댐".equals(plantName)) {
					plantIndex = 7;
				} else if ("주암댐".equals(plantName)) {
					plantIndex = 8;
				}
				if ("발전마감".equals(menuName))
					menuIndex = 1;
				filePath = request.getSession().getServletContext().getResource("/").getPath()
						+ "\\resources\\templates\\gi\\" + FILE_NAME[plantIndex][menuIndex] + "_ko_KR.xlsx";
			}
			// 16개보 여주 강천 이포 세종 달성
			if ("공주보".equals(plantName) || "승촌보".equals(plantName) || "죽산보".equals(plantName) || "상주보".equals(plantName)
					|| "낙단보".equals(plantName) || "구미보".equals(plantName) || "칠곡보".equals(plantName)
					|| "강정고령보".equals(plantName) || "합천창녕보".equals(plantName)) {
				filePath = request.getSession().getServletContext().getResource("/").getPath()
						+ "\\resources\\templates\\gi\\GI030206_ko_KR.xlsx";
			} else if ("여주보".equals(plantName) || "이포보".equals(plantName) || "강천보".equals(plantName)
					|| "세종보".equals(plantName) || "달성보".equals(plantName)) {
				filePath = request.getSession().getServletContext().getResource("/").getPath()
						+ "\\resources\\templates\\gi\\GI030306_ko_KR.xlsx";
			} else if ("백제보".equals(plantName) || "창녕합안보".equals(plantName)) {
				filePath = request.getSession().getServletContext().getResource("/").getPath()
						+ "\\resources\\templates\\gi\\GI030406_ko_KR.xlsx";
			}

			try (XSSFWorkbook wb = new XSSFWorkbook(new FileInputStream(new File(filePath)))) {
				XSSFSheet sheet = wb.getSheetAt(0);
				if (menuIndex == 0) {
					// 발전속보
					GiReportExcelSetUtil1 setUtil = new GiReportExcelSetUtil1();
					setUtil.setSheet(sheet, tableDataList, plantName, ymd);
				} else {
					// 발전마감
					GiReportExcelSetUtil2 setUtil = new GiReportExcelSetUtil2();
					setUtil.setSheet(sheet, tableDataList, plantName, ymd);
				}
				try (OutputStream os = response.getOutputStream()) {
					String attachFileName = fileName.replaceAll("\r", "").replaceAll("\n", "").replaceAll("/", "")
							.replace("\\", "").replaceAll("&", "");
					response.setHeader("Content-Disposition", "attachment; filename=\""
							+ UriUtils.encodeFragment(attachFileName + EXTENSION, "UTF-8") + "\";");
					response.setContentType("application/xlsx");

					wb.write(os);

					if (os != null) {
						os.close();
					}
				} catch (IOException ioe) {
					System.err.println(this.getClass().getName() + " : Stream Exception");
					throw ioe;
				}
			} catch (IOException ioe) {
				System.err.println(this.getClass().getName() + " : Excel Exception");
				throw ioe;
			}
			return;
		}

		// 엑셀 시트 생성
		menuName = menuName.replaceAll(REPLACE_QUOT, "\"");
		String sheetName = "";
		if (menuName != null && !"".equals(menuName.trim()) && !"null".equals(menuName.trim())) {
			sheetName = plantName + "_" + menuName;
		} else {
			sheetName = plantName;
		}

		try (XSSFWorkbook wb = new XSSFWorkbook()) {
			int arrayNum = tableHtmlCodeList.size();
			XSSFSheet sheet = wb.createSheet(sheetName);
			XSSFFont font = null;
			XSSFCellStyle cellStyle = null;
			XSSFCellStyle cellStyleRowHeader = null;
			XSSFRow row = null;
			XSSFCell cell = null;
			int defaultWidth = (int) (135 * CALC_WIDTH);
			int rowNum = 0;
			// Title
			font = wb.createFont();
			font.setFontName("굴림");
			font.setFontHeightInPoints((short) 22);
			font.setBold(true);
			font.setUnderline(XSSFFont.U_SINGLE);
			cellStyle = wb.createCellStyle();
			cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
			cellStyle.setFont(font);
			row = sheet.createRow(rowNum);
			row.setHeightInPoints(28.5f);
			cell = row.createCell(0);
			cell.setCellStyle(cellStyle);
			String cellTitleValue = "";
			if (menuName != null && !"".equals(menuName.trim()) && !"null".equals(menuName.trim())) {
				cellTitleValue = plantName + " " + menuName;
			} else {
				cellTitleValue = plantName;
			}
			cell.setCellValue(cellTitleValue);

			// YMD
			rowNum = 3;
			font = wb.createFont();
			font.setFontName("굴림");
			font.setFontHeightInPoints((short) 10);
			font.setBold(true);
			cellStyle = wb.createCellStyle();
			cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
			cellStyle.setFont(font);
			cellStyle.setWrapText(true);
			row = sheet.createRow(rowNum);
			cell = row.createCell(0);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(ymd.replaceAll(REPLACE_QUOT, "\""));
			boolean existPreTitle = false;
			int preTableWidth = -1;
			int preTableEndColNum = -1;
			int preTableStartRowNum = -1;
			int thisTableWidth = -1;

			for (int i = 0; i < arrayNum; i++) {
				int rowHeaderColNum = -1;
				// Header
				font = wb.createFont();
				font.setFontName("굴림");
				font.setFontHeightInPoints((short) 9);
				cellStyle = wb.createCellStyle();
				cellStyle.setFont(font);
				cellStyle.setBorderTop(BorderStyle.THIN);
				cellStyle.setBorderRight(BorderStyle.THIN);
				cellStyle.setBorderBottom(BorderStyle.THIN);
				cellStyle.setBorderLeft(BorderStyle.THIN);
				cellStyle.setAlignment(HorizontalAlignment.CENTER);
				cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
				XSSFColor fillXssfColor = new XSSFColor(new Color(204, 225, 255));
				cellStyle.setFillForegroundColor(fillXssfColor);
				cellStyle.setFillBackgroundColor(fillXssfColor);
				cellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
				cellStyle.setWrapText(true);

				Elements titleEmt = Jsoup.parse(tableHtmlCodeList.get(i)).getElementsByTag("div");
				String title = "";
				int titleRowNum = -1;
				boolean isTitleAdded = false;
				if (titleEmt != null && titleEmt.size() > 0 && !titleEmt.isEmpty()) {
					title = titleEmt.get(0).text();
				}

				Elements table1 = Jsoup.parse(tableHtmlCodeList.get(i)).getElementsByTag("table");
				Element table1Emt = table1.get(0);
				if (table1Emt.hasAttr("style")) {
					String widthText = " width:";
					String tableStyle = table1Emt.attr("style");
					String[] tableStyleSplit = tableStyle.split(";");
					for (String str : tableStyleSplit) {
						if (str.contains(widthText)) {
							String text = str.replace(widthText, "").replaceAll("[a-zA-Z]", "").trim();
							preTableWidth = thisTableWidth;
							thisTableWidth = Integer.parseInt(text);
							break;
						}
					}
				}
				Element thead = null;
				for (Element emt : table1Emt.getElementsByTag("thead")) {
					if (emt.hasAttr("id")) {
						thead = emt;
						break;
					}
				}

				boolean isEqualsRow = false;
				if (preTableWidth > 0 && (preTableWidth + thisTableWidth) < 1920) {
					rowNum = preTableStartRowNum;
					isEqualsRow = true;
				} else {
					rowNum = START_DATA_ROWNUM >= sheet.getLastRowNum() + 2 ? START_DATA_ROWNUM
							: sheet.getLastRowNum() + 2;
				}
				if (title != null && !"".equals(title.trim())) {
					if (isEqualsRow) {
						rowNum--;
					}
					titleRowNum = rowNum;
					rowNum++;
				} else {
					if (!existPreTitle) {
						// 2023.01.12 컬럼 겹침현상으로 인해 수정
						// rowNum--;
					}
				}
				if (START_DATA_ROWNUM >= rowNum) {
					rowNum = START_DATA_ROWNUM;
				}
				preTableStartRowNum = rowNum;
				Map<String, Map<String, String>> outerMap = new HashMap<String, Map<String, String>>();
				boolean existTh = true;
				if (thead != null) {
					Elements tr = thead.getElementsByTag("tr");
					if (tr != null && tr.size() > 0) {
						for (Element outerElm : tr) {
							String idxString = String.valueOf(rowNum);
							if (outerMap.get(idxString) != null) {
								Map<String, String> innerMap = new HashMap<String, String>();
								outerMap.put(idxString, innerMap);
							}
							int colNum = !isEqualsRow ? 0 : preTableEndColNum + 1;
							row = sheet.getRow(rowNum);
							if (row == null) {
								row = sheet.createRow(rowNum);
							}
							Elements th = outerElm.getElementsByTag("th");
							if (th != null && th.size() > 0) {
								for (Element innerElm : th) {
									int rowSpan = 0;
									int colSpan = 0;
									if (innerElm.attributes().hasKey("col_id")) {
										String colId = innerElm.attributes().get("col_id");
										if (colId != null && !"null".equalsIgnoreCase(colId)
												&& !"undefined".equalsIgnoreCase(colId)) {
											String[] colIdSplit = colId.split("_");
											int colIdCol = Integer.parseInt(colIdSplit[colIdSplit.length - 1]);
											if (colNum != colIdCol) {
												colNum = colIdCol;
												if (isEqualsRow) {
													colNum += preTableEndColNum + 1;
												}
											}
										}
									}
									int mergedCount = sheet.getNumMergedRegions();
									for (int j = 0; j < mergedCount; j++) {
										CellRangeAddress merged = sheet.getMergedRegion(j);
										if (merged != null) {
											int firstRowNum = merged.getFirstRow();
											int lastRowNum = merged.getLastRow();
											int firstColNum = merged.getFirstColumn();
											int lastColNum = merged.getLastColumn();
											if (rowNum >= firstRowNum && rowNum <= lastRowNum) {
												boolean loop = false;
												while (colNum >= firstColNum && colNum <= lastColNum) {
													colNum++;
													if (colNum >= 65536) {
														loop = true;
														break;
													}
												}
												if (loop) {
													break;
												}
											}
										}
									}
									cell = row.getCell(colNum);
									if (cell == null) {
										cell = row.createCell(colNum);
									}
									if (sheet.getColumnWidth(colNum) != defaultWidth) {
										sheet.setColumnWidth(colNum, defaultWidth);
									}
									cell.setCellStyle(cellStyle);
									if (innerElm.attributes().hasKeyIgnoreCase("rowspan")) {
										rowSpan = Integer.parseInt(innerElm.attributes().getIgnoreCase("rowspan"));
									}
									if (innerElm.attributes().hasKeyIgnoreCase("colspan")) {
										colSpan = Integer.parseInt(innerElm.attributes().getIgnoreCase("colspan"));
									}
									String value = innerElm.attributes().get("value");
									value = value == null || "".equals(value) ? " " : value;
									value = value.replaceAll("<br>", "\r\n");
									value = value.replaceAll("<br/>", "\r\n");
									cell.setCellValue(value.replaceAll(REPLACE_QUOT, "\""));
									if (!isTitleAdded && titleRowNum > 0) {
										XSSFRow titleRow = sheet.getRow(titleRowNum);
										if (titleRow == null) {
											titleRow = sheet.createRow(titleRowNum);
										}
										XSSFCell titleCell = titleRow.getCell(colNum);
										if (titleCell == null) {
											titleCell = titleRow.createCell(colNum);
										}
										titleCell.setCellValue(title);
										isTitleAdded = true;
										existPreTitle = true;
									}
									if ((colNum == 0 || (colNum == (preTableEndColNum + 1) && isEqualsRow))
											&& rowHeaderColNum < 0) {
										for (String text : ROW_HEADER_TEXT_EQUALS) {
											if (value.equals(text)) {
												rowHeaderColNum = colNum;
												break;
											}
										}
										for (String text : ROW_HEADER_TEXT_CONTAINS) {
											if (value.contains(text)) {
												rowHeaderColNum = colNum;
												break;
											}
										}
									}
									if (rowSpan > 1 || colSpan > 1) {
										rowSpan = rowSpan > 1 ? --rowSpan : rowSpan;
										colSpan = colSpan > 1 ? --colSpan : colSpan;
										int mergedMaxRowNum = rowNum + rowSpan;
										int mergedMaxColNum = colNum + colSpan;
										sheet.addMergedRegion(
												new CellRangeAddress(rowNum, mergedMaxRowNum, colNum, mergedMaxColNum));
										if (colNum == 0 && colNum == rowHeaderColNum) {
											rowHeaderColNum = mergedMaxColNum;
										}
										for (int j = rowNum; j <= mergedMaxRowNum; j++) {
											XSSFRow mergedRow = sheet.getRow(j);
											if (mergedRow == null) {
												mergedRow = sheet.createRow(j);
											}
											for (int k = colNum; k <= mergedMaxColNum; k++) {
												XSSFCell mergedCell = mergedRow.getCell(k);
												if (mergedCell == null) {
													mergedCell = mergedRow.createCell(k);
												}
												mergedCell.setCellStyle(cellStyle);
											}
										}
									}
									if (colSpan > 1) {
										colNum += colSpan;
									}
									colNum++;
									if (!isEqualsRow) {
										preTableEndColNum = colNum;
									}
								}
								rowNum++;
								if (isEqualsRow) {
									preTableStartRowNum = rowNum;
								}
							} else {
								existTh = false;
							}
						}
					}
				}

				// Body
				font = wb.createFont();
				font.setFontName("굴림");
				font.setFontHeightInPoints((short) 9);
				cellStyle = wb.createCellStyle();
				cellStyle.setFont(font);
				cellStyle.setBorderTop(BorderStyle.THIN);
				cellStyle.setBorderRight(BorderStyle.THIN);
				cellStyle.setBorderBottom(BorderStyle.THIN);
				cellStyle.setBorderLeft(BorderStyle.THIN);
				cellStyle.setAlignment(HorizontalAlignment.CENTER);
				cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
				cellStyle.setWrapText(true);
				if (cellStyleRowHeader == null) {
					cellStyleRowHeader = wb.createCellStyle();
					cellStyleRowHeader.setFont(font);
					cellStyleRowHeader.setBorderTop(BorderStyle.THIN);
					cellStyleRowHeader.setBorderRight(BorderStyle.THIN);
					cellStyleRowHeader.setBorderBottom(BorderStyle.THIN);
					cellStyleRowHeader.setBorderLeft(BorderStyle.THIN);
					cellStyleRowHeader.setAlignment(HorizontalAlignment.CENTER);
					cellStyleRowHeader.setFillForegroundColor(fillXssfColor);
					cellStyleRowHeader.setFillBackgroundColor(fillXssfColor);
					cellStyleRowHeader.setFillPattern(FillPatternType.SOLID_FOREGROUND);
					cellStyleRowHeader.setVerticalAlignment(VerticalAlignment.CENTER);
					cellStyleRowHeader.setWrapText(true);
				}

				int bodyRowNum = !isEqualsRow ? (existTh ? sheet.getLastRowNum() + 1 : sheet.getLastRowNum())
						: preTableStartRowNum;
				Set<Integer> rhCellSet = new HashSet<Integer>();
				Set<Integer> rhRowSet = new HashSet<Integer>();
				Set<String> mergedSet = new HashSet<String>();
				for (Map<String, String> data : tableDataList.get(i)) {
					for (String key : data.keySet()) {
						if (key.contains("gi") || key.contains("rh")) {
							String[] keySplit = key.split("_");
							int colNum = Integer.parseInt(keySplit[keySplit.length - 1]);
							if (isEqualsRow) {
								colNum += preTableEndColNum + 1;
							}
							row = sheet.getRow(bodyRowNum);
							if (row == null) {
								row = sheet.createRow(bodyRowNum);
							}
							cell = row.getCell(colNum);
							if (cell == null) {
								cell = row.createCell(colNum);
							}
							if (sheet.getColumnWidth(colNum) != defaultWidth) {
								sheet.setColumnWidth(colNum, defaultWidth);
							}
							if (cell.getColumnIndex() <= rowHeaderColNum) {
								cell.setCellStyle(cellStyleRowHeader);
							} else {
								cell.setCellStyle(cellStyle);
							}
							String value = data.get(key);
							if (value != null && !"".equals(value)) {
								value = value.replaceAll("<br>", "\r\n");
								value = value.replaceAll("<br/>", "\r\n");
								cell.setCellValue(value.replaceAll(REPLACE_QUOT, "\""));
							}
							if (!isTitleAdded && titleRowNum > 0) {
								XSSFRow titleRow = sheet.getRow(titleRowNum);
								if (titleRow == null) {
									titleRow = sheet.createRow(titleRowNum);
								}
								XSSFCell titleCell = titleRow.getCell(colNum);
								if (titleCell == null) {
									titleCell = titleRow.createCell(colNum);
								}
								titleCell.setCellValue(title);
								isTitleAdded = true;
								existPreTitle = true;
							}
							if (key.contains("rh")) {
								rhRowSet.add(bodyRowNum);
								rhCellSet.add(colNum);
							}
						}
					}
					bodyRowNum++;
				}
				for (int rhRow : rhRowSet) {
					row = sheet.getRow(rhRow);
					if (row == null) {
						row = sheet.createRow(rhRow);
					}
					for (int rhCell : rhCellSet) {
						cell = row.getCell(rhCell);
						if (cell == null) {
							cell = row.createCell(rhCell);
						}
						String value = cell.getStringCellValue();
						int rhRowNum = rhRow;
						int rhColNum = rhCell;
						XSSFCell nextCell = row.getCell(rhColNum);
						while (nextCell != null && nextCell.getStringCellValue().equals(value)) {
							rhColNum++;
							nextCell = row.getCell(rhColNum);
						}
						XSSFRow nextRow = sheet.getRow(rhRowNum);
						while (nextRow != null && nextRow.getCell(rhCell) != null
								&& nextRow.getCell(rhCell).getStringCellValue().equals(value)) {
							rhRowNum++;
							nextRow = sheet.getRow(rhRowNum);
						}
						if (!mergedSet.contains((rhRowNum - 1) + "," + (rhColNum - 1))) {
							try {
								sheet.addMergedRegion(new CellRangeAddress(rhRow, rhRowNum - 1, rhCell, rhColNum - 1));
								mergedSet.add((rhRowNum - 1) + "," + (rhColNum - 1));
							} catch (Exception e) {
							}
						}
					}
				}
				if (isEqualsRow) {
					thisTableWidth = -1;
				}
			}

			try (ServletOutputStream out = response.getOutputStream()) {
				String attachFileName = fileName.replaceAll("\r", "").replaceAll("\n", "");
				response.setHeader("Content-Disposition", "attachment; filename=\""
						+ UriUtils.encodeFragment(attachFileName + EXTENSION, "UTF-8") + "\";");
				response.setContentType("application/xlsx");

				if (out != null) {
					wb.write(out);
				}
				if (wb != null) {
					wb.close();
				}
				if (out != null) {
					out.close();
				}
			} catch (IOException e) {
				System.err.println(this.getClass().getName() + " : Excel Download Fail. Cause: Stream Exception");
			}
		} catch (IOException e) {
			System.err.println(this.getClass().getName() + " : Excel Download Fail. Cause: WorkBook Exception");
		}
	}
}