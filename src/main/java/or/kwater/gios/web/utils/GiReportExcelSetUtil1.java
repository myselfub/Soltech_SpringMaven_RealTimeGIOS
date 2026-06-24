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
public class GiReportExcelSetUtil1 {
	 private static final Map<String, Integer> cols = new HashMap<String, Integer>();
	 private static final Map<Integer, List> rows = new HashMap<>();
	 private static XSSFSheet sheet;
	 private static String ymd;
	 private static String titleYmd;
	 private static String tableYmd;

	//발전속보
	public void setSheet(XSSFSheet sh, ArrayList<List<Map<String, String>>> tableData, String plantName, String ymd) throws Exception {
		sheet = sh;
		String[] sYmd = ymd.split("-");
		this.ymd = ymd;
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
		//9개댐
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
		} else {
			setExcelBo(plantName);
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
			if (i == 1) {
				setData(sheet, i, cols.get("A"), titleYmd, null);
			} else if (i == 3) {
				setData(sheet, i, cols.get("A"), "  1. 현재사항 (" + titleYmd + " 07:00)", null);
			} else if (i == 6) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("A"), rows.get(j).get(0).toString(), null);
				setData(sheet, i, cols.get("K"), rows.get(j).get(1).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(4).toString(), null);
				setData(sheet, i, cols.get("X"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("E"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("H"), rows.get(j).get(7).toString(), null);
			} else if (i == 10) {
				j++; //1
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(4).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("S"), rows.get(j).get(7).toString(), null);
				setData(sheet, i, cols.get("W"), rows.get(j).get(8).toString(), null);
			} else if (i == 11) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(12).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(13).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(14).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(15).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(16).toString(), null);
				setData(sheet, i, cols.get("S"), rows.get(j).get(17).toString(), null);
				setData(sheet, i, cols.get("W"), rows.get(j).get(18).toString(), null);
			} else if (i == 16) {
				j++; //2
				if(rows.get(2).size() == 0) continue;
				setData(sheet, i, cols.get("A"), rows.get(j).get(0).toString(), null);
				setData(sheet, i, cols.get("E"), rows.get(j).get(1).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("L"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(4).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("X"), rows.get(j).get(7).toString(), null);
			} else if (i == 17) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("G"), rows.get(j).get(11).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(14).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(16).toString(), null);
			} else if (i == 22) {
				j++; //3
				if(rows.get(3).size() == 0) continue;
				setData(sheet, i, cols.get("A"), rows.get(j).get(0).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(1).toString(), null);
				setData(sheet, i, cols.get("W"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(4).toString(), null);
				setData(sheet, i, cols.get("N"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("T"), rows.get(j).get(7).toString(), null);
			} else if (i == 26) {
				j++;// 4
				if(rows.get(4).size() != 0) {
					setData(sheet, i, cols.get("A"), rows.get(4).get(0).toString(), null);
					setData(sheet, i, cols.get("H"), rows.get(4).get(1).toString(), null);
				}
				if(rows.get(5).size() != 0) {
					setData(sheet, i, cols.get("O"), rows.get(5).get(0).toString(), null);
					setData(sheet, i, cols.get("V"), rows.get(5).get(1).toString(), null);
				}
			} else if (i == 27) {
				if(rows.get(4).size() != 0) {
					setData(sheet, i, cols.get("A"), rows.get(4).get(3).toString(), null);
					setData(sheet, i, cols.get("H"), rows.get(4).get(4).toString(), null);
				}
				if(rows.get(5).size() != 0) {
					setData(sheet, i, cols.get("O"), rows.get(5).get(3).toString(), null);
					setData(sheet, i, cols.get("V"), rows.get(5).get(4).toString(), null);
				}
			} else if (i == 28) {
				if(rows.get(4).size() != 0) {
					setData(sheet, i, cols.get("A"), rows.get(4).get(6).toString(), null);
					setData(sheet, i, cols.get("H"), rows.get(4).get(7).toString(), null);
				}
				if(rows.get(5).size() != 0) {
					setData(sheet, i, cols.get("O"), rows.get(5).get(6).toString(), null);
					setData(sheet, i, cols.get("V"), rows.get(5).get(7).toString(), null);
				}
			} else if (i == 29) {
				if(rows.get(4).size() != 0) {
					setData(sheet, i, cols.get("A"), rows.get(4).get(9).toString(), null);
					setData(sheet, i, cols.get("H"), rows.get(4).get(10).toString(), null);
				}
				if(rows.get(5).size() != 0) {
					setData(sheet, i, cols.get("O"), rows.get(5).get(9).toString(), null);
					setData(sheet, i, cols.get("V"), rows.get(5).get(10).toString(), null);
				}
			} else if (i == 30) {
				if(rows.get(4).size() != 0) {
					setData(sheet, i, cols.get("A"), rows.get(4).get(12).toString(), null);
					setData(sheet, i, cols.get("H"), rows.get(4).get(13).toString(), null);
				}
				if(rows.get(5).size() != 0) {
					setData(sheet, i, cols.get("O"), rows.get(5).get(12).toString(), null);
					setData(sheet, i, cols.get("V"), rows.get(5).get(13).toString(), null);
				}
			} else if (i == 31) {
				if(rows.get(4).size() != 0) {
					setData(sheet, i, cols.get("A"), rows.get(4).get(15).toString(), null);
					setData(sheet, i, cols.get("H"), rows.get(4).get(16).toString(), null);
				}
				if(rows.get(5).size() != 0) {
					setData(sheet, i, cols.get("O"), rows.get(5).get(15).toString(), null);
					setData(sheet, i, cols.get("V"), rows.get(5).get(16).toString(), null);
				}
			} else if (i == 32) {
				if(rows.get(4).size() != 0) {
					setData(sheet, i, cols.get("A"), rows.get(4).get(18).toString(), null);
					setData(sheet, i, cols.get("H"), rows.get(4).get(19).toString(), null);
				}
				if(rows.get(5).size() != 0) {
					setData(sheet, i, cols.get("O"), rows.get(5).get(18).toString(), null);
					setData(sheet, i, cols.get("V"), rows.get(5).get(19).toString(), null);
				}
			} else if (i == 33) {
				if(rows.get(4).size() != 0) {
					setData(sheet, i, cols.get("A"), rows.get(4).get(21).toString(), null);
					setData(sheet, i, cols.get("H"), rows.get(4).get(22).toString(), null);
				}
				if(rows.get(5).size() != 0) {
					setData(sheet, i, cols.get("O"), rows.get(5).get(21).toString(), null);
					setData(sheet, i, cols.get("V"), rows.get(5).get(22).toString(), null);
				}
			} else if (i == 34) {
				if(rows.get(4).size() != 0) {
					setData(sheet, i, cols.get("A"), rows.get(4).get(24).toString(), null);
					setData(sheet, i, cols.get("H"), rows.get(4).get(25).toString(), null);
				}
				if(rows.get(5).size() != 0) {
					setData(sheet, i, cols.get("O"), rows.get(5).get(24).toString(), null);
					setData(sheet, i, cols.get("V"), rows.get(5).get(25).toString(), null);
				}
			} else if (i == 35) {
				if(rows.get(4).size() != 0) {
					setData(sheet, i, cols.get("A"), rows.get(4).get(27).toString(), null);
					setData(sheet, i, cols.get("H"), rows.get(4).get(28).toString(), null);
				}
				if(rows.get(5).size() != 0) {
					setData(sheet, i, cols.get("O"), rows.get(5).get(27).toString(), null);
					setData(sheet, i, cols.get("V"), rows.get(5).get(28).toString(), null);
				}
			} else if (i == 36) {
				j+=2; //6
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("A"), rows.get(j).get(0).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(1).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("W"), rows.get(j).get(7).toString(), null);
			} else if (i == 37) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("H"), rows.get(j).get(11).toString(), null);
				setData(sheet, i, cols.get("W"), rows.get(j).get(16).toString(), null);
			} else if (i == 42) {
				j++; //7
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("D"), rows.get(j).get(1).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("S"), rows.get(j).get(4).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(6).toString(), null);
			} else if (i == 43) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("D"), rows.get(j).get(9).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(10).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(11).toString(), null);
				setData(sheet, i, cols.get("S"), rows.get(j).get(12).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(13).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(14).toString(), null);
			} else if (i == 44) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("D"), rows.get(j).get(17).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(18).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(19).toString(), null);
				setData(sheet, i, cols.get("S"), rows.get(j).get(20).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(21).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(22).toString(), null);
			} else if (i == 45) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("D"), rows.get(j).get(25).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(26).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(27).toString(), null);
				setData(sheet, i, cols.get("S"), rows.get(j).get(28).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(29).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(30).toString(), null);
			} else if (i == 46) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("D"), rows.get(j).get(33).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(34).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(35).toString(), null);
				setData(sheet, i, cols.get("S"), rows.get(j).get(36).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(37).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(38).toString(), null);
			} else if (i == 47) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("D"), rows.get(j).get(41).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(42).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(43).toString(), null);
				setData(sheet, i, cols.get("S"), rows.get(j).get(44).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(45).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(46).toString(), null);
			} else if (i == 48) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("D"), rows.get(j).get(49).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(50).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(51).toString(), null);
				setData(sheet, i, cols.get("S"), rows.get(j).get(52).toString(), null);
			} else if (i == 49) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("D"), rows.get(j).get(57).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(58).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(59).toString(), null);
				setData(sheet, i, cols.get("S"), rows.get(j).get(60).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(61).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(62).toString(), null);
			} else {
				continue;
			}
		}
	}
	
	public void setExcelCJ() {
		int j = 0;
		for (int i = 0; i <= sheet.getLastRowNum(); i++) {
			if (i == 1) {
				setData(sheet, i, cols.get("A"), titleYmd, null);
			} else if (i == 3) {
				setData(sheet, i, cols.get("A"), "  1.  현재사항 ("+ titleYmd + " 07:00)", null);
			} else if (i == 5) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("D"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(4).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(7).toString(), null);
				setData(sheet, i, cols.get("T"), rows.get(j).get(8).toString(), null);
				setData(sheet, i, cols.get("W"), rows.get(j).get(9).toString(), null);
				setData(sheet, i, cols.get("Y"), rows.get(j).get(10).toString(), null);
			} else if (i == 6) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("D"), rows.get(j).get(14).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(15).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(16).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(17).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(18).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(19).toString(), null);
				setData(sheet, i, cols.get("T"), rows.get(j).get(20).toString(), null);
				setData(sheet, i, cols.get("W"), rows.get(j).get(21).toString(), null);
				setData(sheet, i, cols.get("Y"), rows.get(j).get(22).toString(), null);
			} else if (i == 7) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("D"), rows.get(j).get(26).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(27).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(28).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(29).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(30).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(31).toString(), null);
				setData(sheet, i, cols.get("T"), rows.get(j).get(32).toString(), null);
				setData(sheet, i, cols.get("W"), rows.get(j).get(33).toString(), null);
				setData(sheet, i, cols.get("Y"), rows.get(j).get(34).toString(), null);
			} else if (i == 8) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("D"), rows.get(j).get(38).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(39).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(40).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(41).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(42).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(43).toString(), null);
				setData(sheet, i, cols.get("T"), rows.get(j).get(44).toString(), null);
				setData(sheet, i, cols.get("W"), rows.get(j).get(45).toString(), null);
				setData(sheet, i, cols.get("Y"), rows.get(j).get(46).toString(), null);
			} else if (i == 11) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("F"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(4).toString(), null);
				setData(sheet, i, cols.get("L"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(7).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(8).toString(), null);
				setData(sheet, i, cols.get("X"), rows.get(j).get(9).toString(), null);
			} else if (i == 12) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("F"), rows.get(j).get(14).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(15).toString(), null);
				setData(sheet, i, cols.get("L"), rows.get(j).get(16).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(17).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(18).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(19).toString(), null);
				setData(sheet, i, cols.get("X"), rows.get(j).get(20).toString(), null);
			} else if (i == 13) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("F"), rows.get(j).get(25).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(26).toString(), null);
				setData(sheet, i, cols.get("L"), rows.get(j).get(27).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(28).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(29).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(30).toString(), null);
				setData(sheet, i, cols.get("X"), rows.get(j).get(31).toString(), null);
			} else if (i == 14) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("F"), rows.get(j).get(36).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(37).toString(), null);
				setData(sheet, i, cols.get("L"), rows.get(j).get(38).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(39).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(40).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(41).toString(), null);
				setData(sheet, i, cols.get("X"), rows.get(j).get(42).toString(), null);
			} else if (i == 15) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("F"), rows.get(j).get(47).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(48).toString(), null);
				setData(sheet, i, cols.get("L"), rows.get(j).get(49).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(50).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(51).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(52).toString(), null);
				setData(sheet, i, cols.get("X"), rows.get(j).get(53).toString(), null);
			} else if (i == 16) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("F"), rows.get(j).get(58).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(59).toString(), null);
				setData(sheet, i, cols.get("L"), rows.get(j).get(60).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(61).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(62).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(63).toString(), null);
				setData(sheet, i, cols.get("X"), rows.get(j).get(64).toString(), null);
			} else if (i == 17) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("F"), rows.get(j).get(69).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(70).toString(), null);
				setData(sheet, i, cols.get("L"), rows.get(j).get(71).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(72).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(73).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(74).toString(), null);
				setData(sheet, i, cols.get("X"), rows.get(j).get(75).toString(), null);
			} else if (i == 18) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("F"), rows.get(j).get(80).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(81).toString(), null);
				setData(sheet, i, cols.get("L"), rows.get(j).get(82).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(83).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(84).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(85).toString(), null);
				setData(sheet, i, cols.get("X"), rows.get(j).get(86).toString(), null);
			} else if (i == 19) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("F"), rows.get(j).get(91).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(92).toString(), null);
				setData(sheet, i, cols.get("L"), rows.get(j).get(93).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(94).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(95).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(96).toString(), null);
				setData(sheet, i, cols.get("X"), rows.get(j).get(97).toString(), null);
			} else if (i == 20) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("F"), rows.get(j).get(102).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(103).toString(), null);
				setData(sheet, i, cols.get("L"), rows.get(j).get(104).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(105).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(106).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(107).toString(), null);
				setData(sheet, i, cols.get("X"), rows.get(j).get(108).toString(), null);
			} else if (i == 24) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("D"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(4).toString(), null);
				setData(sheet, i, cols.get("K"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(7).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(8).toString(), null);
				setData(sheet, i, cols.get("S"), rows.get(j).get(9).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(10).toString(), null);
				setData(sheet, i, cols.get("W"), rows.get(j).get(11).toString(), null);
				setData(sheet, i, cols.get("Y"), rows.get(j).get(12).toString(), null);
			} else if (i == 25) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("D"), rows.get(j).get(16).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(17).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(18).toString(), null);
				setData(sheet, i, cols.get("K"), rows.get(j).get(19).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(20).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(21).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(22).toString(), null);
				setData(sheet, i, cols.get("S"), rows.get(j).get(23).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(24).toString(), null);
				setData(sheet, i, cols.get("W"), rows.get(j).get(25).toString(), null);
				setData(sheet, i, cols.get("Y"), rows.get(j).get(26).toString(), null);
			} else if (i == 26) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("D"), rows.get(j).get(30).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(31).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(32).toString(), null);
				setData(sheet, i, cols.get("K"), rows.get(j).get(33).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(34).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(35).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(36).toString(), null);
				setData(sheet, i, cols.get("S"), rows.get(j).get(37).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(38).toString(), null);
				setData(sheet, i, cols.get("W"), rows.get(j).get(39).toString(), null);
				setData(sheet, i, cols.get("Y"), rows.get(j).get(40).toString(), null);
			} else if (i == 27) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("D"), rows.get(j).get(44).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(45).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(46).toString(), null);
				setData(sheet, i, cols.get("K"), rows.get(j).get(47).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(48).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(49).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(50).toString(), null);
				setData(sheet, i, cols.get("S"), rows.get(j).get(51).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(52).toString(), null);
				setData(sheet, i, cols.get("W"), rows.get(j).get(53).toString(), null);
				setData(sheet, i, cols.get("Y"), rows.get(j).get(54).toString(), null);
			} else if (i == 29) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("G"), rows.get(j).get(2).toString(), null);
			} else if (i == 30) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("G"), rows.get(j).get(9).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(12).toString(), null);
			} else if (i == 31) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("G"), rows.get(j).get(16).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(19).toString(), null);
			} else if (i == 32) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("G"), rows.get(j).get(23).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(26).toString(), null);
			} else if (i == 33) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("G"), rows.get(j).get(30).toString(), null);
			} else if (i == 34) {
				if (rows.get(j).size() == 0) continue;
				//비고
			} else if (i == 37) {
				j++;
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(2).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(3).toString(), null);
					setData(sheet, i, cols.get("J"), rows.get(j).get(4).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(5).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("S"), rows.get(j+1).get(2).toString(), null);
					setData(sheet, i, cols.get("W"), rows.get(j+1).get(3).toString(), null);
				}
			} else if (i == 38) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(9).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(10).toString(), null);
					setData(sheet, i, cols.get("J"), rows.get(j).get(11).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(12).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("S"), rows.get(j+1).get(7).toString(), null);
					setData(sheet, i, cols.get("W"), rows.get(j+1).get(8).toString(), null);
				}
			} else if (i == 39) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(16).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(17).toString(), null);
					setData(sheet, i, cols.get("J"), rows.get(j).get(18).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(19).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("S"), rows.get(j+1).get(12).toString(), null);
					setData(sheet, i, cols.get("W"), rows.get(j+1).get(13).toString(), null);
				}
			} else if (i == 40) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(23).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(24).toString(), null);
					setData(sheet, i, cols.get("J"), rows.get(j).get(25).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(26).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("S"), rows.get(j+1).get(17).toString(), null);
					setData(sheet, i, cols.get("W"), rows.get(j+1).get(18).toString(), null);
				}
			} else if (i == 41) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(30).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(31).toString(), null);
					setData(sheet, i, cols.get("J"), rows.get(j).get(32).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(33).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("S"), rows.get(j+1).get(22).toString(), null);
					setData(sheet, i, cols.get("W"), rows.get(j+1).get(23).toString(), null);
				}
			} else if (i == 42) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(37).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(38).toString(), null);
					setData(sheet, i, cols.get("J"), rows.get(j).get(39).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(40).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("S"), rows.get(j+1).get(27).toString(), null);
					setData(sheet, i, cols.get("W"), rows.get(j+1).get(28).toString(), null);
				}
			} else if (i == 43) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(44).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(45).toString(), null);
					setData(sheet, i, cols.get("J"), rows.get(j).get(46).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(47).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("S"), rows.get(j+1).get(32).toString(), null);
					setData(sheet, i, cols.get("W"), rows.get(j+1).get(33).toString(), null);
				}
			} else if (i == 44) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(51).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(52).toString(), null);
					setData(sheet, i, cols.get("J"), rows.get(j).get(53).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(54).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("S"), rows.get(j+1).get(37).toString(), null);
					setData(sheet, i, cols.get("W"), rows.get(j+1).get(38).toString(), null);
				}
			} else if (i == 45) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(58).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(59).toString(), null);
					setData(sheet, i, cols.get("J"), rows.get(j).get(60).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(61).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("S"), rows.get(j+1).get(42).toString(), null);
					setData(sheet, i, cols.get("W"), rows.get(j+1).get(43).toString(), null);
				}
			} else if (i == 46) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(65).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(66).toString(), null);
					setData(sheet, i, cols.get("J"), rows.get(j).get(67).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(68).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("S"), rows.get(j+1).get(47).toString(), null);
					setData(sheet, i, cols.get("W"), rows.get(j+1).get(48).toString(), null);
				}
			} else if (i == 47) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(72).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(73).toString(), null);
					setData(sheet, i, cols.get("J"), rows.get(j).get(74).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(75).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("S"), rows.get(j+1).get(52).toString(), null);
					setData(sheet, i, cols.get("W"), rows.get(j+1).get(53).toString(), null);
				}
			} else if (i == 48) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(79).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(80).toString(), null);
					setData(sheet, i, cols.get("J"), rows.get(j).get(81).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(82).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("S"), rows.get(j+1).get(57).toString(), null);
					setData(sheet, i, cols.get("W"), rows.get(j+1).get(58).toString(), null);
				}
			} else if (i == 49) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("H"), rows.get(j).get(86).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("S"), rows.get(j+1).get(62).toString(), null);
				}
			} else if (i == 51) {
				j+=3;
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(2).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(3).toString(), null);
					setData(sheet, i, cols.get("J"), rows.get(j).get(4).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(5).toString(), null);
				}
				if(rows.get(j-1).size() != 0) {
					setData(sheet, i, cols.get("S"), rows.get(j-1).get(2).toString(), null);
				}
				
			} else if (i == 52) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(9).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(10).toString(), null);
					setData(sheet, i, cols.get("J"), rows.get(j).get(11).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(12).toString(), null);
				}
				if(rows.get(j-1).size() != 0) {
					setData(sheet, i, cols.get("S"), rows.get(j-1).get(7).toString(), null);
				}
			} else if (i == 53) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(16).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(17).toString(), null);
					setData(sheet, i, cols.get("J"), rows.get(j).get(18).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(19).toString(), null);
				}
				if(rows.get(j-1).size() != 0) {
					setData(sheet, i, cols.get("S"), rows.get(j-1).get(12).toString(), null);
				}
			} else if (i == 54) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(23).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(24).toString(), null);
					setData(sheet, i, cols.get("J"), rows.get(j).get(25).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(26).toString(), null);
				}
				if(rows.get(j-1).size() != 0) {
					setData(sheet, i, cols.get("S"), rows.get(j-1).get(17).toString(), null);
				}
			} else if (i == 55) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(30).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(31).toString(), null);
					setData(sheet, i, cols.get("J"), rows.get(j).get(32).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(33).toString(), null);
				}
				if(rows.get(j-1).size() != 0) {
					setData(sheet, i, cols.get("S"), rows.get(j-1).get(22).toString(), null);
				}
			} else if (i == 56) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(37).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(38).toString(), null);
					setData(sheet, i, cols.get("J"), rows.get(j).get(39).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(40).toString(), null);
				}
				if(rows.get(j-1).size() != 0) {
					setData(sheet, i, cols.get("S"), rows.get(j-1).get(27).toString(), null);
				}
			} else if (i == 57) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(44).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(45).toString(), null);
					setData(sheet, i, cols.get("J"), rows.get(j).get(46).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(47).toString(), null);
				}
				if(rows.get(j-1).size() != 0) {
					setData(sheet, i, cols.get("S"), rows.get(j-1).get(32).toString(), null);
				}
			} else if (i == 58) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(51).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(52).toString(), null);
					setData(sheet, i, cols.get("J"), rows.get(j).get(53).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(54).toString(), null);
				}
				if(rows.get(j-1).size() != 0) {
					setData(sheet, i, cols.get("S"), rows.get(j-1).get(37).toString(), null);
				}
			} else if (i == 59) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(58).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(59).toString(), null);
					setData(sheet, i, cols.get("J"), rows.get(j).get(60).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(61).toString(), null);
				}
				if(rows.get(j-1).size() != 0) {
					setData(sheet, i, cols.get("S"), rows.get(j-1).get(42).toString(), null);
				}
			} else if (i == 60) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(65).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(66).toString(), null);
					setData(sheet, i, cols.get("J"), rows.get(j).get(67).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(68).toString(), null);
				}
				if(rows.get(j-1).size() != 0) {
					setData(sheet, i, cols.get("S"), rows.get(j-1).get(47).toString(), null);
				}
			} else if (i == 61) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(72).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(73).toString(), null);
					setData(sheet, i, cols.get("J"), rows.get(j).get(74).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(75).toString(), null);
				}
				if(rows.get(j-1).size() != 0) {
					setData(sheet, i, cols.get("S"), rows.get(j-1).get(52).toString(), null);
				}
			} else if (i == 62) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(79).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(80).toString(), null);
					setData(sheet, i, cols.get("J"), rows.get(j).get(81).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(82).toString(), null);
				}
				if(rows.get(j-1).size() != 0) {
					setData(sheet, i, cols.get("S"), rows.get(j-1).get(57).toString(), null);
				}
			} else if (i == 63) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("H"), rows.get(j).get(86).toString(), null);
				}
				if(rows.get(j-1).size() != 0) {
					setData(sheet, i, cols.get("S"), rows.get(j-1).get(62).toString(), null);
				}
			} else if (i == 67) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("A"), rows.get(j).get(0).toString(), null);
				setData(sheet, i, cols.get("F"), rows.get(j).get(1).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("T"), rows.get(j).get(3).toString(), null);
			} else if (i == 68) {
				setData(sheet, i, cols.get("A"), "  7.  발전계획 ("+ tableYmd + ")", null);
			}	else if (i == 69) {
				if(rows.get(10).size() != 0) {
					setData(sheet, i, cols.get("W"), rows.get(10).get(1).toString(), null);
				}
			} else if (i == 70) {
				j++; //9
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(0).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(1).toString(), null);
					setData(sheet, i, cols.get("K"), rows.get(j).get(2).toString(), null);
					setData(sheet, i, cols.get("O"), rows.get(j).get(3).toString(), null);
				}
				if(rows.get(10).size() != 0) {
					setData(sheet, i, cols.get("W"), rows.get(10).get(4).toString(), null);
				}
			} else if (i == 71) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(5).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(6).toString(), null);
					setData(sheet, i, cols.get("K"), rows.get(j).get(7).toString(), null);
					setData(sheet, i, cols.get("O"), rows.get(j).get(8).toString(), null);
				}
				if(rows.get(10).size() != 0) {
					setData(sheet, i, cols.get("W"), rows.get(10).get(7).toString(), null);
				}
			} else if (i == 72) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(10).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(11).toString(), null);
					setData(sheet, i, cols.get("K"), rows.get(j).get(12).toString(), null);
					setData(sheet, i, cols.get("O"), rows.get(j).get(13).toString(), null);
				}
			} else if (i == 73) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(15).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(16).toString(), null);
					setData(sheet, i, cols.get("K"), rows.get(j).get(17).toString(), null);
					setData(sheet, i, cols.get("O"), rows.get(j).get(18).toString(), null);
				}
			} else if (i == 74) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(20).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(21).toString(), null);
					setData(sheet, i, cols.get("K"), rows.get(j).get(22).toString(), null);
					setData(sheet, i, cols.get("O"), rows.get(j).get(23).toString(), null);
				}
			} else if (i == 75) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(25).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(26).toString(), null);
					setData(sheet, i, cols.get("K"), rows.get(j).get(27).toString(), null);
					setData(sheet, i, cols.get("O"), rows.get(j).get(28).toString(), null);
				}
				if(rows.get(11).size() != 0) {
					setData(sheet, i, cols.get("U"), rows.get(11).get(2).toString(), null);
					setData(sheet, i, cols.get("W"), rows.get(11).get(3).toString(), null);
					setData(sheet, i, cols.get("Y"), rows.get(11).get(4).toString(), null);
				}
			} else if (i == 76) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(30).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(31).toString(), null);
					setData(sheet, i, cols.get("K"), rows.get(j).get(32).toString(), null);
					setData(sheet, i, cols.get("O"), rows.get(j).get(33).toString(), null);
				}
				if(rows.get(11).size() != 0) {
					setData(sheet, i, cols.get("U"), rows.get(11).get(8).toString(), null);
					setData(sheet, i, cols.get("W"), rows.get(11).get(9).toString(), null);
					setData(sheet, i, cols.get("Y"), rows.get(11).get(10).toString(), null);
				}
			} else if (i == 77) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(35).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(36).toString(), null);
					setData(sheet, i, cols.get("K"), rows.get(j).get(37).toString(), null);
					setData(sheet, i, cols.get("O"), rows.get(j).get(38).toString(), null);
				}
				if(rows.get(11).size() != 0) {
					setData(sheet, i, cols.get("U"), rows.get(11).get(14).toString(), null);
					setData(sheet, i, cols.get("W"), rows.get(11).get(15).toString(), null);
					setData(sheet, i, cols.get("Y"), rows.get(11).get(16).toString(), null);
				}
			} else if (i == 78) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(40).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(41).toString(), null);
					setData(sheet, i, cols.get("K"), rows.get(j).get(42).toString(), null);
					setData(sheet, i, cols.get("O"), rows.get(j).get(43).toString(), null);
				}
			} else if (i == 79) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(45).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(46).toString(), null);
					setData(sheet, i, cols.get("K"), rows.get(j).get(47).toString(), null);
					setData(sheet, i, cols.get("O"), rows.get(j).get(48).toString(), null);
				}
			} else {
				continue;
			}
		}
	}

	public void setExcelAD() {
		int j = 0;
		for (int i = 0; i <= sheet.getLastRowNum(); i++) {
			if (i == 1) {
				setData(sheet, i, cols.get("A"), titleYmd, null);
			} else if (i == 3) {
				setData(sheet, i, cols.get("A"), "  1.  현재사항 ("+ titleYmd + " 07:00)", null);
			} else if (i == 6) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("A"), rows.get(j).get(3).toString(), null);
				//setData(sheet, i, cols.get("C"), rows.get(j).get(4).toString(), null);
				setData(sheet, i, cols.get("E"), rows.get(j).get(4).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("K"), rows.get(j).get(7).toString(), null);
				//setData(sheet, i, cols.get("M"), rows.get(j).get(9).toString(), null);
				//setData(sheet, i, cols.get("O"), rows.get(j).get(8).toString(), null);
				setData(sheet, i, cols.get("N"), rows.get(j).get(8).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(0).toString(), null);
				setData(sheet, i, cols.get("S"), rows.get(j).get(9).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(10).toString(), null);
				setData(sheet, i, cols.get("W"), rows.get(j).get(1).toString(), null);
				setData(sheet, i, cols.get("Y"), rows.get(j).get(2).toString(), null);
			} else if (i == 9) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(4).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("S"), rows.get(j).get(7).toString(), null);
				setData(sheet, i, cols.get("W"), rows.get(j).get(8).toString(), null);
			} else if (i == 10) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(12).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(13).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(14).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(15).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(16).toString(), null);
				setData(sheet, i, cols.get("S"), rows.get(j).get(17).toString(), null);
				setData(sheet, i, cols.get("W"), rows.get(j).get(18).toString(), null);
			} else if (i == 11) {
				if(rows.get(1).size() == 0) continue;
				//양수 수전
			} else if (i == 12) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("J"), rows.get(j).get(24).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(26).toString(), null);
				setData(sheet, i, cols.get("W"), rows.get(j).get(28).toString(), null);
			} else if (i == 13) {
				if (rows.get(j).size() == 0) continue;
				//양수발전량
			} else if (i == 17) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("D"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("F"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("H"), rows.get(j).get(4).toString(), null);
				//setData(sheet, i, cols.get("K"), rows.get(j).get(5).toString(), null);
				//setData(sheet, i, cols.get("M"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("L"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(8).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(9).toString(), null);
				setData(sheet, i, cols.get("S"), rows.get(j).get(10).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(11).toString(), null);
				setData(sheet, i, cols.get("W"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("Y"), rows.get(j).get(7).toString(), null);
			} else if (i == 18) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("D"), rows.get(j).get(15).toString(), null);
				setData(sheet, i, cols.get("F"), rows.get(j).get(16).toString(), null);
				setData(sheet, i, cols.get("H"), rows.get(j).get(17).toString(), null);
				//setData(sheet, i, cols.get("K"), rows.get(j).get(18).toString(), null);
				//setData(sheet, i, cols.get("M"), rows.get(j).get(18).toString(), null);
				setData(sheet, i, cols.get("L"), rows.get(j).get(18).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(21).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(22).toString(), null);
				setData(sheet, i, cols.get("S"), rows.get(j).get(23).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(24).toString(), null);
			} else if (i == 19) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("G"), rows.get(j).get(30).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(36).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(33).toString(), null);
			} else if (i == 21) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("H"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(5).toString(), null);
			} else if (i == 22) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("H"), rows.get(j).get(9).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(12).toString(), null);
			} else if (i == 23) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("H"), rows.get(j).get(16).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(19).toString(), null);
			} else if (i == 24) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("H"), rows.get(j).get(23).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(26).toString(), null);
			} else if (i == 25) {
				if (rows.get(j).size() == 0) continue;
				//비고
			} else if (i == 29) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(0).toString(), null);
			} else if (i == 30) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(3).toString(), null);
			} else if (i == 31) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(6).toString(), null);
			} else if (i == 32) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(9).toString(), null);
			} else if (i == 33) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(12).toString(), null);
			} else if (i == 34) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(15).toString(), null);
			} else if (i == 35) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(18).toString(), null);
			} else if (i == 36) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(21).toString(), null);
			} else if (i == 37) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(24).toString(), null);
			} else if (i == 38) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(27).toString(), null);
			} else if (i == 40) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(0).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(1).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("K"), rows.get(j).get(3).toString(), null);
			} else if (i == 41) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("J"), rows.get(j).get(12).toString(), null);
			} else if (i == 42) {
				setData(sheet, i, cols.get("A"), "  6.  발전계획 " + tableYmd, null);
			} else if (i == 44) {
				j++;
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(0).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(1).toString(), null);
				}
				if(rows.get(7).size() != 0) {
					setData(sheet, i, cols.get("T"), rows.get(7).get(1).toString(), null);
					setData(sheet, i, cols.get("X"), rows.get(7).get(2).toString(), null);
				}
			} else if (i == 45) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("F"), rows.get(j).get(4).toString(), null);
			} else if (i == 46) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("F"), rows.get(j).get(7).toString(), null);
			} else if (i == 47) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(9).toString(), null);
				setData(sheet, i, cols.get("F"), rows.get(j).get(10).toString(), null);
			} else if (i == 48) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(12).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(13).toString(), null);
				}
				if(rows.get(7).size() != 0) {
					setData(sheet, i, cols.get("X"), rows.get(7).get(6).toString(), null);
				}
			} else if (i == 49) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(15).toString(), null);
				setData(sheet, i, cols.get("F"), rows.get(j).get(16).toString(), null);
			} else if (i == 50) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(18).toString(), null);
				setData(sheet, i, cols.get("F"), rows.get(j).get(19).toString(), null);
			} else if (i == 51) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(21).toString(), null);
				setData(sheet, i, cols.get("F"), rows.get(j).get(22).toString(), null);
			} else if (i == 52) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(24).toString(), null);
				setData(sheet, i, cols.get("F"), rows.get(j).get(25).toString(), null);
			} else {
				continue;
			}
		}
	}

	public void setExcelHC() {
		int j = 0;
		for (int i = 0; i <= sheet.getLastRowNum(); i++) {
			if (i == 1) {
				setData(sheet, i, cols.get("A"), titleYmd, null);
			} else if (i == 3) {
				setData(sheet, i, cols.get("A"), "  1. 현재사항 ("+ titleYmd + " 07:00)", null);
			} else if (i == 5) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("D"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(4).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(7).toString(), null);
				setData(sheet, i, cols.get("T"), rows.get(j).get(8).toString(), null);
				setData(sheet, i, cols.get("W"), rows.get(j).get(9).toString(), null);
				setData(sheet, i, cols.get("Y"), rows.get(j).get(10).toString(), null);
			} else if (i == 6) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("D"), rows.get(j).get(14).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(15).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(16).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(17).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(18).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(19).toString(), null);
				setData(sheet, i, cols.get("T"), rows.get(j).get(20).toString(), null);
			} else if (i == 9) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("F"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(4).toString(), null);
				setData(sheet, i, cols.get("L"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(7).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(8).toString(), null);
				setData(sheet, i, cols.get("X"), rows.get(j).get(9).toString(), null);
			} else if (i == 10) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("F"), rows.get(j).get(14).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(15).toString(), null);
				setData(sheet, i, cols.get("L"), rows.get(j).get(16).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(17).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(18).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(19).toString(), null);
				setData(sheet, i, cols.get("X"), rows.get(j).get(20).toString(), null);
			} else if (i == 11) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("F"), rows.get(j).get(25).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(26).toString(), null);
				setData(sheet, i, cols.get("L"), rows.get(j).get(27).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(28).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(29).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(30).toString(), null);
				setData(sheet, i, cols.get("X"), rows.get(j).get(31).toString(), null);
			} else if (i == 12) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("F"), rows.get(j).get(36).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(37).toString(), null);
				setData(sheet, i, cols.get("L"), rows.get(j).get(38).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(39).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(40).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(41).toString(), null);
				setData(sheet, i, cols.get("X"), rows.get(j).get(42).toString(), null);
			} else if (i == 13) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("F"), rows.get(j).get(47).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(48).toString(), null);
				setData(sheet, i, cols.get("L"), rows.get(j).get(49).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(50).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(51).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(52).toString(), null);
				setData(sheet, i, cols.get("X"), rows.get(j).get(53).toString(), null);
			} else if (i == 14) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("F"), rows.get(j).get(58).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(59).toString(), null);
				setData(sheet, i, cols.get("L"), rows.get(j).get(60).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(61).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(62).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(63).toString(), null);
				setData(sheet, i, cols.get("X"), rows.get(j).get(64).toString(), null);
			} else if (i == 18) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("D"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(4).toString(), null);
				setData(sheet, i, cols.get("K"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(7).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(8).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(10).toString(), null);
				setData(sheet, i, cols.get("W"), rows.get(j).get(11).toString(), null);
				setData(sheet, i, cols.get("Y"), rows.get(j).get(12).toString(), null);
			} else if (i == 19) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("D"), rows.get(j).get(16).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(17).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(18).toString(), null);
				setData(sheet, i, cols.get("K"), rows.get(j).get(19).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(20).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(21).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(22).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(24).toString(), null);
				setData(sheet, i, cols.get("W"), rows.get(j).get(25).toString(), null);
				setData(sheet, i, cols.get("Y"), rows.get(j).get(26).toString(), null);
			} else if (i == 21) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("G"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(5).toString(), null);
			} else if (i == 22) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("G"), rows.get(j).get(9).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(12).toString(), null);
			} else if (i == 23) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("G"), rows.get(j).get(16).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(19).toString(), null);
			} else if (i == 24) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("G"), rows.get(j).get(23).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(26).toString(), null);
			} else if (i == 25) {
				//비고
			} else if (i == 28) {
				j++; //4
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(1).toString(), null);
				setData(sheet, i, cols.get("H"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(4).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(5).toString(), null);
			} else if (i == 29) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(8).toString(), null);
				setData(sheet, i, cols.get("H"), rows.get(j).get(9).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(11).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(12).toString(), null);
			} else if (i == 30) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(15).toString(), null);
				setData(sheet, i, cols.get("H"), rows.get(j).get(16).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(18).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(19).toString(), null);
			} else if (i == 31) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(22).toString(), null);
				setData(sheet, i, cols.get("H"), rows.get(j).get(23).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(25).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(26).toString(), null);
			} else if (i == 32) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(29).toString(), null);
				setData(sheet, i, cols.get("H"), rows.get(j).get(30).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(32).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(33).toString(), null);
			} else if (i == 33) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(36).toString(), null);
				setData(sheet, i, cols.get("H"), rows.get(j).get(37).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(39).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(40).toString(), null);
			} else if (i == 34) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(43).toString(), null);
				setData(sheet, i, cols.get("H"), rows.get(j).get(44).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(46).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(47).toString(), null);
			} else if (i == 35) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(50).toString(), null);
				setData(sheet, i, cols.get("H"), rows.get(j).get(51).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(53).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(54).toString(), null);
			} else if (i == 36) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(57).toString(), null);
				setData(sheet, i, cols.get("H"), rows.get(j).get(58).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(60).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(61).toString(), null);
			} else if (i == 37) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(64).toString(), null);
				setData(sheet, i, cols.get("H"), rows.get(j).get(65).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(67).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(68).toString(), null);
			} else if (i == 38) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(71).toString(), null);
				setData(sheet, i, cols.get("H"), rows.get(j).get(72).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(74).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(75).toString(), null);
			} else if (i == 39) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(78).toString(), null);
				setData(sheet, i, cols.get("H"), rows.get(j).get(79).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(81).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(82).toString(), null);
			} else if (i == 40) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("H"), rows.get(j).get(86).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(89).toString(), null);
			} else if (i == 41) {
				setData(sheet, i, cols.get("A"), "  6.  발전계획 " + tableYmd, null);
			} else if (i == 43) {
				j++;
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(0).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(1).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(2).toString(), null);
					setData(sheet, i, cols.get("M"), rows.get(j).get(3).toString(), null);
					setData(sheet, i, cols.get("Q"), rows.get(j).get(4).toString(), null);
					setData(sheet, i, cols.get("T"), rows.get(j).get(5).toString(), null);
				}
				if(rows.get(6).size() != 0) {
					setData(sheet, i, cols.get("X"), rows.get(6).get(2).toString(), null);
				}
			} else if (i == 44) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(7).toString(), null);
				setData(sheet, i, cols.get("F"), rows.get(j).get(8).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(9).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(10).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(11).toString(), null);
				setData(sheet, i, cols.get("T"), rows.get(j).get(12).toString(), null);
			} else if (i == 45) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(14).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(15).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(16).toString(), null);
					setData(sheet, i, cols.get("M"), rows.get(j).get(17).toString(), null);
					setData(sheet, i, cols.get("Q"), rows.get(j).get(18).toString(), null);
					setData(sheet, i, cols.get("T"), rows.get(j).get(19).toString(), null);
				}
				if(rows.get(6).size() != 0) {
					setData(sheet, i, cols.get("X"), rows.get(6).get(6).toString(), null);
				}
			} else if (i == 46) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(21).toString(), null);
				setData(sheet, i, cols.get("F"), rows.get(j).get(22).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(23).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(24).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(25).toString(), null);
				setData(sheet, i, cols.get("T"), rows.get(j).get(26).toString(), null);
			} else if (i == 47) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(28).toString(), null);
					setData(sheet, i, cols.get("F"), rows.get(j).get(29).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(30).toString(), null);
					setData(sheet, i, cols.get("M"), rows.get(j).get(31).toString(), null);
					setData(sheet, i, cols.get("Q"), rows.get(j).get(32).toString(), null);
					setData(sheet, i, cols.get("T"), rows.get(j).get(33).toString(), null);
				}
				if(rows.get(6).size() != 0) {
					setData(sheet, i, cols.get("X"), rows.get(6).get(10).toString(), null);
				}
			} else if (i == 48) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(35).toString(), null);
				setData(sheet, i, cols.get("F"), rows.get(j).get(36).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(37).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(38).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(39).toString(), null);
				setData(sheet, i, cols.get("T"), rows.get(j).get(40).toString(), null);
			} else if (i == 49) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(42).toString(), null);
				setData(sheet, i, cols.get("F"), rows.get(j).get(43).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(44).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(45).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(46).toString(), null);
				setData(sheet, i, cols.get("T"), rows.get(j).get(47).toString(), null);
			} else if (i == 50) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(49).toString(), null);
				setData(sheet, i, cols.get("F"), rows.get(j).get(50).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(51).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(52).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(53).toString(), null);
				setData(sheet, i, cols.get("T"), rows.get(j).get(54).toString(), null);
			} else if (i == 51) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(56).toString(), null);
				setData(sheet, i, cols.get("F"), rows.get(j).get(57).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(58).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(59).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(60).toString(), null);
				setData(sheet, i, cols.get("T"), rows.get(j).get(61).toString(), null);
			} else if (i == 52) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(63).toString(), null);
				setData(sheet, i, cols.get("F"), rows.get(j).get(64).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(65).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(66).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(67).toString(), null);
				setData(sheet, i, cols.get("T"), rows.get(j).get(68).toString(), null);
			} else {
				continue;
			}
		}
	}

	public void setExcelIH() {
		int j = 0;
		for (int i = 0; i <= sheet.getLastRowNum(); i++) {
			if (i == 1) {
				setData(sheet, i, cols.get("A"), titleYmd, null);
			} else if (i == 3) {
				setData(sheet, i, cols.get("A"), "  1.  현재사항 ("+ titleYmd + " 07:00)", null);
			} else if (i == 6) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("A"), rows.get(j).get(0).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(1).toString(), null);
				setData(sheet, i, cols.get("K"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("S"), rows.get(j).get(4).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("W"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("C"), rows.get(j).get(7).toString(), null);
				setData(sheet, i, cols.get("E"), rows.get(j).get(8).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(9).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(10).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(11).toString(), null);
			} else if (i == 9) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(4).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(7).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(8).toString(), null);
			} else if (i == 10) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(12).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(13).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(14).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(15).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(16).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(17).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(18).toString(), null);
			} else if (i == 14) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("D"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("F"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("H"), rows.get(j).get(4).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("W"), rows.get(j).get(7).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(8).toString(), null);
				setData(sheet, i, cols.get("L"), rows.get(j).get(9).toString(), null);
				setData(sheet, i, cols.get("N"), rows.get(j).get(10).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(11).toString(), null);
			} else if (i == 15) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("D"), rows.get(j).get(15).toString(), null);
				setData(sheet, i, cols.get("F"), rows.get(j).get(16).toString(), null);
				setData(sheet, i, cols.get("H"), rows.get(j).get(17).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(18).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(21).toString(), null);
				setData(sheet, i, cols.get("L"), rows.get(j).get(22).toString(), null);
				setData(sheet, i, cols.get("N"), rows.get(j).get(23).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(24).toString(), null);
			} else if (i == 16) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("F"), rows.get(j).get(30).toString(), null);
				setData(sheet, i, cols.get("N"), rows.get(j).get(37).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(33).toString(), null);
			} else if (i == 18) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("H"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(5).toString(), null);
			} else if (i == 19) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("H"), rows.get(j).get(9).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(12).toString(), null);
			} else if (i == 20) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("H"), rows.get(j).get(16).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(19).toString(), null);
			} else if (i == 21) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("H"), rows.get(j).get(23).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(26).toString(), null);
			} else if (i == 22) {
				//비고
			} else if (i == 25) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("A"), rows.get(j).get(0).toString(), null);
				setData(sheet, i, cols.get("H"), rows.get(j).get(1).toString(), null);
				setData(sheet, i, cols.get("N"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(3).toString(), null);
			} else if (i == 26) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("A"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("H"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("N"), rows.get(j).get(7).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(8).toString(), null);
			} else if (i == 27) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("A"), rows.get(j).get(10).toString(), null);
				setData(sheet, i, cols.get("H"), rows.get(j).get(11).toString(), null);
				setData(sheet, i, cols.get("N"), rows.get(j).get(12).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(13).toString(), null);
			} else if (i == 28) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("A"), rows.get(j).get(15).toString(), null);
				setData(sheet, i, cols.get("H"), rows.get(j).get(16).toString(), null);
				setData(sheet, i, cols.get("N"), rows.get(j).get(17).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(18).toString(), null);
			} else if (i == 29) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("A"), rows.get(j).get(20).toString(), null);
				setData(sheet, i, cols.get("H"), rows.get(j).get(21).toString(), null);
				setData(sheet, i, cols.get("N"), rows.get(j).get(22).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(23).toString(), null);
			} else if (i == 30) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("A"), rows.get(j).get(25).toString(), null);
				setData(sheet, i, cols.get("H"), rows.get(j).get(26).toString(), null);
				setData(sheet, i, cols.get("N"), rows.get(j).get(27).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(28).toString(), null);
			} else if (i == 31) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("A"), rows.get(j).get(30).toString(), null);
				setData(sheet, i, cols.get("H"), rows.get(j).get(31).toString(), null);
				setData(sheet, i, cols.get("N"), rows.get(j).get(32).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(33).toString(), null);
			} else if (i == 32) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("A"), rows.get(j).get(35).toString(), null);
				setData(sheet, i, cols.get("H"), rows.get(j).get(36).toString(), null);
				setData(sheet, i, cols.get("N"), rows.get(j).get(37).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(38).toString(), null);
			} else if (i == 33) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("A"), rows.get(j).get(40).toString(), null);
				setData(sheet, i, cols.get("H"), rows.get(j).get(41).toString(), null);
				setData(sheet, i, cols.get("N"), rows.get(j).get(42).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(43).toString(), null);
			} else if (i == 34) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("A"), rows.get(j).get(45).toString(), null);
				setData(sheet, i, cols.get("H"), rows.get(j).get(46).toString(), null);
				setData(sheet, i, cols.get("N"), rows.get(j).get(47).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(48).toString(), null);
			} else if (i == 36) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("A"), rows.get(j).get(0).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(1).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(7).toString(), null);
			} else if (i == 37) {
				setData(sheet, i, cols.get("H"), rows.get(j).get(11).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(16).toString(), null);
			} else {
				continue;
			}
		}
	}

	public void setExcelNK() {
		int j = 0;
		for (int i = 0; i <= sheet.getLastRowNum(); i++) {
			if (i == 1) {
				setData(sheet, i, cols.get("B"), titleYmd, null);
			} else if (i == 3) {
				setData(sheet, i, cols.get("B"), "  1. 현재사항 ("+ titleYmd + " 07:00)", null);
			} else if (i == 6) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(0).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(1).toString(), null);
				setData(sheet, i, cols.get("L"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(4).toString(), null);
				setData(sheet, i, cols.get("F"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("H"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("N"), rows.get(j).get(7).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(8).toString(), null);
			} else if (i == 10) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("D"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(4).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(7).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(8).toString(), null);
			} else if (i == 11) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("D"), rows.get(j).get(12).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(13).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(14).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(15).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(16).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(17).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(18).toString(), null);
			} else if (i == 16) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(0).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(1).toString(), null);
				setData(sheet, i, cols.get("F"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("H"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(4).toString(), null);
				setData(sheet, i, cols.get("L"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("N"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(7).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(8).toString(), null);
				setData(sheet, i, cols.get("T"), rows.get(j).get(9).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(10).toString(), null);
			} else if (i == 19) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("I"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(5).toString(), null);
			} else if (i == 20) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("I"), rows.get(j).get(9).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(12).toString(), null);
			} else if (i == 21) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("I"), rows.get(j).get(16).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(19).toString(), null);
			} else if (i == 22) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("I"), rows.get(j).get(23).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(26).toString(), null);
			} else if (i == 23) {
				//비고
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("F"), rows.get(j).get(29).toString(), null);
			} else if (i == 27) {
				j++;
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(0).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(1).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("O"), rows.get(j+1).get(0).toString(), null);
					setData(sheet, i, cols.get("T"), rows.get(j+1).get(1).toString(), null);
				}
			} else if (i == 28) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(3).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(4).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("O"), rows.get(j+1).get(3).toString(), null);
					setData(sheet, i, cols.get("T"), rows.get(j+1).get(4).toString(), null);
				}
			} else if (i == 29) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(6).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(7).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("O"), rows.get(j+1).get(6).toString(), null);
					setData(sheet, i, cols.get("T"), rows.get(j+1).get(7).toString(), null);
				}
			} else if (i == 30) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(9).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(10).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("O"), rows.get(j+1).get(9).toString(), null);
					setData(sheet, i, cols.get("T"), rows.get(j+1).get(10).toString(), null);
				}
			} else if (i == 31) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("C"), rows.get(j).get(12).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(13).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("O"), rows.get(j+1).get(12).toString(), null);
					setData(sheet, i, cols.get("T"), rows.get(j+1).get(13).toString(), null);
				}
			} else if (i == 33) {
				j+=2;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(0).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(1).toString(), null);
				setData(sheet, i, cols.get("H"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(7).toString(), null);
			} else if (i == 34) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("H"), rows.get(j).get(11).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(16).toString(), null);
			} else {
				continue;
			}
		}
	}

	public void setExcelDC() {
		int j = 0;
		for (int i = 0; i <= sheet.getLastRowNum(); i++) {
			if (i == 1) {
				setData(sheet, i, cols.get("A"), titleYmd, null);
			} else if (i == 3) {
				setData(sheet, i, cols.get("A"), "  1.  현재사항 ("+ titleYmd + " 07:00)", null);
			} else if (i == 6) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("A"), rows.get(j).get(0).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(1).toString(), null);
				setData(sheet, i, cols.get("S"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, overCols("B"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, overCols("F"), rows.get(j).get(4).toString(), null);
				setData(sheet, i, cols.get("E"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("L"), rows.get(j).get(7).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(8).toString(), null);
				setData(sheet, i, cols.get("Y"), rows.get(j).get(9).toString(), null);
			} else if (i == 9) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("D"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(4).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("Y"), rows.get(j).get(7).toString(), null);
				setData(sheet, i, overCols("C"), rows.get(j).get(8).toString(), null);
			} else if (i == 10) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("D"), rows.get(j).get(12).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(13).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(14).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(15).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(16).toString(), null);
				setData(sheet, i, cols.get("Y"), rows.get(j).get(17).toString(), null);
				setData(sheet, i, overCols("C"), rows.get(j).get(18).toString(), null);
			} else if (i == 13) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("A"), rows.get(j).get(0).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(1).toString(), null);
				setData(sheet, i, cols.get("H"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("K"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(4).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("Y"), rows.get(j).get(7).toString(), null);
				setData(sheet, i, overCols("B"), rows.get(j).get(8).toString(), null);
				setData(sheet, i, overCols("E"), rows.get(j).get(9).toString(), null);
			} else if (i == 14) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("H"), rows.get(j).get(13).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(16).toString(), null);
				setData(sheet, i, cols.get("W"), rows.get(j).get(20).toString(), null);
			} else if (i == 16) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("I"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, overCols("A"), rows.get(j).get(5).toString(), null);
			} else if (i == 17) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("I"), rows.get(j).get(9).toString(), null);
				setData(sheet, i, overCols("A"), rows.get(j).get(12).toString(), null);
			} else if (i == 18) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("I"), rows.get(j).get(16).toString(), null);
				setData(sheet, i, overCols("A"), rows.get(j).get(19).toString(), null);
			} else if (i == 19) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("I"), rows.get(j).get(23).toString(), null);
				setData(sheet, i, overCols("A"), rows.get(j).get(26).toString(), null);
			} else if (i == 23) {
				j++;
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(0).toString(), null);
					setData(sheet, i, cols.get("K"), rows.get(j).get(1).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("U"), rows.get(j+1).get(0).toString(), null);
					setData(sheet, i, overCols("C"), rows.get(j+1).get(1).toString(), null);
				}
			} else if (i == 24) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(3).toString(), null);
					setData(sheet, i, cols.get("K"), rows.get(j).get(4).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("U"), rows.get(j+1).get(3).toString(), null);
					setData(sheet, i, overCols("C"), rows.get(j+1).get(4).toString(), null);
				}
			} else if (i == 25) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(6).toString(), null);
					setData(sheet, i, cols.get("K"), rows.get(j).get(7).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("U"), rows.get(j+1).get(6).toString(), null);
					setData(sheet, i, overCols("C"), rows.get(j+1).get(7).toString(), null);
				}
			} else if (i == 26) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(9).toString(), null);
					setData(sheet, i, cols.get("K"), rows.get(j).get(10).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("U"), rows.get(j+1).get(9).toString(), null);
					setData(sheet, i, overCols("C"), rows.get(j+1).get(10).toString(), null);
				}
			} else if (i == 27) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(12).toString(), null);
					setData(sheet, i, cols.get("K"), rows.get(j).get(13).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("U"), rows.get(j+1).get(12).toString(), null);
					setData(sheet, i, overCols("C"), rows.get(j+1).get(13).toString(), null);
				}
			} else if (i == 28) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(15).toString(), null);
					setData(sheet, i, cols.get("K"), rows.get(j).get(16).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("U"), rows.get(j+1).get(15).toString(), null);
					setData(sheet, i, overCols("C"), rows.get(j+1).get(16).toString(), null);
				}
			} else if (i == 29) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(18).toString(), null);
					setData(sheet, i, cols.get("K"), rows.get(j).get(19).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("U"), rows.get(j+1).get(18).toString(), null);
					setData(sheet, i, overCols("C"), rows.get(j+1).get(19).toString(), null);
				}
			} else if (i == 30) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(21).toString(), null);
					setData(sheet, i, cols.get("K"), rows.get(j).get(22).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("U"), rows.get(j+1).get(21).toString(), null);
					setData(sheet, i, overCols("C"), rows.get(j+1).get(22).toString(), null);
				}
			} else if (i == 31) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j).get(24).toString(), null);
					setData(sheet, i, cols.get("K"), rows.get(j).get(25).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("U"), rows.get(j+1).get(24).toString(), null);
					setData(sheet, i, overCols("C"), rows.get(j+1).get(25).toString(), null);
				}
			} else if (i == 33) {
				j+=2;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("A"), rows.get(j).get(0).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(1).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, overCols("C"), rows.get(j).get(7).toString(), null);
			} else if (i == 34) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("I"), rows.get(j).get(11).toString(), null);
				setData(sheet, i, overCols("C"), rows.get(j).get(16).toString(), null);
			} else if (i == 36) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(1).toString(), null);
			} else {
				continue;
			}
		}
	}

	public void setExcelYD() {
		int j = 0;
		for (int i = 0; i <= sheet.getLastRowNum(); i++) {
			if (i == 1) {
				setData(sheet, i, cols.get("B"), titleYmd, null);
			} else if (i == 3) {
				setData(sheet, i, cols.get("B"), "  1. 현재사항 ("+ titleYmd + " 07:00)", null);
			} else if (i == 6) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("F"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("H"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("K"), rows.get(j).get(4).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(7).toString(), null);
				setData(sheet, i, cols.get("S"), rows.get(j).get(8).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(9).toString(), null);
				setData(sheet, i, cols.get("X"), rows.get(j).get(10).toString(), null);
				setData(sheet, i, overCols("B"), rows.get(j).get(11).toString(), null);
			} else if (i == 7) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("F"), rows.get(j).get(15).toString(), null);
				setData(sheet, i, cols.get("K"), rows.get(j).get(17).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(18).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(19).toString(), null);
				setData(sheet, i, cols.get("S"), rows.get(j).get(21).toString(), null);
			} else if (i == 8) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("F"), rows.get(j).get(28).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(32).toString(), null);
			} else if (i == 11) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("F"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(4).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(7).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(8).toString(), null);
				setData(sheet, i, cols.get("Z"), rows.get(j).get(9).toString(), null);
			} else if (i == 12) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("F"), rows.get(j).get(14).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(15).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(16).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(17).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(18).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(19).toString(), null);
				setData(sheet, i, cols.get("Z"), rows.get(j).get(20).toString(), null);
			} else if (i == 13) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("F"), rows.get(j).get(25).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(26).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(27).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(28).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(29).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(30).toString(), null);
				setData(sheet, i, cols.get("Z"), rows.get(j).get(31).toString(), null);
			} else if (i == 14) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("F"), rows.get(j).get(36).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(37).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(38).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(39).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(40).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(41).toString(), null);
				setData(sheet, i, cols.get("Z"), rows.get(j).get(42).toString(), null);
			} else if (i == 15) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("F"), rows.get(j).get(47).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(48).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(49).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(50).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(51).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(52).toString(), null);
				setData(sheet, i, cols.get("Z"), rows.get(j).get(53).toString(), null);
			} else if (i == 16) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("F"), rows.get(j).get(58).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(59).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(60).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(61).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(62).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(63).toString(), null);
				setData(sheet, i, cols.get("Z"), rows.get(j).get(64).toString(), null);
			} else if (i == 17) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("F"), rows.get(j).get(69).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(70).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(71).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(72).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(73).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(74).toString(), null);
				setData(sheet, i, cols.get("Z"), rows.get(j).get(75).toString(), null);
			} else if (i == 18) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("F"), rows.get(j).get(80).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(81).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(82).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(83).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(84).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(85).toString(), null);
				setData(sheet, i, cols.get("Z"), rows.get(j).get(86).toString(), null);
			} else if (i == 22) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("E"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(4).toString(), null);
				setData(sheet, i, cols.get("L"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("N"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(7).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(8).toString(), null);
				setData(sheet, i, cols.get("T"), rows.get(j).get(9).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(10).toString(), null);
				setData(sheet, i, overCols("A"), rows.get(j).get(12).toString(), null);
			} else if (i == 23) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("G"), rows.get(j).get(17).toString(), null);
				setData(sheet, i, cols.get("L"), rows.get(j).get(19).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(21).toString(), null);
				setData(sheet, i, overCols("A"), rows.get(j).get(26).toString(), null);
			} else if (i == 24) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("L"), rows.get(j).get(33).toString(), null);
				setData(sheet, i, overCols("A"), rows.get(j).get(40).toString(), null);
			} else if (i == 26) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("I"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("Y"), rows.get(j).get(5).toString(), null);
			} else if (i == 27) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("I"), rows.get(j).get(9).toString(), null);
				setData(sheet, i, cols.get("Y"), rows.get(j).get(12).toString(), null);
			} else if (i == 28) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("I"), rows.get(j).get(16).toString(), null);
				setData(sheet, i, cols.get("Y"), rows.get(j).get(19).toString(), null);
			} else if (i == 29) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("I"), rows.get(j).get(23).toString(), null);
				setData(sheet, i, cols.get("Y"), rows.get(j).get(26).toString(), null);
			} else if (i == 30) {
				//비고
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("G"), rows.get(j).get(29).toString(), null);
			} else if (i == 34) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("Y"), rows.get(j).get(0).toString(), null);
				setData(sheet, i, cols.get("B"), rows.get(j).get(1).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(4).toString(), null);
			} else if (i == 35) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("Y"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("B"), rows.get(j).get(7).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(8).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(9).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(10).toString(), null);
			} else if (i == 36) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("Y"), rows.get(j).get(12).toString(), null);
				setData(sheet, i, cols.get("B"), rows.get(j).get(13).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(14).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(15).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(16).toString(), null);
			} else if (i == 37) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("Y"), rows.get(j).get(18).toString(), null);
				setData(sheet, i, cols.get("B"), rows.get(j).get(19).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(20).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(21).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(22).toString(), null);
			} else if (i == 38) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("Y"), rows.get(j).get(24).toString(), null);
				setData(sheet, i, cols.get("B"), rows.get(j).get(25).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(26).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(27).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(28).toString(), null);
			} else if (i == 39) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("Y"), rows.get(j).get(30).toString(), null);
				setData(sheet, i, cols.get("B"), rows.get(j).get(31).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(32).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(33).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(34).toString(), null);
			} else if (i == 40) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("Y"), rows.get(j).get(36).toString(), null);
				setData(sheet, i, cols.get("B"), rows.get(j).get(37).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(38).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(39).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(40).toString(), null);
			} else if (i == 41) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("Y"), rows.get(j).get(42).toString(), null);
				setData(sheet, i, cols.get("B"), rows.get(j).get(43).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(44).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(45).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(46).toString(), null);
			} else if (i == 42) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("Y"), rows.get(j).get(48).toString(), null);
				setData(sheet, i, cols.get("B"), rows.get(j).get(49).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(50).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(51).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(52).toString(), null);
			} else if (i == 43) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("Y"), rows.get(j).get(54).toString(), null);
				setData(sheet, i, cols.get("B"), rows.get(j).get(55).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(56).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(57).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(58).toString(), null);
			} else if (i == 45) {
				j+=2; //6
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(0).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(4).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("Y"), rows.get(j).get(8).toString(), null);
			} else if (i == 46) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("B"), rows.get(j).get(1).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(7).toString(), null);
				setData(sheet, i, cols.get("Y"), rows.get(j).get(9).toString(), null);
			} else if (i == 47) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("I"), rows.get(j).get(26).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(30).toString(), null);
				setData(sheet, i, cols.get("Y"), rows.get(j).get(34).toString(), null);
			} else if (i == 50) {
				if(rows.get(j-1).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j-1).get(0).toString(), null);
					setData(sheet, i, cols.get("G"), rows.get(j-1).get(1).toString(), null);
				}
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("R"), rows.get(j).get(11).toString(), null);
					setData(sheet, i, cols.get("Z"), rows.get(j).get(24).toString(), null);
				}
			} else if (i == 51) {
				if(rows.get(j-1).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j-1).get(3).toString(), null);
					setData(sheet, i, cols.get("G"), rows.get(j-1).get(4).toString(), null);
				}
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("Z"), rows.get(j).get(37).toString(), null);
				}
			} else if (i == 52) {
				if(rows.get(j-1).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j-1).get(6).toString(), null);
					setData(sheet, i, cols.get("G"), rows.get(j-1).get(7).toString(), null);
				}
			} else if (i == 53) {
				if(rows.get(j-1).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j-1).get(9).toString(), null);
					setData(sheet, i, cols.get("G"), rows.get(j-1).get(10).toString(), null);
				}
			} else if (i == 54) {
				if(rows.get(j-1).size() != 0) {
					setData(sheet, i, cols.get("B"), rows.get(j-1).get(12).toString(), null);
					setData(sheet, i, cols.get("G"), rows.get(j-1).get(13).toString(), null);
				}
			} else {
				continue;
			}
		}
	}

	public void setExcelJA() {
		int j = 0;
		for (int i = 0; i <= sheet.getLastRowNum(); i++) {
			if (i == 1) {
				setData(sheet, i, cols.get("A"), titleYmd, null);
			} else if (i == 3) {
				setData(sheet, i, cols.get("A"), "  1.  현재사항 ("+ titleYmd + " 07:00)", null);
			} else if (i == 5) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("D"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(4).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("S"), rows.get(j).get(7).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(8).toString(), null);
			} else if (i == 6) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("D"), rows.get(j).get(12).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(13).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(14).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(15).toString(), null);
				setData(sheet, i, cols.get("S"), rows.get(j).get(17).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(18).toString(), null);
			} else if (i == 9) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(4).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(7).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(8).toString(), null);
			} else if (i == 10) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(12).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(13).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(14).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(15).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(16).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(17).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(18).toString(), null);
			} else if (i == 14) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(4).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("K"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(7).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(8).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(9).toString(), null);
				setData(sheet, i, cols.get("S"), rows.get(j).get(10).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(11).toString(), null);
				setData(sheet, i, cols.get("W"), rows.get(j).get(12).toString(), null);
			} else if (i == 15) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(16).toString(), null);
				setData(sheet, i, cols.get("E"), rows.get(j).get(17).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(18).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(19).toString(), null);
				setData(sheet, i, cols.get("K"), rows.get(j).get(20).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(21).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(22).toString(), null);
				setData(sheet, i, cols.get("Q"), rows.get(j).get(23).toString(), null);
				setData(sheet, i, cols.get("S"), rows.get(j).get(24).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(25).toString(), null);
				setData(sheet, i, cols.get("W"), rows.get(j).get(26).toString(), null);
			} else if (i == 16) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("C"), rows.get(j).get(30).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(32).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(33).toString(), null);
				setData(sheet, i, cols.get("K"), rows.get(j).get(34).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(36).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(39).toString(), null);
			} else if (i == 18) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("H"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(5).toString(), null);
			} else if (i == 19) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("H"), rows.get(j).get(9).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(12).toString(), null);
			} else if (i == 20) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("H"), rows.get(j).get(16).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(19).toString(), null);
			} else if (i == 21) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("H"), rows.get(j).get(23).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(26).toString(), null);
			} else if (i == 22) {
				//비고
			} else if (i == 25) {
				j++;//4
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("A"), rows.get(j).get(0).toString(), null);
					setData(sheet, i, cols.get("H"), rows.get(j).get(1).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("N"), rows.get(j+1).get(0).toString(), null);
					setData(sheet, i, cols.get("U"), rows.get(j+1).get(1).toString(), null);
				}
			} else if (i == 26) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("A"), rows.get(j).get(3).toString(), null);
					setData(sheet, i, cols.get("H"), rows.get(j).get(4).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("N"), rows.get(j+1).get(3).toString(), null);
					setData(sheet, i, cols.get("U"), rows.get(j+1).get(4).toString(), null);
				}
			} else if (i == 27) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("A"), rows.get(j).get(6).toString(), null);
					setData(sheet, i, cols.get("H"), rows.get(j).get(7).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("N"), rows.get(j+1).get(6).toString(), null);
					setData(sheet, i, cols.get("U"), rows.get(j+1).get(7).toString(), null);
				}
			} else if (i == 28) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("A"), rows.get(j).get(9).toString(), null);
					setData(sheet, i, cols.get("H"), rows.get(j).get(10).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("N"), rows.get(j+1).get(9).toString(), null);
					setData(sheet, i, cols.get("U"), rows.get(j+1).get(10).toString(), null);
				}
			} else if (i == 29) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("A"), rows.get(j).get(12).toString(), null);
					setData(sheet, i, cols.get("H"), rows.get(j).get(13).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("N"), rows.get(j+1).get(12).toString(), null);
					setData(sheet, i, cols.get("U"), rows.get(j+1).get(13).toString(), null);
				}
			} else if (i == 30) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("A"), rows.get(j).get(15).toString(), null);
					setData(sheet, i, cols.get("H"), rows.get(j).get(16).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("N"), rows.get(j+1).get(15).toString(), null);
					setData(sheet, i, cols.get("U"), rows.get(j+1).get(16).toString(), null);
				}
			} else if (i == 31) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("A"), rows.get(j).get(18).toString(), null);
					setData(sheet, i, cols.get("H"), rows.get(j).get(19).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("N"), rows.get(j+1).get(18).toString(), null);
					setData(sheet, i, cols.get("U"), rows.get(j+1).get(19).toString(), null);
				}
			} else if (i == 32) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("A"), rows.get(j).get(21).toString(), null);
					setData(sheet, i, cols.get("H"), rows.get(j).get(22).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("N"), rows.get(j+1).get(21).toString(), null);
					setData(sheet, i, cols.get("U"), rows.get(j+1).get(22).toString(), null);
				}
			} else if (i == 33) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("A"), rows.get(j).get(24).toString(), null);
					setData(sheet, i, cols.get("H"), rows.get(j).get(25).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("N"), rows.get(j+1).get(24).toString(), null);
					setData(sheet, i, cols.get("U"), rows.get(j+1).get(25).toString(), null);
				}
			} else if (i == 34) {
				if(rows.get(j).size() != 0) {
					setData(sheet, i, cols.get("A"), rows.get(j).get(27).toString(), null);
					setData(sheet, i, cols.get("H"), rows.get(j).get(28).toString(), null);
				}
				if(rows.get(j+1).size() != 0) {
					setData(sheet, i, cols.get("N"), rows.get(j+1).get(27).toString(), null);
					setData(sheet, i, cols.get("U"), rows.get(j+1).get(28).toString(), null);
				}
			} else if (i == 36) {
				j+=2;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("A"), rows.get(j).get(0).toString(), null);
				setData(sheet, i, cols.get("D"), rows.get(j).get(1).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(7).toString(), null);
			} else if (i == 37) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("H"), rows.get(j).get(11).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(16).toString(), null);
			} else if (i == 39) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("I"), rows.get(j).get(1).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(3).toString(), null);
			} else {
				continue;
			}
		}
	}

	public void setExcelBo(String plantName) {
		int j=0;
		for (int i = 0; i <= sheet.getLastRowNum(); i++) {
			if (i == 1) {
				setData(sheet, i, cols.get("A"), ymd, null);
			} else if (i == 2) {
				setData(sheet, i, cols.get("A"), plantName, null);
			} else if (i == 3) {
				setData(sheet, i, cols.get("A"), "  1.  현재사항 ("+ titleYmd + " 07:00)", null);
			} else if (i == 5) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("D"), rows.get(j).get(1).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(4).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("S"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(7).toString(), null);
				setData(sheet, i, cols.get("Y"), rows.get(j).get(8).toString(), null);
			} else if (i == 8) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("F"), rows.get(j).get(1).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("L"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(4).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("X"), rows.get(j).get(7).toString(), null);
			} else if (i == 9) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("F"), rows.get(j).get(10).toString(), null);
				setData(sheet, i, cols.get("I"), rows.get(j).get(11).toString(), null);
				setData(sheet, i, cols.get("L"), rows.get(j).get(12).toString(), null);
				setData(sheet, i, cols.get("O"), rows.get(j).get(13).toString(), null);
				setData(sheet, i, cols.get("R"), rows.get(j).get(14).toString(), null);
				setData(sheet, i, cols.get("U"), rows.get(j).get(15).toString(), null);
				setData(sheet, i, cols.get("X"), rows.get(j).get(16).toString(), null);
			} else if (i == 13) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("D"), rows.get(j).get(1).toString(), null);
				setData(sheet, i, cols.get("G"), rows.get(j).get(2).toString(), null);
				setData(sheet, i, cols.get("J"), rows.get(j).get(3).toString(), null);
				setData(sheet, i, cols.get("M"), rows.get(j).get(4).toString(), null);
				setData(sheet, i, cols.get("P"), rows.get(j).get(5).toString(), null);
				setData(sheet, i, cols.get("S"), rows.get(j).get(6).toString(), null);
				setData(sheet, i, cols.get("V"), rows.get(j).get(7).toString(), null);
				setData(sheet, i, cols.get("Y"), rows.get(j).get(8).toString(), null);
			} else if (i == 15) {
				j++;
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("G"), rows.get(j).get(2).toString(), null);
			} else if (i == 16) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("G"), rows.get(j).get(7).toString(), null);
			} else if (i == 17) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("G"), rows.get(j).get(12).toString(), null);
			} else if (i == 18) {
				if (rows.get(j).size() == 0) continue;
				setData(sheet, i, cols.get("G"), rows.get(j).get(17).toString(), null);
			}
			if ("공주보".equals(plantName) || "승촌보".equals(plantName) || "죽산보".equals(plantName)
					|| "상주보".equals(plantName) || "낙단보".equals(plantName) || "구미보".equals(plantName)
					|| "칠곡보".equals(plantName) || "강정고령보".equals(plantName) || "합천창녕보".equals(plantName)) {
				if (i == 22) {
					j++;
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("D"), rows.get(j).get(0).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(1).toString(), null);
				} else if (i == 23) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("D"), rows.get(j).get(3).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(4).toString(), null);
				} else if (i == 24) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("D"), rows.get(j).get(6).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(7).toString(), null);
				} else if (i == 25) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("D"), rows.get(j).get(9).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(10).toString(), null);
				} else if (i == 26) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("D"), rows.get(j).get(12).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(13).toString(), null);
				} else if (i == 27) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("D"), rows.get(j).get(15).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(16).toString(), null);
				} else if (i == 28) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("D"), rows.get(j).get(18).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(19).toString(), null);
				} else if (i == 29) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("D"), rows.get(j).get(21).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(22).toString(), null);
				} else if (i == 30) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("D"), rows.get(j).get(24).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(25).toString(), null);
				} else if (i == 31) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("D"), rows.get(j).get(27).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(28).toString(), null);
				} else if (i == 32) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("C"), rows.get(j).get(30).toString(), null);
					setData(sheet, i, cols.get("H"), rows.get(j).get(31).toString(), null);
				} else if (i == 33) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("B"), rows.get(j).get(33).toString(), null);
					setData(sheet, i, cols.get("G"), rows.get(j).get(34).toString(), null);
				} else if (i == 34) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("C"), rows.get(j).get(36).toString(), null);
					setData(sheet, i, cols.get("G"), rows.get(j).get(37).toString(), null);
				}
			} else if ("여주보".equals(plantName) || "이포보".equals(plantName) || "강천보".equals(plantName)
					|| "세종보".equals(plantName) || "달성보".equals(plantName)) {
				if (i == 22) {
					j++;
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("D"), rows.get(j).get(0).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(1).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(2).toString(), null);
				} else if (i == 23) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("D"), rows.get(j).get(4).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(5).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(6).toString(), null);
				} else if (i == 24) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("D"), rows.get(j).get(8).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(9).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(10).toString(), null);
				} else if (i == 25) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("D"), rows.get(j).get(12).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(13).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(14).toString(), null);
				} else if (i == 26) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("D"), rows.get(j).get(16).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(17).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(18).toString(), null);
				} else if (i == 27) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("D"), rows.get(j).get(20).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(21).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(22).toString(), null);
				} else if (i == 28) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("D"), rows.get(j).get(24).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(25).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(26).toString(), null);
				} else if (i == 29) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("D"), rows.get(j).get(28).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(29).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(30).toString(), null);
				} else if (i == 30) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("D"), rows.get(j).get(32).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(33).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(34).toString(), null);
				} else if (i == 31) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("D"), rows.get(j).get(36).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(37).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(38).toString(), null);
				} else if (i == 32) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("C"), rows.get(j).get(40).toString(), null);
					setData(sheet, i, cols.get("H"), rows.get(j).get(41).toString(), null);
					setData(sheet, i, cols.get("M"), rows.get(j).get(42).toString(), null);
				} else if (i == 33) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("B"), rows.get(j).get(44).toString(), null);
					setData(sheet, i, cols.get("G"), rows.get(j).get(45).toString(), null);
					setData(sheet, i, cols.get("L"), rows.get(j).get(46).toString(), null);
				} else if (i == 34) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("C"), rows.get(j).get(48).toString(), null);
					setData(sheet, i, cols.get("G"), rows.get(j).get(49).toString(), null);
					setData(sheet, i, cols.get("L"), rows.get(j).get(50).toString(), null);
				}
			} else if ("백제보".equals(plantName) || "창녕합안보".equals(plantName)) {
				if (i == 22) {
					j++;
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("D"), rows.get(j).get(0).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(1).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(2).toString(), null);
					setData(sheet, i, cols.get("S"), rows.get(j).get(3).toString(), null);
				} else if (i == 23) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("D"), rows.get(j).get(5).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(6).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(7).toString(), null);
					setData(sheet, i, cols.get("S"), rows.get(j).get(8).toString(), null);
				} else if (i == 24) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("D"), rows.get(j).get(10).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(11).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(12).toString(), null);
					setData(sheet, i, cols.get("S"), rows.get(j).get(13).toString(), null);
				} else if (i == 25) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("D"), rows.get(j).get(15).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(16).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(17).toString(), null);
					setData(sheet, i, cols.get("S"), rows.get(j).get(18).toString(), null);
				} else if (i == 26) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("D"), rows.get(j).get(20).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(21).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(22).toString(), null);
					setData(sheet, i, cols.get("S"), rows.get(j).get(23).toString(), null);
				} else if (i == 27) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("D"), rows.get(j).get(25).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(26).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(27).toString(), null);
					setData(sheet, i, cols.get("S"), rows.get(j).get(28).toString(), null);
				} else if (i == 28) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("D"), rows.get(j).get(30).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(31).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(32).toString(), null);
					setData(sheet, i, cols.get("S"), rows.get(j).get(33).toString(), null);
				} else if (i == 29) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("D"), rows.get(j).get(35).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(36).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(37).toString(), null);
					setData(sheet, i, cols.get("S"), rows.get(j).get(38).toString(), null);
				} else if (i == 30) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("D"), rows.get(j).get(40).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(41).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(42).toString(), null);
					setData(sheet, i, cols.get("S"), rows.get(j).get(43).toString(), null);
				} else if (i == 31) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("D"), rows.get(j).get(45).toString(), null);
					setData(sheet, i, cols.get("I"), rows.get(j).get(46).toString(), null);
					setData(sheet, i, cols.get("N"), rows.get(j).get(47).toString(), null);
					setData(sheet, i, cols.get("S"), rows.get(j).get(48).toString(), null);
				} else if (i == 32) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("C"), rows.get(j).get(50).toString(), null);
					setData(sheet, i, cols.get("H"), rows.get(j).get(51).toString(), null);
					setData(sheet, i, cols.get("M"), rows.get(j).get(52).toString(), null);
					setData(sheet, i, cols.get("R"), rows.get(j).get(53).toString(), null);
				} else if (i == 33) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("B"), rows.get(j).get(55).toString(), null);
					setData(sheet, i, cols.get("G"), rows.get(j).get(56).toString(), null);
					setData(sheet, i, cols.get("L"), rows.get(j).get(57).toString(), null);
					setData(sheet, i, cols.get("Q"), rows.get(j).get(58).toString(), null);
				} else if (i == 34) {
					if (rows.get(j).size() == 0) continue;
					setData(sheet, i, cols.get("C"), rows.get(j).get(60).toString(), null);
					setData(sheet, i, cols.get("G"), rows.get(j).get(61).toString(), null);
					setData(sheet, i, cols.get("L"), rows.get(j).get(62).toString(), null);
					setData(sheet, i, cols.get("Q"), rows.get(j).get(63).toString(), null);
				}
			}
		}
	}

}