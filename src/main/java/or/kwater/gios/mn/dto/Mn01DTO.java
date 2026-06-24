package or.kwater.gios.mn.dto;

import or.kwater.gios.web.common.dto.QueryBizDTO;

public class Mn01DTO extends QueryBizDTO {
	// --------------Input---------------
	private String searchMenualName;
	private String searchDtType;
	private String searchFromDate;
	private String searchToDate;
	// --------------Output--------------
	private int cd_idx;
	private String c_title;
	private String c_contents;
	private String c_filename;
	private String c_upload_date;
	private String c_upload_user;
	private String flg_delete;

	public String getSearchMenualName() {
		return searchMenualName;
	}

	public void setSearchMenualName(String searchMenualName) {
		this.searchMenualName = searchMenualName;
	}

	public String getSearchDtType() {
		return searchDtType;
	}

	public void setSearchDtType(String searchDtType) {
		this.searchDtType = searchDtType;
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

	public int getCd_idx() {
		return cd_idx;
	}

	public void setCd_idx(int cd_idx) {
		this.cd_idx = cd_idx;
	}

	public String getC_title() {
		return c_title;
	}

	public void setC_title(String c_title) {
		this.c_title = c_title;
	}

	public String getC_contents() {
		return c_contents;
	}

	public void setC_contents(String c_contents) {
		this.c_contents = c_contents;
	}

	public String getC_filename() {
		return c_filename;
	}

	public void setC_filename(String c_filename) {
		this.c_filename = c_filename;
	}

	public String getC_upload_date() {
		return c_upload_date;
	}

	public void setC_upload_date(String c_upload_date) {
		this.c_upload_date = c_upload_date;
	}

	public String getC_upload_user() {
		return c_upload_user;
	}

	public void setC_upload_user(String c_upload__user) {
		this.c_upload_user = c_upload__user;
	}

	public String getFlg_delete() {
		return flg_delete;
	}

	public void setFlg_delete(String flg_delete) {
		this.flg_delete = flg_delete;
	}

	@Override
	public String toString() {
		return "Mn01DTO [searchMenualName=" + searchMenualName + ", searchDtType=" + searchDtType + ", searchFromDate="
				+ searchFromDate + ", searchToDate=" + searchToDate + ", cd_idx=" + cd_idx + ", c_title=" + c_title
				+ ", c_contents=" + c_contents + ", c_filename=" + c_filename + ", c_upload_date=" + c_upload_date
				+ ", c_upload_user=" + c_upload_user + ", flg_delete=" + flg_delete + "]";
	}
}