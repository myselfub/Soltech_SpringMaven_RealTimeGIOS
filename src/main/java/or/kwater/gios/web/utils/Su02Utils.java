package or.kwater.gios.web.utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpSession;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import or.kwater.gios.su.dto.Su02DTO;

@SuppressWarnings({ "unchecked", "rawtypes", "unused" })
public class Su02Utils {
	private SuCalcUtil suCalcUtil = new SuCalcUtil();
	private static double[][] lookupTable;

	public List<Su02DTO> getGridEdit(HttpSession session, String plantCode, String searchDate) {
		Map tMap = (Map) session.getAttribute(plantCode + searchDate + "grid_edit");
		if (tMap == null)
			return null;

		List tList = new ArrayList();
		tList.addAll(tMap.values());

		Su02DTO tDummy = new Su02DTO();
		tDummy.setKey("000");
		tList.add(tDummy);
		Collections.sort(tList, new C());
		return tList;
	}

	public void saveGridEdit(HttpSession session, String plantCode, String searchDate, Su02DTO aEdit) {
		Map<String, Su02DTO> tEditMap = (Map) session.getAttribute(plantCode + searchDate + "grid_edit");
		if (tEditMap == null) {
			tEditMap = new HashMap<String, Su02DTO>();
			session.setAttribute(plantCode + searchDate + "grid_edit", tEditMap);
		}
		tEditMap.put(aEdit.getKey(), aEdit);
	}

	class C implements Comparator<Su02DTO> {
		public int compare(Su02DTO a1, Su02DTO a2) {

			String t1 = a1.getKey();
			String t2 = a2.getKey();

			return t1.compareTo(t2);
		}
	}

	public double getVarDouble(HttpSession session, String plantCode, int idx) {
		String tValue = (String) session.getAttribute(plantCode + "var" + idx);
		if (tValue == null)
			return 0;

		double tDoubleValue = 0;
		try {
			tDoubleValue = Double.parseDouble(tValue);
		} catch (NumberFormatException e) {
			System.err.println(this.getClass().getName() + " : Parse Exception");
		}
		return tDoubleValue;
	}

	public List<Su02DTO> calcGridList3Data(HttpSession session, String searchPlantCode, String searchDate,
			String searchNextData, List<Su02DTO> resultList) throws Exception {
		Object var1 = session.getAttribute(searchPlantCode + searchDate + "var1");

		if (resultList.size() < 25) {
			for (int i = 0; i < resultList.size(); i++) {
				if (searchPlantCode.indexOf("DC") > -1) {
					if (resultList.get(i).getJ() != null && (suCalcUtil.getDouble(resultList.get(i).getJ()) < 26
							|| suCalcUtil.getDouble(resultList.get(i).getJ()) > 29.3)) {
						resultList.get(i).setDataCheck("Y");
					} else {
						resultList.get(i).setDataCheck("N");
					}
				} else if (searchPlantCode.indexOf("AD") > -1) {
					if (resultList.get(i).getI() != null && (suCalcUtil.getDouble(resultList.get(i).getI()) < 94
							|| suCalcUtil.getDouble(resultList.get(i).getI()) > 97.5)) {
						resultList.get(i).setDataCheck("Y");
					} else {
						resultList.get(i).setDataCheck("N");
					}
				} else if (searchPlantCode.indexOf("IH") > -1) {
					if (resultList.get(i).getI() != null && (suCalcUtil.getDouble(resultList.get(i).getI()) < 101.3
							|| suCalcUtil.getDouble(resultList.get(i).getI()) > 102.5)) {
						resultList.get(i).setDataCheck("Y");
					} else {
						resultList.get(i).setDataCheck("N");
					}
				} else if (searchPlantCode.indexOf("HC") > -1) {
					if (resultList.get(i).getJ() != null && (suCalcUtil.getDouble(resultList.get(i).getJ()) < 53
							|| suCalcUtil.getDouble(resultList.get(i).getJ()) > 57.5)) {
						resultList.get(i).setDataCheck("Y");
					} else {
						resultList.get(i).setDataCheck("N");
					}
				} else if (searchPlantCode.indexOf("JA") > -1) {
					if (resultList.get(i).getI() != null && (suCalcUtil.getDouble(resultList.get(i).getI()) < 20.5
							|| suCalcUtil.getDouble(resultList.get(i).getI()) > 23.3)) {
						resultList.get(i).setDataCheck("Y");
					} else {
						resultList.get(i).setDataCheck("N");
					}
				} else if (searchPlantCode.indexOf("CJ") > -1) {
					if (resultList.get(i).getAd() != null && (suCalcUtil.getDouble(resultList.get(i).getAd()) < 64
							|| suCalcUtil.getDouble(resultList.get(i).getAd()) > 65.1)) {
						resultList.get(i).setDataCheck("Y");
					} else {
						resultList.get(i).setDataCheck("N");
					}
				}
			}
			return resultList;
		}

		if (searchPlantCode.indexOf("DC") > -1) {
			if (var1 != null) {
				resultList.get(0).setJ((String) var1);
			} else {
				session.setAttribute(searchPlantCode + searchDate + "var1", resultList.get(0).getJ());
			}
		} else if (searchPlantCode.indexOf("HC") > -1) {
			if (var1 != null) {
				resultList.get(0).setK((String) var1);
			} else {
				session.setAttribute(searchPlantCode + searchDate + "var1", resultList.get(0).getK());
			}
		} else if (searchPlantCode.indexOf("AD") > -1 || searchPlantCode.indexOf("IH") > -1
				|| searchPlantCode.indexOf("JA") > -1) {
			if (var1 != null) {
				resultList.get(0).setI((String) var1);
			} else {
				session.setAttribute(searchPlantCode + searchDate + "var1", resultList.get(0).getI());
			}
		} else if (searchPlantCode.indexOf("CJ") > -1) {
			if (var1 != null) {
				resultList.get(0).setAd((String) var1);
			} else {
				session.setAttribute(searchPlantCode + searchDate + "var1", resultList.get(0).getAd());
			}
		}

		for (int i = 0; i < resultList.size(); i++) {
			resultList.get(i).setKey(String.format("%03d", i));
		}

		List<Su02DTO> tEdit = this.getGridEdit(session, searchPlantCode, searchDate);
		if (searchPlantCode.indexOf("DC") > -1) {
			if (tEdit == null) {
				this.calculate1(session, resultList, resultList, searchPlantCode);
			} else {
				this.calculate1(session, tEdit, resultList, searchPlantCode);
			}
			for (int i = 0; i < resultList.size(); i++) {
				if (resultList.get(i).getJ() != null && !"".equals(resultList.get(i).getJ())
						&& (suCalcUtil.getDouble(resultList.get(i).getJ()) < 26
								|| suCalcUtil.getDouble(resultList.get(i).getJ()) > 29.3)) {
					resultList.get(i).setDataCheck("Y");
				} else {
					resultList.get(i).setDataCheck("N");
				}
			}
		} else if (searchPlantCode.indexOf("AD") > -1) {
			if (tEdit == null) {
				this.calculate2(session, resultList, resultList, searchPlantCode);
			} else {
				this.calculate2(session, tEdit, resultList, searchPlantCode);
			}
			for (int i = 0; i < resultList.size(); i++) {
				if (resultList.get(i).getI() != null && !"".equals(resultList.get(i).getI())
						&& (suCalcUtil.getDouble(resultList.get(i).getI()) < 94
								|| suCalcUtil.getDouble(resultList.get(i).getI()) > 97.5)) {
					resultList.get(i).setDataCheck("Y");
				} else {
					resultList.get(i).setDataCheck("N");
				}
			}
		} else if (searchPlantCode.indexOf("IH") > -1) {
			if (tEdit == null) {
				this.calculate3(session, resultList, resultList, searchPlantCode);
			} else {
				this.calculate3(session, tEdit, resultList, searchPlantCode);
			}
			for (int i = 0; i < resultList.size(); i++) {
				if (resultList.get(i).getI() != null && !"".equals(resultList.get(i).getI())
						&& (suCalcUtil.getDouble(resultList.get(i).getI()) < 101.3
								|| suCalcUtil.getDouble(resultList.get(i).getI()) > 102.5)) {
					resultList.get(i).setDataCheck("Y");
				} else {
					resultList.get(i).setDataCheck("N");
				}
			}
		} else if (searchPlantCode.indexOf("HC") > -1) {
			if (tEdit == null) {
				this.calculate4(session, resultList, resultList, searchPlantCode);
			} else {
				this.calculate4(session, tEdit, resultList, searchPlantCode);
			}
			for (int i = 0; i < resultList.size(); i++) {
				if (resultList.get(i).getK() != null && !"".equals(resultList.get(i).getK())
						&& (suCalcUtil.getDouble(resultList.get(i).getK()) < 53
								|| suCalcUtil.getDouble(resultList.get(i).getK()) > 57.5)) {
					resultList.get(i).setDataCheck("Y");
				} else {
					resultList.get(i).setDataCheck("N");
				}
			}
		} else if (searchPlantCode.indexOf("JA") > -1) {
			if (tEdit == null) {
				this.calculate5(session, resultList, resultList, searchPlantCode);
			} else {
				this.calculate5(session, tEdit, resultList, searchPlantCode);
			}
			for (int i = 0; i < resultList.size(); i++) {
				if (resultList.get(i).getI() != null && !"".equals(resultList.get(i).getI())
						&& (suCalcUtil.getDouble(resultList.get(i).getI()) < 20.5
								|| suCalcUtil.getDouble(resultList.get(i).getI()) > 23.3)) {
					resultList.get(i).setDataCheck("Y");
				} else {
					resultList.get(i).setDataCheck("N");
				}
			}
		} else if (searchPlantCode.indexOf("CJ") > -1) {
			if (tEdit == null) {
				this.calculate6(session, resultList, resultList, searchPlantCode);
			} else {
				this.calculate6(session, tEdit, resultList, searchPlantCode);
			}
			for (int i = 0; i < resultList.size(); i++) {
				if (resultList.get(i).getAd() != null && !"".equals(resultList.get(i).getAd())
						&& (suCalcUtil.getDouble(resultList.get(i).getAd()) < 64
								|| suCalcUtil.getDouble(resultList.get(i).getAd()) > 65.1)) {
					resultList.get(i).setDataCheck("Y");
				} else {
					resultList.get(i).setDataCheck("N");
				}
			}
		}

		resultList = this.addToAverage(resultList, searchPlantCode);
		List<Su02DTO> returnList = new ArrayList<Su02DTO>();

		if (searchNextData.indexOf("Y") > -1) {
			// 익일 데이터 조회
			returnList.addAll(resultList);
		} else if (searchNextData.indexOf("N") > -1) {
			if (searchPlantCode.indexOf("CJ") > -1) {
				// 금일 데이터만 조회
				for (int i = 0; i < 26; i++) {
					returnList.add(resultList.get(i));
				}
				for (int i = 50; i < 51; i++) { // 금일 데이터
					returnList.add(resultList.get(i));
				}
			} else {
				// 금일 데이터만 조회
				for (int i = 0; i < 25; i++) {
					returnList.add(resultList.get(i));
				}
				// for (int i = 49; i < 51; i++) { //금일&익일 데이터
				for (int i = 49; i < 50; i++) { // 금일 데이터
					returnList.add(resultList.get(i));
				}
			}
		}

		return returnList;
	}

	/*******************************************************************************
	 * 대청댐 데이터 계산 메서드
	 * 
	 * @author 노소라
	 * @since 2022-04-15
	 * @serial SU02DTO
	 * @param session
	 *            : HttpSession
	 * @param aEdit
	 *            : List<Su02DTO>
	 * @param aOrg
	 *            : List<Su02DTO>
	 * @param plantCode
	 *            : 댐구분코드
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	public void calculate1(HttpSession session, List<Su02DTO> aEdit, List<Su02DTO> aOrg, String plantCode) {
		if (aEdit != null && !aEdit.equals(aOrg)) {
			// copy editable values into aOrg;
			for (int i = 1; i < aEdit.size(); i++) {
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setC(aEdit.get(i).getC());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setOther(aEdit.get(i).getOther());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setD(aEdit.get(i).getD());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setE(aEdit.get(i).getE());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setF(aEdit.get(i).getF());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setG(aEdit.get(i).getG());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setS(aEdit.get(i).getS());
			}
		}

		double tPrevWaterLevel;
		double tPrevTon = suCalcUtil.getDouble(aOrg.get(0).getK());
		aOrg.get(0).setK(suCalcUtil.format(Math.round(tPrevTon)));

		// 전수비
		double tCons0 = 0.0;
		if (session.getAttribute(plantCode + "Wsr") != null) {
			tCons0 = suCalcUtil.getDouble((String) session.getAttribute(plantCode + "Wsr"));
		}

		for (int i = 1; i < aOrg.size(); i++) {
			tPrevWaterLevel = suCalcUtil.getDouble(aOrg.get(i - 1).getJ());
			// tPrevTon = calcUtil.getDouble(aOrg.get(i-1).getK());

			int tFirstOpen = (int) suCalcUtil.getDouble(aOrg.get(i).getD());
			int tSecondOpen = (int) suCalcUtil.getDouble(aOrg.get(i).getE());
			double[][] lookupTable = null;

			try {
				lookupTable = load(
						new File(session.getServletContext().getResource("/").getPath() + "\\resources\\table"),
						"dc_flow_volume.csv");
			} catch (IOException ioe) {
				System.err.println(this.getClass().getName() + " : Load Exception");
			}

			// 비상방류량
			double etcQty = suCalcUtil.getDouble(aOrg.get(i).getS());

			// 수문방류량
			// double tV = suCalcUtil.calcGateFlowByVLOOKUP(lookupTable,
			// tFirstOpen, tSecondOpen, tPrevWaterLevel, -8);
			double tV = suCalcUtil.calcGateFlowByTable(lookupTable, tFirstOpen, tSecondOpen, tPrevWaterLevel);
			aOrg.get(i).setI(String.format("%.1f", tV));

			// 수문 방류량 실적이 있다면 실적 데이터 IN
			if (aOrg.get(i).getN() != null) {
				aOrg.get(i).setI(aOrg.get(i).getN());
			} else {
				// 20240304 jgs 미래 데이터 사용수량 계산 (발전량 * 1000 * 전수비 / 3600)
				// 없다면 이전 예측자료 데이터 예측 데이터 IN
				// 20240401 jgs 미래 데이터 사용수량 계산 (발전량 * 1000 * 전수비 / 3600)
				if ((int) suCalcUtil.getDouble(aOrg.get(i).getB()) > 0
						&& (int) suCalcUtil.getDouble(aOrg.get(i).getC()) == -1 && tCons0 > 0) {
					aOrg.get(i).setC(
							String.format("%.1f", suCalcUtil.getDouble(aOrg.get(i).getB()) * 1000 * tCons0 / 3600));
				}
				// if (aOrg.get(i).getB() != null && tCons0 > 0) {
				// aOrg.get(i).setC(String.format("%.1f",
				// suCalcUtil.getDouble(aOrg.get(i).getB()) * 1000 * tCons0 /
				// 3600));
				// }
			}
			if ((int) suCalcUtil.getDouble(aOrg.get(i).getC()) == -1) {
				aOrg.get(i).setC("0");
			}
			// if (aOrg.get(i).getN() == null) {
			// // 20240304 jgs 미래 데이터 사용수량 계산 (발전량 * 1000 * 전수비 / 3600)
			// if (aOrg.get(i).getB() != null && tCons0 > 0) {
			// aOrg.get(i).setC(String.format("%.1f",
			// suCalcUtil.getDouble(aOrg.get(i).getB()) * 1000 * tCons0 /
			// 3600));
			// }
			//
			// } else if (tV == 0) {
			// aOrg.get(i).setI(aOrg.get(i).getN());
			// }

			// 수문보정계수
			double tCons1 = this.getVarDouble(session, plantCode, 4)
					* suCalcUtil.getDouble(aOrg.get(i).getI() == null ? "0" : aOrg.get(i).getI());

			// 소수력보정계수
			double tCons2 = this.getVarDouble(session, plantCode, 2)
					* suCalcUtil.getDouble(aOrg.get(i).getF() == null ? "0" : aOrg.get(i).getF());

			// 저수량(톤)
			double tTon = suCalcUtil.calcCapacityTon(this.getVarDouble(session, plantCode, 3), tPrevTon,
					suCalcUtil.getDouble(aOrg.get(i).getOther()), suCalcUtil.getDouble(aOrg.get(i).getC()),
					suCalcUtil.getDouble(aOrg.get(i).getG()), tCons1, tCons2, etcQty);
			tPrevTon = tTon;
			aOrg.get(i).setK(suCalcUtil.format((double) tTon));// String.format("%.2f",tTon));

			// 저수위(예측)
			aOrg.get(i).setJ(String.format("%.2f", suCalcUtil.calcDCPRE(tTon)));

			// 총방류량, H : 총방류량, F : 소수력방류량, G : 현도,삼정 취수장, I : 수문방류량, S(etcQty) :
			// 비상방류량
			// aOrg.get(i).setH(String.format("%.1f", (tV
			// + suCalcUtil.getDouble(aOrg.get(i).getF())
			// + suCalcUtil.getDouble(aOrg.get(i).getG())
			// + suCalcUtil.getDouble(aOrg.get(i).getS())))
			// + "");

			// 총방류량 계산 '소수력 방류량+현도삼정 + 비상방류량 + 수문방류량 '
			aOrg.get(i).setH(String.format("%.1f", suCalcUtil.getDouble(aOrg.get(i).getF())
					+ suCalcUtil.getDouble(aOrg.get(i).getG()) + etcQty + suCalcUtil.getDouble(aOrg.get(i).getI())));
		}
	}

	/*******************************************************************************
	 * 안동댐 데이터 계산 메서드
	 * 
	 * @author 노소라
	 * @since 2022-04-15
	 * @serial SU02DTO
	 * @param session
	 *            : HttpSession
	 * @param aEdit
	 *            : List<Su02DTO>
	 * @param aOrg
	 *            : List<Su02DTO>
	 * @param plantCode
	 *            : 댐구분코드
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	public void calculate2(HttpSession session, List<Su02DTO> aEdit, List<Su02DTO> aOrg, String plantCode) {
		if (aEdit != null && !aEdit.equals(aOrg)) {
			// copy editable values into aOrg;
			for (int i = 1; i < aEdit.size(); i++) {
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setC(aEdit.get(i).getC());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setOther(aEdit.get(i).getOther());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setD(aEdit.get(i).getD());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setE(aEdit.get(i).getE());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setF(aEdit.get(i).getF());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setQ(aEdit.get(i).getQ());
			}
		}

		double tPrevWaterLevel;
		double tPrevTon = suCalcUtil.getDouble(aOrg.get(0).getJ());
		aOrg.get(0).setJ(suCalcUtil.format(Math.round(tPrevTon)));

		// 전수비
		double tCons0 = 0.0;
		if (session.getAttribute(plantCode + "Wsr") != null) {
			tCons0 = suCalcUtil.getDouble((String) session.getAttribute(plantCode + "Wsr"));
		}

		for (int i = 1; i < aOrg.size(); i++) {
			tPrevWaterLevel = suCalcUtil.getDouble(aOrg.get(i - 1).getI());
			// tPrevTon = calcUtil.getDouble(aOrg.get(i-1).getK());

			int tFirstOpen = (int) suCalcUtil.getDouble(aOrg.get(i).getD());
			int tSecondOpen = (int) suCalcUtil.getDouble(aOrg.get(i).getE());
			double[][] lookupTable = null;

			try {
				lookupTable = load(
						new File(session.getServletContext().getResource("/").getPath() + "\\resources\\table"),
						"ad_flow_volume.csv");
			} catch (IOException ioe) {
				System.err.println(this.getClass().getName() + " : Load Exception");
			}

			// 비상방류량
			double etcQty = suCalcUtil.getDouble(aOrg.get(i).getQ());

			// 수문방류량
			double tV = suCalcUtil.calcGateFlowByVLOOKUP(lookupTable, tFirstOpen, tSecondOpen, tPrevWaterLevel, 1);
			aOrg.get(i).setG(String.format("%.1f", tV));

			// 수문 방류량 실적이 있다면 실적 데이터 IN
			if (aOrg.get(i).getM() != null) {
				aOrg.get(i).setG(aOrg.get(i).getM());
			} else {
				// 없다면 이전 예측자료 데이터 예측 데이터 IN
				// 20240401 jgs 미래 데이터 사용수량 계산 (발전량 * 1000 * 전수비 / 3600)
				if ((int) suCalcUtil.getDouble(aOrg.get(i).getB()) > 0
						&& (int) suCalcUtil.getDouble(aOrg.get(i).getC()) == -1 && tCons0 > 0) {
					aOrg.get(i).setC(
							String.format("%.1f", suCalcUtil.getDouble(aOrg.get(i).getB()) * 1000 * tCons0 / 3600));
				}
			}
			if ((int) suCalcUtil.getDouble(aOrg.get(i).getC()) == -1) {
				aOrg.get(i).setC("0");
			}

			// 수문보정계수
			double tCons1 = this.getVarDouble(session, plantCode, 3)
					* suCalcUtil.getDouble(aOrg.get(i).getG() == null ? "0" : aOrg.get(i).getG());

			// 소수력보정계수
			double tCons2 = this.getVarDouble(session, plantCode, 4)
					* suCalcUtil.getDouble(aOrg.get(i).getF() == null ? "0" : aOrg.get(i).getF());

			// 저수량(톤)
			double tTon = suCalcUtil.calcCapacityTon(this.getVarDouble(session, plantCode, 2), tPrevTon,
					suCalcUtil.getDouble(aOrg.get(i).getOther()), suCalcUtil.getDouble(aOrg.get(i).getC()),
					suCalcUtil.getDouble(String.format("%.3f", tCons1)),
					suCalcUtil.getDouble(String.format("%.3f", tCons2)), etcQty);
			tPrevTon = tTon;
			aOrg.get(i).setJ(suCalcUtil.format((double) tTon));// String.format("%.2f",tTon));

			// 저수위(예측)
			aOrg.get(i).setI(String.format("%.2f", suCalcUtil.calcADPRE(tTon)));

			// 총방류량
			aOrg.get(i).setH(String.format("%.1f",
					(tV + suCalcUtil.getDouble(aOrg.get(i).getF()) + suCalcUtil.getDouble(aOrg.get(i).getQ()))));
		}
	}

	/*******************************************************************************
	 * 임하댐 데이터 계산 메서드
	 * 
	 * @author 노소라
	 * @since 2022-04-15
	 * @serial SU02DTO
	 * @param session
	 *            : HttpSession
	 * @param aEdit
	 *            : List<Su02DTO>
	 * @param aOrg
	 *            : List<Su02DTO>
	 * @param plantCode
	 *            : 댐구분코드
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	public void calculate3(HttpSession session, List<Su02DTO> aEdit, List<Su02DTO> aOrg, String plantCode) {
		if (aEdit != null && !aEdit.equals(aOrg)) {
			// copy editable values into aOrg;
			for (int i = 1; i < aEdit.size(); i++) {
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setC(aEdit.get(i).getC());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setOther(aEdit.get(i).getOther());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setD(aEdit.get(i).getD());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setE(aEdit.get(i).getE());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setF(aEdit.get(i).getF());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setQ(aEdit.get(i).getQ());
			}
		}

		double tPrevWaterLevel;
		double tPrevTon = suCalcUtil.getDouble(aOrg.get(0).getJ());
		aOrg.get(0).setJ(suCalcUtil.format(Math.round(tPrevTon)));

		// 전수비
		double tCons0 = 0.0;
		if (session.getAttribute(plantCode + "Wsr") != null) {
			tCons0 = suCalcUtil.getDouble((String) session.getAttribute(plantCode + "Wsr"));
		}

		for (int i = 1; i < aOrg.size(); i++) {

			tPrevWaterLevel = suCalcUtil.getDouble(aOrg.get(i - 1).getI());
			// tPrevTon = calcUtil.getDouble(aOrg.get(i-1).getK());

			double[][] lookupTable = null;

			try {
				lookupTable = load(
						new File(session.getServletContext().getResource("/").getPath() + "\\resources\\table"),
						"ih_flow_volume.csv");
			} catch (IOException ioe) {
				System.err.println(this.getClass().getName() + " : Load Exception");
			}

			// 비상방류량
			double etcQty = suCalcUtil.getDouble(aOrg.get(i).getQ());

			// 수문 방류량 실적이 있다면 예측자료에 실적 데이터 IN
			if (aOrg.get(i).getM() != null) {
				aOrg.get(i).setG(aOrg.get(i).getM());
			} else {
				// 없다면 이전 예측자료 데이터 예측 데이터 IN
				// 20240401 jgs 미래 데이터 사용수량 계산 (발전량 * 1000 * 전수비 / 3600)
				if ((int) suCalcUtil.getDouble(aOrg.get(i).getB()) > 0
						&& (int) suCalcUtil.getDouble(aOrg.get(i).getC()) == -1 && tCons0 > 0) {
					aOrg.get(i).setC(
							String.format("%.1f", suCalcUtil.getDouble(aOrg.get(i).getB()) * 1000 * tCons0 / 3600));
				}
				/*
				 * // 기타유입 if ((int)
				 * suCalcUtil.getDouble(aOrg.get(i).getOther()) == 0 && (int)
				 * suCalcUtil.getDouble(aOrg.get(i - 1).getOther()) > 0) {
				 * aOrg.get(i).setOther(aOrg.get(i - 1).getOther()); } // 개도1 if
				 * ((int) suCalcUtil.getDouble(aOrg.get(i).getD()) == 0 && (int)
				 * suCalcUtil.getDouble(aOrg.get(i - 1).getD()) > 0) {
				 * aOrg.get(i).setD(aOrg.get(i - 1).getD()); } // 개도2 if ((int)
				 * suCalcUtil.getDouble(aOrg.get(i).getE()) == 0 && (int)
				 * suCalcUtil.getDouble(aOrg.get(i - 1).getE()) > 0) {
				 * aOrg.get(i).setE(aOrg.get(i - 1).getE()); } // 소수력 방류량 if
				 * ((int) suCalcUtil.getDouble(aOrg.get(i).getF()) == 0 && (int)
				 * suCalcUtil.getDouble(aOrg.get(i - 1).getF()) > 0) {
				 * aOrg.get(i).setF(aOrg.get(i - 1).getF()); } // 비상 방류량 if
				 * ((int) suCalcUtil.getDouble(aOrg.get(i).getQ()) == 0 && (int)
				 * suCalcUtil.getDouble(aOrg.get(i - 1).getQ()) > 0) {
				 * aOrg.get(i).setQ(aOrg.get(i - 1).getQ()); etcQty =
				 * suCalcUtil.getDouble(aOrg.get(i).getQ()); }
				 */
			}
			if ((int) suCalcUtil.getDouble(aOrg.get(i).getC()) == -1) {
				aOrg.get(i).setC("0");
			}

			int tFirstOpen = (int) suCalcUtil.getDouble(aOrg.get(i).getD());
			int tSecondOpen = (int) suCalcUtil.getDouble(aOrg.get(i).getE());
			// 수문방류량
			// double tV = suCalcUtil.calcGateFlowByVLOOKUP(lookupTable,
			// tFirstOpen, tSecondOpen, tPrevWaterLevel, 1);
			// double tV = suCalcUtil.calcGateFlowByHLOOKUP(lookupTable,
			// tFirstOpen, tSecondOpen, tPrevWaterLevel, -8);
			double tV = suCalcUtil.calcGateFlowByTable(lookupTable, tFirstOpen, tSecondOpen, tPrevWaterLevel);
			aOrg.get(i).setG(String.format("%.1f", tV));

			// 수문보정계수
			double tCons1 = this.getVarDouble(session, plantCode, 3)
					* suCalcUtil.getDouble(aOrg.get(i).getG() == null ? "0" : aOrg.get(i).getG());

			// 소수력보정계수
			double tCons2 = this.getVarDouble(session, plantCode, 4)
					* suCalcUtil.getDouble(aOrg.get(i).getF() == null ? "0" : aOrg.get(i).getF());

			// 저수량(톤)
			double tTon = tPrevTon + (((suCalcUtil.getDouble(aOrg.get(i).getOther())
					+ suCalcUtil.getDouble(aOrg.get(i).getC()) * this.getVarDouble(session, plantCode, 2) - etcQty)
					// - tCons1 - tCons2) * 3600;
					- (tCons2) - (tCons1)) * 3600);
			tPrevTon = tTon;
			aOrg.get(i).setJ(suCalcUtil.format((double) tTon));// String.format("%.2f",tTon));

			// 저수위(예측)
			aOrg.get(i).setI(String.format("%.2f", suCalcUtil.calcIHPRE(tTon)));

			// 총방류량 계산 '수문방류량 + 비상방류량 + 소수력방류량'
			aOrg.get(i).setH(String.format("%.1f",
					suCalcUtil.getDouble(aOrg.get(i).getF()) + etcQty + suCalcUtil.getDouble(aOrg.get(i).getG())));
		}
	}

	/*******************************************************************************
	 * 합천댐 데이터 계산 메서드
	 * 
	 * @author 노소라
	 * @since 2022-04-15
	 * @serial SU02DTO
	 * @param session
	 *            : HttpSession
	 * @param aEdit
	 *            : List<Su02DTO>
	 * @param aOrg
	 *            : List<Su02DTO>
	 * @param plantCode
	 *            : 댐구분코드
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	public void calculate4(HttpSession session, List<Su02DTO> aEdit, List<Su02DTO> aOrg, String plantCode) {
		if (aEdit != null && !aEdit.equals(aOrg)) {
			// copy editable values into aOrg;
			for (int i = 1; i < aEdit.size(); i++) {
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setC(aEdit.get(i).getC());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setOther(aEdit.get(i).getOther());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setD(aEdit.get(i).getD());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setE(aEdit.get(i).getE());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setF(aEdit.get(i).getF());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setG(aEdit.get(i).getG());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setH(aEdit.get(i).getH());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setS(aEdit.get(i).getS());
			}
		}

		double tPrevWaterLevel;
		double tPrevTon = suCalcUtil.getDouble(aOrg.get(0).getL());
		aOrg.get(0).setL(suCalcUtil.format(Math.round(tPrevTon)));

		// 전수비
		double tCons0 = 0.0;
		if (session.getAttribute(plantCode + "Wsr") != null) {
			tCons0 = suCalcUtil.getDouble((String) session.getAttribute(plantCode + "Wsr"));
		}

		for (int i = 1; i < aOrg.size(); i++) {

			tPrevWaterLevel = suCalcUtil.getDouble(aOrg.get(i - 1).getK());

			// 비상방류량
			double etcQty = suCalcUtil.getDouble(aOrg.get(i).getS());

			// 수문방류량
			double tV = suCalcUtil.calcHCOUTLET(tPrevWaterLevel, suCalcUtil.getDouble(aOrg.get(i).getD()), 1)
					+ suCalcUtil.calcHCOUTLET(tPrevWaterLevel, suCalcUtil.getDouble(aOrg.get(i).getE()), 2)
					+ suCalcUtil.calcHCOUTLET(tPrevWaterLevel, suCalcUtil.getDouble(aOrg.get(i).getF()), 3)
					+ suCalcUtil.calcHCOUTLET(tPrevWaterLevel, suCalcUtil.getDouble(aOrg.get(i).getG()), 4);
			aOrg.get(i).setI(String.format("%.1f", tV));

			// 수문 방류량 실적이 있다면 실적 데이터 IN
			if (aOrg.get(i).getO() != null) {
				aOrg.get(i).setI(aOrg.get(i).getO());
			} else {
				// 없다면 이전 예측자료 데이터 예측 데이터 IN
				// 20240401 jgs 미래 데이터 사용수량 계산 (발전량 * 1000 * 전수비 / 3600)
				if ((int) suCalcUtil.getDouble(aOrg.get(i).getB()) > 0
						&& (int) suCalcUtil.getDouble(aOrg.get(i).getC()) == -1 && tCons0 > 0) {
					aOrg.get(i).setC(
							String.format("%.1f", suCalcUtil.getDouble(aOrg.get(i).getB()) * 1000 * tCons0 / 3600));
				}
			}
			if ((int) suCalcUtil.getDouble(aOrg.get(i).getC()) == -1) {
				aOrg.get(i).setC("0");
			}

			// 수문보정계수
			double tCons1 = this.getVarDouble(session, plantCode, 3)
					* suCalcUtil.getDouble(aOrg.get(i).getI() == null ? "0" : aOrg.get(i).getI());

			// 소수력보정계수
			double tCons2 = this.getVarDouble(session, plantCode, 4)
					* suCalcUtil.getDouble(aOrg.get(i).getH() == null ? "0" : aOrg.get(i).getH());

			// 저수량(톤)
			double tTon = tPrevTon + ((suCalcUtil.getDouble(aOrg.get(i).getOther())
					+ suCalcUtil.getDouble(aOrg.get(i).getC()) * this.getVarDouble(session, plantCode, 2) - etcQty)
					- tCons1 - tCons2) * 3600;
			tPrevTon = tTon;
			aOrg.get(i).setL(suCalcUtil.format((double) tTon));// String.format("%.2f",tTon));

			// 저수위(예측)
			aOrg.get(i).setK(String.format("%.2f", suCalcUtil.calcHCPRE(tTon)));

			// 총방류량
			aOrg.get(i).setJ(String.format("%.1f", (suCalcUtil.getDouble(aOrg.get(i).getI())
					+ suCalcUtil.getDouble(aOrg.get(i).getH()) + suCalcUtil.getDouble(aOrg.get(i).getS()))));
		}
	}

	/*******************************************************************************
	 * 주암댐 데이터 계산 메서드
	 * 
	 * @author 노소라
	 * @since 2022-04-15
	 * @serial SU02DTO
	 * @param session
	 *            : HttpSession
	 * @param aEdit
	 *            : List<Su02DTO>
	 * @param aOrg
	 *            : List<Su02DTO>
	 * @param plantCode
	 *            : 댐구분코드
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	public void calculate5(HttpSession session, List<Su02DTO> aEdit, List<Su02DTO> aOrg, String plantCode) {
		if (aEdit != null && !aEdit.equals(aOrg)) {
			// copy editable values into aOrg;
			for (int i = 1; i < aEdit.size(); i++) {
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setC(aEdit.get(i).getC());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setOther(aEdit.get(i).getOther());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setD(aEdit.get(i).getD());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setE(aEdit.get(i).getE());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setF(aEdit.get(i).getF());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setG(aEdit.get(i).getG());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setR(aEdit.get(i).getR());
			}
		}

		double tPrevWaterLevel;
		double tPrevTon = suCalcUtil.getDouble(aOrg.get(0).getJ());
		aOrg.get(0).setJ(suCalcUtil.format(Math.round(tPrevTon)));

		// 전수비
		double tCons0 = 0.0;
		if (session.getAttribute(plantCode + "Wsr") != null) {
			tCons0 = suCalcUtil.getDouble((String) session.getAttribute(plantCode + "Wsr"));
		}

		for (int i = 1; i < aOrg.size(); i++) {

			tPrevWaterLevel = suCalcUtil.getDouble(aOrg.get(i - 1).getI());

			int tFirstOpen = (int) suCalcUtil.getDouble(aOrg.get(i).getD());
			double[][] lookupTable = null;

			try {
				lookupTable = load(
						new File(session.getServletContext().getResource("/").getPath() + "\\resources\\table"),
						"ja_flow_volume.csv");
			} catch (IOException ioe) {
				System.err.println(this.getClass().getName() + " : Load Exception");
			}

			// 비상방류량
			double etcQty = suCalcUtil.getDouble(aOrg.get(i).getR());

			// 수문방류량
			double tV = suCalcUtil.calcGateFlowByVLOOKUP(lookupTable, tFirstOpen, tPrevWaterLevel, -8);
			aOrg.get(i).setH(String.format("%.1f", tV));

			// 수문 방류량 실적이 있다면 실적 데이터 IN
			if (aOrg.get(i).getL() != null) {
				aOrg.get(i).setH(aOrg.get(i).getL());
			} else {
				// 없다면 이전 예측자료 데이터 예측 데이터 IN
				// 20240401 jgs 미래 데이터 사용수량 계산 (발전량 * 1000 * 전수비 / 3600)
				if ((int) suCalcUtil.getDouble(aOrg.get(i).getB()) > 0
						&& (int) suCalcUtil.getDouble(aOrg.get(i).getC()) == -1 && tCons0 > 0) {
					aOrg.get(i).setC(
							String.format("%.1f", suCalcUtil.getDouble(aOrg.get(i).getB()) * 1000 * tCons0 / 3600));
				}
			}
			if ((int) suCalcUtil.getDouble(aOrg.get(i).getC()) == -1) {
				aOrg.get(i).setC("0");
			}

			// 수문보정계수
			double tCons1 = this.getVarDouble(session, plantCode, 4)
					* suCalcUtil.getDouble(aOrg.get(i).getH() == null ? "0" : aOrg.get(i).getH());

			// 저수량(톤)
			double tTon = tPrevTon + ((suCalcUtil.getDouble(aOrg.get(i).getOther())
					+ suCalcUtil.getDouble(aOrg.get(i).getC()) * this.getVarDouble(session, plantCode, 3) - etcQty)
					- (suCalcUtil.getDouble(aOrg.get(i).getF()) * this.getVarDouble(session, plantCode, 2))
					- (suCalcUtil.getDouble(aOrg.get(i).getE()) + suCalcUtil.getDouble(aOrg.get(i).getG())) - tCons1)
					* 3600;
			tPrevTon = tTon;

			aOrg.get(i).setJ(suCalcUtil.format((double) tTon));// String.format("%.2f",tTon));

			// 저수위(예측)
			aOrg.get(i).setI(String.format("%.2f", suCalcUtil.calcJAPRE(tTon)));

		}
	}

	/*******************************************************************************
	 * 충주댐 데이터 계산 메서드
	 * 
	 * @author 최범석
	 * @since 2022-07-20
	 * @serial SU02DTO
	 * @param session
	 *            : HttpSession
	 * @param aEdit
	 *            : List<Su02DTO>
	 * @param aOrg
	 *            : List<Su02DTO>
	 * @param plantCode
	 *            : 댐구분코드
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	public void calculate6(HttpSession session, List<Su02DTO> aEdit, List<Su02DTO> aOrg, String plantCode) {
		if (aEdit != null && !aEdit.equals(aOrg)) {
			// copy editable values into aOrg;
			for (int i = 1; i < aEdit.size(); i++) {
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setC(aEdit.get(i).getC());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setOther(aEdit.get(i).getOther());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setD(aEdit.get(i).getD());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setE(aEdit.get(i).getE());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setF(aEdit.get(i).getF());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setG(aEdit.get(i).getG());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setH(aEdit.get(i).getH());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setI(aEdit.get(i).getI());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setJ(aEdit.get(i).getJ());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setK(aEdit.get(i).getK());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setL(aEdit.get(i).getL());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setM(aEdit.get(i).getM());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setN(aEdit.get(i).getN());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setO(aEdit.get(i).getO());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setP(aEdit.get(i).getP());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setQ(aEdit.get(i).getQ());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setR(aEdit.get(i).getR());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setS(aEdit.get(i).getS());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setT(aEdit.get(i).getT());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setU(aEdit.get(i).getU());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setV(aEdit.get(i).getV());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setW(aEdit.get(i).getW());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setX(aEdit.get(i).getX());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setY(aEdit.get(i).getY());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setAb(aEdit.get(i).getAb());
				aOrg.get(Integer.parseInt(aEdit.get(i).getKey())).setAc(aEdit.get(i).getAc());
			}
		}
		double tPrevWaterLevel;
		double tPrevTon = suCalcUtil.getDouble(aOrg.get(0).getAe());
		aOrg.get(0).setAe(suCalcUtil.format(Math.round(tPrevTon)));
		tPrevTon = suCalcUtil.getDouble(aOrg.get(1).getAe());
		aOrg.get(1).setAe(suCalcUtil.format(Math.round(tPrevTon)));
		aOrg.get(1).setAd(String.format("%.2f", suCalcUtil.calcCJPRE(tPrevTon / 1000000)));

		// 전수비
		double tCons0 = 0.0;
		if (session.getAttribute(plantCode + "Wsr") != null) {
			tCons0 = suCalcUtil.getDouble((String) session.getAttribute(plantCode + "Wsr"));
		}

		double tV = 0.0;
		double[][] lookupFlowTable = null;
		double[][] lookupGenTable = null;
		ArrayList<Integer> listOpen = new ArrayList<Integer>();

		try {
			lookupFlowTable = load(
					new File(session.getServletContext().getResource("/").getPath() + "\\resources\\table"),
					"cj_flow_volume.csv");
			lookupGenTable = load(
					new File(session.getServletContext().getResource("/").getPath() + "\\resources\\table"),
					"cj_gen_volume.csv");
		} catch (IOException ioe) {
			System.err.println(this.getClass().getName() + " : Load Exception");
		}

		for (int i = 2; i < aOrg.size(); i++) {
			tPrevWaterLevel = suCalcUtil.getDouble(aOrg.get(i - 1).getAd());

			// 수문방류량
			if (suCalcUtil.getDouble(aOrg.get(i).getAf()) > 0) {
				tV = suCalcUtil.getDouble(aOrg.get(i).getAh());
			} else {
				tV = 0.0;
				listOpen = new ArrayList<Integer>();
				listOpen.add((int) suCalcUtil.getDouble(aOrg.get(i).getD()));
				listOpen.add((int) suCalcUtil.getDouble(aOrg.get(i).getE()));
				listOpen.add((int) suCalcUtil.getDouble(aOrg.get(i).getF()));
				listOpen.add((int) suCalcUtil.getDouble(aOrg.get(i).getG()));
				listOpen.add((int) suCalcUtil.getDouble(aOrg.get(i).getH()));
				listOpen.add((int) suCalcUtil.getDouble(aOrg.get(i).getI()));
				listOpen.add((int) suCalcUtil.getDouble(aOrg.get(i).getJ()));
				listOpen.add((int) suCalcUtil.getDouble(aOrg.get(i).getK()));
				listOpen.add((int) suCalcUtil.getDouble(aOrg.get(i).getL()));
				listOpen.add((int) suCalcUtil.getDouble(aOrg.get(i).getM()));
				listOpen.add((int) suCalcUtil.getDouble(aOrg.get(i).getN()));
				listOpen.add((int) suCalcUtil.getDouble(aOrg.get(i).getO()));
				listOpen.add((int) suCalcUtil.getDouble(aOrg.get(i).getP()));
				listOpen.add((int) suCalcUtil.getDouble(aOrg.get(i).getQ()));
				listOpen.add((int) suCalcUtil.getDouble(aOrg.get(i).getR()));
				listOpen.add((int) suCalcUtil.getDouble(aOrg.get(i).getS()));
				listOpen.add((int) suCalcUtil.getDouble(aOrg.get(i).getT()));
				listOpen.add((int) suCalcUtil.getDouble(aOrg.get(i).getU()));
				listOpen.add((int) suCalcUtil.getDouble(aOrg.get(i).getV()));
				listOpen.add((int) suCalcUtil.getDouble(aOrg.get(i).getW()));

				for (int k = 0; k < listOpen.size(); k++) {
					tV += suCalcUtil.calcCJGateFlow(lookupFlowTable, listOpen.get(k), tPrevWaterLevel);
				}
			}
			aOrg.get(i).setAa(String.format("%.1f", tV));

			if (aOrg.get(i).getAh() != null && aOrg.get(i).getAh() != "0"
					&& (suCalcUtil.getDouble(aOrg.get(i).getAf()) > 0)) {
				aOrg.get(i).setAa(aOrg.get(i).getAh());
			} else {
				// 없다면 이전 예측자료 데이터 예측 데이터 IN
				// 20240401 jgs 미래 데이터 사용수량 계산 (발전량 * 1000 * 전수비 / 3600)
				if ((int) suCalcUtil.getDouble(aOrg.get(i).getB()) > 0
						&& (int) suCalcUtil.getDouble(aOrg.get(i).getC()) == -1 && tCons0 > 0) {
					aOrg.get(i).setC(
							String.format("%.1f", suCalcUtil.getDouble(aOrg.get(i).getB()) * 1000 * tCons0 / 3600));
				}
			}
			if ((int) suCalcUtil.getDouble(aOrg.get(i).getC()) == -1) {
				aOrg.get(i).setC("0");
			}

			// 수문보정계수
			double tCons1 = this.getVarDouble(session, plantCode, 5)
					* suCalcUtil.getDouble(aOrg.get(i).getAh() == null ? "0" : aOrg.get(i).getAh());
			if (tV > 0) {
				tCons1 = this.getVarDouble(session, plantCode, 5) * tV;
			}

			// 총 방류량
			double totalQty = suCalcUtil.getDouble(aOrg.get(i).getX()) + suCalcUtil.getDouble(aOrg.get(i).getAa())
					+ suCalcUtil.getDouble(aOrg.get(i).getAb()) + suCalcUtil.getDouble(aOrg.get(i).getAc());
			aOrg.get(i).setZ(String.format("%.1f", totalQty));

			// 발전 방류량
			double genQty = suCalcUtil.calcCJGenQty(lookupGenTable, aOrg, i);

			// 저수량(톤)
			double tTon = tPrevTon + (((suCalcUtil.getDouble(aOrg.get(i).getOther())
					+ genQty * this.getVarDouble(session, plantCode, 3)) - suCalcUtil.getDouble(aOrg.get(i).getAc())
					+ suCalcUtil.getDouble(aOrg.get(i).getY()) * this.getVarDouble(session, plantCode, 4)
					- ((tCons1) // 수문방류량
							+ suCalcUtil.getDouble(aOrg.get(i).getAb())
							+ (suCalcUtil.getDouble(aOrg.get(i).getX()) * this.getVarDouble(session, plantCode, 2))))
					* 3600);
			tPrevTon = tTon;
			aOrg.get(i).setAe(suCalcUtil.format((double) tTon));// String.format("%.2f",tTon));

			// 저수위(예측)
			aOrg.get(i).setAd(String.format("%.2f", suCalcUtil.calcCJPRE(tTon / 1000000)));
		}
	}

	/*******************************************************************************
	 * 대청댐 조정지 수위예측 보정계수 계산 메서드
	 * 
	 * @author 최범석
	 * @since 2022-07-18
	 * @serial SU02DTO
	 * @param aOrg
	 *            : List<Su02DTO>
	 * @param calcCondition
	 *            : 보정계수 계산일 수
	 * @return dblFact : double[] 보정계수를 담은 배열
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	public double[] factCalc1(List<Su02DTO> aOrg, String calcCondition) {
		if (aOrg == null || calcCondition == null) {
			return null;
		}
		double dblK1 = 0.5;
		double dblK2 = 0.5;
		double dblK3 = 0.5;
		double dblOpt = 9999.0;
		double dblK1InitNum = 0.0;
		double dblK2InitNum = 0.0;
		double dblK3InitNum = 0.0;
		double dblSfw = 0.0;
		double dblSse = 0.0;
		double dblMse = 0.0;
		double dblLev = 0.0;
		double dblFact[] = { dblK1, dblK2, dblK3 };
		double sfw = suCalcUtil.getDouble(aOrg.get(0).getK().replaceAll("\\,", ""));
		int maxCnt = 25;

		if ("2".equals(calcCondition)) {
			maxCnt = 49;
		} else if ("3".equals(calcCondition)) {
			maxCnt = 73;
		}

		int cnt1 = 0;
		int cnt2 = 0;
		int cnt3 = 0;
		// 보정계수 계산이 필요없는 경우(모든 값이 0일경우) 계산로직이 여러번 반복되지 않도록 값 설정
		for (int i = 1; i < maxCnt; i++) {
			if (suCalcUtil.getDouble(aOrg.get(i).getF()) == 0.0) {
				cnt1++;
			}
			if (suCalcUtil.getDouble(aOrg.get(i).getC()) == 0.0) {
				cnt2++;
			}
			if (suCalcUtil.getDouble(aOrg.get(i).getI()) == 0.0) {
				cnt3++;
			}
			// 실제 저수위 값이 null일 경우 0으로 변경(예측 수위 계산시 에러 방지)
			if (aOrg.get(i).getL() == null) {
				aOrg.get(i).setL("0");
			}
		}

		if (cnt1 == maxCnt - 1) {
			dblK1InitNum = 1.0;
			dblK1 = 0.0;
		}
		if (cnt2 == maxCnt - 1) {
			dblK2InitNum = 1.0;
			dblK2 = 0.0;
		}
		if (cnt3 == maxCnt - 1) {
			dblK3InitNum = 1.0;
			dblK3 = 0.0;
		}

		// 보정계수 계산 로직
		for (double k1 = dblK1InitNum; k1 <= 1.0; k1 += 0.01) {

			for (double k2 = dblK2InitNum; k2 <= 1.0; k2 += 0.01) {

				for (double k3 = dblK3InitNum; k3 <= 1.0; k3 += 0.01) {
					dblSfw = sfw;
					dblSse = 0;

					for (int i = 1; i < maxCnt; i++) {
						dblSfw += ((suCalcUtil.getDouble(aOrg.get(i).getS())
								+ suCalcUtil.getDouble(aOrg.get(i).getC()) * (dblK2 + k2))
								- suCalcUtil.getDouble(aOrg.get(i).getG())
								- (suCalcUtil.getDouble(aOrg.get(i).getF()) * (dblK1 + k1))
								- (suCalcUtil.getDouble(aOrg.get(i).getI()) * (dblK3 + k3))) * 3600;
						dblLev = suCalcUtil.calcDCPRE(dblSfw);
						dblSse += Math.pow(dblLev - suCalcUtil.getDouble(aOrg.get(i).getL()), 2);
					}

					dblMse = dblSse / 8.0f;

					if (dblOpt > dblMse) {
						dblOpt = dblMse;
						dblFact[0] = dblK1 + k1;
						dblFact[1] = dblK2 + k2;
						dblFact[2] = dblK3 + k3;
					}

				}
			}
		}

		return dblFact;
	}

	/*******************************************************************************
	 * 안동댐 조정지 수위예측 보정계수 계산 메서드
	 * 
	 * @author 최범석
	 * @since 2022-07-18
	 * @serial SU02DTO
	 * @param aOrg
	 *            : List<Su02DTO>
	 * @param calcCondition
	 *            : 보정계수 계산일 수
	 * @return dblFact : double[] 보정계수를 담은 배열
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	public double[] factCalc2(List<Su02DTO> aOrg, String calcCondition) {
		if (aOrg == null || calcCondition == null) {
			return null;
		}
		double dblK1 = 0.5;
		double dblK2 = 0.5;
		double dblK3 = 0.5;
		double dblOpt = 9999.0;
		double dblK1InitNum = 0.0;
		double dblK2InitNum = 0.0;
		double dblK3InitNum = 0.0;
		double dblSfw = 0.0;
		double dblSse = 0.0;
		double dblMse = 0.0;
		double dblLev = 0.0;
		double dblFact[] = { dblK1, dblK2, dblK3 };
		double sfw = suCalcUtil.getDouble(aOrg.get(0).getJ().replaceAll("\\,", ""));
		int maxCnt = 25;

		if ("2".equals(calcCondition)) {
			maxCnt = 49;
		} else if ("3".equals(calcCondition)) {
			maxCnt = 73;
		}

		int cnt1 = 0;
		int cnt2 = 0;
		int cnt3 = 0;
		// 보정계수 계산이 필요없는 경우(모든 값이 0일경우) 계산로직이 여러번 반복되지 않도록 값 설정
		for (int i = 1; i < maxCnt; i++) {
			if (suCalcUtil.getDouble(aOrg.get(i).getC()) == 0.0) {
				cnt1++;
			}
			if (suCalcUtil.getDouble(aOrg.get(i).getG()) == 0.0) {
				cnt2++;
			}
			if (suCalcUtil.getDouble(aOrg.get(i).getF()) == 0.0) {
				cnt3++;
			}
			// 실제 저수위 값이 null일 경우 0으로 변경(예측 수위 계산시 에러 방지)
			if (aOrg.get(i).getK() == null) {
				aOrg.get(i).setK("0");
			}
		}

		if (cnt1 == maxCnt - 1) {
			dblK1InitNum = 1.0;
			dblK1 = 0.0;
		}
		if (cnt2 == maxCnt - 1) {
			dblK2InitNum = 1.0;
			dblK2 = 0.0;
		}
		if (cnt3 == maxCnt - 1) {
			dblK3InitNum = 1.0;
			dblK3 = 0.0;
		}

		// 보정계수 계산 로직
		for (double k1 = dblK1InitNum; k1 <= 1.0; k1 += 0.01) {

			for (double k2 = dblK2InitNum; k2 <= 1.0; k2 += 0.01) {

				for (double k3 = dblK3InitNum; k3 <= 1.0; k3 += 0.01) {
					dblSfw = sfw;
					dblSse = 0;

					for (int i = 1; i < maxCnt; i++) {
						dblSfw += ((suCalcUtil.getDouble(aOrg.get(i).getQ())
								+ suCalcUtil.getDouble(aOrg.get(i).getC()) * (dblK1 + k1))
								- (suCalcUtil.getDouble(aOrg.get(i).getG()) * (dblK2 + k2))
								- (suCalcUtil.getDouble(aOrg.get(i).getF()) * (dblK3 + k3))) * 3600;
						dblLev = suCalcUtil.calcADPRE(dblSfw);
						dblSse += Math.pow(dblLev - suCalcUtil.getDouble(aOrg.get(i).getK()), 2);
					}

					dblMse = dblSse / 8.0f;

					if (dblOpt > dblMse) {
						dblOpt = dblMse;
						dblFact[0] = dblK1 + k1;
						dblFact[1] = dblK2 + k2;
						dblFact[2] = dblK3 + k3;
					}

				}
			}
		}

		return dblFact;
	}

	/*******************************************************************************
	 * 임하댐 조정지 수위예측 보정계수 계산 메서드
	 * 
	 * @author 최범석
	 * @since 2022-07-18
	 * @serial SU02DTO
	 * @param aOrg
	 *            : List<Su02DTO>
	 * @param calcCondition
	 *            : 보정계수 계산일 수
	 * @return dblFact : double[] 보정계수를 담은 배열
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	public double[] factCalc3(List<Su02DTO> aOrg, String calcCondition) {
		if (aOrg == null || calcCondition == null) {
			return null;
		}
		double dblK1 = 0.5;
		double dblK2 = 0.5;
		double dblK3 = 0.5;
		double dblOpt = 9999.0;
		double dblK1InitNum = 0.0;
		double dblK2InitNum = 0.0;
		double dblK3InitNum = 0.0;
		double dblSfw = 0.0;
		double dblSse = 0.0;
		double dblMse = 0.0;
		double dblLev = 0.0;
		double dblFact[] = { dblK1, dblK2, dblK3 };
		double sfw = suCalcUtil.getDouble(aOrg.get(0).getJ().replaceAll("\\,", ""));
		int maxCnt = 25;

		if ("2".equals(calcCondition)) {
			maxCnt = 49;
		} else if ("3".equals(calcCondition)) {
			maxCnt = 73;
		}
		int cnt1 = 0;
		int cnt2 = 0;
		int cnt3 = 0;
		// 보정계수 계산이 필요없는 경우(모든 값이 0일경우) 계산로직이 여러번 반복되지 않도록 값 설정
		for (int i = 1; i < maxCnt; i++) {
			if (suCalcUtil.getDouble(aOrg.get(i).getC()) == 0.0) {
				cnt1++;
			}
			if (suCalcUtil.getDouble(aOrg.get(i).getG()) == 0.0) {
				cnt2++;
			}
			if (suCalcUtil.getDouble(aOrg.get(i).getF()) == 0.0) {
				cnt3++;
			}
			// 실제 저수위 값이 null일 경우 0으로 변경(예측 수위 계산시 에러 방지)
			if (aOrg.get(i).getK() == null) {
				aOrg.get(i).setK("0");
			}
		}

		if (cnt1 == maxCnt - 1) {
			dblK1InitNum = 1.0;
			dblK1 = 0.0;
		}
		if (cnt2 == maxCnt - 1) {
			dblK2InitNum = 1.0;
			dblK2 = 0.0;
		}
		if (cnt3 == maxCnt - 1) {
			dblK3InitNum = 1.0;
			dblK3 = 0.0;
		}

		// 보정계수 계산 로직
		for (double k1 = dblK1InitNum; k1 <= 1.0; k1 += 0.01) {

			for (double k2 = dblK2InitNum; k2 <= 1.0; k2 += 0.01) {

				for (double k3 = dblK3InitNum; k3 <= 1.0; k3 += 0.01) {
					dblSfw = sfw;
					dblSse = 0;

					for (int i = 1; i < maxCnt; i++) {
						dblSfw += ((suCalcUtil.getDouble(aOrg.get(i).getQ())
								+ suCalcUtil.getDouble(aOrg.get(i).getC()) * (dblK1 + k1))
								- (suCalcUtil.getDouble(aOrg.get(i).getG()) * (dblK2 + k2))
								- (suCalcUtil.getDouble(aOrg.get(i).getF()) * (dblK3 + k3))) * 3600;
						dblLev = suCalcUtil.calcIHPRE(dblSfw);
						dblSse += Math.pow(dblLev - suCalcUtil.getDouble(aOrg.get(i).getK()), 2);
					}

					dblMse = dblSse / 8.0f;

					if (dblOpt > dblMse) {
						dblOpt = dblMse;
						dblFact[0] = dblK1 + k1;
						dblFact[1] = dblK2 + k2;
						dblFact[2] = dblK3 + k3;
					}

				}
			}
		}

		return dblFact;
	}

	/*******************************************************************************
	 * 합천댐 조정지 수위예측 보정계수 계산 메서드
	 * 
	 * @author 최범석
	 * @since 2022-07-18
	 * @serial SU02DTO
	 * @param aOrg
	 *            : List<Su02DTO>
	 * @param calcCondition
	 *            : 보정계수 계산일 수
	 * @return dblFact : double[] 보정계수를 담은 배열
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	public double[] factCalc4(List<Su02DTO> aOrg, String calcCondition) {
		if (aOrg == null || calcCondition == null) {
			return null;
		}
		double dblK1 = 0.5;
		double dblK2 = 0.5;
		double dblK3 = 0.5;
		double dblOpt = 9999.0;
		double dblK1InitNum = 0.0;
		double dblK2InitNum = 0.0;
		double dblK3InitNum = 0.0;
		double dblSfw = 0.0;
		double dblSse = 0.0;
		double dblMse = 0.0;
		double dblLev = 0.0;
		double dblFact[] = { dblK1, dblK2, dblK3 };
		double sfw = suCalcUtil.getDouble(aOrg.get(0).getL().replaceAll("\\,", ""));
		int maxCnt = 25;

		if ("2".equals(calcCondition)) {
			maxCnt = 49;
		} else if ("3".equals(calcCondition)) {
			maxCnt = 73;
		}
		int cnt1 = 0;
		int cnt2 = 0;
		int cnt3 = 0;
		// 보정계수 계산이 필요없는 경우(모든 값이 0일경우) 계산로직이 여러번 반복되지 않도록 값 설정
		for (int i = 1; i < maxCnt; i++) {
			if (suCalcUtil.getDouble(aOrg.get(i).getC()) == 0.0) {
				cnt1++;
			}
			if (suCalcUtil.getDouble(aOrg.get(i).getI()) == 0.0) {
				cnt2++;
			}
			if (suCalcUtil.getDouble(aOrg.get(i).getH()) == 0.0) {
				cnt3++;
			}
			// 실제 저수위 값이 null일 경우 0으로 변경(예측 수위 계산시 에러 방지)
			if (aOrg.get(i).getM() == null) {
				aOrg.get(i).setM("0");
			}
		}

		if (cnt1 == maxCnt - 1) {
			dblK1InitNum = 1.0;
			dblK1 = 0.0;
		}
		if (cnt2 == maxCnt - 1) {
			dblK2InitNum = 1.0;
			dblK2 = 0.0;
		}
		if (cnt3 == maxCnt - 1) {
			dblK3InitNum = 1.0;
			dblK3 = 0.0;
		}

		// 보정계수 계산 로직
		for (double k1 = dblK1InitNum; k1 <= 1.0; k1 += 0.01) {

			for (double k2 = dblK2InitNum; k2 <= 1.0; k2 += 0.01) {

				for (double k3 = dblK3InitNum; k3 <= 1.0; k3 += 0.01) {
					dblSfw = sfw;
					dblSse = 0;

					for (int i = 1; i < maxCnt; i++) {
						dblSfw += ((suCalcUtil.getDouble(aOrg.get(i).getS())
								+ suCalcUtil.getDouble(aOrg.get(i).getC()) * (dblK1 + k1))
								- (suCalcUtil.getDouble(aOrg.get(i).getI()) * (dblK2 + k2))
								- (suCalcUtil.getDouble(aOrg.get(i).getH()) * (dblK3 + k3))) * 3600;
						dblLev = suCalcUtil.calcHCPRE(dblSfw);
						dblSse += Math.pow(dblLev - suCalcUtil.getDouble(aOrg.get(i).getM()), 2);
					}

					dblMse = dblSse / 8.0f;

					if (dblOpt > dblMse) {
						dblOpt = dblMse;
						dblFact[0] = dblK1 + k1;
						dblFact[1] = dblK2 + k2;
						dblFact[2] = dblK3 + k3;
					}

				}
			}
		}

		return dblFact;
	}

	/*******************************************************************************
	 * 주암댐 조정지 수위예측 보정계수 계산 메서드
	 * 
	 * @author 최범석
	 * @since 2022-07-18
	 * @serial SU02DTO
	 * @param aOrg
	 *            : List<Su02DTO>
	 * @param calcCondition
	 *            : 보정계수 계산일 수
	 * @return dblFact : double[] 보정계수를 담은 배열
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	public double[] factCalc5(List<Su02DTO> aOrg, String calcCondition) {
		if (aOrg == null || calcCondition == null) {
			return null;
		}
		double dblK1 = 0.5;
		double dblK2 = 0.5;
		double dblK3 = 0.5;
		double dblOpt = 9999.0;
		double dblK1InitNum = 0.0;
		double dblK2InitNum = 0.0;
		double dblK3InitNum = 0.0;
		double dblSfw = 0.0;
		double dblSse = 0.0;
		double dblMse = 0.0;
		double dblLev = 0.0;
		double dblFact[] = { dblK1, dblK2, dblK3 };
		double sfw = suCalcUtil.getDouble(aOrg.get(0).getJ().replaceAll("\\,", ""));
		int maxCnt = 25;

		if ("2".equals(calcCondition)) {
			maxCnt = 49;
		} else if ("3".equals(calcCondition)) {
			maxCnt = 73;
		}

		int cnt1 = 0;
		int cnt2 = 0;
		int cnt3 = 0;
		// 보정계수 계산이 필요없는 경우(모든 값이 0일경우) 계산로직이 여러번 반복되지 않도록 값 설정
		for (int i = 1; i < maxCnt; i++) {
			if (suCalcUtil.getDouble(aOrg.get(i).getF()) == 0.0) {
				cnt1++;
			}
			if (suCalcUtil.getDouble(aOrg.get(i).getC()) == 0.0) {
				cnt2++;
			}
			if (suCalcUtil.getDouble(aOrg.get(i).getH()) == 0.0) {
				cnt3++;
			}
			// 실제 저수위 값이 null일 경우 0으로 변경(예측 수위 계산시 에러 방지)
			if (aOrg.get(i).getK() == null) {
				aOrg.get(i).setK("0");
			}
		}

		if (cnt1 == maxCnt - 1) {
			dblK1InitNum = 1.0;
			dblK1 = 0.0;
		}
		if (cnt2 == maxCnt - 1) {
			dblK2InitNum = 1.0;
			dblK2 = 0.0;
		}
		if (cnt3 == maxCnt - 1) {
			dblK3InitNum = 1.0;
			dblK3 = 0.0;
		}

		// 보정계수 계산 로직
		for (double k1 = dblK1InitNum; k1 <= 1.0; k1 += 0.01) {

			for (double k2 = dblK2InitNum; k2 <= 1.0; k2 += 0.01) {

				for (double k3 = dblK3InitNum; k3 <= 1.0; k3 += 0.01) {
					dblSfw = sfw;
					dblSse = 0;

					for (int i = 1; i < maxCnt; i++) {
						dblSfw += ((suCalcUtil.getDouble(aOrg.get(i).getR())
								+ suCalcUtil.getDouble(aOrg.get(i).getC()) * (dblK2 + k2))
								- suCalcUtil.getDouble(aOrg.get(i).getE()) - suCalcUtil.getDouble(aOrg.get(i).getG())
								- (suCalcUtil.getDouble(aOrg.get(i).getF()) * (dblK1 + k1))
								- (suCalcUtil.getDouble(aOrg.get(i).getH()) * (dblK3 + k3))) * 3600;
						dblLev = suCalcUtil.calcJAPRE(dblSfw);
						dblSse += Math.pow(dblLev - suCalcUtil.getDouble(aOrg.get(i).getK()), 2);
					}

					dblMse = dblSse / 8.0f;

					if (dblOpt > dblMse) {
						dblOpt = dblMse;
						dblFact[0] = dblK1 + k1;
						dblFact[1] = dblK2 + k2;
						dblFact[2] = dblK3 + k3;
					}

				}
			}
		}

		return dblFact;
	}

	/*******************************************************************************
	 * 충주댐 조정지 수위예측 보정계수 계산 메서드
	 * 
	 * @author 최범석
	 * @since 2022-07-21
	 * @serial SU02DTO
	 * @param session
	 *            : HttpSession
	 * @param aOrg
	 *            : List<Su02DTO>
	 * @param calcCondition
	 *            : 보정계수 계산일 수
	 * @return dblFact : double[] 보정계수를 담은 배열
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	public double[] factCalc6(HttpSession session, List<Su02DTO> aOrg, String calcCondition) {
		if (aOrg == null || calcCondition == null) {
			return null;
		}
		double dblArrGenQty[] = { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };

		double dblK1 = 0.5;
		double dblK2 = 0.5;
		double dblK3 = 0.5;
		double dblK4 = 0.5;
		double dblOpt = 9999.0;
		double dblK1InitNum = 0.8;
		double dblK2InitNum = 0.8;
		double dblK3InitNum = 0.8;
		double dblK4InitNum = 0.5;
		double dblSfw = 0.0;
		double dblSse = 0.0;
		double dblMse = 0.0;
		double dblLev = 0.0;
		double fact1;
		double fact2;
		double fact3;
		double fact4;
		double dblFact[] = { dblK1, dblK2, dblK3, dblK4 };
		double sfw = suCalcUtil.getDouble(aOrg.get(0).getAe().replaceAll("\\,", ""));
		double[][] lookupGenTable = null;

		try {
			lookupGenTable = load(
					new File(session.getServletContext().getResource("/").getPath() + "\\resources\\table"),
					"cj_gen_volume.csv");
		} catch (IOException ioe) {
			System.err.println(this.getClass().getName() + " : Load Exception");
		}

		// int maxCnt = 25;
		int maxCnt = 24;

		if ("2".equals(calcCondition)) {
			// maxCnt = 49;
			maxCnt = 48;
		} else if ("3".equals(calcCondition)) {
			// maxCnt = 73;
			maxCnt = 72;
		}

		int cnt1 = 0;
		int cnt2 = 0;
		int cnt3 = 0;
		int cnt4 = 0;
		double genQty = 0;
		List<double[]> dblList = new ArrayList<double[]>();
		// 보정계수 계산이 필요없는 경우(모든 값이 0일경우) 계산로직이 여러번 반복되지 않도록 값 설정
		for (int i = 1; i < maxCnt + 1; i++) {
			genQty = suCalcUtil.calcCJGenQty(lookupGenTable, aOrg, i);
			dblArrGenQty[i - 1] = genQty;

			if (suCalcUtil.getDouble(aOrg.get(i).getX()) == 0.0) {
				cnt1++;
			}
			if (genQty == 0.0) {
				cnt2++;
			}
			if (suCalcUtil.getDouble(aOrg.get(i).getY()) == 0.0) {
				cnt3++;
			}
			if (suCalcUtil.getDouble(aOrg.get(i).getAa()) == 0.0) {
				cnt4++;
			}
			// 실제 저수위 값이 null일 경우 0으로 변경(예측 수위 계산시 에러 방지)
			if (aOrg.get(i).getAf() == null) {
				aOrg.get(i).setAf("0");
			}

			// 계산에 필요한 값을 double[]로 이루어진 List에 넣는다
			double[] dblArray = { suCalcUtil.getDouble(aOrg.get(i).getAc()), suCalcUtil.getDouble(aOrg.get(i).getY()),
					suCalcUtil.getDouble(aOrg.get(i).getAa()), suCalcUtil.getDouble(aOrg.get(i).getAb()),
					suCalcUtil.getDouble(aOrg.get(i).getX()), suCalcUtil.getDouble(aOrg.get(i).getAf()) };
			dblList.add(dblArray);

		}

		if (cnt1 == maxCnt) {
			dblK1InitNum = 1.0;
			dblK1 = 0.0;
		}
		if (cnt2 == maxCnt) {
			dblK2InitNum = 1.0;
			dblK2 = 0.0;
		}
		if (cnt3 == maxCnt) {
			dblK3InitNum = 1.0;
			dblK3 = 0.0;
		}
		if (cnt4 == maxCnt) {
			dblK4InitNum = 1.0;
			dblK4 = 0.0;
		}

		// 보정계수 계산 로직

		for (double k1 = dblK1InitNum; k1 <= 1.0; k1 += 0.01) {

			for (double k2 = dblK2InitNum; k2 <= 1.0; k2 += 0.01) {

				for (double k3 = dblK3InitNum; k3 <= 1.0; k3 += 0.01) {

					for (double k4 = dblK4InitNum; k4 <= 1.0; k4 += 0.01) {

						dblSfw = sfw;
						dblSse = 0;
						// fact1 = (dblK1 + k1);
						// fact2 = (dblK2 + k2);
						// fact3 = (dblK3 + k3);
						// fact4 = (dblK4 + k4);

						for (int i = 0; i < maxCnt; i++) {
							dblSfw += ((dblArrGenQty[i] * (dblK2 + k2)) + dblList.get(i)[0]
									+ dblList.get(i)[1] * (dblK3 + k3) - ((dblList.get(i)[2] * (dblK4 + k4))
											+ dblList.get(i)[3] + (dblList.get(i)[4] * (dblK1 + k1))))
									* 3600;
							dblLev = suCalcUtil.calcCJPRE(dblSfw * 0.000001);
							dblSse += (dblLev - dblList.get(i)[5]) * (dblLev - dblList.get(i)[5]);
						}

						dblMse = dblSse * 0.125;

						if (dblOpt > dblMse) {
							dblOpt = dblMse;
							dblFact[0] = (dblK1 + k1);
							dblFact[1] = (dblK2 + k2);
							dblFact[2] = (dblK3 + k3);
							dblFact[3] = (dblK4 + k4);
						}
					}
				}
			}
		}

		return dblFact;
	}

	public double[][] load(File aPath, String aFileName) throws IOException {
		aFileName = aFileName.replaceAll("\r", "").replaceAll("\n", "").replaceAll("/", "").replace("\\", "")
				.replaceAll("&", "");
		File tFile = new File(aPath, aFileName);
		if (tFile != null && tFile.exists()) {
			try (BufferedReader tBR = new BufferedReader(new FileReader(tFile))) {
				String tLine;

				List<String[]> tRowDatas = new ArrayList<>();
				int tColCount = 0;
				while ((tLine = tBR.readLine()) != null) {
					String[] result = tLine.split(",");
					if (result != null) {
						if (result.length > tColCount) {
							tColCount = result.length;
						}
						tRowDatas.add(result);
					}
				}

				double tResult[][] = new double[tColCount][tRowDatas.size()];
				for (int i = 0; i < tRowDatas.size(); i++) {
					String tCols[] = (String[]) tRowDatas.get(i);

					for (int j = 0; j < tCols.length; j++) {
						if (tCols[j].length() == 0)
							continue;
						tResult[j][i] = suCalcUtil.getDouble(tCols[j]);
					}
				}
				return tResult;
			} catch (IOException ioe) {
				System.err.println(this.getClass().getName() + " : Buffer Exception");
				throw ioe;
			}
		} else {
			System.err.println(this.getClass().getName() + " : File Not Exists");
			throw new IOException("File Not Exists");
		}
	}

	/*******************************************************************************
	 * 금일 합계/평균 계산 메서드
	 * 
	 * @author 정기석
	 * @since 2022-08-08
	 * @serial SU02DTO
	 * @param resultlist
	 *            : List<Su02DTO>
	 * @param searchPlantCode
	 *            : damGbn
	 * @return -
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	public List<Su02DTO> addToAverage(List<Su02DTO> resultList, String searchPlantCode) throws Exception {
		// 금일 익일 합계 평균 최대 최소 공간 생성 new 49~50번, 충주 50~51
		for (int i = 0; i < 2; i++) {
			resultList.add(new Su02DTO());
		}
		if (searchPlantCode.indexOf("CJ") > -1) {
			resultList.get(50).setHh("금일 합계/평균");
			resultList.get(51).setHh("익일 합계/평균");
		} else {
			resultList.get(49).setHh("금일 합계/평균");
			resultList.get(50).setHh("익일 합계/평균");
		}

		Double[][] calc_data = new Double[2][18];
		for (int i = 0; i < calc_data.length; i++) {
			for (int j = 0; j < calc_data[i].length; j++) {
				calc_data[i][j] = 0.0;
			}
		}
		String[] get_data = new String[18];
		int gum_idx = 0; // 금일 실적자료 평균을 위함
		int ik_idx = 0; // 익일 실적자료 평균을 위함
		if (searchPlantCode.indexOf("DC") > -1) {
			// 계산
			for (int i = 1; i < 49; i++) {
				get_data[0] = resultList.get(i).getB();
				get_data[1] = resultList.get(i).getC();
				get_data[2] = resultList.get(i).getD();
				get_data[3] = resultList.get(i).getE();
				get_data[4] = resultList.get(i).getF();
				get_data[5] = resultList.get(i).getG();
				get_data[6] = resultList.get(i).getH();
				get_data[7] = resultList.get(i).getI();
				get_data[8] = resultList.get(i).getS();
				get_data[9] = resultList.get(i).getJ();
				get_data[10] = "0";// resultList.get(i).getK().replace(",", "");
				get_data[11] = resultList.get(i).getL();
				get_data[12] = resultList.get(i).getM();
				get_data[13] = resultList.get(i).getN();
				get_data[14] = resultList.get(i).getO();
				get_data[15] = resultList.get(i).getP();
				get_data[16] = resultList.get(i).getQ();
				get_data[17] = resultList.get(i).getR();
				if (i <= 26) {
					// 금일
					for (int j = 0; j < get_data.length; j++) {
						calc_data[0][j] += suCalcUtil.getDouble(get_data[j]);
					}
					if (get_data[11] != null) {
						gum_idx++;
					}
				} else {
					// 익일
					for (int j = 0; j < get_data.length; j++) {
						calc_data[1][j] += suCalcUtil.getDouble(get_data[j]);
					}
					if (get_data[11] != null) {
						ik_idx++;
					}
				}
			}
			for (int i = 0; i < 2; i++) {
				// j=평균 / 합계 나누는 경계
				for (int j = 1; j < 10; j++) {
					calc_data[i][j] = calc_data[i][j] / 24;
				}
				if (i == 0) {
					if (gum_idx > 0) {
						for (int j = 10; j < calc_data[i].length; j++) {
							calc_data[i][j] = calc_data[i][j] / gum_idx;
						}
					}
				} else {
					if (ik_idx > 0) {
						for (int j = 10; j < calc_data[i].length; j++) {
							calc_data[i][j] = calc_data[i][j] / ik_idx;
						}
					}
				}
				resultList.get(i + 49).setB(String.valueOf(Math.round(calc_data[i][0])));
				resultList.get(i + 49).setC(String.valueOf(Math.floor(calc_data[i][1] * 10) / 10.0));
				resultList.get(i + 49).setD(String.valueOf(Math.floor(calc_data[i][2] * 10) / 10.0));
				resultList.get(i + 49).setE(String.valueOf(Math.floor(calc_data[i][3] * 10) / 10.0));
				resultList.get(i + 49).setF(String.valueOf(Math.floor(calc_data[i][4] * 10) / 10.0));
				resultList.get(i + 49).setG(String.valueOf(Math.floor(calc_data[i][5] * 10) / 10.0));
				resultList.get(i + 49).setH(String.valueOf(Math.floor(calc_data[i][6] * 10) / 10.0));
				resultList.get(i + 49).setI(String.valueOf(Math.floor(calc_data[i][7] * 10) / 10.0));
				resultList.get(i + 49).setS(String.valueOf(Math.floor(calc_data[i][8] * 10) / 10.0));
				resultList.get(i + 49).setJ(String.valueOf(Math.floor(calc_data[i][9] * 100) / 100.0));
				// ((Su02DTO)
				// resultList.get(i+49)).setK(String.valueOf(Math.floor(calc_data[i][10]*10)/10.0));
				resultList.get(i + 49).setL(String.valueOf(Math.floor(calc_data[i][11] * 100) / 100.0));
				resultList.get(i + 49).setM(String.valueOf(Math.floor(calc_data[i][12] * 10) / 10.0));
				resultList.get(i + 49).setN(String.valueOf(Math.floor(calc_data[i][13] * 10) / 10.0));
				resultList.get(i + 49).setO(String.valueOf(Math.floor(calc_data[i][14] * 10) / 10.0));
				resultList.get(i + 49).setP(String.valueOf(Math.floor(calc_data[i][15] * 10) / 10.0));
				resultList.get(i + 49).setQ(String.valueOf(Math.floor(calc_data[i][16] * 10) / 10.0));
				resultList.get(i + 49).setR(String.valueOf(Math.floor(calc_data[i][17] * 10) / 10.0));
			}
		} else if (searchPlantCode.indexOf("HC") > -1) {
			for (int i = 1; i < 49; i++) {
				get_data[0] = resultList.get(i).getB();
				get_data[1] = resultList.get(i).getC();
				get_data[2] = resultList.get(i).getD();
				get_data[3] = resultList.get(i).getE();
				get_data[4] = resultList.get(i).getF();
				get_data[5] = resultList.get(i).getG();
				get_data[6] = resultList.get(i).getH();
				get_data[7] = resultList.get(i).getI();
				get_data[8] = resultList.get(i).getJ();
				get_data[9] = resultList.get(i).getS();
				get_data[10] = resultList.get(i).getK();
				get_data[11] = "0";// ((Su02DTO) resultList.get(i)).getL();
				get_data[12] = resultList.get(i).getM();
				get_data[13] = resultList.get(i).getN();
				get_data[14] = resultList.get(i).getO();
				get_data[15] = resultList.get(i).getP();
				get_data[16] = resultList.get(i).getQ();
				get_data[17] = resultList.get(i).getR();
				if (i <= 25) {
					// 금일
					for (int j = 0; j < get_data.length; j++) {
						calc_data[0][j] += suCalcUtil.getDouble(get_data[j]);
					}
					if (get_data[12] != null) {
						gum_idx++;
					}
				} else {
					// 익일
					for (int j = 0; j < get_data.length; j++) {
						calc_data[1][j] += suCalcUtil.getDouble(get_data[j]);
					}
					if (get_data[12] != null) {
						ik_idx++;
					}
				}
			}
			for (int i = 0; i < 2; i++) {
				// j=평균 / 합계 나누는 경계
				for (int j = 1; j < 11; j++) {
					calc_data[i][j] = calc_data[i][j] / 24;
				}
				if (i == 0) {
					if (gum_idx > 0) {
						for (int j = 11; j < calc_data[i].length; j++) {
							calc_data[i][j] = calc_data[i][j] / gum_idx;
						}
					}
				} else {
					if (ik_idx > 0) {
						for (int j = 11; j < calc_data[i].length; j++) {
							calc_data[i][j] = calc_data[i][j] / ik_idx;
						}
					}
				}
				resultList.get(i + 49).setB(String.valueOf(Math.round(calc_data[i][0])));
				resultList.get(i + 49).setC(String.valueOf(Math.floor(calc_data[i][1] * 10) / 10.0));
				resultList.get(i + 49).setD(String.valueOf(Math.floor(calc_data[i][2] * 10) / 10.0));
				resultList.get(i + 49).setE(String.valueOf(Math.floor(calc_data[i][3] * 10) / 10.0));
				resultList.get(i + 49).setF(String.valueOf(Math.floor(calc_data[i][4] * 10) / 10.0));
				resultList.get(i + 49).setG(String.valueOf(Math.floor(calc_data[i][5] * 10) / 10.0));
				resultList.get(i + 49).setH(String.valueOf(Math.floor(calc_data[i][6] * 10) / 10.0));
				resultList.get(i + 49).setI(String.valueOf(Math.floor(calc_data[i][7] * 10) / 10.0));
				resultList.get(i + 49).setJ(String.valueOf(Math.floor(calc_data[i][8] * 10) / 10.0));
				resultList.get(i + 49).setS(String.valueOf(Math.floor(calc_data[i][9] * 100) / 100.0));
				resultList.get(i + 49).setK(String.valueOf(Math.floor(calc_data[i][10] * 10) / 10.0));
				// ((Su02DTO)
				// resultList.get(i+49)).setL(String.valueOf(Math.floor(calc_data[i][11]*10)/10.0));
				resultList.get(i + 49).setM(String.valueOf(Math.floor(calc_data[i][12] * 10) / 10.0));
				resultList.get(i + 49).setN(String.valueOf(Math.floor(calc_data[i][13] * 10) / 10.0));
				resultList.get(i + 49).setO(String.valueOf(Math.floor(calc_data[i][14] * 10) / 10.0));
				resultList.get(i + 49).setP(String.valueOf(Math.floor(calc_data[i][15] * 10) / 10.0));
				resultList.get(i + 49).setQ(String.valueOf(Math.floor(calc_data[i][16] * 10) / 10.0));
				resultList.get(i + 49).setR(String.valueOf(Math.floor(calc_data[i][17] * 10) / 10.0));
			}
		} else if (searchPlantCode.indexOf("JA") > -1) {
			for (int i = 1; i < 49; i++) {
				get_data[0] = resultList.get(i).getB();
				get_data[1] = resultList.get(i).getC();
				get_data[2] = resultList.get(i).getD();
				get_data[3] = resultList.get(i).getE();
				get_data[4] = resultList.get(i).getF();
				get_data[5] = resultList.get(i).getG();
				get_data[6] = resultList.get(i).getH();
				get_data[7] = resultList.get(i).getR();
				get_data[8] = resultList.get(i).getI();
				get_data[9] = "0";// resultList.get(i).getJ();
				get_data[10] = resultList.get(i).getK();
				get_data[11] = resultList.get(i).getL();
				get_data[12] = resultList.get(i).getM();
				get_data[13] = resultList.get(i).getN();
				get_data[14] = resultList.get(i).getO();
				get_data[15] = resultList.get(i).getP();
				get_data[16] = resultList.get(i).getQ();
				// get_data[17] = resultList.get(i).getR();
				if (i <= 25) {
					// 금일
					for (int j = 0; j < get_data.length; j++) {
						calc_data[0][j] += suCalcUtil.getDouble(get_data[j]);
					}
					if (get_data[10] != null) {
						gum_idx++;
					}
				} else {
					// 익일
					for (int j = 0; j < get_data.length; j++) {
						calc_data[1][j] += suCalcUtil.getDouble(get_data[j]);
					}
					if (get_data[10] != null) {
						ik_idx++;
					}
				}
			}
			for (int i = 0; i < 2; i++) {
				// j=평균 / 합계 나누는 경계
				for (int j = 1; j < 9; j++) {
					calc_data[i][j] = calc_data[i][j] / 24;
				}
				if (i == 0) {
					if (gum_idx > 0) {
						for (int j = 9; j < calc_data[i].length; j++) {
							calc_data[i][j] = calc_data[i][j] / gum_idx;
						}
					}
				} else {
					if (ik_idx > 0) {
						for (int j = 9; j < calc_data[i].length; j++) {
							calc_data[i][j] = calc_data[i][j] / ik_idx;
						}
					}
				}
				resultList.get(i + 49).setB(String.valueOf(Math.round(calc_data[i][0])));
				resultList.get(i + 49).setC(String.valueOf(Math.floor(calc_data[i][1] * 10) / 10.0));
				resultList.get(i + 49).setD(String.valueOf(Math.floor(calc_data[i][2] * 10) / 10.0));
				resultList.get(i + 49).setE(String.valueOf(Math.floor(calc_data[i][3] * 10) / 10.0));
				resultList.get(i + 49).setF(String.valueOf(Math.floor(calc_data[i][4] * 10) / 10.0));
				resultList.get(i + 49).setG(String.valueOf(Math.floor(calc_data[i][5] * 10) / 10.0));
				resultList.get(i + 49).setH(String.valueOf(Math.floor(calc_data[i][6] * 10) / 10.0));
				resultList.get(i + 49).setR(String.valueOf(Math.floor(calc_data[i][7] * 10) / 10.0));
				resultList.get(i + 49).setI(String.valueOf(Math.floor(calc_data[i][8] * 10) / 10.0));
				// ((Su02DTO)
				// resultList.get(i+49)).setJ(String.valueOf(Math.floor(calc_data[i][9]*100)/100.0));
				resultList.get(i + 49).setK(String.valueOf(Math.floor(calc_data[i][10] * 10) / 10.0));
				resultList.get(i + 49).setL(String.valueOf(Math.floor(calc_data[i][11] * 10) / 10.0));
				resultList.get(i + 49).setM(String.valueOf(Math.floor(calc_data[i][12] * 10) / 10.0));
				resultList.get(i + 49).setN(String.valueOf(Math.floor(calc_data[i][13] * 10) / 10.0));
				resultList.get(i + 49).setO(String.valueOf(Math.floor(calc_data[i][14] * 10) / 10.0));
				resultList.get(i + 49).setP(String.valueOf(Math.floor(calc_data[i][15] * 10) / 10.0));
				resultList.get(i + 49).setQ(String.valueOf(Math.floor(calc_data[i][16] * 10) / 10.0));
				// ((Su02DTO)
				// resultList.get(i+49)).setR(String.valueOf(Math.floor(calc_data[i][17]*10)/10.0));
			}
		} else if (searchPlantCode.indexOf("CJ") > -1) {
			calc_data = new Double[2][39];
			for (int i = 0; i < calc_data.length; i++) {
				for (int j = 0; j < calc_data[i].length; j++) {
					calc_data[i][j] = 0.0;
				}
			}
			get_data = new String[39];

			for (int i = 2; i < 50; i++) {
				get_data[0] = resultList.get(i).getB();
				get_data[1] = resultList.get(i).getC();
				get_data[2] = resultList.get(i).getD();
				get_data[3] = resultList.get(i).getE();
				get_data[4] = resultList.get(i).getF();
				get_data[5] = resultList.get(i).getG();
				get_data[6] = resultList.get(i).getH();
				get_data[7] = resultList.get(i).getI();
				get_data[8] = resultList.get(i).getJ();
				get_data[9] = resultList.get(i).getK();
				get_data[10] = resultList.get(i).getL();
				get_data[11] = resultList.get(i).getM();
				get_data[12] = resultList.get(i).getN();
				get_data[13] = resultList.get(i).getO();
				get_data[14] = resultList.get(i).getP();
				get_data[15] = resultList.get(i).getQ();
				get_data[16] = resultList.get(i).getR();
				get_data[17] = resultList.get(i).getS();
				get_data[18] = resultList.get(i).getT();
				get_data[19] = resultList.get(i).getU();
				get_data[20] = resultList.get(i).getV();
				get_data[21] = resultList.get(i).getW();
				get_data[22] = resultList.get(i).getX();
				get_data[23] = resultList.get(i).getY();
				get_data[24] = resultList.get(i).getZ();
				get_data[25] = resultList.get(i).getAa();
				get_data[26] = resultList.get(i).getAb();
				get_data[27] = resultList.get(i).getAc();
				get_data[28] = resultList.get(i).getAd();
				get_data[29] = "0";// resultList.get(i).getAe();
				get_data[30] = resultList.get(i).getAf();
				get_data[31] = resultList.get(i).getAg();
				get_data[32] = resultList.get(i).getAh();
				get_data[33] = resultList.get(i).getAi();
				get_data[34] = resultList.get(i).getAj();
				get_data[35] = resultList.get(i).getAk();
				get_data[36] = resultList.get(i).getAl();
				get_data[37] = resultList.get(i).getAm();
				get_data[38] = resultList.get(i).getAn();
				if (i <= 25) {
					// 금일
					for (int j = 0; j < get_data.length; j++) {
						calc_data[0][j] += suCalcUtil.getDouble(get_data[j]);
					}
					if (get_data[30] != null) {
						gum_idx++;
					}
				} else {
					// 익일
					for (int j = 0; j < get_data.length; j++) {
						calc_data[1][j] += suCalcUtil.getDouble(get_data[j]);
					}
					if (get_data[30] != null) {
						ik_idx++;
					}
				}
			}
			// i = 금일, 익일
			for (int i = 0; i < 2; i++) {
				// j = 평균 / 합계 나누는 경계
				for (int j = 1; j < 29; j++) {
					calc_data[i][j] = calc_data[i][j] / 24;
				}
				calc_data[i][38] = calc_data[i][38] / 24;
				if (i == 0) {
					if (gum_idx > 0) {
						for (int j = 29; j < calc_data[i].length - 1; j++) {
							calc_data[i][j] = calc_data[i][j] / gum_idx;
						}
					}
				} else {
					if (ik_idx > 0) {
						for (int j = 29; j < calc_data[i].length - 1; j++) {
							calc_data[i][j] = calc_data[i][j] / ik_idx;
						}
					}
				}
				resultList.get(i + 50).setB(String.valueOf(Math.round(calc_data[i][0])));
				resultList.get(i + 50).setC(String.valueOf(Math.floor(calc_data[i][1] * 10) / 10.0));
				resultList.get(i + 50).setD(String.valueOf(Math.floor(calc_data[i][2] * 10) / 10.0));
				resultList.get(i + 50).setE(String.valueOf(Math.floor(calc_data[i][3] * 10) / 10.0));
				resultList.get(i + 50).setF(String.valueOf(Math.floor(calc_data[i][4] * 10) / 10.0));
				resultList.get(i + 50).setG(String.valueOf(Math.floor(calc_data[i][5] * 10) / 10.0));
				resultList.get(i + 50).setH(String.valueOf(Math.floor(calc_data[i][6] * 10) / 10.0));
				resultList.get(i + 50).setI(String.valueOf(Math.floor(calc_data[i][7] * 10) / 10.0));
				resultList.get(i + 50).setJ(String.valueOf(Math.floor(calc_data[i][8] * 10) / 10.0));
				resultList.get(i + 50).setK(String.valueOf(Math.floor(calc_data[i][9] * 10) / 10.0));
				resultList.get(i + 50).setL(String.valueOf(Math.floor(calc_data[i][10] * 10) / 10.0));
				resultList.get(i + 50).setM(String.valueOf(Math.floor(calc_data[i][11] * 10) / 10.0));
				resultList.get(i + 50).setN(String.valueOf(Math.floor(calc_data[i][12] * 10) / 10.0));
				resultList.get(i + 50).setO(String.valueOf(Math.floor(calc_data[i][13] * 10) / 10.0));
				resultList.get(i + 50).setP(String.valueOf(Math.floor(calc_data[i][14] * 10) / 10.0));
				resultList.get(i + 50).setQ(String.valueOf(Math.floor(calc_data[i][15] * 10) / 10.0));
				resultList.get(i + 50).setR(String.valueOf(Math.floor(calc_data[i][16] * 10) / 10.0));
				resultList.get(i + 50).setS(String.valueOf(Math.floor(calc_data[i][17] * 10) / 10.0));
				resultList.get(i + 50).setT(String.valueOf(Math.floor(calc_data[i][18] * 10) / 10.0));
				resultList.get(i + 50).setU(String.valueOf(Math.floor(calc_data[i][19] * 10) / 10.0));
				resultList.get(i + 50).setV(String.valueOf(Math.floor(calc_data[i][20] * 10) / 10.0));
				resultList.get(i + 50).setW(String.valueOf(Math.floor(calc_data[i][21] * 10) / 10.0));
				resultList.get(i + 50).setX(String.valueOf(Math.floor(calc_data[i][22] * 10) / 10.0));
				resultList.get(i + 50).setY(String.valueOf(Math.floor(calc_data[i][23] * 10) / 10.0));
				resultList.get(i + 50).setZ(String.valueOf(Math.floor(calc_data[i][24] * 10) / 10.0));
				resultList.get(i + 50).setAa(String.valueOf(Math.floor(calc_data[i][25] * 10) / 10.0));
				resultList.get(i + 50).setAb(String.valueOf(Math.floor(calc_data[i][26] * 10) / 10.0));
				resultList.get(i + 50).setAc(String.valueOf(Math.floor(calc_data[i][27] * 10) / 10.0));
				resultList.get(i + 50).setAd(String.valueOf(Math.floor(calc_data[i][28] * 10) / 10.0));
				// ((Su02DTO)
				// resultList.get(i+49).setAe(String.valueOf(Math.floor(calc_data[i][29]*10)/10.0));
				resultList.get(i + 50).setAf(String.valueOf(Math.floor(calc_data[i][30] * 10) / 10.0));
				resultList.get(i + 50).setAg(String.valueOf(Math.floor(calc_data[i][31] * 10) / 10.0));
				resultList.get(i + 50).setAh(String.valueOf(Math.floor(calc_data[i][32] * 10) / 10.0));
				resultList.get(i + 50).setAi(String.valueOf(Math.floor(calc_data[i][33] * 10) / 10.0));
				resultList.get(i + 50).setAj(String.valueOf(Math.floor(calc_data[i][34] * 10) / 10.0));
				resultList.get(i + 50).setAk(String.valueOf(Math.floor(calc_data[i][35] * 10) / 10.0));
				resultList.get(i + 50).setAl(String.valueOf(Math.floor(calc_data[i][36] * 10) / 10.0));
				resultList.get(i + 50).setAm(String.valueOf(Math.floor(calc_data[i][37] * 10) / 10.0));
				resultList.get(i + 50).setAn(String.valueOf(Math.floor(calc_data[i][38] * 10) / 10.0));
			}
		} else {
			for (int i = 0; i < 49; i++) {
				get_data[0] = resultList.get(i).getB();
				get_data[1] = resultList.get(i).getC();
				get_data[2] = resultList.get(i).getD();
				get_data[3] = resultList.get(i).getE();
				get_data[4] = resultList.get(i).getF();
				get_data[5] = resultList.get(i).getG();
				get_data[6] = resultList.get(i).getH();
				get_data[7] = resultList.get(i).getR();
				get_data[8] = resultList.get(i).getI();
				get_data[9] = "0";// resultList.get(i).getJ();
				get_data[10] = resultList.get(i).getK();
				get_data[11] = resultList.get(i).getL();
				get_data[12] = resultList.get(i).getM();
				get_data[13] = resultList.get(i).getN();
				get_data[14] = resultList.get(i).getO();
				get_data[15] = resultList.get(i).getP();
				get_data[16] = resultList.get(i).getQ();
				// get_data[17] = resultList.get(i).getR();
				if (i <= 25) {
					// 금일
					for (int j = 0; j < get_data.length; j++) {
						calc_data[0][j] += suCalcUtil.getDouble(get_data[j]);
					}
					if (get_data[10] != null) {
						gum_idx++;
					}
				} else {
					// 익일
					for (int j = 0; j < get_data.length; j++) {
						calc_data[1][j] += suCalcUtil.getDouble(get_data[j]);
					}
					if (get_data[10] != null) {
						ik_idx++;
					}
				}
			}
			for (int i = 0; i < 2; i++) {
				// j=평균 / 합계 나누는 경계
				for (int j = 1; j < 9; j++) {
					calc_data[i][j] = calc_data[i][j] / 24;
				}
				if (i == 0) {
					if (gum_idx > 0) {
						for (int j = 9; j < calc_data[i].length; j++) {
							calc_data[i][j] = calc_data[i][j] / gum_idx;
						}
					}
				} else {
					if (ik_idx > 0) {
						for (int j = 9; j < calc_data[i].length; j++) {
							calc_data[i][j] = calc_data[i][j] / ik_idx;
						}
					}
				}
				resultList.get(i + 49).setB(String.valueOf(Math.round(calc_data[i][0])));
				resultList.get(i + 49).setC(String.valueOf(Math.floor(calc_data[i][1] * 10) / 10.0));
				resultList.get(i + 49).setD(String.valueOf(Math.floor(calc_data[i][2] * 10) / 10.0));
				resultList.get(i + 49).setE(String.valueOf(Math.floor(calc_data[i][3] * 10) / 10.0));
				resultList.get(i + 49).setF(String.valueOf(Math.floor(calc_data[i][4] * 10) / 10.0));
				resultList.get(i + 49).setG(String.valueOf(Math.floor(calc_data[i][5] * 10) / 10.0));
				resultList.get(i + 49).setH(String.valueOf(Math.floor(calc_data[i][6] * 10) / 10.0));
				resultList.get(i + 49).setR(String.valueOf(Math.floor(calc_data[i][7] * 10) / 10.0));
				resultList.get(i + 49).setI(String.valueOf(Math.floor(calc_data[i][8] * 10) / 10.0));
				// ((Su02DTO)
				// resultList.get(i+49).setJ(String.valueOf(Math.floor(calc_data[i][9]*100)/100.0));
				resultList.get(i + 49).setK(String.valueOf(Math.floor(calc_data[i][10] * 10) / 10.0));
				resultList.get(i + 49).setL(String.valueOf(Math.floor(calc_data[i][11] * 10) / 10.0));
				resultList.get(i + 49).setM(String.valueOf(Math.floor(calc_data[i][12] * 10) / 10.0));
				resultList.get(i + 49).setN(String.valueOf(Math.floor(calc_data[i][13] * 10) / 10.0));
				resultList.get(i + 49).setO(String.valueOf(Math.floor(calc_data[i][14] * 10) / 10.0));
				resultList.get(i + 49).setP(String.valueOf(Math.floor(calc_data[i][15] * 10) / 10.0));
				resultList.get(i + 49).setQ(String.valueOf(Math.floor(calc_data[i][16] * 10) / 10.0));
				// ((Su02DTO)
				// resultList.get(i+49).setR(String.valueOf(Math.floor(calc_data[i][17]*10)/10.0));
			}
		}

		return resultList;
	}
}