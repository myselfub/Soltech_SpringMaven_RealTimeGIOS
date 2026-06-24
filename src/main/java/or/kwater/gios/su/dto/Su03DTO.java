package or.kwater.gios.su.dto;

import or.kwater.gios.web.common.dto.QueryBizDTO;

/**
 * SU02 관련 DTO
 * 
 * [관련 테이블] 1. T_GIOS_CODE - 공통코드정보 2. T_GIOS_FAQS - 게시글_기술지원요청 3.
 * T_GIOS_FAQS_STAT - 게시글_상태정보 4. T_GIOS_USER - 사용자 5. ARREO_SMS
 * 
 * @author 노소라
 * @version 1.0
 *
 */
public class Su03DTO extends QueryBizDTO {
	// --------------Input--------------
	private String searchReqFromDate; // 요청조회시작일자
	private String searchReqToDate; // 요청조회종료일자
	private String searchRequestor; // 요청자
	private String searchWrkFnlGbnCd; //
	private String searchWrkFnlGbnCdDetail;
	private String searchMjrReqClCode;
	private String searchMdlReqClCode;
	private String searchMnrReqClCode;
	private String searchMjrEqpClCode;
	private String searchMdlEqpClCode;
	private String searchMnrEqpClCode;
	private String searchCompDtType;
	private String searchCompFromDate;
	private String searchCompToDate;
	private String searchWorker;

	private String searchFaqId;

	// --------------Output--------------

	private String faq_num;
	private String faq_id; // 게시글 번호
	private String faq_nm; // FAQ_NM : 게시글 제목
	private String req_nm; //
	private String dday_gbn_cd; //
	private String dday_gbn_nm; //
	private String faq_usr_id; // 게시글_요청자
	private String faq_usr_no; // 게시글_요청자
	private String cre_dt; // 게시글_작성일시
	private String faq_dt; // 게시글_요청일시
	private String due_dt; // 완료예정일
	private String wrk_nm; // 작업자 명
	private String wrk_start_date; // 작업시작일자
	private String wrk_end_date; // 작업종료일자
	private String attch_yn; // 첨부파일여부
	private String wrk_fnl_gbn_cd; // WRK_FNL_GBN_CD : 최종상태구분
	private String wrk_fnl_gbn_nm; // 코드명
	private String req_attch_pth_nm; // 요청첨부파일경로명
	private String req_attch_nm; // 요청첨부파일명
	private String rst_attch_pth_nm; // 결과첨부파일경로명
	private String rst_attch_nm; // 결과첨부파일명
	private String mjr_req_cl_code; // 대분류구분코드(요청)
	private String mjr_req_code_id; // 대분류구분코드ID(요청)
	private String mdl_req_cl_code; // 중분류구분코드(요청)
	private String mdl_req_code_id; // 중분류구분코드ID(요청)
	private String mnr_req_cl_code; // 소분류구분코드(요청)
	private String mnr_req_code_id; // 소분류구분코드ID(요청)
	private String mjr_eqp_cl_code; // 대분류구분코드(장비)
	private String mjr_eqp_code_id; // 대분류구분코드ID(장비)
	private String mdl_eqp_cl_code; // 중분류구분코드(장비)
	private String mdl_eqp_code_id; // 중분류구분코드ID(장비)
	private String mnr_eqp_cl_code; // 소분류구분코드(장비)
	private String mnr_eqp_code_id; // 소분류구분코드ID(장비)
	private String ins_id; // 등록자ID
	private String upd_id; // 수정자ID
	private String default_code_nm;
	private String faq_cnts; // FAC_CNTS : 게시글 내용
	private String faq_cont1;
	private String faq_cont2;
	private String faq_cont3;
	private String faq_cont4;
	private String faq_cont5;
	private String faq_cont6;
	private String faq_cont7;
	private String faq_cont8;
	private String faq_cont9;
	private String faq_cont10;
	private String rslt_cnts; // 결과 내용
	private String rslt_cont1;
	private String rslt_cont2;
	private String rslt_cont3;
	private String rslt_cont4;
	private String rslt_cont5;
	private String rslt_cont6;
	private String rslt_cont7;
	private String rslt_cont8;
	private String rslt_cont9;
	private String rslt_cont10;
	private String wrk_dt; // 작업일
	private String gen_code_id;
	private String usr_id; // 로그인한 사용자 아이디
	private String f_faq_alarm_yn; // 로그인한 사용자 아이디
	private String f_worker_role; // 로그인한 사용자 점검정비팀 유무 및 권한

	private String ischangedreqfile;
	private String ischangedrstfile;

	public String getSearchReqFromDate() {
		return searchReqFromDate;
	}

	public void setSearchReqFromDate(String searchReqFromDate) {
		this.searchReqFromDate = searchReqFromDate;
	}

	public String getSearchReqToDate() {
		return searchReqToDate;
	}

	public void setSearchReqToDate(String searchReqToDate) {
		this.searchReqToDate = searchReqToDate;
	}

	public String getSearchRequestor() {
		return searchRequestor;
	}

	public void setSearchRequestor(String searchRequestor) {
		this.searchRequestor = searchRequestor;
	}

	public String getSearchWrkFnlGbnCd() {
		return searchWrkFnlGbnCd;
	}

	public void setSearchWrkFnlGbnCd(String searchWrkFnlGbnCd) {
		this.searchWrkFnlGbnCd = searchWrkFnlGbnCd;
	}

	public String getSearchWrkFnlGbnCdDetail() {
		return searchWrkFnlGbnCdDetail;
	}

	public void setSearchWrkFnlGbnCdDetail(String searchWrkFnlGbnCdDetail) {
		this.searchWrkFnlGbnCdDetail = searchWrkFnlGbnCdDetail;
	}

	public String getSearchMjrReqClCode() {
		return searchMjrReqClCode;
	}

	public void setSearchMjrReqClCode(String searchMjrReqClCode) {
		this.searchMjrReqClCode = searchMjrReqClCode;
	}

	public String getSearchMdlReqClCode() {
		return searchMdlReqClCode;
	}

	public void setSearchMdlReqClCode(String searchMdlReqClCode) {
		this.searchMdlReqClCode = searchMdlReqClCode;
	}

	public String getSearchMnrReqClCode() {
		return searchMnrReqClCode;
	}

	public void setSearchMnrReqClCode(String searchMnrReqClCode) {
		this.searchMnrReqClCode = searchMnrReqClCode;
	}

	public String getSearchMjrEqpClCode() {
		return searchMjrEqpClCode;
	}

	public void setSearchMjrEqpClCode(String searchMjrEqpClCode) {
		this.searchMjrEqpClCode = searchMjrEqpClCode;
	}

	public String getSearchMdlEqpClCode() {
		return searchMdlEqpClCode;
	}

	public void setSearchMdlEqpClCode(String searchMdlEqpClCode) {
		this.searchMdlEqpClCode = searchMdlEqpClCode;
	}

	public String getSearchMnrEqpClCode() {
		return searchMnrEqpClCode;
	}

	public void setSearchMnrEqpClCode(String searchMnrEqpClCode) {
		this.searchMnrEqpClCode = searchMnrEqpClCode;
	}

	public String getSearchCompDtType() {
		return searchCompDtType;
	}

	public void setSearchCompDtType(String searchCompDtType) {
		this.searchCompDtType = searchCompDtType;
	}

	public String getSearchCompFromDate() {
		return searchCompFromDate;
	}

	public void setSearchCompFromDate(String searchCompFromDate) {
		this.searchCompFromDate = searchCompFromDate;
	}

	public String getSearchCompToDate() {
		return searchCompToDate;
	}

	public void setSearchCompToDate(String searchCompToDate) {
		this.searchCompToDate = searchCompToDate;
	}

	public String getSearchWorker() {
		return searchWorker;
	}

	public void setSearchWorker(String searchWorker) {
		this.searchWorker = searchWorker;
	}

	public String getSearchFaqId() {
		return searchFaqId;
	}

	public void setSearchFaqId(String searchFaqId) {
		this.searchFaqId = searchFaqId;
	}

	public String getFaq_num() {
		return faq_num;
	}

	public void setFaq_num(String faq_num) {
		this.faq_num = faq_num;
	}

	public String getFaq_id() {
		return faq_id;
	}

	public void setFaq_id(String faq_id) {
		this.faq_id = faq_id;
	}

	public String getFaq_nm() {
		return faq_nm;
	}

	public void setFaq_nm(String faq_nm) {
		this.faq_nm = faq_nm;
	}

	public String getReq_nm() {
		return req_nm;
	}

	public void setReq_nm(String req_nm) {
		this.req_nm = req_nm;
	}

	public String getDday_gbn_cd() {
		return dday_gbn_cd;
	}

	public void setDday_gbn_cd(String dday_gbn_cd) {
		this.dday_gbn_cd = dday_gbn_cd;
	}

	public String getDday_gbn_nm() {
		return dday_gbn_nm;
	}

	public void setDday_gbn_nm(String dday_gbn_nm) {
		this.dday_gbn_nm = dday_gbn_nm;
	}

	public String getFaq_usr_id() {
		return faq_usr_id;
	}

	public void setFaq_usr_id(String faq_usr_id) {
		this.faq_usr_id = faq_usr_id;
	}

	public String getFaq_usr_no() {
		return faq_usr_no;
	}
	
	public void setFaq_usr_no(String faq_usr_no) {
		this.faq_usr_no = faq_usr_no;
	}

	public String getCre_dt() {
		return cre_dt;
	}

	public void setCre_dt(String cre_dt) {
		this.cre_dt = cre_dt;
	}

	public String getFaq_dt() {
		return faq_dt;
	}

	public void setFaq_dt(String faq_dt) {
		this.faq_dt = faq_dt;
	}

	public String getDue_dt() {
		return due_dt;
	}
	
	public void setDue_dt(String due_dt) {
		this.due_dt = due_dt;
	}

	public String getWrk_nm() {
		return wrk_nm;
	}

	public void setWrk_nm(String wrk_nm) {
		this.wrk_nm = wrk_nm;
	}

	public String getWrk_start_date() {
		return wrk_start_date;
	}

	public void setWrk_start_date(String wrk_start_date) {
		this.wrk_start_date = wrk_start_date;
	}

	public String getWrk_end_date() {
		return wrk_end_date;
	}

	public void setWrk_end_date(String wrk_end_date) {
		this.wrk_end_date = wrk_end_date;
	}

	public String getAttch_yn() {
		return attch_yn;
	}

	public void setAttch_yn(String attch_yn) {
		this.attch_yn = attch_yn;
	}

	public String getWrk_fnl_gbn_cd() {
		return wrk_fnl_gbn_cd;
	}

	public void setWrk_fnl_gbn_cd(String wrk_fnl_gbn_cd) {
		this.wrk_fnl_gbn_cd = wrk_fnl_gbn_cd;
	}

	public String getWrk_fnl_gbn_nm() {
		return wrk_fnl_gbn_nm;
	}

	public void setWrk_fnl_gbn_nm(String wrk_fnl_gbn_nm) {
		this.wrk_fnl_gbn_nm = wrk_fnl_gbn_nm;
	}

	public String getReq_attch_pth_nm() {
		return req_attch_pth_nm;
	}

	public void setReq_attch_pth_nm(String req_attch_pth_nm) {
		this.req_attch_pth_nm = req_attch_pth_nm;
	}

	public String getReq_attch_nm() {
		return req_attch_nm;
	}

	public void setReq_attch_nm(String req_attch_nm) {
		this.req_attch_nm = req_attch_nm;
	}

	public String getRst_attch_pth_nm() {
		return rst_attch_pth_nm;
	}

	public void setRst_attch_pth_nm(String rst_attch_pth_nm) {
		this.rst_attch_pth_nm = rst_attch_pth_nm;
	}

	public String getRst_attch_nm() {
		return rst_attch_nm;
	}

	public void setRst_attch_nm(String rst_attch_nm) {
		this.rst_attch_nm = rst_attch_nm;
	}

	public String getMjr_req_cl_code() {
		return mjr_req_cl_code;
	}

	public void setMjr_req_cl_code(String mjr_req_cl_code) {
		this.mjr_req_cl_code = mjr_req_cl_code;
	}

	public String getMjr_req_code_id() {
		return mjr_req_code_id;
	}

	public void setMjr_req_code_id(String mjr_req_code_id) {
		this.mjr_req_code_id = mjr_req_code_id;
	}

	public String getMdl_req_cl_code() {
		return mdl_req_cl_code;
	}

	public void setMdl_req_cl_code(String mdl_req_cl_code) {
		this.mdl_req_cl_code = mdl_req_cl_code;
	}

	public String getMdl_req_code_id() {
		return mdl_req_code_id;
	}

	public void setMdl_req_code_id(String mdl_req_code_id) {
		this.mdl_req_code_id = mdl_req_code_id;
	}

	public String getMnr_req_cl_code() {
		return mnr_req_cl_code;
	}

	public void setMnr_req_cl_code(String mnr_req_cl_code) {
		this.mnr_req_cl_code = mnr_req_cl_code;
	}

	public String getMnr_req_code_id() {
		return mnr_req_code_id;
	}

	public void setMnr_req_code_id(String mnr_req_code_id) {
		this.mnr_req_code_id = mnr_req_code_id;
	}

	public String getMjr_eqp_cl_code() {
		return mjr_eqp_cl_code;
	}

	public void setMjr_eqp_cl_code(String mjr_eqp_cl_code) {
		this.mjr_eqp_cl_code = mjr_eqp_cl_code;
	}

	public String getMjr_eqp_code_id() {
		return mjr_eqp_code_id;
	}

	public void setMjr_eqp_code_id(String mjr_eqp_code_id) {
		this.mjr_eqp_code_id = mjr_eqp_code_id;
	}

	public String getMdl_eqp_cl_code() {
		return mdl_eqp_cl_code;
	}

	public void setMdl_eqp_cl_code(String mdl_eqp_cl_code) {
		this.mdl_eqp_cl_code = mdl_eqp_cl_code;
	}

	public String getMdl_eqp_code_id() {
		return mdl_eqp_code_id;
	}

	public void setMdl_eqp_code_id(String mdl_eqp_code_id) {
		this.mdl_eqp_code_id = mdl_eqp_code_id;
	}

	public String getMnr_eqp_cl_code() {
		return mnr_eqp_cl_code;
	}

	public void setMnr_eqp_cl_code(String mnr_eqp_cl_code) {
		this.mnr_eqp_cl_code = mnr_eqp_cl_code;
	}

	public String getMnr_eqp_code_id() {
		return mnr_eqp_code_id;
	}

	public void setMnr_eqp_code_id(String mnr_eqp_code_id) {
		this.mnr_eqp_code_id = mnr_eqp_code_id;
	}

	public String getIns_id() {
		return ins_id;
	}

	public void setIns_id(String ins_id) {
		this.ins_id = ins_id;
	}

	public String getUpd_id() {
		return upd_id;
	}

	public void setUpd_id(String upd_id) {
		this.upd_id = upd_id;
	}

	public String getDefault_code_nm() {
		return default_code_nm;
	}

	public void setDefault_code_nm(String default_code_nm) {
		this.default_code_nm = default_code_nm;
	}

	public String getFaq_cnts() {
		return faq_cnts;
	}

	public void setFaq_cnts(String faq_cnts) {
		this.faq_cnts = faq_cnts;
	}

	public String getfaq_cont1() {
		return faq_cont1;
	}

	public void setFaq_cont1(String faq_cont1) {
		this.faq_cont1 = faq_cont1;
	}

	public String getfaq_cont2() {
		return faq_cont2;
	}

	public void setFaq_cont2(String faq_cont2) {
		this.faq_cont2 = faq_cont2;
	}

	public String getfaq_cont3() {
		return faq_cont3;
	}

	public void setFaq_cont3(String faq_cont3) {
		this.faq_cont3 = faq_cont3;
	}

	public String getfaq_cont4() {
		return faq_cont4;
	}

	public void setFaq_cont4(String faq_cont4) {
		this.faq_cont4 = faq_cont4;
	}

	public String getfaq_cont5() {
		return faq_cont5;
	}

	public void setFaq_cont5(String faq_cont5) {
		this.faq_cont5 = faq_cont5;
	}

	public String getfaq_cont6() {
		return faq_cont6;
	}

	public void setFaq_cont6(String faq_cont6) {
		this.faq_cont6 = faq_cont6;
	}

	public String getfaq_cont7() {
		return faq_cont7;
	}

	public void setFaq_cont7(String faq_cont7) {
		this.faq_cont7 = faq_cont7;
	}

	public String getfaq_cont8() {
		return faq_cont8;
	}

	public void setFaq_cont8(String faq_cont8) {
		this.faq_cont8 = faq_cont8;
	}

	public String getfaq_cont9() {
		return faq_cont9;
	}

	public void setFaq_cont9(String faq_cont9) {
		this.faq_cont9 = faq_cont9;
	}

	public String getfaq_cont10() {
		return faq_cont10;
	}

	public void setFaq_cont10(String faq_cont10) {
		this.faq_cont10 = faq_cont10;
	}

	public String getRslt_cnts() {
		return rslt_cnts;
	}

	public void setRslt_cnts(String rslt_cnts) {
		this.rslt_cnts = rslt_cnts;
	}

	public String getRslt_cont10() {
		return rslt_cont10;
	}

	public void setRslt_cont10(String rslt_cont10) {
		this.rslt_cont10 = rslt_cont10;
	}

	public String getRslt_cont1() {
		return rslt_cont1;
	}

	public void setRslt_cont1(String rslt_cont1) {
		this.rslt_cont1 = rslt_cont1;
	}

	public String getRslt_cont2() {
		return rslt_cont2;
	}

	public void setRslt_cont2(String rslt_cont2) {
		this.rslt_cont2 = rslt_cont2;
	}

	public String getRslt_cont3() {
		return rslt_cont3;
	}

	public void setRslt_cont3(String rslt_cont3) {
		this.rslt_cont3 = rslt_cont3;
	}

	public String getRslt_cont4() {
		return rslt_cont4;
	}

	public void setRslt_cont4(String rslt_cont4) {
		this.rslt_cont4 = rslt_cont4;
	}

	public String getRslt_cont5() {
		return rslt_cont5;
	}

	public void setRslt_cont5(String rslt_cont5) {
		this.rslt_cont5 = rslt_cont5;
	}

	public String getRslt_cont6() {
		return rslt_cont6;
	}

	public void setRslt_cont6(String rslt_cont6) {
		this.rslt_cont6 = rslt_cont6;
	}

	public String getRslt_cont7() {
		return rslt_cont7;
	}

	public void setRslt_cont7(String rslt_cont7) {
		this.rslt_cont7 = rslt_cont7;
	}

	public String getRslt_cont8() {
		return rslt_cont8;
	}

	public void setRslt_cont8(String rslt_cont8) {
		this.rslt_cont8 = rslt_cont8;
	}

	public String getRslt_cont9() {
		return rslt_cont9;
	}

	public void setRslt_cont9(String rslt_cont9) {
		this.rslt_cont9 = rslt_cont9;
	}

	public String getWrk_dt() {
		return wrk_dt;
	}

	public void setWrk_dt(String wrk_dt) {
		this.wrk_dt = wrk_dt;
	}

	public String getGen_code_id() {
		return gen_code_id;
	}

	public void setGen_code_id(String gen_code_id) {
		this.gen_code_id = gen_code_id;
	}

	public String getUsr_id() {
		return usr_id;
	}

	public void setUsr_id(String usr_id) {
		this.usr_id = usr_id;
	}

	public String getF_faq_alarm_yn() {
		return f_faq_alarm_yn;
	}

	public void setF_faq_alarm_yn(String f_faq_alarm_yn) {
		this.f_faq_alarm_yn = f_faq_alarm_yn;
	}

	public String getF_worker_role() {
		return f_worker_role;
	}

	public void setF_worker_role(String f_worker_role) {
		this.f_worker_role = f_worker_role;
	}

	public String getIschangedreqfile() {
		return ischangedreqfile;
	}

	public void setIschangedreqfile(String ischangedreqfile) {
		this.ischangedreqfile = ischangedreqfile;
	}

	public String getIschangedrstfile() {
		return ischangedrstfile;
	}

	public void setIschangedrstfile(String ischangedrstfile) {
		this.ischangedrstfile = ischangedrstfile;
	}

	@Override
	public String toString() {
		return "Su03DTO [searchReqFromDate=" + searchReqFromDate + ", searchReqToDate=" + searchReqToDate
				+ ", searchRequestor=" + searchRequestor + ", searchWrkFnlGbnCd=" + searchWrkFnlGbnCd
				+ ", searchWrkFnlGbnCdDetail=" + searchWrkFnlGbnCdDetail + ", searchMjrReqClCode=" + searchMjrReqClCode
				+ ", searchMdlReqClCode=" + searchMdlReqClCode + ", searchMnrReqClCode=" + searchMnrReqClCode
				+ ", searchMjrEqpClCode=" + searchMjrEqpClCode + ", searchMdlEqpClCode=" + searchMdlEqpClCode
				+ ", searchMnrEqpClCode=" + searchMnrEqpClCode + ", searchCompDtType=" + searchCompDtType
				+ ", searchCompFromDate=" + searchCompFromDate + ", searchCompToDate=" + searchCompToDate
				+ ", searchWorker=" + searchWorker + ", searchFaqId=" + searchFaqId + ", faq_num=" + faq_num
				+ ", faq_id=" + faq_id + ", faq_nm=" + faq_nm + ", req_nm=" + req_nm + ", dday_gbn_cd=" + dday_gbn_cd
				+ ", dday_gbn_nm=" + dday_gbn_nm + ", faq_usr_id=" + faq_usr_id + ", faq_usr_no=" + faq_usr_no
				+ ", cre_dt=" + cre_dt + ", faq_dt=" + faq_dt + ", due_dt=" + due_dt + ", wrk_nm=" + wrk_nm
				+ ", wrk_start_date=" + wrk_start_date + ", wrk_end_date=" + wrk_end_date + ", attch_yn=" + attch_yn
				+ ", wrk_fnl_gbn_cd=" + wrk_fnl_gbn_cd + ", wrk_fnl_gbn_nm=" + wrk_fnl_gbn_nm + ", req_attch_pth_nm="
				+ req_attch_pth_nm + ", req_attch_nm=" + req_attch_nm + ", rst_attch_pth_nm=" + rst_attch_pth_nm
				+ ", rst_attch_nm=" + rst_attch_nm + ", mjr_req_cl_code=" + mjr_req_cl_code + ", mjr_req_code_id="
				+ mjr_req_code_id + ", mdl_req_cl_code=" + mdl_req_cl_code + ", mdl_req_code_id=" + mdl_req_code_id
				+ ", mnr_req_cl_code=" + mnr_req_cl_code + ", mnr_req_code_id=" + mnr_req_code_id + ", mjr_eqp_cl_code="
				+ mjr_eqp_cl_code + ", mjr_eqp_code_id=" + mjr_eqp_code_id + ", mdl_eqp_cl_code=" + mdl_eqp_cl_code
				+ ", mdl_eqp_code_id=" + mdl_eqp_code_id + ", mnr_eqp_cl_code=" + mnr_eqp_cl_code + ", mnr_eqp_code_id="
				+ mnr_eqp_code_id + ", ins_id=" + ins_id + ", upd_id=" + upd_id + ", default_code_nm=" + default_code_nm
				+ ", faq_cnts=" + faq_cnts + ", faq_cont1=" + faq_cont1 + ", faq_cont2=" + faq_cont2 + ", faq_cont3="
				+ faq_cont3 + ", faq_cont4=" + faq_cont4 + ", faq_cont5=" + faq_cont5 + ", faq_cont6=" + faq_cont6
				+ ", faq_cont7=" + faq_cont7 + ", faq_cont8=" + faq_cont8 + ", faq_cont9=" + faq_cont9 + ", faq_cont10="
				+ faq_cont10 + ", rslt_cnts=" + rslt_cnts + ", rslt_cont1=" + rslt_cont1 + ", rslt_cont2=" + rslt_cont2
				+ ", rslt_cont3=" + rslt_cont3 + ", rslt_cont4=" + rslt_cont4 + ", rslt_cont5=" + rslt_cont5
				+ ", rslt_cont6=" + rslt_cont6 + ", rslt_cont7=" + rslt_cont7 + ", rslt_cont8=" + rslt_cont8
				+ ", rslt_cont9=" + rslt_cont9 + ", rslt_cont10=" + rslt_cont10 + ", wrk_dt=" + wrk_dt
				+ ", gen_code_id=" + gen_code_id + ", usr_id=" + usr_id + ", f_faq_alarm_yn=" + f_faq_alarm_yn
				+ ", f_worker_role=" + f_worker_role + ", ischangedreqfile=" + ischangedreqfile + ", ischangedrstfile="
				+ ischangedrstfile + "]";
	}
}