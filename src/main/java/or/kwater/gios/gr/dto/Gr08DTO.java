package or.kwater.gios.gr.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import or.kwater.gios.web.common.dto.QueryBizDTO;

/**
 * GR 공통 관련 DTO
 * 
 * [관련 테이블]
 * 1. T_GIOS_SULBI_REPORT(신규) - 월간/연간 보고서관리(설비관리)
 * 
 * @author 노소라
 * @version 1.0
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Gr08DTO extends QueryBizDTO{
	// --------------Search--------------
	private String searchSubject;		// 게시글 제목
	private String searchReportName;		// 조회보고서 명
	private String searchReportType;		// 조회보고서 유형
	private String searchRegister;			// 조회등록자
	private String searchReportDateType;	// 조회보고서일자 타입
	private String searchRegistDateType;	// 조회등록일자 타입
	private String searchReportFromDate;	// 조회시작보고서일자
	private String searchReportToDate;		// 조회종료보고서일자
	private String searchRegistFromDate;	// 조회등록시작일자
	private String searchRegistToDate;		// 조회등록종료일자
	private int searchSeq;					// 보고서번호

	// --------------Default--------------

	private int f_seq;						// 보고서번호
	private String f_subject;				// 제목
	private String f_contents;				// 내용
	private String f_ins_usr_id;			// 등록자
	private String f_ins_date;				// 등록일자
	private String f_upd_usr_id;			// 수정자
	private String f_report_name;			// 보고서 명
	private String f_report_date;			// 보고서 일자
	private String f_report_type;			// 보고서 유형
	private String f_report_path;			// 보고서 경로

	public String getSearchSubject() {
		return searchSubject;
	}

	public void setSearchSubject(String searchSubject) {
		this.searchSubject = searchSubject;
	}

	public String getSearchReportName() {
		return searchReportName;
	}

	public void setSearchReportName(String searchReportName) {
		this.searchReportName = searchReportName;
	}

	public String getSearchReportType() {
		return searchReportType;
	}

	public void setSearchReportType(String searchReportType) {
		this.searchReportType = searchReportType;
	}

	public String getSearchRegister() {
		return searchRegister;
	}

	public void setSearchRegister(String searchRegister) {
		this.searchRegister = searchRegister;
	}

	public String getSearchReportDateType() {
		return searchReportDateType;
	}

	public void setSearchReportDateType(String searchReportDateType) {
		this.searchReportDateType = searchReportDateType;
	}

	public String getSearchRegistDateType() {
		return searchRegistDateType;
	}

	public void setSearchRegistDateType(String searchRegistDateType) {
		this.searchRegistDateType = searchRegistDateType;
	}

	public String getSearchReportFromDate() {
		return searchReportFromDate;
	}

	public void setSearchReportFromDate(String searchReportFromDate) {
		this.searchReportFromDate = searchReportFromDate;
	}

	public String getSearchReportToDate() {
		return searchReportToDate;
	}

	public void setSearchReportToDate(String searchReportToDate) {
		this.searchReportToDate = searchReportToDate;
	}

	public String getSearchRegistFromDate() {
		return searchRegistFromDate;
	}

	public void setSearchRegistFromDate(String searchRegistFromDate) {
		this.searchRegistFromDate = searchRegistFromDate;
	}

	public String getSearchRegistToDate() {
		return searchRegistToDate;
	}

	public void setSearchRegistToDate(String searchRegistToDate) {
		this.searchRegistToDate = searchRegistToDate;
	}

	public int getSearchSeq() {
		return searchSeq;
	}

	public void setSearchSeq(int searchSeq) {
		this.searchSeq = searchSeq;
	}

	public int getF_seq() {
		return f_seq;
	}

	public void setF_seq(int f_seq) {
		this.f_seq = f_seq;
	}

	public String getF_subject() {
		return f_subject;
	}

	public void setF_subject(String f_subject) {
		this.f_subject = f_subject;
	}

	public String getF_ins_usr_id() {
		return f_ins_usr_id;
	}

	public void setF_ins_usr_id(String f_ins_usr_id) {
		this.f_ins_usr_id = f_ins_usr_id;
	}

	public String getF_ins_date() {
		return f_ins_date;
	}

	public void setF_ins_date(String f_ins_date) {
		this.f_ins_date = f_ins_date;
	}

	public String getF_report_name() {
		return f_report_name;
	}

	public void setF_report_name(String f_report_name) {
		this.f_report_name = f_report_name;
	}

	public String getF_report_date() {
		return f_report_date;
	}

	public void setF_report_date(String f_report_date) {
		this.f_report_date = f_report_date;
	}

	public String getF_report_type() {
		return f_report_type;
	}

	public void setF_report_type(String f_report_type) {
		this.f_report_type = f_report_type;
	}

	public String getF_contents() {
		return f_contents;
	}

	public void setF_contents(String f_contents) {
		this.f_contents = f_contents;
	}

	public String getF_upd_usr_id() {
		return f_upd_usr_id;
	}

	public void setF_upd_usr_id(String f_upd_usr_id) {
		this.f_upd_usr_id = f_upd_usr_id;
	}

	public String getF_report_path() {
		return f_report_path;
	}

	public void setF_report_path(String f_report_path) {
		this.f_report_path = f_report_path;
	}

	@Override
	public String toString() {
		return "Gr08DTO [searchSubject=" + searchSubject + ", searchReportName=" + searchReportName
				+ ", searchReportType=" + searchReportType + ", searchRegister=" + searchRegister
				+ ", searchReportDateType=" + searchReportDateType + ", searchRegistDateType=" + searchRegistDateType
				+ ", searchReportFromDate=" + searchReportFromDate + ", searchReportToDate=" + searchReportToDate
				+ ", searchRegistFromDate=" + searchRegistFromDate + ", searchRegistToDate=" + searchRegistToDate
				+ ", searchSeq=" + searchSeq + ", f_seq=" + f_seq + ", f_subject=" + f_subject + ", f_contents="
				+ f_contents + ", f_ins_usr_id=" + f_ins_usr_id + ", f_ins_date=" + f_ins_date + ", f_upd_usr_id="
				+ f_upd_usr_id + ", f_report_name=" + f_report_name + ", f_report_date=" + f_report_date
				+ ", f_report_type=" + f_report_type + ", f_report_path=" + f_report_path + "]";
	}
}