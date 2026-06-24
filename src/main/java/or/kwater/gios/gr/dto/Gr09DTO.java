package or.kwater.gios.gr.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import or.kwater.gios.web.common.dto.QueryBizDTO;

/**
 * GR09 관련 DTO
 * 
 * [관련 테이블] 1. T_GIOS_WORKREQ(신규) - 작업
 * 
 * @author 노소라
 * @version 1.0
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Gr09DTO extends QueryBizDTO {
	// --------------Search--------------
	private String searchWorkNo; // 조회-작업의뢰 코드
	private String searchCondition; // 조회-작업의뢰 제목&내용 검색 구분
	private String searchValue; // 조회-작업의뢰 검색할 값
	private String searchFromDate; // 조회-작업의뢰 작업 시작일자
	private String searchToDate; // 조회-작업의뢰 작업 종료일자
	private String searchRequestDate; // 조회-작업의뢰 요청일자
	private String searchDtType; // 조회-작업의뢰 일자 검색 구분

	// --------------Default--------------

	private String f_work_no; // 작업의뢰 코드
	private String f_work_title; // 작업의뢰 제목
	private String f_work_content; // 작업의뢰 일자 검색 구분
	private String f_request_date; // 작업의뢰 요청일자
	private String f_work_start; // 작업의뢰 작업 시작일자
	private String f_work_end; // 작업의뢰서
	private String f_add_file_1; // 작업의뢰서 파일명
	private String f_add_file_2; // 작업계획서 파일명
	private String f_add_file_3; // 결과보고서 파일명
	private String f_add_file_4; // 기타 첨부파일 파일명

	public String getSearchWorkNo() {
		return searchWorkNo;
	}

	public void setSearchWorkNo(String searchWorkNo) {
		this.searchWorkNo = searchWorkNo;
	}

	public String getSearchFromDate() {
		return searchFromDate;
	}

	public void setSearchFromDate(String searchFromDate) {
		this.searchFromDate = searchFromDate;
	}

	public String getSearchToDate() {
		return searchToDate;
	}

	public void setSearchToDate(String searchToDate) {
		this.searchToDate = searchToDate;
	}

	public String getSearchRequestDate() {
		return searchRequestDate;
	}

	public void setSearchRequestDate(String searchRequestDate) {
		this.searchRequestDate = searchRequestDate;
	}

	public String getSearchDtType() {
		return searchDtType;
	}

	public void setSearchDtType(String searchDtType) {
		this.searchDtType = searchDtType;
	}

	public String getF_work_no() {
		return f_work_no;
	}

	public void setF_work_no(String f_work_no) {
		this.f_work_no = f_work_no;
	}

	public String getF_work_title() {
		return f_work_title;
	}

	public void setF_work_title(String f_work_title) {
		this.f_work_title = f_work_title;
	}

	public String getF_work_content() {
		return f_work_content;
	}

	public void setF_work_content(String f_work_content) {
		this.f_work_content = f_work_content;
	}

	public String getF_request_date() {
		return f_request_date;
	}

	public void setF_request_date(String f_request_date) {
		this.f_request_date = f_request_date;
	}

	public String getF_work_start() {
		return f_work_start;
	}

	public void setF_work_start(String f_work_start) {
		this.f_work_start = f_work_start;
	}

	public String getF_work_end() {
		return f_work_end;
	}

	public void setF_work_end(String f_work_end) {
		this.f_work_end = f_work_end;
	}

	public String getF_add_file_1() {
		return f_add_file_1;
	}

	public void setF_add_file_1(String f_add_file_1) {
		this.f_add_file_1 = f_add_file_1;
	}

	public String getF_add_file_2() {
		return f_add_file_2;
	}

	public void setF_add_file_2(String f_add_file_2) {
		this.f_add_file_2 = f_add_file_2;
	}

	public String getF_add_file_3() {
		return f_add_file_3;
	}

	public void setF_add_file_3(String f_add_file_3) {
		this.f_add_file_3 = f_add_file_3;
	}

	public String getF_add_file_4() {
		return f_add_file_4;
	}

	public void setF_add_file_4(String f_add_file_4) {
		this.f_add_file_4 = f_add_file_4;
	}

	public String getSearchCondition() {
		return searchCondition;
	}

	public void setSearchCondition(String searchCondition) {
		this.searchCondition = searchCondition;
	}

	public String getSearchValue() {
		return searchValue;
	}

	public void setSearchValue(String searchValue) {
		this.searchValue = searchValue;
	}

	@Override
	public String toString() {
		return "Gr09DTO [searchWorkNo=" + searchWorkNo + ", searchCondition=" + searchCondition + ", searchValue="
				+ searchValue + ", searchFromDate=" + searchFromDate + ", searchToDate=" + searchToDate
				+ ", searchRequestDate=" + searchRequestDate + ", searchDtType=" + searchDtType + ", f_work_no="
				+ f_work_no + ", f_work_title=" + f_work_title + ", f_work_content=" + f_work_content
				+ ", f_request_date=" + f_request_date + ", f_work_start=" + f_work_start + ", f_work_end=" + f_work_end
				+ ", f_add_file_1=" + f_add_file_1 + ", f_add_file_2=" + f_add_file_2 + ", f_add_file_3=" + f_add_file_3
				+ ", f_add_file_4=" + f_add_file_4 + "]";
	}

}