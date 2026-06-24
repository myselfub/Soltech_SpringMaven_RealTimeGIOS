package or.kwater.gios.gr.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import or.kwater.gios.web.common.dto.QueryBizDTO;

/**
 * GR05 관련 DTO
 * 
 * [관련 테이블]
 * 1. T_GIOS_MNTN - 유지보수
 * 
 * @author 노소라
 * @version 1.0
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Gr05DTO extends QueryBizDTO{
	// --------------Search--------------
	private String searchFromDate;		// 조회시작일자
	private String searchToDate;		// 조회종료일자
	private String searchMntnName;		// 조회유지보수명
	private String searchMntnId;		// 조회유지보수ID
	private String searchGbnCode;		// 조회업무구분

	// --------------Default--------------
	private String gbn_code;			// PART_GBN : 업무구분(09:9개댐/04:4대감)
	private String mntn_id;				// 유지보수ID
	private String mntn_name;			// MNTN_NM : 유지보수명
	private String mntn_contents;		// 유지보수내용
	private String fr_ymd;				// 유지보수기간FROM
	private String to_ymd;				// 유지보수기간TO
	private String dsp_yn;				// DISP_YN
	private String usr_id;				// 사용자ID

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

	public String getSearchMntnName() {
		return searchMntnName;
	}

	public void setSearchMntnName(String searchMntnName) {
		this.searchMntnName = searchMntnName;
	}

	public String getSearchMntnId() {
		return searchMntnId;
	}

	public void setSearchMntnId(String searchMntnId) {
		this.searchMntnId = searchMntnId;
	}

	public String getSearchGbnCode() {
		return searchGbnCode;
	}

	public void setSearchGbnCode(String searchGbnCode) {
		this.searchGbnCode = searchGbnCode;
	}

	public String getGbn_code() {
		return gbn_code;
	}

	public void setGbn_code(String gbn_code) {
		this.gbn_code = gbn_code;
	}

	public String getMntn_id() {
		return mntn_id;
	}

	public void setMntn_id(String mntn_id) {
		this.mntn_id = mntn_id;
	}

	public String getMntn_name() {
		return mntn_name;
	}

	public void setMntn_name(String mntn_name) {
		this.mntn_name = mntn_name;
	}

	public String getMntn_contents() {
		return mntn_contents;
	}

	public void setMntn_contents(String mntn_contents) {
		this.mntn_contents = mntn_contents;
	}

	public String getFr_ymd() {
		return fr_ymd;
	}

	public void setFr_ymd(String fr_ymd) {
		this.fr_ymd = fr_ymd;
	}

	public String getTo_ymd() {
		return to_ymd;
	}

	public void setTo_ymd(String to_ymd) {
		this.to_ymd = to_ymd;
	}

	public String getDsp_yn() {
		return dsp_yn;
	}

	public void setDsp_yn(String dsp_yn) {
		this.dsp_yn = dsp_yn;
	}

	public String getUsr_id() {
		return usr_id;
	}

	public void setUsr_id(String usr_id) {
		this.usr_id = usr_id;
	}

	@Override
	public String toString() {
		return "Gr05DTO [searchFromDate=" + searchFromDate + ", searchToDate=" + searchToDate + ", searchMntnName="
				+ searchMntnName + ", searchMntnId=" + searchMntnId + ", searchGbnCode=" + searchGbnCode + ", gbn_code="
				+ gbn_code + ", mntn_id=" + mntn_id + ", mntn_name=" + mntn_name + ", mntn_contents=" + mntn_contents
				+ ", fr_ymd=" + fr_ymd + ", to_ymd=" + to_ymd + ", dsp_yn=" + dsp_yn + ", usr_id=" + usr_id + "]";
	}
}