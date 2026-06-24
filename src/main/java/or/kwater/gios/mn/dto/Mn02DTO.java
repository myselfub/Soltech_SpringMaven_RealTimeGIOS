package or.kwater.gios.mn.dto;

import or.kwater.gios.web.common.dto.QueryBizDTO;

public class Mn02DTO extends QueryBizDTO {
	private int mn_no;
	private String mn_title;
	private String mn_desc;
	private String mn_content;
	private String ins_usr_id;
	private String ins_date;
	private String upd_usr_id;
	private String upd_date;
	private String mn_version;
	private String flg_delete;

	public int getMn_no() {
		return mn_no;
	}

	public void setMn_no(int mn_no) {
		this.mn_no = mn_no;
	}

	public String getMn_title() {
		return mn_title;
	}

	public void setMn_title(String mn_title) {
		this.mn_title = mn_title;
	}

	public String getMn_desc() {
		return mn_desc;
	}

	public void setMn_desc(String mn_desc) {
		this.mn_desc = mn_desc;
	}

	public String getMn_content() {
		return mn_content;
	}

	public void setMn_content(String mn_content) {
		this.mn_content = mn_content;
	}

	public String getIns_usr_id() {
		return ins_usr_id;
	}

	public void setIns_usr_id(String ins_usr_id) {
		this.ins_usr_id = ins_usr_id;
	}

	public String getIns_date() {
		return ins_date;
	}

	public void setIns_date(String ins_date) {
		this.ins_date = ins_date;
	}

	public String getUpd_usr_id() {
		return upd_usr_id;
	}

	public void setUpd_usr_id(String upd_usr_id) {
		this.upd_usr_id = upd_usr_id;
	}

	public String getUpd_date() {
		return upd_date;
	}

	public void setUpd_date(String upd_date) {
		this.upd_date = upd_date;
	}

	public String getMn_version() {
		return mn_version;
	}

	public void setMn_version(String mn_version) {
		this.mn_version = mn_version;
	}

	public String getFlg_delete() {
		return flg_delete;
	}

	public void setFlg_delete(String flg_delete) {
		this.flg_delete = flg_delete;
	}

	@Override
	public String toString() {
		return "Mn02DTO [mn_no=" + mn_no + ", mn_title=" + mn_title + ", mn_desc=" + mn_desc + ", mn_content="
				+ mn_content + ", ins_usr_id=" + ins_usr_id + ", ins_date=" + ins_date + ", upd_usr_id=" + upd_usr_id
				+ ", upd_date=" + upd_date + ", mn_version=" + mn_version + ", flg_delete=" + flg_delete + "]";
	}
}