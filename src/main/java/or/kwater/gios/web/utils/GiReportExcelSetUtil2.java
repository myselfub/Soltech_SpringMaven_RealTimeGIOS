package or.kwater.gios.web.utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.springframework.stereotype.Component;

@Component
public class GiReportExcelSetUtil2 {
	 private static final Map<String, Integer> cols = new HashMap<String, Integer>();
	 private static final Map<Integer, List> rows = new HashMap<>();
	 private static XSSFSheet sheet;
	 private static String titleYmd;
	 private static String tableYmd;

	//발전마감
	public void setSheet(XSSFSheet sh, ArrayList<List<Map<String, String>>> tableData, String plantName, String ymd) throws Exception {
		sheet = sh;
		String[] sYmd = ymd.split("-");
		this.titleYmd = sYmd[0] + "년 " +sYmd[1] + "월 " +sYmd[2] + "일";
		this.tableYmd = sYmd[0] + "/" +sYmd[1] + "/" +sYmd[2];
		// A 문자 아스키 코드 65
		for (int i = 65; i <= 65+25; i++) {
			cols.put( String.valueOf((char)i), i-65);
		}
		for (int i = 0; i < tableData.size(); i++) {
			List<String> str = new ArrayList<String>();
			for (Map<String, String> data : tableData.get(i)) {
				int j = 0;
				for (String key : data.keySet()) {
					str.add(data.get(key));
					j++;
				}
			}
			rows.put(i, str);
		}
		//데이터 맵핑할때 보고하면 좋음.
/*
		System.out.println("@@@@@@@@@@@@@@@@@@@@@@@");
		System.out.println(tableData);
		System.out.println(rows);
		for (int i = 0; i < rows.size(); i++) {
			System.out.println(i + " 테이블 데이터 Size =  " + rows.get(i).size());
		}
		System.out.println("@@@@@@@@@@@@@@@@@@@@@@@");
*/
		if ("소양강댐".equals(plantName)) {
			setExcelSY();
		} else if ("충주댐".equals(plantName)) {
			setExcelCJ();
		} else if ("안동댐".equals(plantName)) {
			setExcelAD();
		} else if ("합천댐".equals(plantName)) {
			setExcelHC();
		} else if ("임하댐".equals(plantName)) {
			setExcelIH();
		} else if ("남강댐".equals(plantName)) {
			setExcelNK();
		} else if ("대청댐".equals(plantName)) {
			setExcelDC();
		} else if ("용담댐".equals(plantName)) {
			setExcelYD();
		} else if ("주암댐".equals(plantName)) {
			setExcelJA();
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
	
	public int overCols(String a) {
		return cols.get("Z") + cols.get(a) + 1;
	}
	
	public void setExcelSY() {
		int j=0;
		for (int i = 0; i <= sheet.getLastRowNum(); i++) {
			if (i == 3) {
				setData(sheet, i, cols.get("A"), titleYmd, null);
			} else if (i == 6) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(2).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(3).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("I"), rows.get(j+1).get(4).toString(), null);
				}
			} else if (i == 7) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(7).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(8).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("I"), rows.get(j+1).get(11).toString(), null);
				}
			} else if (i == 8) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(12).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(13).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("I"), rows.get(j+1).get(18).toString(), null);
				}
			} else if (i == 9) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(17).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(18).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("I"), rows.get(j+1).get(25).toString(), null);
				}
			} else if (i == 10) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(22).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(23).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("I"), rows.get(j+1).get(32).toString(), null);
				}
			} else if (i == 11) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(27).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(28).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("I"), rows.get(j+1).get(39).toString(), null);
				}
			} else if (i == 12) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(32).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(33).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("I"), rows.get(j+1).get(46).toString(), null);
				}
			} else if (i == 13) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(37).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(38).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("I"), rows.get(j+1).get(53).toString(), null);
				}
			} else if (i == 14) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(42).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(43).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("I"), rows.get(j+1).get(60).toString(), null);
				}
			} else if (i == 15) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(47).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(48).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("I"), rows.get(j+1).get(67).toString(), null);
					setData(sheet, i, cols.get("K"), rows.get(j+1).get(68).toString(), null);
				}
			} else if (i == 16) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(52).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(53).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("I"), rows.get(j+1).get(74).toString(), null);
				}
			} else if (i == 17) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(57).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(58).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("I"), rows.get(j+1).get(81).toString(), null);
				}
			} else if (i == 18) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(62).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(63).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("I"), rows.get(j+1).get(88).toString(), null);
				}
			} else if (i == 19) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(67).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(68).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("I"), rows.get(j+1).get(95).toString(), null);
				}
			} else if (i == 20) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(72).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(73).toString(), null);
			} else if (i == 21) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(77).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(78).toString(), null);
			} else if (i == 22) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(82).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(83).toString(), null);
			} else if (i == 23) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(87).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(88).toString(), null);
			} else if (i == 24) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(92).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(93).toString(), null);
			} else if (i == 25) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(97).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(98).toString(), null);
			} else if (i == 26) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(102).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(103).toString(), null);
			} else if (i == 27) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(107).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(108).toString(), null);
			} else if (i == 28) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(112).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(113).toString(), null);
			} else if (i == 29) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(117).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(118).toString(), null);
			} else if (i == 30) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(122).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(123).toString(), null);
			} else {
				continue;
			}
		}
	}
	
	public void setExcelCJ() {
		int j = 0;
		for (int i = 0; i <= sheet.getLastRowNum(); i++) {
			if (i == 3) {
				setData(sheet, i, cols.get("B"), titleYmd, null);
			} else if (i == 6) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(1).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(2).toString(), null);
					setData(sheet, i, cols.get("E"), rows.get(j).get(3).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(4).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("J"), rows.get(j+1).get(4).toString(), null);
				}
			} else if (i == 7) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(7).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(8).toString(), null);
					setData(sheet, i, cols.get("E"), rows.get(j).get(9).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(10).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("J"), rows.get(j+1).get(10).toString(), null);
				}
			} else if (i == 8) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(13).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(14).toString(), null);
					setData(sheet, i, cols.get("E"), rows.get(j).get(15).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(16).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("J"), rows.get(j+1).get(16).toString(), null);
				}
			} else if (i == 9) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(19).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(20).toString(), null);
					setData(sheet, i, cols.get("E"), rows.get(j).get(21).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(22).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("J"), rows.get(j+1).get(22).toString(), null);
				}
			} else if (i == 10) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(25).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(26).toString(), null);
					setData(sheet, i, cols.get("E"), rows.get(j).get(27).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(28).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("J"), rows.get(j+1).get(28).toString(), null);
				}
			} else if (i == 11) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(31).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(32).toString(), null);
					setData(sheet, i, cols.get("E"), rows.get(j).get(33).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(34).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("J"), rows.get(j+1).get(34).toString(), null);
				}
			} else if (i == 12) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(37).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(38).toString(), null);
					setData(sheet, i, cols.get("E"), rows.get(j).get(39).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(40).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("J"), rows.get(j+1).get(40).toString(), null);
				}
			} else if (i == 13) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(43).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(44).toString(), null);
					setData(sheet, i, cols.get("E"), rows.get(j).get(45).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(46).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("J"), rows.get(j+1).get(46).toString(), null);
				}
			} else if (i == 14) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(49).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(50).toString(), null);
					setData(sheet, i, cols.get("E"), rows.get(j).get(51).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(52).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("J"), rows.get(j+1).get(52).toString(), null);
				}
			} else if (i == 15) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(55).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(56).toString(), null);
					setData(sheet, i, cols.get("E"), rows.get(j).get(57).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(58).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("J"), rows.get(j+1).get(58).toString(), null);
				}
			} else if (i == 16) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(61).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(62).toString(), null);
					setData(sheet, i, cols.get("E"), rows.get(j).get(63).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(64).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("J"), rows.get(j+1).get(64).toString(), null);
				}
			} else if (i == 17) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(67).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(68).toString(), null);
					setData(sheet, i, cols.get("E"), rows.get(j).get(69).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(70).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("J"), rows.get(j+1).get(70).toString(), null);
				}
			} else if (i == 18) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(73).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(74).toString(), null);
					setData(sheet, i, cols.get("E"), rows.get(j).get(75).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(76).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("J"), rows.get(j+1).get(76).toString(), null);
				}
			} else if (i == 19) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(79).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(80).toString(), null);
					setData(sheet, i, cols.get("E"), rows.get(j).get(81).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(82).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("J"), rows.get(j+1).get(82).toString(), null);
				}
			} else if (i == 20) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(85).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(86).toString(), null);
					setData(sheet, i, cols.get("E"), rows.get(j).get(87).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(88).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("J"), rows.get(j+1).get(88).toString(), null);
				}
			} else if (i == 21) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(91).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(92).toString(), null);
					setData(sheet, i, cols.get("E"), rows.get(j).get(93).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(94).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("J"), rows.get(j+1).get(94).toString(), null);
				}
			} else if (i == 22) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(97).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(98).toString(), null);
					setData(sheet, i, cols.get("E"), rows.get(j).get(99).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(100).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("J"), rows.get(j+1).get(100).toString(), null);
				}
			} else if (i == 23) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(103).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(104).toString(), null);
				setData(sheet, i, cols.get("E"), rows.get(j).get(105).toString(), null);
				setData(sheet, i, cols.get("F"), rows.get(j).get(106).toString(), null);
			} else if (i == 24) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(109).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(110).toString(), null);
				setData(sheet, i, cols.get("E"), rows.get(j).get(111).toString(), null);
				setData(sheet, i, cols.get("F"), rows.get(j).get(112).toString(), null);
			} else if (i == 25) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(115).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(116).toString(), null);
				setData(sheet, i, cols.get("E"), rows.get(j).get(117).toString(), null);
				setData(sheet, i, cols.get("F"), rows.get(j).get(118).toString(), null);
			} else if (i == 26) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(121).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(122).toString(), null);
				setData(sheet, i, cols.get("E"), rows.get(j).get(123).toString(), null);
				setData(sheet, i, cols.get("F"), rows.get(j).get(124).toString(), null);
			} else if (i == 27) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(127).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(128).toString(), null);
				setData(sheet, i, cols.get("E"), rows.get(j).get(129).toString(), null);
				setData(sheet, i, cols.get("F"), rows.get(j).get(130).toString(), null);
			} else if (i == 28) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(133).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(134).toString(), null);
				setData(sheet, i, cols.get("E"), rows.get(j).get(135).toString(), null);
				setData(sheet, i, cols.get("F"), rows.get(j).get(136).toString(), null);
			} else if (i == 29) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(139).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(140).toString(), null);
				setData(sheet, i, cols.get("E"), rows.get(j).get(141).toString(), null);
				setData(sheet, i, cols.get("F"), rows.get(j).get(142).toString(), null);
			} else if (i == 30) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(145).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(146).toString(), null);
				setData(sheet, i, cols.get("E"), rows.get(j).get(147).toString(), null);
				setData(sheet, i, cols.get("F"), rows.get(j).get(148).toString(), null);
			} else {
				continue;
			}
		}
	}

	public void setExcelAD() {
		int j = 0;
		for (int i = 0; i <= sheet.getLastRowNum(); i++) {
			if (i == 3) {
				setData(sheet, i, cols.get("A"), titleYmd, null);
			} else if (i == 6) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(2).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("E"), rows.get(j+1).get(3).toString(), null);
				}
			} else if (i == 7) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(6).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("E"), rows.get(j+1).get(8).toString(), null);
				}
			} else if (i == 8) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(10).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("E"), rows.get(j+1).get(13).toString(), null);
				}
			} else if (i == 9) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(14).toString(), null);
			} else if (i == 10) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(18).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("E"), rows.get(j+1).get(18).toString(), null);
				}
			} else if (i == 11) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(22).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("E"), rows.get(j+1).get(23).toString(), null);
				}
			} else if (i == 12) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(26).toString(), null);
			} else if (i == 13) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(30).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("E"), rows.get(j+1).get(28).toString(), null);
				}
			} else if (i == 14) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(34).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("E"), rows.get(j+1).get(33).toString(), null);
				}
			} else if (i == 15) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(38).toString(), null);
			} else if (i == 16) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(42).toString(), null);
			} else if (i == 17) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(46).toString(), null);
			} else if (i == 18) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(50).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("E"), rows.get(j+1).get(38).toString(), null);
				}
			} else if (i == 19) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(54).toString(), null);
			} else if (i == 20) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(58).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("E"), rows.get(j+1).get(43).toString(), null);
				}
			} else if (i == 21) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(62).toString(), null);
			} else if (i == 22) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(66).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("E"), rows.get(j+1).get(48).toString(), null);
				}
			} else if (i == 23) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(70).toString(), null);
			} else if (i == 24) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(74).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("F"), rows.get(j+1).get(53).toString(), null);
				}
			} else if (i == 25) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(78).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("F"), rows.get(j+1).get(58).toString(), null);
				}
			} else if (i == 26) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(82).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("F"), rows.get(j+1).get(63).toString(), null);
				}
			} else if (i == 27) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(86).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("F"), rows.get(j+1).get(68).toString(), null);
				}
			} else if (i == 28) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(90).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("F"), rows.get(j+1).get(73).toString(), null);
				}
			} else if (i == 29) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(94).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("F"), rows.get(j+1).get(78).toString(), null);
				}
			} else if (i == 30) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(98).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("F"), rows.get(j+1).get(83).toString(), null);
				}
			} else if (i == 31) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(102).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("F"), rows.get(j+1).get(88).toString(), null);
				}
			} else if (i == 32) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(106).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("F"), rows.get(j+1).get(93).toString(), null);
				}
			} else {
				continue;
			}
		}
	}

	public void setExcelHC() {
		int j = 0;
		for (int i = 0; i <= sheet.getLastRowNum(); i++) {
			if (i == 2) {
				setData(sheet, i, cols.get("B"), titleYmd, null);
			} else if (i == 4) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(2).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(3).toString(), null);
					setData(sheet, i, cols.get("E"), rows.get(j).get(4).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("H"), rows.get(j+1).get(3).toString(), null);
				}
			} else if (i == 5) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(8).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(9).toString(), null);
					setData(sheet, i, cols.get("E"), rows.get(j).get(10).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("H"), rows.get(j+1).get(9).toString(), null);
				}
			} else if (i == 6) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(14).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(15).toString(), null);
					setData(sheet, i, cols.get("E"), rows.get(j).get(16).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("H"), rows.get(j+1).get(15).toString(), null);
				}
			} else if (i == 7) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(20).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(21).toString(), null);
					setData(sheet, i, cols.get("E"), rows.get(j).get(22).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("H"), rows.get(j+1).get(21).toString(), null);
				}
			} else if (i == 8) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(26).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(27).toString(), null);
					setData(sheet, i, cols.get("E"), rows.get(j).get(28).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("H"), rows.get(j+1).get(27).toString(), null);
				}
			} else if (i == 9) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(32).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(33).toString(), null);
					setData(sheet, i, cols.get("E"), rows.get(j).get(34).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("H"), rows.get(j+1).get(33).toString(), null);
				}
			} else if (i == 10) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(38).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(39).toString(), null);
					setData(sheet, i, cols.get("E"), rows.get(j).get(40).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("H"), rows.get(j+1).get(39).toString(), null);
				}
			} else if (i == 11) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(44).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(45).toString(), null);
					setData(sheet, i, cols.get("E"), rows.get(j).get(46).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("H"), rows.get(j+1).get(45).toString(), null);
				}
			} else if (i == 12) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(50).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(51).toString(), null);
					setData(sheet, i, cols.get("E"), rows.get(j).get(52).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("H"), rows.get(j+1).get(51).toString(), null);
				}
			} else if (i == 13) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(56).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(57).toString(), null);
					setData(sheet, i, cols.get("E"), rows.get(j).get(58).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("H"), rows.get(j+1).get(57).toString(), null);
				}
			} else if (i == 14) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(62).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(63).toString(), null);
					setData(sheet, i, cols.get("E"), rows.get(j).get(64).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("H"), rows.get(j+1).get(63).toString(), null);
				}
			} else if (i == 15) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(68).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(69).toString(), null);
					setData(sheet, i, cols.get("E"), rows.get(j).get(70).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("H"), rows.get(j+1).get(69).toString(), null);
				}
			} else if (i == 16) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(74).toString(), null);
					setData(sheet, i, cols.get("D"), rows.get(j).get(75).toString(), null);
					setData(sheet, i, cols.get("E"), rows.get(j).get(76).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("H"), rows.get(j+1).get(75).toString(), null);
				}
			} else if (i == 17) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(80).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(81).toString(), null);
				setData(sheet, i, cols.get("E"), rows.get(j).get(82).toString(), null);
			} else if (i == 18) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(86).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(87).toString(), null);
				setData(sheet, i, cols.get("E"), rows.get(j).get(88).toString(), null);
			} else if (i == 19) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(92).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(93).toString(), null);
				setData(sheet, i, cols.get("E"), rows.get(j).get(94).toString(), null);
			} else if (i == 20) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(98).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(99).toString(), null);
				setData(sheet, i, cols.get("E"), rows.get(j).get(100).toString(), null);
			} else if (i == 21) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(104).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(105).toString(), null);
				setData(sheet, i, cols.get("E"), rows.get(j).get(106).toString(), null);
			} else if (i == 22) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(110).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(111).toString(), null);
				setData(sheet, i, cols.get("E"), rows.get(j).get(112).toString(), null);
			} else if (i == 23) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(116).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(117).toString(), null);
				setData(sheet, i, cols.get("E"), rows.get(j).get(118).toString(), null);
			} else if (i == 24) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(122).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(123).toString(), null);
				setData(sheet, i, cols.get("E"), rows.get(j).get(124).toString(), null);
			} else if (i == 25) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(128).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(129).toString(), null);
				setData(sheet, i, cols.get("E"), rows.get(j).get(130).toString(), null);
			} else if (i == 26) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(134).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(135).toString(), null);
				setData(sheet, i, cols.get("E"), rows.get(j).get(136).toString(), null);
			} else if (i == 27) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(140).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(141).toString(), null);
				setData(sheet, i, cols.get("E"), rows.get(j).get(142).toString(), null);
			} else if (i == 28) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(146).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(147).toString(), null);
				setData(sheet, i, cols.get("E"), rows.get(j).get(148).toString(), null);
			} else {
				continue;
			}
		}
	}

	public void setExcelIH() {
		int j = 0;
		for (int i = 0; i <= sheet.getLastRowNum(); i++) {
			if (i == 3) {
				setData(sheet, i, cols.get("A"), titleYmd, null);
			} else if (i == 6) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(2).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("F"), rows.get(j+1).get(6).toString(), null);
				}
			} else if (i == 7) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(6).toString(), null);
			} else if (i == 8) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(10).toString(), null);
			} else if (i == 9) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(14).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("F"), rows.get(j+1).get(14).toString(), null);
				}
			} else if (i == 10) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(18).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("F"), rows.get(j+1).get(18).toString(), null);
				}
			} else if (i == 11) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(22).toString(), null);
			} else if (i == 12) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(26).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("F"), rows.get(j+1).get(22).toString(), null);
				}
			} else if (i == 13) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(30).toString(), null);
			} else if (i == 14) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(34).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("F"), rows.get(j+1).get(26).toString(), null);
				}
			} else if (i == 15) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(38).toString(), null);
			} else if (i == 16) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(42).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("F"), rows.get(j+1).get(30).toString(), null);
				}
			} else if (i == 17) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(46).toString(), null);
			} else if (i == 18) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(50).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("F"), rows.get(j+1).get(34).toString(), null);
				}
			} else if (i == 19) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(54).toString(), null);
			} else if (i == 20) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(58).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("F"), rows.get(j+1).get(38).toString(), null);
				}
			} else if (i == 21) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(62).toString(), null);
			} else if (i == 22) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(66).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("F"), rows.get(j+1).get(42).toString(), null);
				}
			} else if (i == 23) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(70).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("F"), rows.get(j+1).get(46).toString(), null);
				}
			} else if (i == 24) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(74).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("F"), rows.get(j+1).get(50).toString(), null);
				}
			} else if (i == 25) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(78).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("F"), rows.get(j+1).get(54).toString(), null);
				}
			} else if (i == 26) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(82).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("F"), rows.get(j+1).get(58).toString(), null);
				}
			} else if (i == 27) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(86).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("F"), rows.get(j+1).get(62).toString(), null);
				}
			} else if (i == 28) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(90).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("F"), rows.get(j+1).get(66).toString(), null);
				}
			} else if (i == 29) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(94).toString(), null);
			} else if (i == 30) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(98).toString(), null);
			} else if (i == 31) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(102).toString(), null);
			} else if (i == 32) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(106).toString(), null);
			} else {
				continue;
			}
		}
	}

	public void setExcelNK() {
		int j = 0;
		for (int i = 0; i <= sheet.getLastRowNum(); i++) {
			if (i == 3) {
				setData(sheet, i, cols.get("A"), titleYmd, null);
			}
			//2,6,10,14
			if (i >= 6 && i < 31) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get((i-6) * 4 + 2).toString(), null);
			}
		}
	}

	public void setExcelDC() {
		int j = 0;
		for (int i = 0; i <= sheet.getLastRowNum(); i++) {
			if (i == 3) {
				setData(sheet, i, cols.get("A"), titleYmd, null);
			}
			if (i >= 6 && i < 33) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get((i-6) * 4 + 2).toString(), null);
				}
			}
			if (i == 6) {
				if(rows.get(j+1).size() == 0) continue;
				setData(sheet, i, cols.get("E"), rows.get(j+1).get(4).toString(), null);
			} else if (i == 7) {
				if(rows.get(j+1).size() == 0) continue;
				setData(sheet, i, cols.get("E"), rows.get(j+1).get(7).toString(), null);
			} else if (i == 8) {
				if(rows.get(j+1).size() == 0) continue;
				setData(sheet, i, cols.get("E"), rows.get(j+1).get(10).toString(), null);
			} else if (i == 11) {
				if(rows.get(j+1).size() == 0) continue;
				setData(sheet, i, cols.get("E"), rows.get(j+1).get(16).toString(), null);
			} else if (i == 12) {
				if(rows.get(j+1).size() == 0) continue;
				setData(sheet, i, cols.get("E"), rows.get(j+1).get(19).toString(), null);
			} else if (i == 13) {
				if(rows.get(j+1).size() == 0) continue;
				setData(sheet, i, cols.get("E"), rows.get(j+1).get(22).toString(), null);
			} else if (i == 15) {
				if(rows.get(j+1).size() == 0) continue;
				setData(sheet, i, cols.get("E"), rows.get(j+1).get(25).toString(), null);
			} else if (i == 17) {
				if(rows.get(j+1).size() == 0) continue;
				setData(sheet, i, cols.get("E"), rows.get(j+1).get(28).toString(), null);
			} else if (i == 19) {
				if(rows.get(j+1).size() == 0) continue;
				setData(sheet, i, cols.get("E"), rows.get(j+1).get(31).toString(), null);
			} else if (i == 21) {
				if(rows.get(j+1).size() == 0) continue;
				setData(sheet, i, cols.get("E"), rows.get(j+1).get(34).toString(), null);
			} else if (i == 23) {
				if(rows.get(j+1).size() == 0) continue;
				setData(sheet, i, cols.get("E"), rows.get(j+1).get(37).toString(), null);
			} else {
				continue;
			}
		}
	}

	public void setExcelYD() {
		int j = 0;
		for (int i = 0; i <= sheet.getLastRowNum(); i++) {
			if (i == 3) {
				setData(sheet, i, cols.get("A"), titleYmd, null);
			}
			//2,7,12,17
			if (i >= 6 && i < 31) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get((i-6) * 5 + 2).toString(), null);
				setData(sheet, i, cols.get("C"), rows.get(j).get((i-6) * 5 + 3).toString(), null);
			}
		}
	}

	public void setExcelJA() {
		int j = 0;
		for (int i = 0; i <= sheet.getLastRowNum(); i++) {
			if (i == 3) {
				setData(sheet, i, cols.get("B"), titleYmd, null);
			}
			j = 0;
			//2,6,10,14
			if (i >= 5 && i < 30) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get((i-5) * 4 + 2).toString(), null);
				}
				//3,9,15,21
				j = 1;
				if (i < 18) {
					if(rows.get(j).size() != 0) {
						setData(sheet, i, cols.get("F"), rows.get(j).get((i-5) * 6 + 3).toString(), null);
						if (i == 14) {
							setData(sheet, i, cols.get("G"), rows.get(j).get(58).toString(), null);
						}
					}
				}
			}
		}
	}

}