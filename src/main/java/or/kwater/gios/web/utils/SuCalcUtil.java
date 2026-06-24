package or.kwater.gios.web.utils;

import java.text.DecimalFormat;
import java.util.List;

import or.kwater.gios.su.dto.Su02DTO;

public class SuCalcUtil {
	public double calcHCOUTLET(double Hc, double Op, int Gate) {// '수위,개도,수문번호

		double HCOUTLET = 0;
		if (Gate == 1 || Gate == 2) {
			if (2 * 9.8 * (Hc - 49) < 1) {
				HCOUTLET = 0.59 * (Op / 100) * 12;
			} else if (1 <= (Hc - 49) * 2 * 9.8) {
				// 'flush 게이트일때 수식
				HCOUTLET = 0.59 * (Op / 100) * 12 * Math.sqrt(2 * 9.8 * (Hc - 49));
			}
		} else {
			if (2 * 9.8 * (Hc - 52) < 1) {
				HCOUTLET = 0.59 * (Op / 100) * 12;
			} else if (1 <= (Hc - 52) * 2 * 9.8) {
				// 'flood게이트 일때 수식
				HCOUTLET = 0.59 * (Op / 100) * 12 * Math.sqrt(2 * 9.8 * (Hc - 52));
			}
		}

		return HCOUTLET;
	}

	// 합천댐 저수량 => 저수위
	public double calcHCPRE(double Hc) {

		double HCPRE = 0;

		Hc = Hc / 1000;

		if (Hc < 0.31) {
			Hc = 0.31;
		}

		if (Hc > 1950) {
			Hc = 1950;
		}

		if (0.31 <= Hc && Hc < 666) {
			HCPRE = (1.426E-13 * Math.pow(Hc, 5)) + (-0.000000000276 * Math.pow(Hc, 4))
					+ 0.00000020499 * Math.pow(Hc, 3) + (-0.00007634 * Math.pow(Hc, 2)) + (0.01999 * Hc) + 49.6;
			// HCPRE = (1.426E-13 * (Hc ^ 5)) + (-0.000000000276 * (Hc ^ 4)) +
			// 0.00000020499 * (Hc ^ 3) + (-0.00007634 * (Hc ^ 2)) + (0.01999 *
			// Hc)
			// + 49.6
		} else if (666 <= Hc && Hc < 1951) {
			HCPRE = (-0.0000000007761 * Math.pow(Hc, 3)) + (0.0000025957 * Math.pow(Hc, 2)) + (0.00065 * Hc) + 52.593;
			// HCPRE = (-0.0000000007761 * (Hc ^ 3)) + (0.0000025957 * (Hc ^ 2))
			// +
			// (0.00065 * Hc) + 52.593
		}

		return HCPRE;
	}

	public double getDouble(String aStr) {
		if (aStr == null || aStr.length() == 0) {
			return 0;
		}

		double t = 0;

		try {
			t = Double.parseDouble(aStr);
		} catch (NumberFormatException nfe) {
			System.err.println(this.getClass().getName() + " : Parse Exception");
		}

		return t;
	}

	/**
	 * calc 저수위
	 * 
	 * @param Dc
	 *            저수량(톤)
	 * @return
	 */
	public double calcDCPRE(double Dc) { // '대청 저수량을 다시 저수위로 환산하는 계산식 (2006년
											// 7월26일 신규작성--남궁붕)

		double DCPRE = 0;

		Dc = Dc / 1000;

		if (Dc < 1) {
			Dc = 1;
		}

		if (Dc > 12300) {
			Dc = 12299;
		}

		if (1 <= Dc && Dc < 170) {
			DCPRE = 0.00000000003928 * Math.pow(Dc, 5) + (-0.000000021137 * Math.pow(Dc, 4))
					+ 0.00000432 * Math.pow(Dc, 3) + (-0.000433744 * Math.pow(Dc, 2)) + (0.029423 * Dc) + 22.7926;
		} else if (170 <= Dc && Dc < 2000) {
			DCPRE = (-0.000000000000253 * Math.pow(Dc, 4)) + (0.000000001428 * Math.pow(Dc, 3))
					+ (-0.0000031658 * Math.pow(Dc, 2)) + (0.0045762 * Dc) + 23.781;
		} else if (2000 <= Dc && Dc < 12300) {
			DCPRE = (0.000000014 * Math.pow(Dc, 2)) + (0.001002 * Dc) + 25.62;
		}

		return DCPRE;
	}

	// 안동댐 저수량 => 저수위
	public double calcADPRE(double AD) {

		// AD = CDbl(AD)

		if (AD < 191343) {
			AD = 191343;
		}

		if (AD >= 4638264) {
			AD = 4638263;
		}

		double ADPRE = 0;
		if (191343 <= AD && AD < 4638264) {
			ADPRE = (-2.7459E-26 * Math.pow(AD, 4)) + (3.1609E-19 * Math.pow(AD, 3)) + (-1.3306E-12 * Math.pow(AD, 2))
					+ (0.00000373952 * AD) + 90.383;
		}

		return ADPRE;
	}

	public double calcIHPRE(double IH) {

		IH = IH / 1000000;

		if (IH < 0.026) {
			IH = 0.026;
		}

		if (IH >= 4.317) {
			IH = 4.316;
		}

		double IHPRE = 0;
		if (0.026 <= IH && IH < 0.062) {
			IHPRE = -576084 * Math.pow(IH, 4) + 114453 * Math.pow(IH, 3) + (-8661.6 * Math.pow(IH, 2)) + (316.4 * IH)
					+ 91.9;
		} else if (0.062 <= IH && IH < 0.154) {
			IHPRE = -43143 * Math.pow(IH, 4) + 19107 * Math.pow(IH, 3) + (-3186 * Math.pow(IH, 2)) + (246.25 * IH)
					+ 90.053;
		} else if (0.154 <= IH && IH < 4.317) {
			IHPRE = (0.02768 * Math.pow(IH, 5)) + (-0.34899 * Math.pow(IH, 4)) + (1.67956 * Math.pow(IH, 3))
					+ (-3.90562 * Math.pow(IH, 2)) + (5.57 * IH) + 97.3837;
		}
		return IHPRE;
	}

	public double calcJAPRE(double JA) {

		double JAPRE = 0;

		// JA = CDbl(JA / 1000000)
		JA = JA / 1000000;

		if (JA >= 0.8035) {
			JA = 0.8034;
		}

		if (0 <= JA && JA < 0.01945) {
			JAPRE = (-1553484000000d * Math.pow(JA, 6)) + (98580000000d * Math.pow(JA, 5))
					+ (-2432220000d * Math.pow(JA, 4)) + (29580000 * Math.pow(JA, 3)) + (-188623 * Math.pow(JA, 2))
					+ (714 * JA) + 13.6;
		} else if (0.01945 <= JA && JA < 0.193) {
			JAPRE = -6024.76 * Math.pow(JA, 4) + 3098.37 * Math.pow(JA, 3) + (-606.33 * Math.pow(JA, 2)) + (71.35 * JA)
					+ 14.88;
		} else if (0.193 <= JA && JA < 0.8035) {
			JAPRE = (8.55 * Math.pow(JA, 3)) + (-18.23 * Math.pow(JA, 2)) + (19.17 * JA) + 16.953;
		}
		return JAPRE;
	}

	public double calcCJPRE(double CJ) {
		double abs = 0;
		double h1 = 63.5;
		double h2 = 68.5;

		for (int i = 0; i < 50; i++) {
			h1 = h2;
			h2 = h1 - (calcCJRSTO(h1) - CJ) / calcDiffFx(h1);
			abs = h2 - h1;
			if ((abs < 0 ? abs * -1 : abs) <= 0.01) {
				break;
			}
		}

		return h2;
	}

	public double calcCJRSTO(double wl) {
		if (wl == 0) {
			return 0;
		} else if (wl <= 62.88) {
			return 0.011293771 * (wl * wl * wl) - 1.7036771284 * (wl * wl) + 85.3463169793 * wl - 1418.7589343435;
		} else {
			return -0.0232575758 * (wl * wl * wl) + 5.4003387446 * (wl * wl) - 399.0546201299 * wl + 9542.0332575772;
		}
	}

	public double calcDiffFx(double h) {
		return (-1 * calcCJRSTO(h + 2 * 0.001) + 8 * calcCJRSTO(h + 0.001) - 8 * calcCJRSTO(h - 0.001)
				+ calcCJRSTO(h - 2 * 0.001)) / (12 * 0.001);
	}

	public double calcCapacityTon(double aIndex, double aPrevTon, double other, double aUse, double aGuess, double aCorrect1,
			double aCorrect2, double etcQty) {
		return (aPrevTon + ((other + aUse * aIndex - etcQty) - aGuess - aCorrect1 - aCorrect2) * 3600);
	}

	public double calcCapacityTon(double aIndex, double aPrevTon, double other, double aUse, double aCorrect1, double aCorrect2,
			double etcQty) {
		//return (aPrevTon + ((other + aUse * aIndex + etcQty) - aCorrect1 - aCorrect2) * 3600);
		return (aPrevTon + ((other + aUse * aIndex - etcQty) - aCorrect2 - aCorrect1) * 3600);
	}

	public double calcGateFlowByHLOOKUP(double aLookupTable[][], int aFirstOpen, int aSecondOpen,
			double aPrevWaterLevel, int aOffset) {

		double tR1 = 0, tR2 = 0;

		if (aFirstOpen != 0) {
			for (int i = 0; i < aLookupTable.length; i++) {
				if (aLookupTable[i][0] == aPrevWaterLevel) {
					try {
						tR1 = aLookupTable[i][(aFirstOpen + aOffset) - 1];
					} catch (IndexOutOfBoundsException iobe) {
						System.err.println("CalcUtil.calcGateFlowByHLOOKUP: tR1 lookup failure");
					}
					break;
				}
			}
		}

		if (aSecondOpen != 0) {
			for (int i = 0; i < aLookupTable[0].length; i++) {
				if (aLookupTable[i][0] == aPrevWaterLevel) {
					try {
						tR2 = aLookupTable[i][(aSecondOpen + aOffset) - 1];
					} catch (IndexOutOfBoundsException iobe) {
						System.err.println("CalcUtil.calcGateFlowByHLOOKUP: tR2 lookup failure");
					}
					break;
				}
			}
		}

		return tR1 + tR2;
	}

	public double calcGateFlowByVLOOKUP(double aLookupTable[][], int aFirstOpen, int aSecondOpen,
			double aPrevWaterLevel, int aOffset) {

		double tR1 = 0, tR2 = 0;

		if (aFirstOpen != 0) {
			for (int i = 0; i < aLookupTable[0].length; i++) {
				if (aLookupTable[0][i] == aPrevWaterLevel) {
					try {
						tR1 = aLookupTable[(aFirstOpen + aOffset) - 1][i];
					} catch (IndexOutOfBoundsException iobe) {
						System.err.println("CalcUtil.calcGateFlowByVLOOKUP: tR1 lookup failure");
					}
					break;
				}
			}
		}

		if (aSecondOpen != 0) {
			for (int i = 0; i < aLookupTable[0].length; i++) {
				if (aLookupTable[0][i] == aPrevWaterLevel) {
					try {
						tR2 = aLookupTable[(aSecondOpen + aOffset) - 1][i];
					} catch (IndexOutOfBoundsException iobe) {
						System.err.println("CalcUtil.calcGateFlowByVLOOKUP: tR2 lookup failure");
					}
					break;
				}
			}
		}

		return tR1 + tR2;
	}

	public double calcGateFlowByVLOOKUP(double aLookupTable[][], int aFirstOpen, double aPrevWaterLevel, int aOffset) {
		double tR1 = 0;

		if (aFirstOpen != 0) {
			for (int i = 0; i < aLookupTable[0].length; i++) {
				if (aLookupTable[0][i] == aPrevWaterLevel) {
					try {
						tR1 = aLookupTable[(aFirstOpen + aOffset) - 1][i];
					} catch (IndexOutOfBoundsException iobe) {
						System.err.println("CalcUtil.calcGateFlowByVLOOKUP: tR1 lookup failure");
					}
					break;
				}
			}
		}

		return tR1;
	}

	/**
	 * 대청, 임하 수문방류량 조견표 조회 메서드
	 * 
	 * @param aLookupTable
	 *            방류량표
	 * @param aFirstOpen
	 *            개도
	 * @param aPrevWaterLevel
	 *            수위
	 * @return 수문방류량
	 */
	public double calcGateFlowByTable(double aLookupTable[][], int aFirstOpen, int aSecondOpen, double aPrevWaterLevel) {
		double tR1 = 0, tR2 = 0;

		if (aFirstOpen != 0) {
			try {
				tR1 = searchGateFlowByTable(aLookupTable, aFirstOpen, aPrevWaterLevel);
			} catch (IndexOutOfBoundsException iobe) {
				System.err.println("CalcUtil.calcGateFlowByVLOOKUP: tR1 lookup failure");
			}
		}

		if (aSecondOpen != 0) {
			try {
				tR2 = searchGateFlowByTable(aLookupTable, aSecondOpen, aPrevWaterLevel);
			} catch (IndexOutOfBoundsException iobe) {
				System.err.println("CalcUtil.calcGateFlowByVLOOKUP: tR2 lookup failure");
			}
		}

		return tR1 + tR2;
	}

	/**
	 * 충주 수문방류량 계산 메서드
	 * 
	 * @param aLookupTable
	 *            방류량표
	 * @param aFirstOpen
	 *            개도
	 * @param aPrevWaterLevel
	 *            수위
	 * @param aOffset
	 *            보정값
	 * @return 수문방류량
	 */
	public double calcCJGateFlow(double aLookupTable[][], int aOpen, double aPrevWaterLevel) {
		double tR1 = 0;
		double c1 = 0;
		double c2 = 0;
		double r_row = 0;
		double r_col = 0;
		double v_row1 = 0;
		double v_row2 = 0;
		int row = 0;
		int col = 0;
		int s_row = 1;
		int s_col = 0;

		if (aOpen != 0) {
			for (int rowIdx = 0; rowIdx <= aLookupTable[0].length; rowIdx++) {
				c1 = aLookupTable[s_col][s_row + rowIdx];

				if (aPrevWaterLevel < c1) {
					if (rowIdx == 1) {
						tR1 = aLookupTable[s_col + 1][s_row + rowIdx];

						return tR1;
					}

					row = rowIdx - 1;

					for (int colIdx = 0; colIdx <= aLookupTable.length; colIdx++) {
						c2 = aLookupTable[s_col + colIdx][s_row];

						if (aOpen < c2) {
							col = colIdx - 1;

							r_row = (aPrevWaterLevel - aLookupTable[s_col][s_row + row])
									/ (aLookupTable[s_col][s_row + row + 1] - aLookupTable[s_col][s_row + row]);
							r_col = (aOpen - aLookupTable[s_col + col][s_row])
									/ (aLookupTable[s_col + col + 1][s_row] - aLookupTable[s_col + col][s_row]);

							v_row1 = r_row
									* (aLookupTable[s_col + col][s_row + row + 1]
											- aLookupTable[s_col + col][s_row + row])
									+ aLookupTable[s_col + col][s_row + row];
							v_row2 = r_row
									* (aLookupTable[s_col + col + 1][s_row + row + 1]
											- aLookupTable[s_col + col + 1][s_row + row])
									+ aLookupTable[s_col + col + 1][s_row + row];

							tR1 = r_col * (v_row2 - v_row1) + v_row1;

							return tR1;
						}

					}

				}

			}

		}

		return tR1;
	}

	/**
	 * 충주 발전방류량 계산 메서드
	 * 
	 * @param aLookupTable
	 *            방류량표
	 * @param use
	 *            사용수량
	 * @return 발전방류량
	 */
	public double calcCJGenQty(double aLookupTable[][], List<Su02DTO> aOrg, int idx) {
		double tR1 = 0;
		double tR2 = 0;
		double tR3 = 0;
		double tR4 = 0;
		int aOffset = 4;
		int use = 0;

		use = (int) this.getDouble(aOrg.get(idx - 1).getC());
		if (use != 0) {
			for (int i = 0; i < aLookupTable[0].length; i++) {
				if (aLookupTable[0][i] == use / 10 * 10) {
					tR1 = aLookupTable[aOffset][i];
					break;
				}
			}
		}

		if (idx > 1) {
			use = (int) this.getDouble(aOrg.get(idx - 2).getC());
			if (use != 0) {
				for (int i = 0; i < aLookupTable[0].length; i++) {
					if (aLookupTable[0][i] == use / 10 * 10) {
						tR2 = aLookupTable[aOffset + 1][i];
						break;
					}
				}
			}
		}

		if (idx > 2) {
			use = (int) this.getDouble(aOrg.get(idx - 3).getC());
			if (use != 0) {
				for (int i = 0; i < aLookupTable[0].length; i++) {
					if (aLookupTable[0][i] == use / 10 * 10) {
						tR3 = aLookupTable[aOffset + 2][i];
						break;
					}
				}
			}
		}

		if (idx > 3) {
			use = (int) this.getDouble(aOrg.get(idx - 4).getC());
			if (use != 0) {
				for (int i = 0; i < aLookupTable[0].length; i++) {
					if (aLookupTable[0][i] == use / 10 * 10) {
						tR4 = aLookupTable[aOffset + 3][i];
						break;
					}
				}
			}
		}

		return tR1 + tR2 + tR3 + tR4;
	}

	public double calcTotalFlowVolume(double aVolume1, double aVolume2, double aVolume3) {
		return aVolume1 + aVolume2 + aVolume3;
	}

	public double calcTotalFlowVolume(double aVolume1, double aVolume2) {
		return aVolume1 + aVolume2;
	}

	/**
	 * 조견표 조회 메서드
	 * 
	 * @param aLookupTable
	 *            방류량표
	 * @param aOpen
	 *            개도
	 * @param aWaterLevel
	 *            수위
	 * @return 수문방류량
	 */
	public double searchGateFlowByTable(double aLookupTable[][], int aOpen, double aWaterLevel) {
		// x = 개도, y = 저수위
		int x = 0, xp = 0, y = 0, yp = 0;
		double w = 0.0, wp = 0.0, o = 0.0, op = 0.0;
		// 개도
		for (int i = 1; i < aLookupTable.length; i++) {
			if (aLookupTable[i][0] <= aOpen) {
				x = xp = i;
				o = op = aLookupTable[i][0];
			} else {
				break;
			}
		}
		if (x + 1 < aLookupTable.length) {
			if (aLookupTable[x + 1][0] > 0) {
				xp = x + 1;
				op = aLookupTable[x + 1][0];
			}
		}
		// 저수위
		for (int j = 1; j < aLookupTable[0].length; j++) {
			if (aLookupTable[0][j] <= aWaterLevel) {
				y = yp = j;
				w = wp = aLookupTable[0][j];
			} else {
				break;
			}
		}
		if (y + 1 < aLookupTable[0].length) {
			if (aLookupTable[0][y + 1] > 0) {
				yp = y + 1;
				wp = aLookupTable[0][y + 1];
			}
		}

		return aLookupTable[x][y] + (aLookupTable[x][yp] - aLookupTable[x][y]) / (aLookupTable[0][yp] - aLookupTable[0][y]) * (aWaterLevel - aLookupTable[0][y]);
	}
	public String format(double aValue) {
		return sf.format(aValue);
	}

	private DecimalFormat sf = new DecimalFormat("###,###,###,###");
}