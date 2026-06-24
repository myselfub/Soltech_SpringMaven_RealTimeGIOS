package or.kwater.gios.ts.dto;

import java.util.Date;

import or.kwater.gios.web.common.dto.QueryBizDTO;

public class TsWorkSetDTO extends QueryBizDTO {
	private String flag;
	private String part_gbn;

	private String ins_ymd;
	private String work_grp_id;
	private int chg_gbn;
	private String chg_trm;
	private String work_num;
	private String ins_usr_id;
	private String ins_usr_ip;
	private Date ins_date;
	private String upd_usr_id;
	private String upd_usr_ip;
	private Date upd_date;

	private String pre_ins_ymd;
	private String pre_work_grp_id;
	private int pre_chg_gbn;
	private String pre_chg_trm;
	private String pre_work_num;
	private String pre_ins_usr_id;
	private String pre_ins_usr_ip;
	private Date pre_ins_date;
	private String pre_upd_usr_id;
	private String pre_upd_usr_ip;
	private Date pre_upd_date;

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	public String getPart_gbn() {
		return part_gbn;
	}

	public void setPart_gbn(String part_gbn) {
		this.part_gbn = part_gbn;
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

	public String getWork_num() {
		return work_num;
	}

	public void setWork_num(String work_num) {
		this.work_num = work_num;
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

	public String getPre_ins_ymd() {
		return pre_ins_ymd;
	}

	public void setPre_ins_ymd(String pre_ins_ymd) {
		this.pre_ins_ymd = pre_ins_ymd;
	}

	public String getPre_work_grp_id() {
		return pre_work_grp_id;
	}

	public void setPre_work_grp_id(String pre_work_grp_id) {
		this.pre_work_grp_id = pre_work_grp_id;
	}

	public int getPre_chg_gbn() {
		return pre_chg_gbn;
	}

	public void setPre_chg_gbn(int pre_chg_gbn) {
		this.pre_chg_gbn = pre_chg_gbn;
	}

	public String getPre_chg_trm() {
		return pre_chg_trm;
	}

	public void setPre_chg_trm(String pre_chg_trm) {
		this.pre_chg_trm = pre_chg_trm;
	}

	public String getPre_work_num() {
		return pre_work_num;
	}

	public void setPre_work_num(String pre_work_num) {
		this.pre_work_num = pre_work_num;
	}

	public String getPre_ins_usr_id() {
		return pre_ins_usr_id;
	}

	public void setPre_ins_usr_id(String pre_ins_usr_id) {
		this.pre_ins_usr_id = pre_ins_usr_id;
	}

	public String getPre_ins_usr_ip() {
		return pre_ins_usr_ip;
	}

	public void setPre_ins_usr_ip(String pre_ins_usr_ip) {
		this.pre_ins_usr_ip = pre_ins_usr_ip;
	}

	public Date getPre_ins_date() {
		return pre_ins_date;
	}

	public void setPre_ins_date(Date pre_ins_date) {
		this.pre_ins_date = pre_ins_date;
	}

	public String getPre_upd_usr_id() {
		return pre_upd_usr_id;
	}

	public void setPre_upd_usr_id(String pre_upd_usr_id) {
		this.pre_upd_usr_id = pre_upd_usr_id;
	}

	public String getPre_upd_usr_ip() {
		return pre_upd_usr_ip;
	}

	public void setPre_upd_usr_ip(String pre_upd_usr_ip) {
		this.pre_upd_usr_ip = pre_upd_usr_ip;
	}

	public Date getPre_upd_date() {
		return pre_upd_date;
	}

	public void setPre_upd_date(Date pre_upd_date) {
		this.pre_upd_date = pre_upd_date;
	}

	@Override
	public String toString() {
		return "TsWorkSetDTO [flag=" + flag + ", part_gbn=" + part_gbn + ", ins_ymd=" + ins_ymd + ", work_grp_id="
				+ work_grp_id + ", chg_gbn=" + chg_gbn + ", chg_trm=" + chg_trm + ", work_num=" + work_num
				+ ", ins_usr_id=" + ins_usr_id + ", ins_usr_ip=" + ins_usr_ip + ", ins_date=" + ins_date
				+ ", upd_usr_id=" + upd_usr_id + ", upd_usr_ip=" + upd_usr_ip + ", upd_date=" + upd_date
				+ ", pre_ins_ymd=" + pre_ins_ymd + ", pre_work_grp_id=" + pre_work_grp_id + ", pre_chg_gbn="
				+ pre_chg_gbn + ", pre_chg_trm=" + pre_chg_trm + ", pre_work_num=" + pre_work_num + ", pre_ins_usr_id="
				+ pre_ins_usr_id + ", pre_ins_usr_ip=" + pre_ins_usr_ip + ", pre_ins_date=" + pre_ins_date
				+ ", pre_upd_usr_id=" + pre_upd_usr_id + ", pre_upd_usr_ip=" + pre_upd_usr_ip + ", pre_upd_date="
				+ pre_upd_date + "]";
	}
}