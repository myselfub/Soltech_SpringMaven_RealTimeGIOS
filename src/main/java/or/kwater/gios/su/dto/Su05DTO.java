package or.kwater.gios.su.dto;

import or.kwater.gios.web.common.dto.QueryBizDTO;

public class Su05DTO extends QueryBizDTO {
	private int schedule_id;
	private String schedule_title;
	private String schedule_content;
	private String schedule_periodsetting;
	private String schedule_from_dt;
	private String schedule_to_dt;
	private String schedule_kinds;
	private String schedule_priority;
	private String schedule_disclosure;
	private String ins_date;
	private String upd_date;
	private String file_name;
	private String file_path_name;

	public int getSchedule_id() {
		return schedule_id;
	}

	public void setSchedule_id(int schedule_id) {
		this.schedule_id = schedule_id;
	}

	public String getSchedule_title() {
		return schedule_title;
	}

	public void setSchedule_title(String schedule_title) {
		this.schedule_title = schedule_title;
	}

	public String getSchedule_content() {
		return schedule_content;
	}

	public void setSchedule_content(String schedule_content) {
		this.schedule_content = schedule_content;
	}

	public String getSchedule_periodsetting() {
		return schedule_periodsetting;
	}

	public void setSchedule_periodsetting(String schedule_periodsetting) {
		this.schedule_periodsetting = schedule_periodsetting;
	}

	public String getSchedule_from_dt() {
		return schedule_from_dt;
	}

	public void setSchedule_from_dt(String schedule_from_dt) {
		this.schedule_from_dt = schedule_from_dt;
	}

	public String getSchedule_to_dt() {
		return schedule_to_dt;
	}

	public void setSchedule_to_dt(String schedule_to_dt) {
		this.schedule_to_dt = schedule_to_dt;
	}

	public String getSchedule_kinds() {
		return schedule_kinds;
	}

	public void setSchedule_kinds(String schedule_kinds) {
		this.schedule_kinds = schedule_kinds;
	}

	public String getSchedule_priority() {
		return schedule_priority;
	}

	public void setSchedule_priority(String schedule_priority) {
		this.schedule_priority = schedule_priority;
	}

	public String getSchedule_disclosure() {
		return schedule_disclosure;
	}

	public void setSchedule_disclosure(String schedule_disclosure) {
		this.schedule_disclosure = schedule_disclosure;
	}

	public String getIns_date() {
		return ins_date;
	}

	public void setIns_date(String ins_date) {
		this.ins_date = ins_date;
	}

	public String getUpd_date() {
		return upd_date;
	}

	public void setUpd_date(String upd_date) {
		this.upd_date = upd_date;
	}

	public String getFile_name() {
		return file_name;
	}

	public void setFile_name(String file_name) {
		this.file_name = file_name;
	}

	public String getFile_path_name() {
		return file_path_name;
	}

	public void setFile_path_name(String file_path_name) {
		this.file_path_name = file_path_name;
	}

	@Override
	public String toString() {
		return "Su05DTO [schedule_id=" + schedule_id + ", schedule_title=" + schedule_title + ", schedule_content="
				+ schedule_content + ", schedule_periodsetting=" + schedule_periodsetting + ", schedule_from_dt="
				+ schedule_from_dt + ", schedule_to_dt=" + schedule_to_dt + ", schedule_kinds=" + schedule_kinds
				+ ", schedule_priority=" + schedule_priority + ", schedule_disclosure=" + schedule_disclosure
				+ ", ins_date=" + ins_date + ", upd_date=" + upd_date + ", file_name=" + file_name + ", file_path_name="
				+ file_path_name + "]";
	}
}