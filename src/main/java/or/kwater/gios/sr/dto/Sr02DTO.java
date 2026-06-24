package or.kwater.gios.sr.dto;

import or.kwater.gios.web.common.dto.QueryBizDTO;

public class Sr02DTO extends QueryBizDTO {
	private String damlist;
	private String taglist;
	private String tagInfochk;
	private String gbncode;
	private String tagname;
	private String description;
	private String starttime;
	private String endtime;
	private int excelDown;

	private String tagdate;
	private String tagvalue;

	// 페이지 구분
	private int startnum;
	private int endnum;
	private String prevlist;
	private String nextlist;

	private String page_cnt;

	// 검색 대상 지정 : 값이 on 이면 댐 아니면 보
	private String damSearch;

	private String a_name;
	private String a_tag;
	private String a_next;
	private String a_desc;
	private String a_iscan;
	private String a_scant;
	private String a_smoth;
	private String a_iodv;
	private String a_ioht;
	private String a_ioad;
	private String a_iosc;
	private String a_elo;
	private String a_ehi;
	private String a_egudesc;
	private String a_iam;
	private String a_ienab;
	private String a_adi;
	private String a_lolo;
	private String a_lo;
	private String a_hi;
	private String a_hihi;
	private String a_roc;
	private String a_dband;
	private String a_pri;
	private String a_eout;
	private String a_sa1;
	private String a_sa2;
	private String a_sa3;
	private String a_area1;
	private String a_area2;
	private String a_area3;
	private String a_area4;
	private String a_area5;
	private String a_area6;
	private String a_area7;
	private String a_area8;
	private String a_area9;
	private String a_area10;
	private String a_area11;
	private String a_area12;
	private String a_area13;
	private String a_area14;
	private String a_area15;
	private String a_almext1;
	private String a_almext2;
	private String a_esigtype;
	private String a_esigcont;
	private String a_esigack;
	private String a_esigtrap;
	private String a_pdr_updaterate;
	private String a_pdr_accesstime;
	private String a_pdr_deadband;
	private String a_pdr_latchdata;
	private String a_pdr_disableout;
	private String a_pdr_arraylength;
	private String a_hist_desc;
	private String a_hist_collect;
	private String a_hist_interval;
	private String a_hist_offset;
	private String a_hist_timeres;
	private String a_hist_compress;
	private String a_hist_deadband;
	private String a_hist_comptype;
	private String a_hist_comptime;
	private String a_scale_enabled;
	private String a_scale_clamp;
	private String a_scale_useegu;
	private String a_scale_rawlow;
	private String a_scale_rawhigh;
	private String a_scale_low;
	private String a_scale_high;
	private String a_cold;
	private String a_event;
	private String a_rout;
	private String a_lolim;
	private String a_hilim;
	private String a_rate;
	private String a_inv;
	private String a_opendesc;
	private String a_closedesc;
	private String a_almck;

	private String a_get2;
	private String a_get3;
	private String a_get4;
	private String a_get5;
	private String a_get6;
	private String a_get7;
	private String a_get8;
	private String a_exp;

	// 태그정보 데이터 조회
	private String excepres;
	private String tagsch_dam;
	private String tagsch_time;
	private String tagsch_tagnm;
	private String tagsch_val;
	private String taginfo_count;

	private String id;
	private String first_cnt;
	private String last_cnt;
	private String total_cnt;

	public String getDamlist() {
		return damlist;
	}

	public void setDamlist(String damlist) {
		this.damlist = damlist;
	}

	public String getTaglist() {
		return taglist;
	}

	public void setTaglist(String taglist) {
		this.taglist = taglist;
	}

	public String getTagInfochk() {
		return tagInfochk;
	}

	public void setTagInfochk(String tagInfochk) {
		this.tagInfochk = tagInfochk;
	}

	public String getTagname() {
		return tagname;
	}

	public void setTagname(String tagname) {
		this.tagname = tagname;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getStarttime() {
		return starttime;
	}

	public void setStarttime(String starttime) {
		this.starttime = starttime;
	}

	public String getEndtime() {
		return endtime;
	}

	public void setEndtime(String endtime) {
		this.endtime = endtime;
	}

	public int getExcelDown() {
		return excelDown;
	}

	public void setExcelDown(int excelDown) {
		this.excelDown = excelDown;
	}

	public String getTagdate() {
		return tagdate;
	}

	public void setTagdate(String tagdate) {
		this.tagdate = tagdate;
	}

	public String getTagvalue() {
		return tagvalue;
	}

	public void setTagvalue(String tagvalue) {
		this.tagvalue = tagvalue;
	}

	public int getStartnum() {
		return startnum;
	}

	public void setStartnum(int startnum) {
		this.startnum = startnum;
	}

	public int getEndnum() {
		return endnum;
	}

	public void setEndnum(int endnum) {
		this.endnum = endnum;
	}

	public String getPrevlist() {
		return prevlist;
	}

	public void setPrevlist(String prevlist) {
		this.prevlist = prevlist;
	}

	public String getNextlist() {
		return nextlist;
	}

	public void setNextlist(String nextlist) {
		this.nextlist = nextlist;
	}

	public String getPage_cnt() {
		return page_cnt;
	}

	public void setPage_cnt(String page_cnt) {
		this.page_cnt = page_cnt;
	}

	public String getDamSearch() {
		return damSearch;
	}

	public void setDamSearch(String damSearch) {
		this.damSearch = damSearch;
	}

	public String getA_name() {
		return a_name;
	}

	public void setA_name(String a_name) {
		this.a_name = a_name;
	}

	public String getA_tag() {
		return a_tag;
	}

	public void setA_tag(String a_tag) {
		this.a_tag = a_tag;
	}

	public String getA_next() {
		return a_next;
	}

	public void setA_next(String a_next) {
		this.a_next = a_next;
	}

	public String getA_desc() {
		return a_desc;
	}

	public void setA_desc(String a_desc) {
		this.a_desc = a_desc;
	}

	public String getA_iscan() {
		return a_iscan;
	}

	public void setA_iscan(String a_iscan) {
		this.a_iscan = a_iscan;
	}

	public String getA_scant() {
		return a_scant;
	}

	public void setA_scant(String a_scant) {
		this.a_scant = a_scant;
	}

	public String getA_smoth() {
		return a_smoth;
	}

	public void setA_smoth(String a_smoth) {
		this.a_smoth = a_smoth;
	}

	public String getA_iodv() {
		return a_iodv;
	}

	public void setA_iodv(String a_iodv) {
		this.a_iodv = a_iodv;
	}

	public String getA_ioht() {
		return a_ioht;
	}

	public void setA_ioht(String a_ioht) {
		this.a_ioht = a_ioht;
	}

	public String getA_ioad() {
		return a_ioad;
	}

	public void setA_ioad(String a_ioad) {
		this.a_ioad = a_ioad;
	}

	public String getA_iosc() {
		return a_iosc;
	}

	public void setA_iosc(String a_iosc) {
		this.a_iosc = a_iosc;
	}

	public String getA_elo() {
		return a_elo;
	}

	public void setA_elo(String a_elo) {
		this.a_elo = a_elo;
	}

	public String getA_ehi() {
		return a_ehi;
	}

	public void setA_ehi(String a_ehi) {
		this.a_ehi = a_ehi;
	}

	public String getA_egudesc() {
		return a_egudesc;
	}

	public void setA_egudesc(String a_egudesc) {
		this.a_egudesc = a_egudesc;
	}

	public String getA_iam() {
		return a_iam;
	}

	public void setA_iam(String a_iam) {
		this.a_iam = a_iam;
	}

	public String getA_ienab() {
		return a_ienab;
	}

	public void setA_ienab(String a_ienab) {
		this.a_ienab = a_ienab;
	}

	public String getA_adi() {
		return a_adi;
	}

	public void setA_adi(String a_adi) {
		this.a_adi = a_adi;
	}

	public String getA_lolo() {
		return a_lolo;
	}

	public void setA_lolo(String a_lolo) {
		this.a_lolo = a_lolo;
	}

	public String getA_lo() {
		return a_lo;
	}

	public void setA_lo(String a_lo) {
		this.a_lo = a_lo;
	}

	public String getA_hi() {
		return a_hi;
	}

	public void setA_hi(String a_hi) {
		this.a_hi = a_hi;
	}

	public String getA_hihi() {
		return a_hihi;
	}

	public void setA_hihi(String a_hihi) {
		this.a_hihi = a_hihi;
	}

	public String getA_roc() {
		return a_roc;
	}

	public void setA_roc(String a_roc) {
		this.a_roc = a_roc;
	}

	public String getA_dband() {
		return a_dband;
	}

	public void setA_dband(String a_dband) {
		this.a_dband = a_dband;
	}

	public String getA_pri() {
		return a_pri;
	}

	public void setA_pri(String a_pri) {
		this.a_pri = a_pri;
	}

	public String getA_eout() {
		return a_eout;
	}

	public void setA_eout(String a_eout) {
		this.a_eout = a_eout;
	}

	public String getA_sa1() {
		return a_sa1;
	}

	public void setA_sa1(String a_sa1) {
		this.a_sa1 = a_sa1;
	}

	public String getA_sa2() {
		return a_sa2;
	}

	public void setA_sa2(String a_sa2) {
		this.a_sa2 = a_sa2;
	}

	public String getA_sa3() {
		return a_sa3;
	}

	public void setA_sa3(String a_sa3) {
		this.a_sa3 = a_sa3;
	}

	public String getA_area1() {
		return a_area1;
	}

	public void setA_area1(String a_area1) {
		this.a_area1 = a_area1;
	}

	public String getA_area2() {
		return a_area2;
	}

	public void setA_area2(String a_area2) {
		this.a_area2 = a_area2;
	}

	public String getA_area3() {
		return a_area3;
	}

	public void setA_area3(String a_area3) {
		this.a_area3 = a_area3;
	}

	public String getA_area4() {
		return a_area4;
	}

	public void setA_area4(String a_area4) {
		this.a_area4 = a_area4;
	}

	public String getA_area5() {
		return a_area5;
	}

	public void setA_area5(String a_area5) {
		this.a_area5 = a_area5;
	}

	public String getA_area6() {
		return a_area6;
	}

	public void setA_area6(String a_area6) {
		this.a_area6 = a_area6;
	}

	public String getA_area7() {
		return a_area7;
	}

	public void setA_area7(String a_area7) {
		this.a_area7 = a_area7;
	}

	public String getA_area8() {
		return a_area8;
	}

	public void setA_area8(String a_area8) {
		this.a_area8 = a_area8;
	}

	public String getA_area9() {
		return a_area9;
	}

	public void setA_area9(String a_area9) {
		this.a_area9 = a_area9;
	}

	public String getA_area10() {
		return a_area10;
	}

	public void setA_area10(String a_area10) {
		this.a_area10 = a_area10;
	}

	public String getA_area11() {
		return a_area11;
	}

	public void setA_area11(String a_area11) {
		this.a_area11 = a_area11;
	}

	public String getA_area12() {
		return a_area12;
	}

	public void setA_area12(String a_area12) {
		this.a_area12 = a_area12;
	}

	public String getA_area13() {
		return a_area13;
	}

	public void setA_area13(String a_area13) {
		this.a_area13 = a_area13;
	}

	public String getA_area14() {
		return a_area14;
	}

	public void setA_area14(String a_area14) {
		this.a_area14 = a_area14;
	}

	public String getA_area15() {
		return a_area15;
	}

	public void setA_area15(String a_area15) {
		this.a_area15 = a_area15;
	}

	public String getA_almext1() {
		return a_almext1;
	}

	public void setA_almext1(String a_almext1) {
		this.a_almext1 = a_almext1;
	}

	public String getA_almext2() {
		return a_almext2;
	}

	public void setA_almext2(String a_almext2) {
		this.a_almext2 = a_almext2;
	}

	public String getA_esigtype() {
		return a_esigtype;
	}

	public void setA_esigtype(String a_esigtype) {
		this.a_esigtype = a_esigtype;
	}

	public String getA_esigcont() {
		return a_esigcont;
	}

	public void setA_esigcont(String a_esigcont) {
		this.a_esigcont = a_esigcont;
	}

	public String getA_esigack() {
		return a_esigack;
	}

	public void setA_esigack(String a_esigack) {
		this.a_esigack = a_esigack;
	}

	public String getA_esigtrap() {
		return a_esigtrap;
	}

	public void setA_esigtrap(String a_esigtrap) {
		this.a_esigtrap = a_esigtrap;
	}

	public String getA_pdr_updaterate() {
		return a_pdr_updaterate;
	}

	public void setA_pdr_updaterate(String a_pdr_updaterate) {
		this.a_pdr_updaterate = a_pdr_updaterate;
	}

	public String getA_pdr_accesstime() {
		return a_pdr_accesstime;
	}

	public void setA_pdr_accesstime(String a_pdr_accesstime) {
		this.a_pdr_accesstime = a_pdr_accesstime;
	}

	public String getA_pdr_deadband() {
		return a_pdr_deadband;
	}

	public void setA_pdr_deadband(String a_pdr_deadband) {
		this.a_pdr_deadband = a_pdr_deadband;
	}

	public String getA_pdr_latchdata() {
		return a_pdr_latchdata;
	}

	public void setA_pdr_latchdata(String a_pdr_latchdata) {
		this.a_pdr_latchdata = a_pdr_latchdata;
	}

	public String getA_pdr_disableout() {
		return a_pdr_disableout;
	}

	public void setA_pdr_disableout(String a_pdr_disableout) {
		this.a_pdr_disableout = a_pdr_disableout;
	}

	public String getA_pdr_arraylength() {
		return a_pdr_arraylength;
	}

	public void setA_pdr_arraylength(String a_pdr_arraylength) {
		this.a_pdr_arraylength = a_pdr_arraylength;
	}

	public String getA_hist_desc() {
		return a_hist_desc;
	}

	public void setA_hist_desc(String a_hist_desc) {
		this.a_hist_desc = a_hist_desc;
	}

	public String getA_hist_collect() {
		return a_hist_collect;
	}

	public void setA_hist_collect(String a_hist_collect) {
		this.a_hist_collect = a_hist_collect;
	}

	public String getA_hist_interval() {
		return a_hist_interval;
	}

	public void setA_hist_interval(String a_hist_interval) {
		this.a_hist_interval = a_hist_interval;
	}

	public String getA_hist_offset() {
		return a_hist_offset;
	}

	public void setA_hist_offset(String a_hist_offset) {
		this.a_hist_offset = a_hist_offset;
	}

	public String getA_hist_timeres() {
		return a_hist_timeres;
	}

	public void setA_hist_timeres(String a_hist_timeres) {
		this.a_hist_timeres = a_hist_timeres;
	}

	public String getA_hist_compress() {
		return a_hist_compress;
	}

	public void setA_hist_compress(String a_hist_compress) {
		this.a_hist_compress = a_hist_compress;
	}

	public String getA_hist_deadband() {
		return a_hist_deadband;
	}

	public void setA_hist_deadband(String a_hist_deadband) {
		this.a_hist_deadband = a_hist_deadband;
	}

	public String getA_hist_comptype() {
		return a_hist_comptype;
	}

	public void setA_hist_comptype(String a_hist_comptype) {
		this.a_hist_comptype = a_hist_comptype;
	}

	public String getA_hist_comptime() {
		return a_hist_comptime;
	}

	public void setA_hist_comptime(String a_hist_comptime) {
		this.a_hist_comptime = a_hist_comptime;
	}

	public String getA_scale_enabled() {
		return a_scale_enabled;
	}

	public void setA_scale_enabled(String a_scale_enabled) {
		this.a_scale_enabled = a_scale_enabled;
	}

	public String getA_scale_clamp() {
		return a_scale_clamp;
	}

	public void setA_scale_clamp(String a_scale_clamp) {
		this.a_scale_clamp = a_scale_clamp;
	}

	public String getA_scale_useegu() {
		return a_scale_useegu;
	}

	public void setA_scale_useegu(String a_scale_useegu) {
		this.a_scale_useegu = a_scale_useegu;
	}

	public String getA_scale_rawlow() {
		return a_scale_rawlow;
	}

	public void setA_scale_rawlow(String a_scale_rawlow) {
		this.a_scale_rawlow = a_scale_rawlow;
	}

	public String getA_scale_rawhigh() {
		return a_scale_rawhigh;
	}

	public void setA_scale_rawhigh(String a_scale_rawhigh) {
		this.a_scale_rawhigh = a_scale_rawhigh;
	}

	public String getA_scale_low() {
		return a_scale_low;
	}

	public void setA_scale_low(String a_scale_low) {
		this.a_scale_low = a_scale_low;
	}

	public String getA_scale_high() {
		return a_scale_high;
	}

	public void setA_scale_high(String a_scale_high) {
		this.a_scale_high = a_scale_high;
	}

	public String getA_cold() {
		return a_cold;
	}

	public void setA_cold(String a_cold) {
		this.a_cold = a_cold;
	}

	public String getA_event() {
		return a_event;
	}

	public void setA_event(String a_event) {
		this.a_event = a_event;
	}

	public String getA_rout() {
		return a_rout;
	}

	public void setA_rout(String a_rout) {
		this.a_rout = a_rout;
	}

	public String getA_lolim() {
		return a_lolim;
	}

	public void setA_lolim(String a_lolim) {
		this.a_lolim = a_lolim;
	}

	public String getA_hilim() {
		return a_hilim;
	}

	public void setA_hilim(String a_hilim) {
		this.a_hilim = a_hilim;
	}

	public String getA_rate() {
		return a_rate;
	}

	public void setA_rate(String a_rate) {
		this.a_rate = a_rate;
	}

	public String getA_inv() {
		return a_inv;
	}

	public void setA_inv(String a_inv) {
		this.a_inv = a_inv;
	}

	public String getA_opendesc() {
		return a_opendesc;
	}

	public void setA_opendesc(String a_opendesc) {
		this.a_opendesc = a_opendesc;
	}

	public String getA_closedesc() {
		return a_closedesc;
	}

	public void setA_closedesc(String a_closedesc) {
		this.a_closedesc = a_closedesc;
	}

	public String getA_almck() {
		return a_almck;
	}

	public void setA_almck(String a_almck) {
		this.a_almck = a_almck;
	}

	public String getA_get2() {
		return a_get2;
	}

	public void setA_get2(String a_get2) {
		this.a_get2 = a_get2;
	}

	public String getA_get3() {
		return a_get3;
	}

	public void setA_get3(String a_get3) {
		this.a_get3 = a_get3;
	}

	public String getA_get4() {
		return a_get4;
	}

	public void setA_get4(String a_get4) {
		this.a_get4 = a_get4;
	}

	public String getA_get5() {
		return a_get5;
	}

	public void setA_get5(String a_get5) {
		this.a_get5 = a_get5;
	}

	public String getA_get6() {
		return a_get6;
	}

	public void setA_get6(String a_get6) {
		this.a_get6 = a_get6;
	}

	public String getA_get7() {
		return a_get7;
	}

	public void setA_get7(String a_get7) {
		this.a_get7 = a_get7;
	}

	public String getA_get8() {
		return a_get8;
	}

	public void setA_get8(String a_get8) {
		this.a_get8 = a_get8;
	}

	public String getA_exp() {
		return a_exp;
	}

	public void setA_exp(String a_exp) {
		this.a_exp = a_exp;
	}

	public String getExcepres() {
		return excepres;
	}

	public void setExcepres(String excepres) {
		this.excepres = excepres;
	}

	public String getTagsch_dam() {
		return tagsch_dam;
	}

	public void setTagsch_dam(String tagsch_dam) {
		this.tagsch_dam = tagsch_dam;
	}

	public String getTagsch_time() {
		return tagsch_time;
	}

	public void setTagsch_time(String tagsch_time) {
		this.tagsch_time = tagsch_time;
	}

	public String getTagsch_tagnm() {
		return tagsch_tagnm;
	}

	public void setTagsch_tagnm(String tagsch_tagnm) {
		this.tagsch_tagnm = tagsch_tagnm;
	}

	public String getTagsch_val() {
		return tagsch_val;
	}

	public void setTagsch_val(String tagsch_val) {
		this.tagsch_val = tagsch_val;
	}

	public String getTaginfo_count() {
		return taginfo_count;
	}

	public void setTaginfo_count(String taginfo_count) {
		this.taginfo_count = taginfo_count;
	}

	public String getFirst_cnt() {
		return first_cnt;
	}

	public void setFirst_cnt(String first_cnt) {
		this.first_cnt = first_cnt;
	}

	public String getLast_cnt() {
		return last_cnt;
	}

	public void setLast_cnt(String last_cnt) {
		this.last_cnt = last_cnt;
	}

	public String getTotal_cnt() {
		return total_cnt;
	}

	public void setTotal_cnt(String total_cnt) {
		this.total_cnt = total_cnt;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getGbncode() {
		return gbncode;
	}

	public void setGbncode(String gbncode) {
		this.gbncode = gbncode;
	}

	@Override
	public String toString() {
		return "Sr02DTO [damlist=" + damlist + ", taglist=" + taglist + ", tagInfochk=" + tagInfochk + ", gbncode="
				+ gbncode + ", tagname=" + tagname + ", description=" + description + ", starttime=" + starttime
				+ ", endtime=" + endtime + ", excelDown=" + excelDown + ", tagdate=" + tagdate + ", tagvalue="
				+ tagvalue + ", startnum=" + startnum + ", endnum=" + endnum + ", prevlist=" + prevlist + ", nextlist="
				+ nextlist + ", page_cnt=" + page_cnt + ", damSearch=" + damSearch + ", a_name=" + a_name + ", a_tag="
				+ a_tag + ", a_next=" + a_next + ", a_desc=" + a_desc + ", a_iscan=" + a_iscan + ", a_scant=" + a_scant
				+ ", a_smoth=" + a_smoth + ", a_iodv=" + a_iodv + ", a_ioht=" + a_ioht + ", a_ioad=" + a_ioad
				+ ", a_iosc=" + a_iosc + ", a_elo=" + a_elo + ", a_ehi=" + a_ehi + ", a_egudesc=" + a_egudesc
				+ ", a_iam=" + a_iam + ", a_ienab=" + a_ienab + ", a_adi=" + a_adi + ", a_lolo=" + a_lolo + ", a_lo="
				+ a_lo + ", a_hi=" + a_hi + ", a_hihi=" + a_hihi + ", a_roc=" + a_roc + ", a_dband=" + a_dband
				+ ", a_pri=" + a_pri + ", a_eout=" + a_eout + ", a_sa1=" + a_sa1 + ", a_sa2=" + a_sa2 + ", a_sa3="
				+ a_sa3 + ", a_area1=" + a_area1 + ", a_area2=" + a_area2 + ", a_area3=" + a_area3 + ", a_area4="
				+ a_area4 + ", a_area5=" + a_area5 + ", a_area6=" + a_area6 + ", a_area7=" + a_area7 + ", a_area8="
				+ a_area8 + ", a_area9=" + a_area9 + ", a_area10=" + a_area10 + ", a_area11=" + a_area11 + ", a_area12="
				+ a_area12 + ", a_area13=" + a_area13 + ", a_area14=" + a_area14 + ", a_area15=" + a_area15
				+ ", a_almext1=" + a_almext1 + ", a_almext2=" + a_almext2 + ", a_esigtype=" + a_esigtype
				+ ", a_esigcont=" + a_esigcont + ", a_esigack=" + a_esigack + ", a_esigtrap=" + a_esigtrap
				+ ", a_pdr_updaterate=" + a_pdr_updaterate + ", a_pdr_accesstime=" + a_pdr_accesstime
				+ ", a_pdr_deadband=" + a_pdr_deadband + ", a_pdr_latchdata=" + a_pdr_latchdata + ", a_pdr_disableout="
				+ a_pdr_disableout + ", a_pdr_arraylength=" + a_pdr_arraylength + ", a_hist_desc=" + a_hist_desc
				+ ", a_hist_collect=" + a_hist_collect + ", a_hist_interval=" + a_hist_interval + ", a_hist_offset="
				+ a_hist_offset + ", a_hist_timeres=" + a_hist_timeres + ", a_hist_compress=" + a_hist_compress
				+ ", a_hist_deadband=" + a_hist_deadband + ", a_hist_comptype=" + a_hist_comptype + ", a_hist_comptime="
				+ a_hist_comptime + ", a_scale_enabled=" + a_scale_enabled + ", a_scale_clamp=" + a_scale_clamp
				+ ", a_scale_useegu=" + a_scale_useegu + ", a_scale_rawlow=" + a_scale_rawlow + ", a_scale_rawhigh="
				+ a_scale_rawhigh + ", a_scale_low=" + a_scale_low + ", a_scale_high=" + a_scale_high + ", a_cold="
				+ a_cold + ", a_event=" + a_event + ", a_rout=" + a_rout + ", a_lolim=" + a_lolim + ", a_hilim="
				+ a_hilim + ", a_rate=" + a_rate + ", a_inv=" + a_inv + ", a_opendesc=" + a_opendesc + ", a_closedesc="
				+ a_closedesc + ", a_almck=" + a_almck + ", a_get2=" + a_get2 + ", a_get3=" + a_get3 + ", a_get4="
				+ a_get4 + ", a_get5=" + a_get5 + ", a_get6=" + a_get6 + ", a_get7=" + a_get7 + ", a_get8=" + a_get8
				+ ", a_exp=" + a_exp + ", excepres=" + excepres + ", tagsch_dam=" + tagsch_dam + ", tagsch_time="
				+ tagsch_time + ", tagsch_tagnm=" + tagsch_tagnm + ", tagsch_val=" + tagsch_val + ", taginfo_count="
				+ taginfo_count + ", id=" + id + ", first_cnt=" + first_cnt + ", last_cnt=" + last_cnt + ", total_cnt="
				+ total_cnt + "]";
	}
}