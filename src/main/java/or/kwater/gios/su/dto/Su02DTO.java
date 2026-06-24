package or.kwater.gios.su.dto;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

import or.kwater.gios.web.common.dto.QueryBizDTO;

/**
 * SU02 관련 DTO
 * 
 * [관련 테이블] 1. T_GEN_PLAN - 발전계획정보 2. T_G10004 - 발전소별 일사용수량/외기온도 3. T_G10002 -
 * 발전속보_발전사항_발전 4. T_GIOS_FACT - 조정지수위 예측을 위한 사용자별 보정계수 5. T_GEN_PLAN_EMS -
 * 발전계획정보EMS 6. DUBHRDAMIF - HDAPS 시간댐 운영 자료
 * 
 * @author 노소라
 * @version 1.0
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Su02DTO extends QueryBizDTO {
	// --------------Input--------------
	private String searchDate; // 조회일자
	private String searchUsrId; // 조회사용자ID
	private String searchPlantCode; // 조회댐코드
	private String calcCondition; // 보정계수 계산일 수

	// --------------Output--------------
	private String ymd; // 일자
	private String hh; // 시간
	private String plant_code; // 댐코드
	private String other; // 기타유입
	private String b;
	private String c;
	private String d;
	private String e;
	private String f;
	private String g;
	private String h;
	private String i;
	private String j;
	private String k;
	private String l;
	private String m;
	private String n;
	private String o;
	private String p;
	private String q;
	private String r;
	private String s;
	private String t;
	private String u;
	private String v;
	private String w;
	private String x;
	private String y;
	private String z;
	private String aa;
	private String ab;
	private String ac;
	private String ad;
	private String ae;
	private String af;
	private String ag;
	private String ah;
	private String ai;
	private String aj;
	private String ak;
	private String al;
	private String am;
	private String an;
	private String other2; // 기타유입(DB)

	private String dataCheck;
	private String rowStatus;

	private String usr_id;
	private String fact_su;
	private String fact_code;

	private String seq;

	private String key;

	private String fact_su1;
	private String fact_su2;
	private String fact_su3;
	private String fact_su4;

	private String beforeDayStr;

	public String getSearchDate() {
		return searchDate;
	}

	public void setSearchDate(String searchDate) {
		this.searchDate = searchDate;
	}

	public String getSearchUsrId() {
		return searchUsrId;
	}

	public void setSearchUsrId(String searchUsrId) {
		this.searchUsrId = searchUsrId;
	}

	public String getSearchPlantCode() {
		return searchPlantCode;
	}

	public void setSearchPlantCode(String searchPlantCode) {
		this.searchPlantCode = searchPlantCode;
	}

	public String getCalcCondition() {
		return calcCondition;
	}

	public void setCalcCondition(String calcCondition) {
		this.calcCondition = calcCondition;
	}

	public String getYmd() {
		return ymd;
	}

	public void setYmd(String ymd) {
		this.ymd = ymd;
	}

	public String getHh() {
		return hh;
	}

	public void setHh(String hh) {
		this.hh = hh;
	}

	public String getPlant_code() {
		return plant_code;
	}

	public void setPlant_code(String plant_code) {
		this.plant_code = plant_code;
	}

	public String getOther() {
		return other;
	}

	public void setOther(String other) {
		this.other = other;
	}

	public String getB() {
		return b;
	}

	public void setB(String b) {
		this.b = b;
	}

	public String getC() {
		return c;
	}

	public void setC(String c) {
		this.c = c;
	}

	public String getD() {
		return d;
	}

	public void setD(String d) {
		this.d = d;
	}

	public String getE() {
		return e;
	}

	public void setE(String e) {
		this.e = e;
	}

	public String getF() {
		return f;
	}

	public void setF(String f) {
		this.f = f;
	}

	public String getG() {
		return g;
	}

	public void setG(String g) {
		this.g = g;
	}

	public String getH() {
		return h;
	}

	public void setH(String h) {
		this.h = h;
	}

	public String getI() {
		return i;
	}

	public void setI(String i) {
		this.i = i;
	}

	public String getJ() {
		return j;
	}

	public void setJ(String j) {
		this.j = j;
	}

	public String getK() {
		return k;
	}

	public void setK(String k) {
		this.k = k;
	}

	public String getL() {
		return l;
	}

	public void setL(String l) {
		this.l = l;
	}

	public String getM() {
		return m;
	}

	public void setM(String m) {
		this.m = m;
	}

	public String getN() {
		return n;
	}

	public void setN(String n) {
		this.n = n;
	}

	public String getO() {
		return o;
	}

	public void setO(String o) {
		this.o = o;
	}

	public String getP() {
		return p;
	}

	public void setP(String p) {
		this.p = p;
	}

	public String getQ() {
		return q;
	}

	public void setQ(String q) {
		this.q = q;
	}

	public String getR() {
		return r;
	}

	public void setR(String r) {
		this.r = r;
	}

	public String getS() {
		return s;
	}

	public void setS(String s) {
		this.s = s;
	}

	public String getT() {
		return t;
	}

	public void setT(String t) {
		this.t = t;
	}

	public String getU() {
		return u;
	}

	public void setU(String u) {
		this.u = u;
	}

	public String getV() {
		return v;
	}

	public void setV(String v) {
		this.v = v;
	}

	public String getW() {
		return w;
	}

	public void setW(String w) {
		this.w = w;
	}

	public String getX() {
		return x;
	}

	public void setX(String x) {
		this.x = x;
	}

	public String getY() {
		return y;
	}

	public void setY(String y) {
		this.y = y;
	}

	public String getZ() {
		return z;
	}

	public void setZ(String z) {
		this.z = z;
	}

	public String getAa() {
		return aa;
	}

	public void setAa(String aa) {
		this.aa = aa;
	}

	public String getAb() {
		return ab;
	}

	public void setAb(String ab) {
		this.ab = ab;
	}

	public String getAc() {
		return ac;
	}

	public void setAc(String ac) {
		this.ac = ac;
	}

	public String getAd() {
		return ad;
	}

	public void setAd(String ad) {
		this.ad = ad;
	}

	public String getAe() {
		return ae;
	}

	public void setAe(String ae) {
		this.ae = ae;
	}

	public String getAf() {
		return af;
	}

	public void setAf(String af) {
		this.af = af;
	}

	public String getAg() {
		return ag;
	}

	public void setAg(String ag) {
		this.ag = ag;
	}

	public String getAh() {
		return ah;
	}

	public void setAh(String ah) {
		this.ah = ah;
	}

	public String getAi() {
		return ai;
	}

	public void setAi(String ai) {
		this.ai = ai;
	}

	public String getAj() {
		return aj;
	}

	public void setAj(String aj) {
		this.aj = aj;
	}

	public String getAk() {
		return ak;
	}

	public void setAk(String ak) {
		this.ak = ak;
	}

	public String getAl() {
		return al;
	}

	public void setAl(String al) {
		this.al = al;
	}

	public String getAm() {
		return am;
	}

	public void setAm(String am) {
		this.am = am;
	}

	public String getAn() {
		return an;
	}

	public void setAn(String an) {
		this.an = an;
	}

	public String getOther2() {
		return other2;
	}

	public void setOther2(String other2) {
		this.other2 = other2;
	}

	public String getDataCheck() {
		return dataCheck;
	}

	public void setDataCheck(String dataCheck) {
		this.dataCheck = dataCheck;
	}

	public String getRowStatus() {
		return rowStatus;
	}

	public void setRowStatus(String rowStatus) {
		this.rowStatus = rowStatus;
	}

	public String getUsr_id() {
		return usr_id;
	}

	public void setUsr_id(String usr_id) {
		this.usr_id = usr_id;
	}

	public String getFact_su() {
		return fact_su;
	}

	public void setFact_su(String fact_su) {
		this.fact_su = fact_su;
	}

	public String getFact_code() {
		return fact_code;
	}

	public void setFact_code(String fact_code) {
		this.fact_code = fact_code;
	}

	public String getSeq() {
		return seq;
	}

	public void setSeq(String seq) {
		this.seq = seq;
	}

	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public String getFact_su1() {
		return fact_su1;
	}

	public void setFact_su1(String fact_su1) {
		this.fact_su1 = fact_su1;
	}

	public String getFact_su2() {
		return fact_su2;
	}

	public void setFact_su2(String fact_su2) {
		this.fact_su2 = fact_su2;
	}

	public String getFact_su3() {
		return fact_su3;
	}

	public void setFact_su3(String fact_su3) {
		this.fact_su3 = fact_su3;
	}

	public String getFact_su4() {
		return fact_su4;
	}

	public void setFact_su4(String fact_su4) {
		this.fact_su4 = fact_su4;
	}

	public String getBeforeDayStr() {
		return beforeDayStr;
	}

	public void setBeforeDayStr(String beforeDayStr) {
		this.beforeDayStr = beforeDayStr;
	}

	@Override
	public String toString() {
		return "Su02DTO [searchDate=" + searchDate + ", searchUsrId=" + searchUsrId + ", searchPlantCode="
				+ searchPlantCode + ", calcCondition=" + calcCondition + ", ymd=" + ymd + ", hh=" + hh + ", plant_code="
				+ plant_code + ", other=" + other + ", b=" + b + ", c=" + c + ", d=" + d + ", e=" + e + ", f=" + f
				+ ", g=" + g + ", h=" + h + ", i=" + i + ", j=" + j + ", k=" + k + ", l=" + l + ", m=" + m + ", n=" + n
				+ ", o=" + o + ", p=" + p + ", q=" + q + ", r=" + r + ", s=" + s + ", t=" + t + ", u=" + u + ", v=" + v
				+ ", w=" + w + ", x=" + x + ", y=" + y + ", z=" + z + ", aa=" + aa + ", ab=" + ab + ", ac=" + ac
				+ ", ad=" + ad + ", ae=" + ae + ", af=" + af + ", ag=" + ag + ", ah=" + ah + ", ai=" + ai + ", aj=" + aj
				+ ", ak=" + ak + ", al=" + al + ", am=" + am + ", an=" + an + ", other2=" + other2 + ", dataCheck="
				+ dataCheck + ", rowStatus=" + rowStatus + ", usr_id=" + usr_id + ", fact_su=" + fact_su
				+ ", fact_code=" + fact_code + ", seq=" + seq + ", key=" + key + ", fact_su1=" + fact_su1
				+ ", fact_su2=" + fact_su2 + ", fact_su3=" + fact_su3 + ", fact_su4=" + fact_su4 + ", beforeDayStr="
				+ beforeDayStr + "]";
	}
}