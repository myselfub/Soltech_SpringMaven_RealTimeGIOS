package or.kwater.gios.web.utils;

import java.awt.Color;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.CellValue;
import org.apache.poi.ss.usermodel.ComparisonOperator;
import org.apache.poi.ss.usermodel.ConditionType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.CellReference;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFConditionalFormatting;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFFormulaEvaluator;
import org.apache.poi.xssf.usermodel.XSSFPatternFormatting;
import org.apache.poi.xssf.usermodel.XSSFRichTextString;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFSheetConditionalFormatting;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import org.springframework.web.util.UriUtils;

import or.kwater.gios.ms.dto.Ms03DTO;
import or.kwater.gios.ms.dto.Ms03DqtyDTO;
import or.kwater.gios.ms.dto.Ms03RecDTO;
import or.kwater.gios.ms.dto.Ms03RemarkDTO;

@Service
public class StateReportExcelUtil {

	/***
	 * 엑셀을 HTML로 변환
	 * 
	 * @param filePath
	 * @param titleMonth
	 * @param downloadFileName
	 * @param ms03DTOList
	 * @param ms03DqtyDTOList
	 * @param ms03RemarkDTO
	 * @param httpServletResponse
	 * @param isDownload
	 * @return
	 * @throws IOException
	 */
	public List<String> convertExcelToHtml(String filePath, String titleMonth, String downloadFileName,
			List<Ms03DTO> ms03DTOList, List<Ms03DqtyDTO> ms03DqtyDTOList, List<Ms03RecDTO> ms03RecDTOList,
			Ms03RemarkDTO ms03RemarkDTO, HttpServletResponse httpServletResponse, boolean isDownload)
			throws IOException {
		File excelFile = new File(filePath);

		if (!excelFile.exists()) {
			throw new IOException("No Files.");
		}

		ArrayList<String> resultList = new ArrayList<String>();
		try (FileInputStream fileInputStream = new FileInputStream(excelFile)) {
			StringBuilder stringBuilder = new StringBuilder();
			XSSFWorkbook xssfWorkbook = new XSSFWorkbook(fileInputStream);
			int readCnt = 0;

			applyTitleDateLogic(xssfWorkbook, titleMonth);
			setExcelMs03Data(ms03DTOList, xssfWorkbook);
			setExcelMs03DqtyData(ms03DqtyDTOList, xssfWorkbook);
			setExcelMs03RecData(ms03RecDTOList, xssfWorkbook);
			for (int sheetNum = 0; sheetNum < xssfWorkbook.getNumberOfSheets(); sheetNum++) {
				if (xssfWorkbook.isSheetHidden(sheetNum)) {
					continue;
				}
				/* 첫번째 시트만 가져오게.(추후 유지보수를 위해 여러개 가져오는 로직만 추가해둠) */
				if (sheetNum > 0 && readCnt > 0) {
					break;
				}
				readCnt++;

				XSSFSheet xssfSheet = xssfWorkbook.getSheetAt(sheetNum);

				applyTitleBizLogic(xssfWorkbook, xssfSheet, sheetNum);

				if (!isDownload) {
					List<String> bizLogicTargetList = createBizLogicTargetList();
					List<String> overflowBizLogicTargetList = createOverflowBizLogicTargetList();
					applyPlanBizLogic(xssfWorkbook, xssfSheet, sheetNum, bizLogicTargetList);
					applyPerformanceBizLogic(xssfWorkbook, xssfSheet, bizLogicTargetList);
					applyOverlapBizLogic(xssfWorkbook, xssfSheet, sheetNum, bizLogicTargetList);
					applyPerformanceOverflowBizLogic(xssfWorkbook, xssfSheet, sheetNum, overflowBizLogicTargetList);
					List<CellRangeAddress> mergedList = xssfSheet.getMergedRegions();
					Document document = Document.createShell("");
					Element table = document.createElement("table");
					table.attr("border", "0");
					table.attr("style", "border-collapse: collapse;");
					int startRowIdx = 2;
					for (int rowIdx = startRowIdx; rowIdx <= xssfSheet.getLastRowNum(); rowIdx++) {
						XSSFRow xssfRow = xssfSheet.getRow(rowIdx);
						if (xssfRow == null) {
							continue;
						}
						/* 셀 높이 */
						double rowHeight = pxToRem(calcRowSize((double) xssfRow.getHeightInPoints()));
						Element tr = document.createElement("tr");
						stringBuilder.setLength(0);
						String trStyle = stringBuilder.append("height: ").append(rowHeight).append("rem; ").toString();
						tr.attr("style", trStyle);

						int startColIdx = 0;
						for (int colIdx = startColIdx; colIdx < xssfRow.getLastCellNum(); colIdx++) {
							XSSFCell xssfCell = xssfRow.getCell(colIdx);

							Element td = document.createElement("td");
							stringBuilder.setLength(0);
							td.attr("data-index", stringBuilder.append(colIdx).append("_").append(rowIdx).toString());
							if (xssfCell == null) {
								if (xssfSheet.isColumnHidden(colIdx)) {
									td.attr("style", "width: 0rem; display: none; ");
								} else {
									double columnWidth = pxToRem(
											calcColumnSize(xssfSheet.getColumnWidthInPixels(colIdx)));
									stringBuilder.setLength(0);
									String tdStyle = stringBuilder.append("width: ").append(columnWidth)
											.append("rem; border-top: none; border-right: none; border-bottom: none; border-left: none;")
											.toString();
									td.attr("style", tdStyle);
								}
								tr.appendChild(td);
								continue;
							}

							/* 셀 병합 체크 */
							String rowSpan = null;
							String colSpan = null;
							boolean isInRange = false;
							for (CellRangeAddress mergedRangeAddress : mergedList) {
								if (mergedRangeAddress.isInRange(rowIdx, colIdx)) {
									if (mergedRangeAddress.getFirstRow() == rowIdx
											&& mergedRangeAddress.getFirstColumn() == colIdx) {
										rowSpan = String.valueOf(
												mergedRangeAddress.getLastRow() - mergedRangeAddress.getFirstRow() + 1);
										colSpan = String.valueOf(mergedRangeAddress.getLastColumn()
												- mergedRangeAddress.getFirstColumn() + 1);
										break;
									}
									isInRange = true;
								}
							}
							if (isInRange) {
								continue;
							}

							/* 셀 병합 */
							if (rowSpan != null) {
								td.attr("rowspan", rowSpan);
							}
							if (colSpan != null) {
								td.attr("colspan", colSpan);
							}

							/* 셀 네임속성/값 */
							String cellStyle = parseCellStyle(xssfSheet, xssfCell);
							getCellValue(xssfWorkbook, xssfCell, document, td, true);
							td.attr("colspan", colSpan);
							td.attr("style", cellStyle);

							tr.appendChild(td);
						}
						table.appendChild(tr);
					}

					XSSFSheetConditionalFormatting xssfSheetConditionalFormatting = xssfSheet
							.getSheetConditionalFormatting();
					/* Sheet의 조건부서식 개수(적용 대상 기준) */
					for (int condIdx = 0; condIdx < xssfSheetConditionalFormatting
							.getNumConditionalFormattings(); condIdx++) {
						parseConditionalForm(xssfWorkbook, xssfSheet,
								xssfSheetConditionalFormatting.getConditionalFormattingAt(condIdx), table);
					}

					setExcelMs03RemarkData(ms03RemarkDTO, table);
					document.appendChild(table);
					resultList.add(document.toString());
				}

				if (isDownload) {
					int startRowIdx = 2;
					for (int rowIdx = startRowIdx; rowIdx <= xssfSheet.getLastRowNum(); rowIdx++) {
						XSSFRow xssfRow = xssfSheet.getRow(rowIdx);
						if (xssfRow == null) {
							continue;
						}

						int startColIdx = 0;
						for (int colIdx = startColIdx; colIdx < xssfRow.getLastCellNum(); colIdx++) {
							XSSFCell xssfCell = xssfRow.getCell(colIdx);

							// xssfCell.getCellType() (신버전)
							if (xssfCell != null && xssfCell.getCellTypeEnum() == CellType.STRING) {
								/* remark 삭제 저장 */
								Pattern pattern = Pattern.compile("\\$\\{(.*?)\\}");
								Matcher matcher = pattern.matcher(
										xssfCell.getStringCellValue() != null ? xssfCell.getStringCellValue() : "");

								if (matcher.find()) {
									xssfCell.setCellValue("");
								}
							}
							continue;
						}
					}
					setExcelMs03RemarkData(ms03RemarkDTO, xssfSheet);

					try (OutputStream os = httpServletResponse.getOutputStream()) {
						downloadFileName = downloadFileName.replaceAll("\r", "").replaceAll("\n", "")
								.replaceAll("/", "").replace("\\", "").replaceAll("&", "");
						httpServletResponse.setHeader("Content-Disposition", "attachment;filename=\""
								+ UriUtils.encodeFragment(downloadFileName + ".xlsx", "UTF-8") + "\"");
						httpServletResponse
								.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
						httpServletResponse.setHeader("Content-Transfer-Encoding", "binary");

						xssfWorkbook.write(os);
					} catch (IOException ioe) {
						throw ioe;
					}
					xssfWorkbook.close();

					resultList.add("success");
					return resultList;
				}
			}

			xssfWorkbook.close();
		}

		return resultList;
	}

	/***
	 * 셀 값 조회
	 * 
	 * @param xssfWorkbook
	 * @param xssfCell
	 * @param element
	 * @param isEval
	 * @return
	 */
	public Element getCellValue(XSSFWorkbook xssfWorkbook, XSSFCell xssfCell, Document document, Element element,
			boolean isEval) {
		if (xssfCell == null) {
			return parseCellValue(element, "");
		}
		String formatString = xssfCell.getCellStyle().getDataFormatString();
		int point = 6;
		// xssfCell.getCellType() (신버전)
		switch (xssfCell.getCellTypeEnum()) {
		case STRING: {
			boolean isRich = false;
			XSSFRichTextString xssfRichTextString = xssfCell.getRichStringCellValue();
			String preColor = "";
			StringBuilder stringBuilder = new StringBuilder();
			for (int idx = 0; idx < xssfRichTextString.length(); idx++) {
				XSSFFont xssfFont = xssfRichTextString.getFontAtIndex(idx);
				String currentColor = "";
				if (xssfFont != null) {
					XSSFColor xssfColor = xssfFont.getXSSFColor();
					if (xssfColor != null) {
						currentColor = parseRgbColor(xssfColor);
						if (!preColor.equals(currentColor)) {
							Element span = document.createElement("span");
							if (!ObjectUtils.isEmpty(preColor)) {
								span.attr("style", "color: " + preColor + "; ");
							}
							span.text(stringBuilder.toString());
							stringBuilder.setLength(0);
							element.appendChild(span);
							isRich = true;
						}
					}
				}
				preColor = currentColor;
				stringBuilder.append(xssfRichTextString.getString().charAt(idx));
			}
			if (isRich) {
				if (stringBuilder.length() > 0) {
					Element span = document.createElement("span");
					if (!ObjectUtils.isEmpty(preColor)) {
						span.attr("style", "color: " + preColor + "; ");
					}
					span.text(stringBuilder.toString());
					element.appendChild(span);
				}

				return element;
			}

			return parseCellValue(element, xssfCell.getStringCellValue());
		}
		case NUMERIC: {
			BigDecimal bigDecimal = new BigDecimal(xssfCell.getNumericCellValue());
			if (!StringUtils.isEmpty(formatString)
					&& ("0%".equals(formatString) || "0.00%".equals(formatString) || formatString.startsWith("#,##"))) {
				if (formatString.trim().endsWith("_")) {
					formatString = formatString.substring(0, formatString.indexOf("_"));
				}
				DecimalFormat decimalFormat = new DecimalFormat(formatString);

				return parseCellValue(element, decimalFormat.format(bigDecimal.setScale(point, RoundingMode.HALF_UP)));
			} else if (formatString != null && ("m/d/yy".equals(formatString.toLowerCase())
					|| "yyyy-mm-dd".equals(formatString.toLowerCase()))) {
				SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

				return parseCellValue(element, sdf.format(xssfCell.getDateCellValue()));
			} else if (formatString != null && "general".equals(formatString.toLowerCase())) {
				return parseCellValue(element,
						bigDecimal.setScale(0, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString());
			}

			return parseCellValue(element,
					bigDecimal.setScale(point, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString());
		}
		case BOOLEAN: {
			return parseCellValue(element, String.valueOf(xssfCell.getBooleanCellValue()));
		}
		case FORMULA: {
			if (isEval) {
				CellValue cellValue = xssfWorkbook.getCreationHelper().createFormulaEvaluator().evaluate(xssfCell);
				// xssfCell.getCellType() (신버전)
				switch (cellValue.getCellTypeEnum()) {
				case STRING: {
					return parseCellValue(element, cellValue.getStringValue());
				}
				case NUMERIC: {
					BigDecimal bigDecimal = new BigDecimal(cellValue.getNumberValue());
					if (!StringUtils.isEmpty(formatString) && ("0%".equals(formatString) || "0.00%".equals(formatString)
							|| formatString.startsWith("#,##"))) {
						if (formatString.trim().endsWith("_")) {
							formatString = formatString.substring(0, formatString.indexOf("_"));
						}
						DecimalFormat decimalFormat = new DecimalFormat(formatString);

						return parseCellValue(element,
								decimalFormat.format(bigDecimal.setScale(point, RoundingMode.HALF_UP)));
					} else if (formatString != null && ("m/d/yy".equals(formatString.toLowerCase())
							|| "yyyy-mm-dd".equals(formatString.toLowerCase()))) {
						SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

						return parseCellValue(element, sdf.format(xssfCell.getDateCellValue()));
					} else if (!StringUtils.isEmpty(formatString) && "general".equals(formatString.toLowerCase())) {
						return parseCellValue(element,
								bigDecimal.setScale(point, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString());
					}

					return parseCellValue(element,
							bigDecimal.setScale(point, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString());
				}
				case BOOLEAN: {
					return parseCellValue(element, String.valueOf(cellValue.getBooleanValue()));
				}
				case BLANK:
				default: {
					return parseCellValue(element, "");
				}
				}
			} else {
				element.text(xssfCell.getCellFormula());
				return element;
			}
		}
		case BLANK:
		default:
			return parseCellValue(element, "");
		}
	}

	/***
	 * 셀 값 파싱
	 * 
	 * @param element
	 * @param str
	 * @return
	 */
	public Element parseCellValue(Element element, String str) {
		str = str != null ? str : "";
		Pattern pattern = Pattern.compile("\\$\\{(.*?)\\}");
		Matcher matcher = pattern.matcher(str);
		if (matcher.find()) {
			StringBuilder stringBuilder = new StringBuilder();
			String nameAttr = null;
			int lastEnd = 0;
			boolean isFirst = true;
			do {
				stringBuilder.append(str, lastEnd, matcher.start());
				if (isFirst) {
					String value = matcher.group(1);
					nameAttr = value != null ? value : "";
					isFirst = false;
				} else {
					stringBuilder.append(matcher.group(0));
				}
				lastEnd = matcher.end();
			} while (matcher.find());
			stringBuilder.append(str.substring(lastEnd));
			if (!ObjectUtils.isEmpty(nameAttr)) {
				element.attr("name", nameAttr);
			}
			element.text(stringBuilder.toString());

			return element;
		}
		if (str.contains("\r") || str.contains("\n")) {
			str = str.replaceAll("\r\n", "<br/>").replaceAll("\n", "<br/>").replaceAll("\r", "<br/>");
			element.html(str);
		} else {
			element.text(str);
		}

		return element;
	}

	/***
	 * 셀스타일 파싱
	 * 
	 * @param xssfSheet
	 * @param xssfCell
	 * @return
	 */
	public String parseCellStyle(XSSFSheet xssfSheet, XSSFCell xssfCell) {
		if (xssfCell == null) {
			return "";
		}
		StringBuilder stringBuilder = new StringBuilder();

		XSSFCellStyle cellStyle = xssfCell.getCellStyle();
		XSSFFont font = cellStyle.getFont();
		/* 셀 크기 */
		if (xssfSheet.isColumnHidden(xssfCell.getColumnIndex())) {
			stringBuilder.append("width: 0rem; display: none; ");
		} else {
			double columnWidth = pxToRem(
					calcColumnSize((double) xssfSheet.getColumnWidthInPixels(xssfCell.getColumnIndex())));
			stringBuilder.append("width: ").append(columnWidth).append("rem; ");
		}

		/* 셀 배경색 */
		XSSFColor bgColor = cellStyle.getFillForegroundColorColor();
		if (bgColor == null) {
			bgColor = cellStyle.getFillBackgroundColorColor();
		}
		String colorHex = parseRgbColor(bgColor);
		if (!ObjectUtils.isEmpty(colorHex)) {
			stringBuilder.append("background: ").append(colorHex).append("; ");
		}

		/* 테두리 */
		// cellStyle.getBorderTop() (신버전)
		stringBuilder.append("border-top: ")
				.append(parseBorderStyle(cellStyle.getBorderTopEnum(), cellStyle.getTopBorderXSSFColor()));
		stringBuilder.append("border-right: ")
				.append(parseBorderStyle(cellStyle.getBorderRightEnum(), cellStyle.getRightBorderXSSFColor()));
		stringBuilder.append("border-bottom: ")
				.append(parseBorderStyle(cellStyle.getBorderBottomEnum(), cellStyle.getBottomBorderXSSFColor()));
		stringBuilder.append("border-left: ")
				.append(parseBorderStyle(cellStyle.getBorderLeftEnum(), cellStyle.getLeftBorderXSSFColor()));

		/* 셀 정렬 */
		// cellStyle.getAlignment() (신버전)
		HorizontalAlignment horizontalAlignment = cellStyle.getAlignmentEnum();
		// cellStyle.getVerticalAlignment() (신버전)
		VerticalAlignment verticalAlignment = cellStyle.getVerticalAlignmentEnum();
		String horizontalAlignmentString = parseHorizontalAlignment(horizontalAlignment);
		if (!ObjectUtils.isEmpty(horizontalAlignmentString)) {
			stringBuilder.append("text-align: ").append(horizontalAlignmentString).append("; ");
		}
		String verticalAlignmentString = parseVerticalAlignment(verticalAlignment);
		if (!ObjectUtils.isEmpty(verticalAlignmentString)) {
			stringBuilder.append("vertical-align: ").append(verticalAlignmentString).append("; ");
		}

		/* 폰트 색상 */
		XSSFColor fontColor = font.getXSSFColor();
		String fontColorHex = parseRgbColor(fontColor);
		if (!ObjectUtils.isEmpty(fontColorHex)) {
			stringBuilder.append("color: ").append(fontColorHex).append("; ");
		}

		/* 폰트 크기 */
		// double fontSize =
		// pxToRem(calcFontSize(font.getFontHeightInPoints()));
		double fontSize = pxToRem(calcFontHeightSize(font.getFontHeight()));
		stringBuilder.append("font-size: ").append(fontSize).append("rem; ");

		/* 폰트 굵기 */
		if (font.getBold()) {
			stringBuilder.append("font-weight: bold; ");
		}

		if (font.getFontName() != null) {
			String fontName = font.getFontName();
			if ("맑은 고딕".equals(fontName)) {
				stringBuilder.append("font-family: 'Malgun Gothic', '맑은 고딕', sans-serif; ");
			} else {
				stringBuilder.append("font-family: 'Noto Sans KR', sans-serif; ");
			}
		}

		return stringBuilder.toString();
	}

	/***
	 * 색상을 16진수 RGB로 파싱
	 * 
	 * @param xssfColor
	 * @return
	 */
	public String parseRgbColor(XSSFColor xssfColor) {
		if (xssfColor != null) {
			byte[] rgb = xssfColor.getRGB();
			if (rgb != null && rgb.length == 3) {
				int red = rgb[0] & 0xFF;
				int green = rgb[1] & 0xFF;
				int blue = rgb[2] & 0xFF;
				String colorHex = String.format("#%02X%02X%02X", red, green, blue);

				return colorHex;
			}
		}

		return "";
	}

	/***
	 * 선스타일 파싱
	 * 
	 * @param borderLocation
	 * @param borderColor
	 * @return
	 */
	public String parseBorderStyle(BorderStyle borderLocation, short borderColor) {
		StringBuilder stringBuilder = new StringBuilder();
		switch (borderLocation) {
		case THIN:
			stringBuilder.append("1px solid ");
			break;
		case THICK:
			stringBuilder.append("2px solid ");
			break;
		case MEDIUM:
			stringBuilder.append("3px solid ");
			break;
		case DASHED:
		case DASH_DOT:
			stringBuilder.append("1px dashed ");
			break;
		case MEDIUM_DASHED:
		case MEDIUM_DASH_DOT:
			stringBuilder.append("2px dashed ");
			break;
		case HAIR:
			stringBuilder.append("1px dotted ");
			break;
		case DOTTED:
		case DASH_DOT_DOT:
			stringBuilder.append("2px dotted ");
			break;
		case MEDIUM_DASH_DOT_DOT:
		case SLANTED_DASH_DOT:
			stringBuilder.append("4px dotted ");
			break;
		case DOUBLE:
			stringBuilder.append("3px double ");
			break;
		case NONE:
			stringBuilder.append("none; ");
			break;
		default:
			stringBuilder.append("1px solid ");
		}
		if (borderColor != -1) {
			String borderColorHex = String.format("#%02X%02X%02X", (borderColor >> 16) & 0xFF,
					(borderColor >> 8) & 0xFF, borderColor & 0xFF);
			if (!"none; ".equals(stringBuilder.toString())) {
				stringBuilder.append(borderColorHex).append("; ");
			}
		} else {
			stringBuilder.append("#000000; ");
		}

		return stringBuilder.toString();
	}

	/***
	 * 선스타일 파싱
	 * 
	 * @param borderLocation
	 * @param borderColor
	 * @return
	 */
	public String parseBorderStyle(BorderStyle borderLocation, XSSFColor borderColor) {
		StringBuilder stringBuilder = new StringBuilder();
		switch (borderLocation) {
		case THIN:
			stringBuilder.append("1px solid ");
			break;
		case THICK:
			stringBuilder.append("2px solid ");
			break;
		case MEDIUM:
			stringBuilder.append("3px solid ");
			break;
		case DASHED:
		case DASH_DOT:
			stringBuilder.append("1px dashed ");
			break;
		case MEDIUM_DASHED:
		case MEDIUM_DASH_DOT:
			stringBuilder.append("2px dashed ");
			break;
		case HAIR:
			stringBuilder.append("1px dotted ");
			break;
		case DOTTED:
		case DASH_DOT_DOT:
			stringBuilder.append("2px dotted ");
			break;
		case MEDIUM_DASH_DOT_DOT:
		case SLANTED_DASH_DOT:
			stringBuilder.append("4px dotted ");
			break;
		case DOUBLE:
			stringBuilder.append("3px double ");
			break;
		case NONE:
			stringBuilder.append("none; ");
			break;
		default:
			stringBuilder.append("1px solid ");
		}
		String borderColorHex = parseRgbColor(borderColor);
		if (!ObjectUtils.isEmpty(borderColorHex)) {
			stringBuilder.append(borderColorHex).append(";");
		} else {
			if (borderLocation != BorderStyle.NONE) {
				stringBuilder.append("#000000; ");
			}
		}

		return stringBuilder.toString();
	}

	/***
	 * 가로정렬 파싱
	 * 
	 * @param horizontalAlignment
	 * @return
	 */
	public String parseHorizontalAlignment(HorizontalAlignment horizontalAlignment) {
		switch (horizontalAlignment) {
		case LEFT:
		case CENTER:
		case RIGHT:
		case JUSTIFY:
			return horizontalAlignment.toString().toLowerCase();
		case GENERAL:
		default:
			return "";
		}
	}

	/***
	 * 세로정렬 파싱
	 * 
	 * @param verticalAlignment
	 * @return
	 */
	public String parseVerticalAlignment(VerticalAlignment verticalAlignment) {
		switch (verticalAlignment) {
		case CENTER:
			return "middle";
		case TOP:
		case BOTTOM:
			return verticalAlignment.toString().toLowerCase();
		case JUSTIFY:
		default:
			return "";
		}
	}

	/***
	 * 조건부서식의 수식을 파싱
	 * 
	 * @param comparisonOperation
	 * @return
	 */
	public String parseComparisonOperation(byte comparisonOperation) {
		switch (comparisonOperation) {
		case ComparisonOperator.BETWEEN:
			return " BETWEEN ";
		case ComparisonOperator.NOT_BETWEEN:
			return " NOT BETWEEN ";
		case ComparisonOperator.EQUAL:
			return " = ";
		case ComparisonOperator.NOT_EQUAL:
			return " <> ";
		case ComparisonOperator.GT:
			return " > ";
		case ComparisonOperator.LT:
			return " < ";
		case ComparisonOperator.GE:
			return " >= ";
		case ComparisonOperator.LE:
			return " <= ";
		default:
			return "";
		}
	}

	/***
	 * 조건부서식 파싱
	 * 
	 * @param xssfWorkbook
	 * @param xssfSheet
	 * @param xssfConditionalFormatting
	 * @param element
	 * @return
	 */
	public Element parseConditionalForm(XSSFWorkbook xssfWorkbook, XSSFSheet xssfSheet,
			XSSFConditionalFormatting xssfConditionalFormatting, Element element) {
		StringBuilder stringBuilder = new StringBuilder();
		int lastRowIdx = xssfSheet.getLastRowNum();
		if (lastRowIdx < 0) {
			lastRowIdx = 0;
		}

		/* 적용 룰의 수 */
		for (int ruleIdx = 0; ruleIdx < xssfConditionalFormatting.getNumberOfRules(); ruleIdx++) {
			XSSFPatternFormatting xssfPatternFormatting = xssfConditionalFormatting.getRule(ruleIdx)
					.getPatternFormatting();
			if (xssfPatternFormatting == null) {
				continue;
			}
			XSSFColor bgColor = xssfConditionalFormatting.getRule(ruleIdx).getPatternFormatting()
					.getFillBackgroundColorColor();
			if (bgColor == null) {
				bgColor = xssfConditionalFormatting.getRule(ruleIdx).getPatternFormatting()
						.getFillForegroundColorColor();
			}
			String bgColorHex = parseRgbColor(bgColor);
			boolean isFontBold = xssfConditionalFormatting.getRule(ruleIdx).getFontFormatting().isBold();
			XSSFColor fontColor = xssfConditionalFormatting.getRule(ruleIdx).getFontFormatting().getFontColor();
			String fontColorHex = parseRgbColor(fontColor);
			double fontSize = pxToRem(
					calcFontHeightSize(xssfConditionalFormatting.getRule(ruleIdx).getFontFormatting().getFontHeight()));

			stringBuilder.setLength(0);
			if (!ObjectUtils.isEmpty(bgColorHex)) {
				stringBuilder.append("background: ").append(bgColorHex).append("; ");
			}
			if (!ObjectUtils.isEmpty(fontColorHex)) {
				stringBuilder.append("color: ").append(fontColorHex).append("; ");
			}
			if (isFontBold) {
				stringBuilder.append("font-weight: bold; ");
			}
			stringBuilder.append("font-size: ").append(fontSize).append("rem; ");
			stringBuilder.append("text-align: center; ");

			String formula = "";

			String formula1 = xssfConditionalFormatting.getRule(ruleIdx).getFormula1();
			if (ObjectUtils.isEmpty(formula1)) {
				return element;
			}

			formula += formula1;
			if (xssfConditionalFormatting.getRule(ruleIdx).getConditionType() == ConditionType.CELL_VALUE_IS) {
				/* 셀값 */
				byte comparisonOperation = xssfConditionalFormatting.getRule(ruleIdx).getComparisonOperation();
				String comparisonOperationString = parseComparisonOperation(comparisonOperation);
				if (!ObjectUtils.isEmpty(comparisonOperationString)) {
					formula += comparisonOperationString;
				}
				String formula2 = xssfConditionalFormatting.getRule(ruleIdx).getFormula2();
				if (!ObjectUtils.isEmpty(formula2)) {
					/* BETWEEN, NOT BETWEEN */
					formula += formula2;
				}
				applyConditionalForm(xssfWorkbook, xssfSheet, xssfConditionalFormatting, lastRowIdx, formula,
						stringBuilder.toString(), element, ConditionType.CELL_VALUE_IS);
			} else if (xssfConditionalFormatting.getRule(ruleIdx).getConditionType() == ConditionType.FORMULA) {
				/* 수식 */
				/*
				 * applyConditionalForm(xssfWorkbook, xssfSheet,
				 * xssfConditionalFormatting, lastRowIdx, formula,
				 * stringBuilder.toString(), element, ConditionType.FORMULA);
				 */
			}
		}

		return element;
	}

	/***
	 * 조건부서식 적용
	 * 
	 * @param xssfWorkbook
	 * @param xssfSheet
	 * @param xssfConditionalFormatting
	 * @param lastRowIdx
	 * @param formula
	 * @param newStyle
	 * @param element
	 * @param formulaLogic
	 * @return
	 */
	public Element applyConditionalForm(XSSFWorkbook xssfWorkbook, XSSFSheet xssfSheet,
			XSSFConditionalFormatting xssfConditionalFormatting, int lastRowIdx, String formula, String newStyle,
			Element element, ConditionType formulaLogic) {
		XSSFFormulaEvaluator evaluator = xssfWorkbook.getCreationHelper().createFormulaEvaluator();

		for (CellRangeAddress cellRangeAddress : xssfConditionalFormatting.getFormattingRanges()) {
			for (int rowIdx = cellRangeAddress.getFirstRow(); rowIdx <= cellRangeAddress.getLastRow(); rowIdx++) {
				XSSFRow lastRow = xssfSheet.getRow(lastRowIdx + rowIdx);
				if (lastRow == null) {
					lastRow = xssfSheet.createRow(lastRowIdx + rowIdx);
				}
				for (int colIdx = cellRangeAddress.getFirstColumn(); colIdx <= cellRangeAddress
						.getLastColumn(); colIdx++) {
					XSSFCell lastCell = lastRow.getCell(lastRow.getLastCellNum() + colIdx);
					if (lastCell == null) {
						lastCell = lastRow.createCell(lastRow.getLastCellNum() + colIdx);
					}
					CellReference cellReference = new CellReference(getOrCreateCell(xssfSheet, rowIdx, colIdx));

					if (formulaLogic == ConditionType.CELL_VALUE_IS) {
						lastCell.setCellFormula(formula + cellReference.formatAsString());
					} else if (formulaLogic == ConditionType.FORMULA) {
						/*
						 * lastCell.setCellFormula(
						 * parseRowNumberWithOutAbsoluteReference(formula).
						 * replace("#{target}",
						 * String.valueOf(cellReference.getRow() + 1))); if
						 * (Pattern.compile("([>=<])").matcher(formula).find())
						 * { formula.split("([>=<])") }
						 */
						return element;
					}

					CellValue result = evaluator.evaluate(lastCell);
					boolean isTrue = result.getBooleanValue();

					lastCell.setCellFormula(null);
					// lastCell.removeFormula(); // 이후 버전
					lastCell.setCellType(CellType.BLANK);
					// lastCell.setBlank(); // 이후 버전
					lastRow.removeCell(lastCell);
					if (isTrue) {
						Elements elements = element.select("td[data-index='" + colIdx + "_" + rowIdx + "']");
						for (int emtIdx = 0; emtIdx < elements.size(); emtIdx++) {
							Element target = elements.get(emtIdx);
							String oldStyle = target.attr("style");
							oldStyle = oldStyle.replaceAll("(?i)background:\\s*#[0-9a-fA-F]{6};?", "");
							oldStyle = oldStyle.replaceAll("(?i)color:\\s*#[0-9a-fA-F]{6};?", "");
							oldStyle = oldStyle.replaceAll("(?i)font-size:[^;]*;", "");
							oldStyle = oldStyle.replaceAll("(?i)font-weight:[^;]*;", "");
							target.attr("style", oldStyle + newStyle);
						}
					}
				}
				/* 캐시때문에 빠르거나 느림 */
				evaluator.clearAllCachedResultValues();
			}
		}

		return element;
	}

	/***
	 * 주소값 중에서 절대참조가 아닌 Row의 인덱스를 추출
	 * 
	 * @param addressText
	 * @return
	 */
	public String parseRowNumberWithOutAbsoluteReference(String addressText) {
		if (ObjectUtils.isEmpty(addressText)) {
			return "";
		}
		String resultText = addressText;
		StringBuilder stringBuilder = new StringBuilder();
		boolean isDollar = false;

		int startIdx = -1;
		int endIdx = -1;
		for (int idx = 0; idx < addressText.length(); idx++) {
			char ch = addressText.charAt(idx);
			if (ch == '$') {
				isDollar = true;
			} else if (Character.isDigit(ch)) {
				if (!isDollar) {
					stringBuilder.append(ch);
					if (startIdx == -1) {
						startIdx = idx;
					}
				}
			} else {
				if (!ObjectUtils.isEmpty(stringBuilder.toString())) {
					endIdx = startIdx + stringBuilder.toString().length();
					resultText = resultText.substring(0, startIdx) + "#{target}" + resultText.substring(endIdx);
					resultText = parseRowNumberWithOutAbsoluteReference(resultText);
					startIdx = -1;
					stringBuilder.setLength(0);
					isDollar = false;
					break;
				}
				startIdx = -1;
				stringBuilder.setLength(0);
				isDollar = false;
			}
		}

		if (!ObjectUtils.isEmpty(stringBuilder.toString()) && !isDollar) {
			endIdx = startIdx + stringBuilder.toString().length();
			resultText = resultText.substring(0, startIdx) + "#{target}" + resultText.substring(endIdx);
			parseRowNumberWithOutAbsoluteReference(resultText);
		}

		return resultText;
	}

	/***
	 * 주소값 중에서 절대참조가 아닌 Row의 인덱스를 #{target}으로 변경
	 * 
	 * @param addressText
	 * @return
	 */
	public List<String> replaceRowNumberWithOutAbsoluteReference(String addressText) {
		List<String> columnNumList = new ArrayList<>();
		if (ObjectUtils.isEmpty(addressText)) {
			return columnNumList;
		}
		StringBuilder stringBuilder = new StringBuilder();
		boolean isDollar = false;

		for (int idx = 0; idx < addressText.length(); idx++) {
			char ch = addressText.charAt(idx);
			if (ch == '$') {
				isDollar = true;
			} else if (Character.isDigit(ch)) {
				if (!isDollar) {
					stringBuilder.append(ch);
				}
			} else {
				if (!ObjectUtils.isEmpty(stringBuilder.toString())) {
					columnNumList.add(stringBuilder.toString());
				}
				stringBuilder.setLength(0);
				isDollar = false;
			}
		}

		if (!ObjectUtils.isEmpty(stringBuilder.toString()) && !isDollar) {
			columnNumList.add(stringBuilder.toString());
		}

		return columnNumList;
	}

	/***
	 * 주소값을 인덱스로 변경해서 Cell 리턴
	 * 
	 * @param xssfSheet
	 * @param addressText
	 * @return
	 */
	public XSSFCell convertAddressToIndex(XSSFSheet xssfSheet, String addressText) {
		if (ObjectUtils.isEmpty(addressText)) {
			return null;
		}

		String colAddress = addressText.replaceAll("[0-9]", "");
		int rowIdx = Integer.parseInt(addressText.replaceAll("[A-Za-z]", "")) - 1;

		int colIdx = 0;
		for (int i = 0; i < colAddress.length(); i++) {
			colIdx *= 26;
			colIdx += colAddress.charAt(i) - 'A' + 1;
		}
		colIdx--;

		return getOrCreateCell(xssfSheet, rowIdx, colIdx);
	}

	/***
	 * Cell 조회 혹은 생성하여 리턴
	 * 
	 * @param xssfSheet
	 * @param rowIdx
	 * @param colIdx
	 * @return
	 */
	public XSSFCell getOrCreateCell(XSSFSheet xssfSheet, int rowIdx, int colIdx) {
		XSSFRow xssfRow = xssfSheet.getRow(rowIdx);
		if (xssfRow == null) {
			xssfRow = xssfSheet.createRow(rowIdx);
		}
		XSSFCell xssfCell = xssfRow.getCell(colIdx);
		if (xssfCell == null) {
			xssfCell = xssfRow.createCell(colIdx);
		}

		return xssfCell;
	}

	/***
	 * 로우크기 계산
	 * 
	 * @param rowHeight
	 * @return
	 */
	public double calcRowSize(double rowHeight) {
		// (xssfRow.getHeight() / 256.0d * 8.0d) + 5.0d
		// 0.75d
		return (double) Math.round(rowHeight * 0.65d) + 1.0d;
	}

	/***
	 * 컬럼크기 계산
	 * 
	 * @param columnWidth
	 * @return
	 */
	public double calcColumnSize(double columnWidth) {
		// xssfSheet.getColumnWidth(xssfCell.getColumnIndex()) / 256.0d * 8.0d +
		// 5.0d
		// 0.75d
		return (double) Math.round(columnWidth * 0.65d) + 1.0d;
	}

	/***
	 * 폰트 크기 계산
	 * 
	 * @param fontHeight
	 * @return
	 */
	public double calcFontHeightSize(int fontHeight) {
		if (fontHeight < 1) {
			fontHeight = 400;
		}

		// 8.0d
		return (double) Math.round(((double) fontHeight / 256.0d * 4.0d)) + 4.5d;
	}

	/***
	 * 폰트 크기 계산
	 * 
	 * @param fontHeight
	 * @return
	 */
	public double calcFontSize(int fontSize) {
		if (fontSize < 1) {
			fontSize = 20;
		}

		// 0.75d
		return (double) Math.round(fontSize * 0.65d) + 1.0d;
	}

	/***
	 * px을 rem으로 변환
	 * 
	 * @param px
	 * @return
	 */
	public double pxToRem(double px) {
		return (double) Math.round(((double) (px / 16.0d)) * 100.0d) / 100.0d;
	}

	/***
	 * 병합된 셀인지 확인
	 * 
	 * @param xssfSheet
	 * @param xssfCell
	 * @return
	 */
	public boolean isMergedCell(XSSFSheet xssfSheet, XSSFCell xssfCell) {
		int numMergedRegions = xssfSheet.getNumMergedRegions();
		for (int i = 0; i < numMergedRegions; i++) {
			CellRangeAddress range = xssfSheet.getMergedRegion(i);
			if (range.isInRange(xssfCell.getRowIndex(), xssfCell.getColumnIndex())) {

				return true;
			}
		}

		return false;
	}

	/***
	 * 병합된 셀이고 첫번째 셀이 아닌지 확인
	 * 
	 * @param xssfSheet
	 * @param xssfCell
	 * @return
	 */
	public boolean isMergedFirstCell(XSSFSheet xssfSheet, XSSFCell xssfCell) {
		int numMergedRegions = xssfSheet.getNumMergedRegions();
		for (int i = 0; i < numMergedRegions; i++) {
			CellRangeAddress cellRangeAddress = xssfSheet.getMergedRegion(i);
			if (cellRangeAddress.isInRange(xssfCell.getRowIndex(), xssfCell.getColumnIndex())) {
				if (cellRangeAddress.getFirstRow() == xssfCell.getRowIndex()
						&& cellRangeAddress.getFirstColumn() == xssfCell.getColumnIndex()) {
					break;
				}
				return true;
			}
		}

		return false;
	}

	/***
	 * 비즈니스 로직용 셀 값 조회
	 * 
	 * @param xssfWorkbook
	 * @param xssfCell
	 * @return
	 */
	public String getBizLogicCellValue(XSSFWorkbook xssfWorkbook, XSSFCell xssfCell) {
		String formatString = xssfCell.getCellStyle().getDataFormatString();
		int point = 4;
		// xssfCell.getCellType() (신버전)
		switch (xssfCell.getCellTypeEnum()) {
		case STRING:
			return xssfCell.getStringCellValue();
		case NUMERIC:
			BigDecimal bigDecimal = new BigDecimal(xssfCell.getNumericCellValue());
			if (!StringUtils.isEmpty(formatString)
					&& ("0%".equals(formatString) || "0.00%".equals(formatString) || formatString.startsWith("#,##"))) {
				if (formatString.trim().endsWith("_")) {
					formatString = formatString.substring(0, formatString.indexOf("_"));
				}
				DecimalFormat decimalFormat = new DecimalFormat(formatString);

				return decimalFormat.format(bigDecimal.setScale(point, RoundingMode.HALF_UP));
			} else if (!StringUtils.isEmpty(formatString) && "general".equals(formatString.toLowerCase())) {
				return bigDecimal.setScale(point, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString();
			}

			return bigDecimal.setScale(point, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString();
		case FORMULA:
			CellValue cellValue = xssfWorkbook.getCreationHelper().createFormulaEvaluator().evaluate(xssfCell);
			// xssfCell.getCellType() (신버전)
			switch (cellValue.getCellTypeEnum()) {
			case STRING:
				return cellValue.getStringValue();
			case NUMERIC:
				bigDecimal = new BigDecimal(cellValue.getNumberValue());
				if (!StringUtils.isEmpty(formatString) && ("0%".equals(formatString) || "0.00%".equals(formatString)
						|| formatString.startsWith("#,##"))) {
					if (formatString.trim().endsWith("_")) {
						formatString = formatString.substring(0, formatString.indexOf("_"));
					}
					DecimalFormat decimalFormat = new DecimalFormat(formatString);

					return decimalFormat.format(bigDecimal.setScale(point, RoundingMode.HALF_UP));
				} else if (!StringUtils.isEmpty(formatString) && "general".equals(formatString.toLowerCase())) {
					return bigDecimal.setScale(point, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString();
				}

				return bigDecimal.setScale(point, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString();
			case BLANK:
			default:
				return " ";
			}
		case BLANK:
		default:
			return " ";
		}
	}

	/***
	 * 비즈니스로직 대상 리스트 생성
	 * 
	 * @return
	 */
	public List<String> createBizLogicTargetList() {
		List<String> bizLogicTargetList = new ArrayList<String>();
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.append(
				"$K$13:$K$46,$O$13:$O$46,$R$13:$R$46,$U$13:$U$46,$X$13:$X$46,$AA$13:$AA$46,$AD$13:$AD$46,$AG$13:$AG$46,$AJ$13:$AJ$46,$AM$13:$AM$46,$AP$13:$AP$46,$AS$13:$AS$46,$AV$13:$AV$46,$AY$13:$AY$46,$BB$13:$BB$46,$BE$13:$BE$46,$BH$13:$BH$46,$BK$13:$BK$46,$BN$13:$BN$46");
		stringBuilder.append(",");
		stringBuilder.append(
				"$K$61:$K$94,$O$61:$O$94,$R$61:$R$94,$U$61:$U$94,$X$61:$X$94,$AA$61:$AA$94,$AD$61:$AD$94,$AG$61:$AG$94,$AJ$61:$AJ$94,$AM$61:$AM$94,$AP$61:$AP$94,$AS$61:$AS$94,$AV$61:$AV$94,$AY$61:$AY$94,$BB$61:$BB$94,$BE$61:$BE$94,$BH$61:$BH$94,$BK$61:$BK$94,$BN$61:$BN$94");
		for (String targetAddress : stringBuilder.toString().split(",")) {
			bizLogicTargetList.add(targetAddress);
		}

		return bizLogicTargetList;
	}

	/***
	 * 비즈니스로직 대상 리스트 생성
	 * 
	 * @return
	 */
	public List<String> createOverflowBizLogicTargetList() {
		List<String> bizLogicTargetList = new ArrayList<String>();
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.append(
				"$K$12,$O$12,$R$12,$U$12,$X$12,$AA$12,$AD$12,$AG$12,$AJ$12,$AM$12,$AP$12,$AS$12,$AV$12,$AY$12,$BB$12,$BE$12,$BH$12,$BK$12,$BN$12");
		stringBuilder.append(",");
		stringBuilder.append(
				"$K$60,$O$60,$R$60,$U$60,$X$60,$AA$60,$AD$60,$AG$60,$AJ$60,$AM$60,$AP$60,$AS$60,$AV$60,$AY$60,$BB$60,$BE$60,$BH$60,$BK$60,$BN$60");
		for (String targetAddress : stringBuilder.toString().split(",")) {
			bizLogicTargetList.add(targetAddress);
		}

		return bizLogicTargetList;
	}

	/***
	 * 누계 실적 비즈니스 로직
	 * 
	 * @param xssfWorkbook
	 * @param xssfSheet
	 * @param targetAddress
	 */
	public void applyPerformanceBizLogic(XSSFWorkbook xssfWorkbook, XSSFSheet xssfSheet, List<String> targetAddress) {
		Map<String, String> rowMap = new TreeMap<String, String>();
		Map<String, String> colMap = new TreeMap<String, String>();
		/* $A13 */
		int targetColumnIdx = 0;
		/* J$47 */
		int compareRowIdx1 = 46;
		/* J$95 */
		int compareRowIdx2 = 94;

		for (String addressStr : targetAddress) {
			addressStr = addressStr.replaceAll("[^0-9A-Za-z:]", "");
			int startRowIdx = 0;
			int endRowIdx = 0;
			int startColIdx = 0;
			int endColIdx = 0;
			if (addressStr.contains(":")) {
				String[] splitedAddress = addressStr.split(":");
				XSSFCell startCell = convertAddressToIndex(xssfSheet, splitedAddress[0]);
				XSSFCell endCell = convertAddressToIndex(xssfSheet, splitedAddress[1]);
				startRowIdx = startCell.getRowIndex();
				endRowIdx = endCell.getRowIndex();
				startColIdx = startCell.getColumnIndex();
				endColIdx = endCell.getColumnIndex();
			} else {
				XSSFCell startCell = convertAddressToIndex(xssfSheet, addressStr);
				startRowIdx = startCell.getRowIndex();
				endRowIdx = startCell.getRowIndex();
				startColIdx = startCell.getColumnIndex();
				endColIdx = startCell.getColumnIndex();
			}

			for (int rowIdx = startRowIdx; rowIdx <= endRowIdx; rowIdx++) {
				String rowKey = targetColumnIdx + "_" + rowIdx;
				String rowData = rowMap.get(rowKey);
				if (ObjectUtils.isEmpty(rowData)) {
					XSSFRow tempXssfRow = xssfSheet.getRow(rowIdx);
					if (tempXssfRow == null) {
						tempXssfRow = xssfSheet.createRow(rowIdx);
					}
					XSSFCell tempXssfCell = tempXssfRow.getCell(targetColumnIdx);
					if (tempXssfCell == null) {
						tempXssfCell = tempXssfRow.createCell(targetColumnIdx);
					}
					rowData = getBizLogicCellValue(xssfWorkbook, tempXssfCell).replaceAll("%", "");
					rowMap.put(rowKey, rowData);
				}

				XSSFRow xssfRow = xssfSheet.getRow(rowIdx);
				if (xssfRow == null) {
					xssfRow = xssfSheet.createRow(rowIdx);
				}
				for (int colIdx = startColIdx; colIdx <= endColIdx; colIdx++) {
					int compareRowIdx = rowIdx <= compareRowIdx1 ? compareRowIdx1 : compareRowIdx2;
					XSSFRow tempXssfRow = xssfSheet.getRow(compareRowIdx);
					if (tempXssfRow == null) {
						tempXssfRow = xssfSheet.createRow(compareRowIdx);
					}
					int tempColIdx = colIdx;
					XSSFCell tempXssfCell = tempXssfRow.getCell(tempColIdx);
					if (tempXssfCell == null) {
						tempXssfCell = tempXssfRow.createCell(tempColIdx);
					}
					while (isMergedFirstCell(xssfSheet, tempXssfCell)) {
						tempColIdx = tempColIdx - 1;
						if (tempColIdx < 1) {
							break;
						}
						tempXssfCell = tempXssfRow.getCell(tempColIdx);
						if (tempXssfCell == null) {
							tempXssfCell = tempXssfRow.createCell(tempColIdx);
						}
					}
					String colKey = tempColIdx + "_" + compareRowIdx;
					String colData = colMap.get(colKey);
					if (ObjectUtils.isEmpty(colData)) {
						colData = getBizLogicCellValue(xssfWorkbook, tempXssfCell).replaceAll("%", "");
						colMap.put(colKey, colData);
					}

					XSSFCell xssfCell = xssfRow.getCell(colIdx);
					if (xssfCell == null) {
						xssfCell = xssfRow.createCell(colIdx);
					}
					/* =J$47>=$A13 */
					if (!ObjectUtils.isEmpty(colData.trim()) && !ObjectUtils.isEmpty(rowData.trim())
							&& Double.parseDouble(colData) >= Double.parseDouble(rowData)) {
						XSSFCellStyle xssfCellStyle = xssfWorkbook.createCellStyle();
						xssfCellStyle.cloneStyleFrom(xssfCell.getCellStyle());
						/* #95B3D7 */
						XSSFColor xssfColor = new XSSFColor(new Color(149, 179, 215));
						xssfCellStyle.setFillBackgroundColor(xssfColor);

						XSSFFont xssfFont = xssfWorkbook.createFont();
						xssfFont.setBold(true);
						xssfFont.setFontName("맑은 고딕");
						xssfFont.setFontHeightInPoints((short) 20);
						/* #FFFFFF */
						XSSFColor xssfColorWhite = new XSSFColor(new Color(255, 255, 255));
						xssfFont.setColor(xssfColorWhite);
						xssfCellStyle.setFont(xssfFont);

						xssfCellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
						xssfCellStyle.setAlignment(HorizontalAlignment.CENTER);

						xssfCell.setCellStyle(xssfCellStyle);
					}
				}
			}
		}
	}

	/***
	 * 홍수기 계획 비즈니스 로직
	 * 
	 * @param xssfWorkbook
	 * @param xssfSheet
	 * @param targetAddress
	 * @return
	 */
	public void applyPlanBizLogic(XSSFWorkbook xssfWorkbook, XSSFSheet xssfSheet, int sheetNum,
			List<String> targetAddress) {
		Map<String, String> rowMap = new TreeMap<String, String>();
		Map<String, String> sheet1ColMap = new TreeMap<String, String>();
		Map<String, String> sheet2ColMap = new TreeMap<String, String>();
		/* $A13 */
		int targetColumnIdx = 0;
		/* 발전매출!B$46 */
		int compareRowIdx1 = 45;
		/* 발전매출!B$47 */
		int compareRowIdx2 = 46;
		/* 첫번째만 -9 */
		int difCol = -10;
		/* 발전매출 */
		XSSFSheet tempXssfSheet1 = xssfWorkbook.getSheetAt(sheetNum + 1);
		/* 누계시트 발전량 기준 로우 */
		int sheet2RowIdx = 53;
		/* 발전량 */
		XSSFSheet tempXssfSheet2 = xssfWorkbook.getSheetAt(sheetNum + 2);

		for (String addressStr : targetAddress) {
			addressStr = addressStr.replaceAll("[^0-9A-Za-z:]", "");
			int startRowIdx = 0;
			int endRowIdx = 0;
			int startColIdx = 0;
			int endColIdx = 0;
			if (addressStr.contains(":")) {
				String[] splitedAddress = addressStr.split(":");
				XSSFCell startCell = convertAddressToIndex(xssfSheet, splitedAddress[0]);
				XSSFCell endCell = convertAddressToIndex(xssfSheet, splitedAddress[1]);
				startRowIdx = startCell.getRowIndex();
				endRowIdx = endCell.getRowIndex();
				startColIdx = startCell.getColumnIndex();
				endColIdx = endCell.getColumnIndex();
			} else {
				XSSFCell startCell = convertAddressToIndex(xssfSheet, addressStr);
				startRowIdx = startCell.getRowIndex();
				endRowIdx = startCell.getRowIndex();
				startColIdx = startCell.getColumnIndex();
				endColIdx = startCell.getColumnIndex();
			}

			for (int rowIdx = startRowIdx; rowIdx <= endRowIdx; rowIdx++) {
				String rowKey = targetColumnIdx + "_" + rowIdx;
				String rowData = rowMap.get(rowKey);
				if (ObjectUtils.isEmpty(rowData)) {
					XSSFRow tempXssfRow = xssfSheet.getRow(rowIdx);
					if (tempXssfRow == null) {
						tempXssfRow = xssfSheet.createRow(rowIdx);
					}
					XSSFCell tempXssfCell = tempXssfRow.getCell(targetColumnIdx);
					if (tempXssfCell == null) {
						tempXssfCell = tempXssfRow.createCell(targetColumnIdx);
					}
					rowData = getBizLogicCellValue(xssfWorkbook, tempXssfCell).replaceAll("%", "");
					rowMap.put(rowKey, rowData);
				}

				XSSFRow xssfRow = xssfSheet.getRow(rowIdx);
				if (xssfRow == null) {
					xssfRow = xssfSheet.createRow(rowIdx);
				}
				boolean isFirst1 = true;
				boolean isFirst2 = true;
				for (int colIdx = startColIdx; colIdx <= endColIdx; colIdx++) {
					XSSFSheet tempXssfSheet = rowIdx <= sheet2RowIdx ? tempXssfSheet1 : tempXssfSheet2;
					Map<String, String> colMap = rowIdx <= sheet2RowIdx ? sheet1ColMap : sheet2ColMap;
					XSSFRow tempXssfRow = tempXssfSheet.getRow(compareRowIdx1);
					if (tempXssfRow == null) {
						tempXssfRow = tempXssfSheet.createRow(compareRowIdx1);
					}
					int tempColIdx1 = colIdx + difCol;
					if (isFirst1) {
						tempColIdx1++;
						isFirst1 = false;
					}
					XSSFCell tempXssfCell = tempXssfRow.getCell(tempColIdx1);
					if (tempXssfCell == null) {
						tempXssfCell = tempXssfRow.createCell(colIdx);
					}
					while (isMergedFirstCell(tempXssfSheet, tempXssfCell)) {
						tempColIdx1 = tempColIdx1 - 1;
						if (tempColIdx1 < 1) {
							break;
						}
						tempXssfCell = tempXssfRow.getCell(tempColIdx1);
						if (tempXssfCell == null) {
							tempXssfCell = tempXssfRow.createCell(tempColIdx1);
						}
					}
					String colKey = tempColIdx1 + "_" + compareRowIdx1;
					String colData1 = colMap.get(colKey);
					if (ObjectUtils.isEmpty(colData1)) {
						colData1 = getBizLogicCellValue(xssfWorkbook, tempXssfCell).replaceAll("%", "");
						colMap.put(colKey, colData1);
					}

					tempXssfRow = tempXssfSheet.getRow(compareRowIdx2);
					if (tempXssfRow == null) {
						tempXssfRow = tempXssfSheet.createRow(compareRowIdx2);
					}
					int tempColIdx2 = colIdx + difCol;
					if (isFirst2) {
						tempColIdx2++;
						isFirst2 = false;
					}
					tempXssfCell = tempXssfRow.getCell(tempColIdx2);
					if (tempXssfCell == null) {
						tempXssfCell = tempXssfRow.createCell(tempColIdx2);
					}
					while (isMergedFirstCell(tempXssfSheet, tempXssfCell)) {
						tempColIdx2 = tempColIdx2 - 1;
						if (tempColIdx2 < 1) {
							break;
						}
						tempXssfCell = tempXssfRow.getCell(tempColIdx2);
						if (tempXssfCell == null) {
							tempXssfCell = tempXssfRow.createCell(tempColIdx2);
						}
					}
					colKey = tempColIdx2 + "_" + compareRowIdx2;
					String colData2 = colMap.get(colKey);
					if (ObjectUtils.isEmpty(colData2)) {
						colData2 = getBizLogicCellValue(xssfWorkbook, tempXssfCell).replaceAll("%", "");
						colMap.put(colKey, colData2);
					}

					XSSFCell xssfCell = xssfRow.getCell(colIdx);
					if (xssfCell == null) {
						xssfCell = xssfRow.createCell(colIdx);
					}
					/* =AND($A13<=발전매출!B$47,$A13>=발전매출!B$46) */
					if (!ObjectUtils.isEmpty(colData1.trim()) && !ObjectUtils.isEmpty(colData2.trim())) {
						if (Double.parseDouble(rowData) >= Double.parseDouble(colData1)
								&& Double.parseDouble(rowData) <= Double.parseDouble(colData2)) {
							XSSFCellStyle xssfCellStyle = xssfWorkbook.createCellStyle();
							xssfCellStyle.cloneStyleFrom(xssfCell.getCellStyle());
							/* #EBF6F9 */
							XSSFColor xssfColor = new XSSFColor(new Color(235, 246, 249));
							xssfCellStyle.setFillBackgroundColor(xssfColor);

							XSSFFont xssfFont = xssfWorkbook.createFont();
							xssfFont.setBold(true);
							xssfFont.setFontName("맑은 고딕");
							xssfFont.setFontHeightInPoints((short) 20);
							/* #31869B */
							XSSFColor xssfColorFont = new XSSFColor(new Color(49, 134, 155));
							xssfFont.setColor(xssfColorFont);
							xssfCellStyle.setFont(xssfFont);

							xssfCellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
							xssfCellStyle.setAlignment(HorizontalAlignment.CENTER);

							xssfCell.setCellStyle(xssfCellStyle);
						}
					}
				}
			}
		}
	}

	/***
	 * 홍수기 계획, 누계 실적 겹치는 부분 비즈니스 로직
	 * 
	 * @param xssfWorkbook
	 * @param xssfSheet
	 * @param targetAddress
	 * @return
	 */
	public void applyOverlapBizLogic(XSSFWorkbook xssfWorkbook, XSSFSheet xssfSheet, int sheetNum,
			List<String> targetAddress) {
		Map<String, String> rowMap = new TreeMap<String, String>();
		Map<String, String> sheet1ColMap = new TreeMap<String, String>();
		Map<String, String> sheet2ColMap = new TreeMap<String, String>();
		/* $A13, $A14 */
		int targetColumnIdx = 0;
		/* 발전매출!B$44 */
		int compareRowIdx = 43;
		/* 첫번째만 -9 */
		int difCol = -10;
		/* 발전매출 */
		XSSFSheet tempXssfSheet1 = xssfWorkbook.getSheetAt(sheetNum + 1);
		/* 누계시트 발전량 기준 로우 */
		int sheet2RowIdx = 53;
		/* 발전량 */
		XSSFSheet tempXssfSheet2 = xssfWorkbook.getSheetAt(sheetNum + 2);

		for (String addressStr : targetAddress) {
			addressStr = addressStr.replaceAll("[^0-9A-Za-z:]", "");
			int startRowIdx = 0;
			int endRowIdx = 0;
			int startColIdx = 0;
			int endColIdx = 0;
			if (addressStr.contains(":")) {
				String[] splitedAddress = addressStr.split(":");
				XSSFCell startCell = convertAddressToIndex(xssfSheet, splitedAddress[0]);
				XSSFCell endCell = convertAddressToIndex(xssfSheet, splitedAddress[1]);
				startRowIdx = startCell.getRowIndex();
				endRowIdx = endCell.getRowIndex();
				startColIdx = startCell.getColumnIndex();
				endColIdx = endCell.getColumnIndex();
			} else {
				XSSFCell startCell = convertAddressToIndex(xssfSheet, addressStr);
				startRowIdx = startCell.getRowIndex();
				endRowIdx = startCell.getRowIndex();
				startColIdx = startCell.getColumnIndex();
				endColIdx = startCell.getColumnIndex();
			}

			for (int rowIdx = startRowIdx; rowIdx <= endRowIdx; rowIdx++) {
				String rowKey1 = targetColumnIdx + "_" + rowIdx;
				String rowData1 = rowMap.get(rowKey1);
				if (ObjectUtils.isEmpty(rowData1)) {
					XSSFRow tempXssfRow = xssfSheet.getRow(rowIdx);
					if (tempXssfRow == null) {
						tempXssfRow = xssfSheet.createRow(rowIdx);
					}
					XSSFCell tempXssfCell = tempXssfRow.getCell(targetColumnIdx);
					if (tempXssfCell == null) {
						tempXssfCell = tempXssfRow.createCell(targetColumnIdx);
					}
					rowData1 = getBizLogicCellValue(xssfWorkbook, tempXssfCell).replaceAll("%", "");
					try {
						Double.parseDouble(rowData1);
					} catch (NumberFormatException e) {
						rowData1 = "0.00";
					}
					rowMap.put(rowKey1, rowData1);
				}
				int rowIdx2 = rowIdx + 1;
				String rowKey2 = targetColumnIdx + "_" + rowIdx2;
				String rowData2 = rowMap.get(rowKey2);
				if (ObjectUtils.isEmpty(rowData2)) {
					XSSFRow tempXssfRow = xssfSheet.getRow(rowIdx2);
					if (tempXssfRow == null) {
						tempXssfRow = xssfSheet.createRow(rowIdx2);
					}
					XSSFCell tempXssfCell = tempXssfRow.getCell(targetColumnIdx);
					if (tempXssfCell == null) {
						tempXssfCell = tempXssfRow.createCell(targetColumnIdx);
					}
					rowData2 = getBizLogicCellValue(xssfWorkbook, tempXssfCell).replaceAll("%", "");
					try {
						Double.parseDouble(rowData2);
					} catch (NumberFormatException e) {
						rowData2 = "0.00";
					}
					rowMap.put(rowKey2, rowData2);
				}

				XSSFRow xssfRow = xssfSheet.getRow(rowIdx);
				if (xssfRow == null) {
					xssfRow = xssfSheet.createRow(rowIdx);
				}
				boolean isFirst = true;
				for (int colIdx = startColIdx; colIdx <= endColIdx; colIdx++) {
					XSSFSheet tempXssfSheet = rowIdx <= sheet2RowIdx ? tempXssfSheet1 : tempXssfSheet2;
					Map<String, String> colMap = rowIdx <= sheet2RowIdx ? sheet1ColMap : sheet2ColMap;
					XSSFRow tempXssfRow = tempXssfSheet.getRow(compareRowIdx);
					if (tempXssfRow == null) {
						tempXssfRow = tempXssfSheet.createRow(compareRowIdx);
					}
					int tempColIdx1 = colIdx + difCol;
					if (isFirst) {
						tempColIdx1++;
						isFirst = false;
					}
					XSSFCell tempXssfCell = tempXssfRow.getCell(tempColIdx1);
					if (tempXssfCell == null) {
						tempXssfCell = tempXssfRow.createCell(colIdx);
					}
					while (isMergedFirstCell(tempXssfSheet, tempXssfCell)) {
						tempColIdx1 = tempColIdx1 - 1;
						if (tempColIdx1 < 1) {
							break;
						}
						tempXssfCell = tempXssfRow.getCell(tempColIdx1);
						if (tempXssfCell == null) {
							tempXssfCell = tempXssfRow.createCell(tempColIdx1);
						}
					}
					String colKey = tempColIdx1 + "_" + compareRowIdx;
					String colData = colMap.get(colKey);
					if (ObjectUtils.isEmpty(colData)) {
						colData = getBizLogicCellValue(xssfWorkbook, tempXssfCell).replaceAll("%", "");
						colMap.put(colKey, colData);
					}

					XSSFCell xssfCell = xssfRow.getCell(colIdx);
					if (xssfCell == null) {
						xssfCell = xssfRow.createCell(colIdx);
					}
					/* =AND($A13>=발전매출!B$44,발전매출!B$44>=$A14) */
					if (!ObjectUtils.isEmpty(colData.trim())) {
						if (Double.parseDouble(rowData1) >= Double.parseDouble(colData)
								&& Double.parseDouble(rowData2) <= Double.parseDouble(colData)) {
							XSSFCellStyle xssfCellStyle = xssfWorkbook.createCellStyle();
							xssfCellStyle.cloneStyleFrom(xssfCell.getCellStyle());

							XSSFFont xssfFont = xssfWorkbook.createFont();
							xssfFont.setBold(true);
							xssfFont.setFontName("맑은 고딕");
							xssfFont.setFontHeightInPoints((short) 20);
							/* #0000FF */
							XSSFColor xssfColorFont = new XSSFColor(new Color(0, 0, 255));
							xssfFont.setColor(xssfColorFont);
							xssfCellStyle.setFont(xssfFont);

							xssfCellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
							xssfCellStyle.setAlignment(HorizontalAlignment.CENTER);

							xssfCell.setCellStyle(xssfCellStyle);
						}
					}
				}
			}
		}
	}

	/***
	 * 누계 실적 넘치는 부분 비즈니스 로직
	 * 
	 * @param xssfWorkbook
	 * @param xssfSheet
	 * @param targetAddress
	 * @return
	 */
	public void applyPerformanceOverflowBizLogic(XSSFWorkbook xssfWorkbook, XSSFSheet xssfSheet, int sheetNum,
			List<String> targetAddress) {
		Map<String, String> colMap = new TreeMap<String, String>();
		/* $A$13 */
		int targetColumnIdx = 0;
		int targetRowIdx = 12;
		/* J$47 */
		int compareRowIdx1 = 46;
		/* J$95 */
		int compareRowIdx2 = 94;

		XSSFRow targetXssfRow = xssfSheet.getRow(targetRowIdx);
		if (targetXssfRow == null) {
			targetXssfRow = xssfSheet.createRow(targetRowIdx);
		}
		XSSFCell targetXssfCell = targetXssfRow.getCell(targetColumnIdx);
		if (targetXssfCell == null) {
			targetXssfCell = targetXssfRow.createCell(targetColumnIdx);
		}
		String targetData = getBizLogicCellValue(xssfWorkbook, targetXssfCell).replaceAll("%", "");

		for (String addressStr : targetAddress) {
			addressStr = addressStr.replaceAll("[^0-9A-Za-z:]", "");
			int startRowIdx = 0;
			int endRowIdx = 0;
			int startColIdx = 0;
			int endColIdx = 0;
			if (addressStr.contains(":")) {
				String[] splitedAddress = addressStr.split(":");
				XSSFCell startCell = convertAddressToIndex(xssfSheet, splitedAddress[0]);
				XSSFCell endCell = convertAddressToIndex(xssfSheet, splitedAddress[1]);
				startRowIdx = startCell.getRowIndex();
				endRowIdx = endCell.getRowIndex();
				startColIdx = startCell.getColumnIndex();
				endColIdx = endCell.getColumnIndex();
			} else {
				XSSFCell startCell = convertAddressToIndex(xssfSheet, addressStr);
				startRowIdx = startCell.getRowIndex();
				endRowIdx = startCell.getRowIndex();
				startColIdx = startCell.getColumnIndex();
				endColIdx = startCell.getColumnIndex();
			}

			for (int rowIdx = startRowIdx; rowIdx <= endRowIdx; rowIdx++) {
				XSSFRow xssfRow = xssfSheet.getRow(rowIdx);
				if (xssfRow == null) {
					xssfRow = xssfSheet.createRow(rowIdx);
				}
				for (int colIdx = startColIdx; colIdx <= endColIdx; colIdx++) {
					int compareRowIdx = rowIdx <= compareRowIdx1 ? compareRowIdx1 : compareRowIdx2;
					XSSFRow tempXssfRow = xssfSheet.getRow(compareRowIdx);
					if (tempXssfRow == null) {
						tempXssfRow = xssfSheet.createRow(compareRowIdx);
					}
					int tempColIdx = colIdx;
					XSSFCell tempXssfCell = tempXssfRow.getCell(tempColIdx);
					if (tempXssfCell == null) {
						tempXssfCell = tempXssfRow.createCell(tempColIdx);
					}
					while (isMergedFirstCell(xssfSheet, tempXssfCell)) {
						tempColIdx = tempColIdx - 1;
						if (tempColIdx < 1) {
							break;
						}
						tempXssfCell = tempXssfRow.getCell(tempColIdx);
						if (tempXssfCell == null) {
							tempXssfCell = tempXssfRow.createCell(tempColIdx);
						}
					}
					String colKey = tempColIdx + "_" + compareRowIdx;
					String colData = colMap.get(colKey);
					if (ObjectUtils.isEmpty(colData)) {
						colData = getBizLogicCellValue(xssfWorkbook, tempXssfCell).replaceAll("%", "");
						colMap.put(colKey, colData);
					}

					XSSFCell xssfCell = xssfRow.getCell(colIdx);
					if (xssfCell == null) {
						xssfCell = xssfRow.createCell(colIdx);
					}
					/* =J$47>$A$13 */
					if (!ObjectUtils.isEmpty(colData.trim()) && !ObjectUtils.isEmpty(targetData.trim())
							&& Double.parseDouble(colData) > Double.parseDouble(targetData)) {
						XSSFCellStyle xssfCellStyle = xssfWorkbook.createCellStyle();
						xssfCellStyle.cloneStyleFrom(xssfCell.getCellStyle());

						XSSFFont xssfFont = xssfWorkbook.createFont();
						xssfFont.setBold(true);
						xssfFont.setFontName("맑은 고딕");
						xssfFont.setFontHeightInPoints((short) 20);
						/* #0000FF */
						XSSFColor xssfColorWhite = new XSSFColor(new Color(0, 0, 255));
						xssfFont.setColor(xssfColorWhite);
						xssfCellStyle.setFont(xssfFont);

						xssfCellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
						xssfCellStyle.setAlignment(HorizontalAlignment.CENTER);

						xssfCell.setCellStyle(xssfCellStyle);
					}
				}
			}
		}
	}

	/***
	 * 타이틀 날짜 로직
	 * 
	 * @param xssfWorkbook
	 * @param xssfSheet
	 * @param dateStr
	 */
	public void applyTitleDateLogic(XSSFWorkbook xssfWorkbook, String dateStr) {
		/* 날짜 타이틀 */
		// String totalTitleFormat = "기준월: %s-%s";
		// Object[] titleValue = { date.substring(0, 4), date.substring(4, 6) };
		XSSFSheet xssfSheet = xssfWorkbook.getSheetAt(0);
		String dateTitleFormat = "%s-%s-%s";
		Object[] titleValue = { dateStr.substring(0, 4), dateStr.substring(4, 6), dateStr.substring(6) };
		String dateTitle = String.format(dateTitleFormat, titleValue);
		CellReference cellReference = new CellReference("BM3");
		XSSFRow xssfRow = xssfSheet.getRow(cellReference.getRow());
		if (xssfRow == null) {
			xssfRow = xssfSheet.createRow(cellReference.getRow());
		}
		XSSFCell xssfCell = xssfRow.getCell(cellReference.getCol());
		if (xssfCell == null) {
			xssfCell = xssfRow.createCell(cellReference.getCol());
		}
		XSSFCellStyle xssfCellStyle = xssfCell.getCellStyle();
		if (xssfCellStyle == null) {
			xssfCellStyle = xssfWorkbook.createCellStyle();
		}
		XSSFFont xssfFont = xssfCellStyle.getFont();
		if (xssfFont == null) {
			xssfFont = xssfWorkbook.createFont();
			xssfFont.setBold(false);
			xssfFont.setFontName("맑은 고딕");
			xssfFont.setFontHeightInPoints((short) 20);
			XSSFColor xssfColorFont = new XSSFColor(new Color(0, 0, 0));
			xssfFont.setColor(xssfColorFont);
			xssfCellStyle.setFont(xssfFont);
			xssfCellStyle.setDataFormat(xssfWorkbook.getCreationHelper().createDataFormat().getFormat("yyyy-mm-dd"));
			xssfCell.setCellStyle(xssfCellStyle);
		}
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		try {
			Date date = sdf.parse(dateTitle);
			xssfCell.setCellValue(date);
		} catch (ParseException e) {
			xssfCell.setCellValue(dateTitle);
			System.err.println(e.getMessage());
		}
	}

	/***
	 * 타이틀 비즈니스 로직
	 * 
	 * @param xssfWorkbook
	 * @param xssfSheet
	 * @param targetAddress
	 */
	public void applyTitleBizLogic(XSSFWorkbook xssfWorkbook, XSSFSheet xssfSheet, int sheetNum) {
		CellReference cellReference = null;
		XSSFRow xssfRow = null;
		XSSFCell xssfCell = null;

		/* 공통 */
		String commonTitleFormat = "%s %s (연간목표 %s 대비 %s, 누계목표 %s 대비 %s)";
		Pattern commonPattern = Pattern.compile("\\d+(\\.\\d+)?%");
		Matcher commonMatcher = null;
		String commonBizLogicTarget = "B2,G2,P2,V2,Y2,AB2";
		String[] commonBizLogicTargetSplited = commonBizLogicTarget.split(",");

		/* 발전매출 */
		Object[] bizLogicTargetValue = new String[commonBizLogicTargetSplited.length];
		XSSFSheet tempXssfSheet = xssfWorkbook.getSheetAt(sheetNum + 1);
		for (int idx = 0; idx < commonBizLogicTargetSplited.length; idx++) {
			cellReference = new CellReference(commonBizLogicTargetSplited[idx]);
			xssfRow = tempXssfSheet.getRow(cellReference.getRow());
			if (xssfRow == null) {
				xssfRow = tempXssfSheet.createRow(cellReference.getRow());
			}
			xssfCell = xssfRow.getCell(cellReference.getCol());
			if (xssfCell == null) {
				xssfCell = xssfRow.createCell(cellReference.getCol());
			}
			bizLogicTargetValue[idx] = getBizLogicCellValue(xssfWorkbook, xssfCell);
		}
		String title1 = String.format(commonTitleFormat, bizLogicTargetValue);

		cellReference = new CellReference("D5");
		xssfRow = xssfSheet.getRow(cellReference.getRow());
		if (xssfRow == null) {
			xssfRow = xssfSheet.createRow(cellReference.getRow());
		}
		xssfCell = xssfRow.getCell(cellReference.getCol());
		if (xssfCell == null) {
			xssfCell = xssfRow.createCell(cellReference.getCol());
		}
		XSSFCellStyle xssfCellStyle = xssfCell.getCellStyle();
		if (xssfCellStyle == null) {
			xssfCellStyle = xssfWorkbook.createCellStyle();
		}
		XSSFFont xssfFont = xssfCellStyle.getFont();
		if (xssfFont == null) {
			xssfFont = xssfWorkbook.createFont();
			xssfFont.setBold(true);
			xssfFont.setFontName("맑은 고딕");
			xssfFont.setFontHeightInPoints((short) 48);
			XSSFColor xssfColorFont = new XSSFColor(new Color(0, 0, 0));
			xssfFont.setColor(xssfColorFont);
			xssfCellStyle.setFont(xssfFont);
			xssfCell.setCellStyle(xssfCellStyle);
		}
		short fontSize = xssfFont.getFontHeightInPoints();
		if (fontSize < 20) {
			XSSFRichTextString tempXssfRichTextString = xssfCell.getRichStringCellValue();
			if (!ObjectUtils.isEmpty(tempXssfRichTextString)) {
				for (int index = 0; index < tempXssfRichTextString.getString().length(); index++) {
					fontSize = tempXssfRichTextString.getFontAtIndex(index).getFontHeightInPoints();
					if (fontSize >= 20) {
						break;
					}
				}
			}
		}
		boolean fontBold = xssfFont.getBold();
		if (!fontBold) {
			XSSFRichTextString tempXssfRichTextString = xssfCell.getRichStringCellValue();
			if (!ObjectUtils.isEmpty(tempXssfRichTextString)) {
				for (int index = 0; index < tempXssfRichTextString.getString().length(); index++) {
					fontBold = tempXssfRichTextString.getFontAtIndex(index).getBold();
					if (fontBold) {
						break;
					}
				}
			}
		}
		xssfFont.setFontHeightInPoints(fontSize);
		xssfFont.setBold(fontBold);

		XSSFFont tempXssfFont = xssfWorkbook.createFont();
		tempXssfFont.setBold(xssfFont.getBold());
		tempXssfFont.setFontName(xssfFont.getFontName());
		tempXssfFont.setFontHeightInPoints(xssfFont.getFontHeightInPoints());
		XSSFColor tempXssfColorFont1 = new XSSFColor(new Color(255, 0, 0));
		tempXssfFont.setColor(tempXssfColorFont1);

		XSSFRichTextString xssfRichTextString = xssfWorkbook.getCreationHelper().createRichTextString(title1);
		xssfRichTextString.applyFont(xssfFont);
		Pattern pattern = Pattern.compile("\\d+,\\d+억원");
		Matcher matcher = pattern.matcher(title1);
		if (matcher.find()) {
			int startIdx = matcher.start();
			int endIdx = matcher.end();
			xssfRichTextString.applyFont(startIdx, endIdx, tempXssfFont);
		}

		commonMatcher = commonPattern.matcher(title1);
		while (commonMatcher.find()) {
			int startIdx = commonMatcher.start();
			int endIdx = commonMatcher.end();
			xssfRichTextString.applyFont(startIdx, endIdx, tempXssfFont);
		}

		xssfCell.setCellValue(xssfRichTextString);

		/* 발전량 */
		bizLogicTargetValue = new String[commonBizLogicTargetSplited.length];
		tempXssfSheet = xssfWorkbook.getSheetAt(sheetNum + 2);
		for (int idx = 0; idx < commonBizLogicTargetSplited.length; idx++) {
			cellReference = new CellReference(commonBizLogicTargetSplited[idx]);
			xssfRow = tempXssfSheet.getRow(cellReference.getRow());
			if (xssfRow == null) {
				xssfRow = tempXssfSheet.createRow(cellReference.getRow());
			}
			xssfCell = xssfRow.getCell(cellReference.getCol());
			if (xssfCell == null) {
				xssfCell = xssfRow.createCell(cellReference.getCol());
			}
			bizLogicTargetValue[idx] = getBizLogicCellValue(xssfWorkbook, xssfCell);
		}
		String title2 = String.format(commonTitleFormat, bizLogicTargetValue);

		cellReference = new CellReference("D53");
		xssfRow = xssfSheet.getRow(cellReference.getRow());
		if (xssfRow == null) {
			xssfRow = xssfSheet.createRow(cellReference.getRow());
		}
		xssfCell = xssfRow.getCell(cellReference.getCol());
		if (xssfCell == null) {
			xssfCell = xssfRow.createCell(cellReference.getCol());
		}
		xssfCellStyle = xssfCell.getCellStyle();
		if (xssfCellStyle == null) {
			xssfCellStyle = xssfWorkbook.createCellStyle();
		}
		xssfFont = xssfCellStyle.getFont();
		if (xssfFont == null) {
			xssfFont = xssfWorkbook.createFont();
			xssfFont.setBold(true);
			xssfFont.setFontName("맑은 고딕");
			xssfFont.setFontHeightInPoints((short) 48);
			XSSFColor xssfColorFont = new XSSFColor(new Color(0, 0, 0));
			xssfFont.setColor(xssfColorFont);
			xssfCellStyle.setFont(xssfFont);
			xssfCell.setCellStyle(xssfCellStyle);
		}
		fontSize = xssfFont.getFontHeightInPoints();
		if (fontSize < 20) {
			XSSFRichTextString tempXssfRichTextString = xssfCell.getRichStringCellValue();
			if (!ObjectUtils.isEmpty(tempXssfRichTextString)) {
				for (int index = 0; index < tempXssfRichTextString.getString().length(); index++) {
					fontSize = tempXssfRichTextString.getFontAtIndex(index).getFontHeightInPoints();
					if (fontSize >= 20) {
						break;
					}
				}
			}
		}
		fontBold = xssfFont.getBold();
		if (!fontBold) {
			XSSFRichTextString tempXssfRichTextString = xssfCell.getRichStringCellValue();
			if (!ObjectUtils.isEmpty(tempXssfRichTextString)) {
				for (int index = 0; index < tempXssfRichTextString.getString().length(); index++) {
					fontBold = tempXssfRichTextString.getFontAtIndex(index).getBold();
					if (fontBold) {
						break;
					}
				}
			}
		}
		xssfFont.setFontHeightInPoints(fontSize);
		xssfFont.setBold(fontBold);

		tempXssfFont = xssfWorkbook.createFont();
		tempXssfFont.setBold(xssfFont.getBold());
		tempXssfFont.setFontName(xssfFont.getFontName());
		tempXssfFont.setFontHeightInPoints(xssfFont.getFontHeightInPoints());
		XSSFColor tempXssfColorFont2 = new XSSFColor(new Color(255, 0, 0));
		tempXssfFont.setColor(tempXssfColorFont2);

		xssfRichTextString = xssfWorkbook.getCreationHelper().createRichTextString(title2);
		xssfRichTextString.applyFont(xssfFont);
		pattern = Pattern.compile("\\d+,\\d+GWh");
		matcher = pattern.matcher(title2);
		if (matcher.find()) {
			int startIdx = matcher.start();
			int endIdx = matcher.end();
			xssfRichTextString.applyFont(startIdx, endIdx, tempXssfFont);
		}

		commonMatcher = commonPattern.matcher(title2);
		while (commonMatcher.find()) {
			int startIdx = commonMatcher.start();
			int endIdx = commonMatcher.end();
			xssfRichTextString.applyFont(startIdx, endIdx, tempXssfFont);
		}

		xssfCell.setCellValue(xssfRichTextString);
	}

	/***
	 * MS03 데이터 바인딩
	 * 
	 * @param ms03DTOList
	 * @param xssfWorkbook
	 * @throws Exception
	 */
	public void setExcelMs03Data(List<Ms03DTO> ms03DTOList, XSSFWorkbook xssfWorkbook) throws IOException {
		XSSFSheet xssfSheet = xssfWorkbook.getSheet("데이터"); // xssfWorkbook.getSheetAt(4);
		CellReference ernCellReference = new CellReference("F4");
		CellReference epwrCellReference = new CellReference("F33");
		CellReference floodErnCellReference = new CellReference("W4");
		CellReference floodEpwrCellReference = new CellReference("W33");
		int ernRow = ernCellReference.getRow();
		int epwrRow = epwrCellReference.getRow();
		int floodErnRow = floodErnCellReference.getRow();
		int floodEpwrRow = floodEpwrCellReference.getRow();

		int commonCol = ernCellReference.getCol();
		int floodCommonCol = floodErnCellReference.getCol();

		for (Ms03DTO ms03DTO : ms03DTOList) {
			if (!"소계".equals(ms03DTO.getSetcsc_nm()) || !"소계".equals(ms03DTO.getElcpwstn_nm())) {
				XSSFRow ernXssfRow = xssfSheet.getRow(ernRow);
				if (ernXssfRow == null) {
					ernXssfRow = xssfSheet.createRow(ernRow);
				}
				XSSFRow epwrXssfRow = xssfSheet.getRow(epwrRow);
				if (epwrXssfRow == null) {
					epwrXssfRow = xssfSheet.createRow(epwrRow);
				}
				XSSFRow floodErnXssfRow = xssfSheet.getRow(floodErnRow);
				if (floodErnXssfRow == null) {
					floodErnXssfRow = xssfSheet.createRow(floodErnRow);
				}
				XSSFRow floodEpwrXssfRow = xssfSheet.getRow(floodEpwrRow);
				if (floodEpwrXssfRow == null) {
					floodEpwrXssfRow = xssfSheet.createRow(floodEpwrRow);
				}

				int maxLength = 0;

				long[] ernData = { ms03DTO.getFyer_elyrs_ern(), ms03DTO.getPlan_elyrs_ern(),
						ms03DTO.getAcmslt_elyrs_ern() };
				long[] epwrData = { ms03DTO.getFyer_epwr_delng_qy(), ms03DTO.getPlan_epwr_delng_qy(),
						ms03DTO.getAcmslt_epwr_delng_qy() };
				long[] floodErnData = { ms03DTO.getFrom_flood_ern(), ms03DTO.getTo_flood_ern() };
				long[] floodEpwrData = { ms03DTO.getFrom_flood_epwr(), ms03DTO.getTo_flood_epwr() };

				maxLength = maxLength < ernData.length ? ernData.length : maxLength;
				maxLength = maxLength < epwrData.length ? epwrData.length : maxLength;
				maxLength = maxLength < floodErnData.length ? floodErnData.length : maxLength;
				maxLength = maxLength < floodEpwrData.length ? floodEpwrData.length : maxLength;

				for (int i = 0; i < maxLength; i++) {
					if (i < ernData.length) {
						XSSFCell ernXssfCell = ernXssfRow.getCell(commonCol + i);
						if (ernXssfCell == null) {
							ernXssfCell = ernXssfRow.createCell(commonCol + i);
						}
						ernXssfCell.setCellFormula(null);
						// lastCell.removeFormula(); // 이후 버전
						ernXssfCell.setCellType(CellType.BLANK);
						ernXssfCell.setCellValue(ernData[i]);
					}

					if (i < epwrData.length) {
						XSSFCell epwrXssfCell = epwrXssfRow.getCell(commonCol + i);
						if (epwrXssfCell == null) {
							epwrXssfCell = epwrXssfRow.createCell(commonCol + i);
						}
						epwrXssfCell.setCellFormula(null);
						epwrXssfCell.setCellType(CellType.BLANK);
						epwrXssfCell.setCellValue(epwrData[i]);
					}

					if (i < floodErnData.length) {
						XSSFCell floodErnXssfCell = floodErnXssfRow.getCell(floodCommonCol + i);
						if (floodErnXssfCell == null) {
							floodErnXssfCell = floodErnXssfRow.createCell(floodCommonCol + i);
						}
						floodErnXssfCell.setCellFormula(null);
						floodErnXssfCell.setCellType(CellType.BLANK);
						floodErnXssfCell.setCellValue(floodErnData[i]);
					}

					if (i < floodEpwrData.length) {
						XSSFCell floodEpwrXssfCell = epwrXssfRow.getCell(floodCommonCol + i);
						if (floodEpwrXssfCell == null) {
							floodEpwrXssfCell = floodEpwrXssfRow.createCell(floodCommonCol + i);
						}
						floodEpwrXssfCell.setCellFormula(null);
						floodEpwrXssfCell.setCellType(CellType.BLANK);
						floodEpwrXssfCell.setCellValue(floodEpwrData[i]);
					}
				}
			}
			ernRow++;
			epwrRow++;
			floodErnRow++;
			floodEpwrRow++;
		}

		xssfWorkbook.getCreationHelper().createFormulaEvaluator().evaluateAll();
		xssfWorkbook.setForceFormulaRecalculation(true);
	}

	/***
	 * MS03Dqty 데이터 바인딩
	 * 
	 * @param ms03DqtyDTOList
	 * @param xssfWorkbook
	 * @throws Exception
	 */
	public void setExcelMs03DqtyData(List<Ms03DqtyDTO> ms03DqtyDTOList, XSSFWorkbook xssfWorkbook) throws IOException {
		XSSFSheet xssfSheet = xssfWorkbook.getSheet("데이터"); // xssfWorkbook.getSheetAt(4);
		CellReference planCellReference = new CellReference("W62");
		CellReference acmsltCellReference = new CellReference("W78");
		int planRow = planCellReference.getRow();
		int acmsltRow = acmsltCellReference.getRow();

		int commonCol = planCellReference.getCol();

		for (Ms03DqtyDTO ms03DqtyDTO : ms03DqtyDTOList) {
			XSSFRow planXssfRow = xssfSheet.getRow(planRow);
			if (planXssfRow == null) {
				planXssfRow = xssfSheet.createRow(planRow);
			}
			XSSFRow acmsltXssfRow = xssfSheet.getRow(acmsltRow);
			if (acmsltXssfRow == null) {
				acmsltXssfRow = xssfSheet.createRow(acmsltRow);
			}

			int maxLength = 0;

			// long[] planData = { ms03DqtyDTO.getElyrs_dqty() };
			long[] planData = {};
			long[] acmsltData = { ms03DqtyDTO.getElyrs_dqty() };

			maxLength = maxLength < planData.length ? planData.length : maxLength;
			maxLength = maxLength < acmsltData.length ? acmsltData.length : maxLength;

			for (int i = 0; i < maxLength; i++) {
				if (i < planData.length) {
					XSSFCell planXssfCell = planXssfRow.getCell(commonCol + i);
					if (planXssfCell == null) {
						planXssfCell = planXssfRow.createCell(commonCol + i);
					}
					planXssfCell.setCellFormula(null);
					planXssfCell.setCellType(CellType.BLANK);
					planXssfCell.setCellValue(planData[i]);
				}

				if (i < acmsltData.length) {
					XSSFCell acmsltXssfCell = acmsltXssfRow.getCell(commonCol + i);
					if (acmsltXssfCell == null) {
						acmsltXssfCell = acmsltXssfRow.createCell(commonCol + i);
					}
					acmsltXssfCell.setCellFormula(null);
					acmsltXssfCell.setCellType(CellType.BLANK);
					acmsltXssfCell.setCellValue(acmsltData[i]);
				}

			}
			planRow++;
			acmsltRow++;
		}

		xssfWorkbook.getCreationHelper().createFormulaEvaluator().evaluateAll();
		xssfWorkbook.setForceFormulaRecalculation(true);
	}

	/***
	 * MS03Rec 데이터 바인딩
	 * 
	 * @param ms03RecDTOList
	 * @param xssfWorkbook
	 * @throws Exception
	 */
	public void setExcelMs03RecData(List<Ms03RecDTO> ms03RecDTOList, XSSFWorkbook xssfWorkbook) throws IOException {
		XSSFSheet xssfSheet = xssfWorkbook.getSheet("데이터"); // xssfWorkbook.getSheetAt(4);
		CellReference recCellReference = new CellReference("E89");
		int recRow = recCellReference.getRow();
		int recCol = recCellReference.getCol();

		XSSFRow recXssfRow = null;
		XSSFCell recXssfCell = null;
		for (Ms03RecDTO ms03RecDTO : ms03RecDTOList) {
			long[] recData = { ms03RecDTO.getYear_rec_elyrs_plan_stdr_iss_qy(),
					ms03RecDTO.getRec_elyrs_plan_stdr_iss_qy(), ms03RecDTO.getYear_rec_elyrs_plan_amt(),
					ms03RecDTO.getRec_elyrs_plan_amt(), ms03RecDTO.getRec_upc(), ms03RecDTO.getRec_co_qy(), 0,
					ms03RecDTO.getRec_delng_pric(), ms03RecDTO.getRec_delng_upc() };

			for (int idx = 0; idx < recData.length; idx++) {
				if (idx == 6) {
					continue;
				}
				recXssfRow = xssfSheet.getRow(recRow + idx);
				if (recXssfRow == null) {
					recXssfRow = xssfSheet.createRow(recRow + idx);
				}
				recXssfCell = recXssfRow.getCell(recCol);
				if (recXssfCell == null) {
					recXssfCell = recXssfRow.createCell(recCol);
				}

				recXssfCell.setCellFormula(null);
				recXssfCell.setCellType(CellType.BLANK);
				recXssfCell.setCellValue(recData[idx]);
			}
		}

		xssfWorkbook.getCreationHelper().createFormulaEvaluator().evaluateAll();
		xssfWorkbook.setForceFormulaRecalculation(true);
	}

	/***
	 * MS03Remark 데이터 바인딩
	 * 
	 * @param ms03RemarkDTOList
	 * @param xssfWorkbook
	 * @throws Exception
	 */
	public void setExcelMs03RemarkData(Ms03RemarkDTO ms03RemarkDTO, XSSFSheet xssfSheet) throws IOException {
		if (ObjectUtils.isEmpty(ms03RemarkDTO)) {
			ms03RemarkDTO = new Ms03RemarkDTO();
		}
		CellReference[] remarkCellReferenceArr = { new CellReference("J50"), new CellReference("N50"),
				new CellReference("Q50"), new CellReference("T50"), new CellReference("W50"), new CellReference("Z50"),
				new CellReference("AC50"), new CellReference("AF50"), new CellReference("AI50"),
				new CellReference("AL50"), new CellReference("AO50"), new CellReference("AR50"),
				new CellReference("AU50"), new CellReference("AX50"), new CellReference("BA50"),
				new CellReference("BD50"), new CellReference("BG50"), new CellReference("BJ50"),
				new CellReference("BM50"), new CellReference("BP50") };
		String[] remarkData = { ms03RemarkDTO.getTotal_rm(), ms03RemarkDTO.getSy_rm(), ms03RemarkDTO.getCj_rm(),
				ms03RemarkDTO.getCj2_rm(), ms03RemarkDTO.getAd_rm(), ms03RemarkDTO.getIh_rm(), ms03RemarkDTO.getHc_rm(),
				ms03RemarkDTO.getDc_rm(), ms03RemarkDTO.getYd_rm(), ms03RemarkDTO.getJa_rm(),
				ms03RemarkDTO.getSmlhp_rm(), ms03RemarkDTO.getFriv_rm(), ms03RemarkDTO.getNwrnb_smlhp_rm(),
				ms03RemarkDTO.getSnpw_rm(), ms03RemarkDTO.getWdpw_rm(), ms03RemarkDTO.getTdpw_rm(),
				ms03RemarkDTO.getNk_rm(), ms03RemarkDTO.getEtc_rm(), ms03RemarkDTO.getRec_rm() };

		XSSFRow remarkXssfRow = null;
		XSSFCell remarkXssfCell = null;
		for (int idx = 0; idx < remarkCellReferenceArr.length; idx++) {
			CellReference remarkCellReference = remarkCellReferenceArr[idx];
			int remarkRow = remarkCellReference.getRow();
			int remarkCol = remarkCellReference.getCol();

			if (idx < remarkData.length) {
				remarkXssfRow = xssfSheet.getRow(remarkRow);
				if (remarkXssfRow == null) {
					remarkXssfRow = xssfSheet.createRow(remarkRow);
				}
				remarkXssfCell = remarkXssfRow.getCell(remarkCol);
				if (remarkXssfCell == null) {
					remarkXssfCell = remarkXssfRow.createCell(remarkCol);
				}
				remarkXssfCell.setCellFormula(null);
				remarkXssfCell.setCellType(CellType.BLANK);
				remarkXssfCell.setCellValue(remarkData[idx]);
			}
		}
	}

	/***
	 * MS03Remark 데이터 바인딩
	 * 
	 * @param ms03RemarkDTOList
	 * @param xssfWorkbook
	 * @throws Exception
	 */
	public void setExcelMs03RemarkData(Ms03RemarkDTO ms03RemarkDTO, Element table) throws IOException {
		if (ObjectUtils.isEmpty(ms03RemarkDTO)) {
			ms03RemarkDTO = new Ms03RemarkDTO();
		}
		String[] remarkData = { ms03RemarkDTO.getTotal_rm(), ms03RemarkDTO.getSy_rm(), ms03RemarkDTO.getCj_rm(),
				ms03RemarkDTO.getCj2_rm(), ms03RemarkDTO.getAd_rm(), ms03RemarkDTO.getIh_rm(), ms03RemarkDTO.getHc_rm(),
				ms03RemarkDTO.getDc_rm(), ms03RemarkDTO.getYd_rm(), ms03RemarkDTO.getJa_rm(),
				ms03RemarkDTO.getSmlhp_rm(), ms03RemarkDTO.getFriv_rm(), ms03RemarkDTO.getNwrnb_smlhp_rm(),
				ms03RemarkDTO.getSnpw_rm(), ms03RemarkDTO.getWdpw_rm(), ms03RemarkDTO.getTdpw_rm(),
				ms03RemarkDTO.getNk_rm(), ms03RemarkDTO.getEtc_rm(), ms03RemarkDTO.getRec_rm() };
		Elements elements = table.select("[name$='_rm']");
		for (int idx = 0; idx < elements.size(); idx++) {
			if (idx < remarkData.length) {
				elements.get(idx).attr("data-rm", remarkData[idx]);
			}
		}
	}
}