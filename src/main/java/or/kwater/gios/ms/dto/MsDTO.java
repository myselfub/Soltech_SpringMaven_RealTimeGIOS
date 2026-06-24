package or.kwater.gios.ms.dto;

import java.util.Date;

public class MsDTO {
	private String gbn_code;
	private String ins_ymd;
	private String work_grp_id;
	private int chg_gbn;
	private String chg_trm;
	private String work_name;
	private String task_contents;
	private String add_file_1;
	private String add_file_2;
	private String add_file_3;
	private String ins_usr_id;
	private String ins_usr_ip;
	private Date ins_date;
	private String upd_usr_id;
	private String upd_usr_ip;
	private Date upd_date;

	public String getGbn_code() {
		return gbn_code;
	}

	public void setGbn_code(String gbn_code) {
		this.gbn_code = gbn_code;
	}

	public String getIns_ymd() {
		return ins_ymd;
	}

	public void setIns_ymd(String ins_ymd) {
		this.ins_ymd = ins_ymd;
	}

	public String getWork_grp_id() {
		return work_grp_id;
	}

	public void setWork_grp_id(String work_grp_id) {
		this.work_grp_id = work_grp_id;
	}

	public int getChg_gbn() {
		return chg_gbn;
	}

	public void setChg_gbn(int chg_gbn) {
		this.chg_gbn = chg_gbn;
	}

	public String getChg_trm() {
		return chg_trm;
	}

	public void setChg_trm(String chg_trm) {
		this.chg_trm = chg_trm;
	}

	public String getWork_name() {
		return work_name;
	}

	public void setWork_name(String work_name) {
		this.work_name = work_name;
	}

	public String getTask_contents() {
		return task_contents;
	}

	public void setTask_contents(String task_contents) {
		this.task_contents = task_contents;
	}

	public String getAdd_file_1() {
		return add_file_1;
	}

	public void setAdd_file_1(String add_file_1) {
		this.add_file_1 = add_file_1;
	}

	public String getAdd_file_2() {
		return add_file_2;
	}

	public void setAdd_file_2(String add_file_2) {
		this.add_file_2 = add_file_2;
	}

	public String getAdd_file_3() {
		return add_file_3;
	}

	public void setAdd_file_3(String add_file_3) {
		this.add_file_3 = add_file_3;
	}

	public String getIns_usr_id() {
		return ins_usr_id;
	}

	public void setIns_usr_id(String ins_usr_id) {
		this.ins_usr_id = ins_usr_id;
	}

	public String getIns_usr_ip() {
		return ins_usr_ip;
	}

	public void setIns_usr_ip(String ins_usr_ip) {
		this.ins_usr_ip = ins_usr_ip;
	}

	public Date getIns_date() {
		return ins_date;
	}

	public void setIns_date(Date ins_date) {
		this.ins_date = ins_date;
	}

	public String getUpd_usr_id() {
		return upd_usr_id;
	}

	public void setUpd_usr_id(String upd_usr_id) {
		this.upd_usr_id = upd_usr_id;
	}

	public String getUpd_usr_ip() {
		return upd_usr_ip;
	}

	public void setUpd_usr_ip(String upd_usr_ip) {
		this.upd_usr_ip = upd_usr_ip;
	}

	public Date getUpd_date() {
		return upd_date;
	}

	public void setUpd_date(Date upd_date) {
		this.upd_date = upd_date;
	}

	@Override
	public String toString() {
		return "MsDTO [gbn_code=" + gbn_code + ", ins_ymd=" + ins_ymd + ", work_grp_id=" + work_grp_id + ", chg_gbn="
				+ chg_gbn + ", chg_trm=" + chg_trm + ", work_name=" + work_name + ", task_contents=" + task_contents
				+ ", add_file_1=" + add_file_1 + ", add_file_2=" + add_file_2 + ", add_file_3=" + add_file_3
				+ ", ins_usr_id=" + ins_usr_id + ", ins_usr_ip=" + ins_usr_ip + ", ins_date=" + ins_date
				+ ", upd_usr_id=" + upd_usr_id + ", upd_usr_ip=" + upd_usr_ip + ", upd_date=" + upd_date + "]";
	}
}