package or.kwater.gios.ts.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import or.kwater.gios.web.common.dto.QueryBizDTO;

@JsonIgnoreProperties(ignoreUnknown = true)
public class TsDemandResponseDTO extends QueryBizDTO {
	private String searchDtType;
	private String searchFromDate;
	private String searchToDate;

	private String cnt;
	private String gbn_code;
	private String dr_date;
	private String dr_starttime;
	private String dr_endtime;
	private String dr_content;
	private String ins_date;
	private String upd_date;

	private String dr_plant;
	private String plant_name;
	private List<String> plant_list;

	public String getCnt() {
		return cnt;
	}

	public void setCnt(String cnt) {
		this.cnt = cnt;
	}

	public String getSearchDtType() {
		return searchDtType;
	}

	public String getSearchFromDate() {
		return searchFromDate;
	}

	public String getSearchToDate() {
		return searchToDate;
	}

	public String getGbn_code() {
		return gbn_code;
	}

	public String getDr_date() {
		return dr_date;
	}

	public String getDr_starttime() {
		return dr_starttime;
	}

	public String getDr_endtime() {
		return dr_endtime;
	}

	public String getDr_content() {
		return dr_content;
	}

	public String getIns_date() {
		return ins_date;
	}

	public String getUpd_date() {
		return upd_date;
	}

	public void setSearchDtType(String searchDtType) {
		this.searchDtType = searchDtType;
	}

	public void setSearchFromDate(String searchFromDate) {
		this.searchFromDate = searchFromDate;
	}

	public void setSearchToDate(String searchToDate) {
		this.searchToDate = searchToDate;
	}

	public void setGbn_code(String gbn_code) {
		this.gbn_code = gbn_code;
	}

	public void setDr_date(String dr_date) {
		this.dr_date = dr_date;
	}

	public void setDr_starttime(String dr_starttime) {
		this.dr_starttime = dr_starttime;
	}

	public void setDr_endtime(String dr_endtime) {
		this.dr_endtime = dr_endtime;
	}

	public void setDr_content(String dr_content) {
		this.dr_content = dr_content;
	}

	public void setIns_date(String ins_date) {
		this.ins_date = ins_date;
	}

	public void setUpd_date(String upd_date) {
		this.upd_date = upd_date;
	}

	public String getDr_plant() {
		return dr_plant;
	}

	public void setDr_plant(String dr_plant) {
		this.dr_plant = dr_plant;
	}

	public String getPlant_name() {
		return plant_name;
	}

	public void setPlant_name(String plant_name) {
		this.plant_name = plant_name;
	}

	public List<String> getPlant_list() {
		return plant_list;
	}

	public void setPlant_list(List<String> plant_list) {
		this.plant_list = plant_list;
	}

	@Override
	public String toString() {
		return "TsDemandResponseDTO [searchDtType=" + searchDtType + ", searchFromDate=" + searchFromDate
				+ ", searchToDate=" + searchToDate + ", cnt=" + cnt + ", gbn_code=" + gbn_code + ", dr_date=" + dr_date
				+ ", dr_starttime=" + dr_starttime + ", dr_endtime=" + dr_endtime + ", dr_content=" + dr_content
				+ ", ins_date=" + ins_date + ", upd_date=" + upd_date + ", dr_plant=" + dr_plant + ", plant_name="
				+ plant_name + ", plant_list=" + plant_list + "]";
	}
}