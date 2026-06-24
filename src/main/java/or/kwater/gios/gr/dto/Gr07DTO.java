package or.kwater.gios.gr.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import or.kwater.gios.web.common.dto.QueryBizDTO;

/**
 * GR07 관련 DTO
 * 
 * [관련 테이블] 1. T_RAW_STATUSDIAG - RGIOS 상태진단용 시간 통계테이블
 * 
 * @author 노소라
 * @version 1.0
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Gr07DTO extends QueryBizDTO {
	// --------------Search--------------
	private String searchFromDate; // 조회시작일자
	private String searchToDate; // 조회종료일자
	private String flagTagName; // 조회상태진단 tag
	private List<String> tagList;

	// --------------Default--------------
	private String f_tagname; // 상태진단 tag
	private String f_max_value; // 00~59분까지 Max
	private String avg_value; // 평균값
	private String f_max_time; // 최대값의 시간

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

	public String getFlagTagName() {
		return flagTagName;
	}

	public void setFlagTagName(String flagTagName) {
		this.flagTagName = flagTagName;
	}

	public List<String> getTagList() {
		return tagList;
	}

	public void setTagList(List<String> tagList) {
		this.tagList = tagList;
	}

	public String getF_tagname() {
		return f_tagname;
	}

	public void setF_tagname(String f_tagname) {
		this.f_tagname = f_tagname;
	}

	public String getF_max_value() {
		return f_max_value;
	}

	public void setF_max_value(String f_max_value) {
		this.f_max_value = f_max_value;
	}

	public String getAvg_value() {
		return avg_value;
	}

	public void setAvg_value(String avg_value) {
		this.avg_value = avg_value;
	}

	public String getF_max_time() {
		return f_max_time;
	}

	public void setF_max_time(String f_max_time) {
		this.f_max_time = f_max_time;
	}

	@Override
	public String toString() {
		return "Gr07DTO [searchFromDate=" + searchFromDate + ", searchToDate=" + searchToDate + ", flagTagName="
				+ flagTagName + ", tagList=" + tagList + ", f_tagname=" + f_tagname + ", f_max_value=" + f_max_value
				+ ", avg_value=" + avg_value + ", f_max_time=" + f_max_time + "]";
	}
}