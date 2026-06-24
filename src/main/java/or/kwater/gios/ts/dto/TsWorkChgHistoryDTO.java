package or.kwater.gios.ts.dto;

import java.util.Date;

import or.kwater.gios.web.common.dto.QueryBizDTO;

public class TsWorkChgHistoryDTO extends QueryBizDTO {
	private String flag;
	private String search_date;

	private int his_tot_cnt;
	private int sch_dt_cnt;
	private int memo_yn;
	private int next_cnt;

	private String part_gbn;

	private String ins_ymd_dis;
	private String ins_ymd;
	private String work_grp_id;
	private int chg_gb;
	private String chg_trm;
	private String work_nm;
	private String task_cont;
	private String add_file_1;
	private String add_file_2;
	private String add_file_3;
	private String ins_usr_id;
	private String ins_usr_ip;
	private Date ins_date;
	private String upd_usr_id;
	private String upd_usr_ip;
	private Date upd_date;

	private String pre_ins_ymd_dis;
	private String pre_ins_ymd;
	private String pre_work_grp_id;
	private int pre_chg_gb;
	private String pre_chg_trm;
	private String pre_work_nm;
	private String pre_task_cont;
	private String pre_add_file_1;
	private String pre_add_file_2;
	private String pre_add_file_3;
	private String pre_ins_usr_id;
	private String pre_ins_usr_ip;
	private Date pre_ins_date;
	private String pre_upd_usr_id;
	private String pre_upd_usr_ip;
	private Date pre_upd_date;

	public String getSearch_date() {
		return search_date;
	}

	public void setSearch_date(String search_date) {
		this.search_date = search_date;
	}

	public int getHis_tot_cnt() {
		return his_tot_cnt;
	}

	public void setHis_tot_cnt(int his_tot_cnt) {
		this.his_tot_cnt = his_tot_cnt;
	}

	public int getSch_dt_cnt() {
		return sch_dt_cnt;
	}

	public void setSch_dt_cnt(int sch_dt_cnt) {
		this.sch_dt_cnt = sch_dt_cnt;
	}

	public int getMemo_yn() {
		return memo_yn;
	}

	public void setMemo_yn(int memo_yn) {
		this.memo_yn = memo_yn;
	}

	public int getNext_cnt() {
		return next_cnt;
	}

	public void setNext_cnt(int next_cnt) {
		this.next_cnt = next_cnt;
	}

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

	public String getIns_ymd_dis() {
		return ins_ymd_dis;
	}

	public void setIns_ymd_dis(String ins_ymd_dis) {
		this.ins_ymd_dis = ins_ymd_dis;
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

	public int getChg_gb() {
		return chg_gb;
	}

	public void setChg_gb(int chg_gb) {
		this.chg_gb = chg_gb;
	}

	public String getChg_trm() {
		return chg_trm;
	}

	public void setChg_trm(String chg_trm) {
		this.chg_trm = chg_trm;
	}

	public String getWork_nm() {
		return work_nm;
	}

	public void setWork_nm(String work_nm) {
		this.work_nm = work_nm;
	}

	public String getTask_cont() {
		return task_cont;
	}

	public void setTask_cont(String task_cont) {
		this.task_cont = task_cont;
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

	public String getPre_ins_ymd_dis() {
		return pre_ins_ymd_dis;
	}

	public void setPre_ins_ymd_dis(String pre_ins_ymd_dis) {
		this.pre_ins_ymd_dis = pre_ins_ymd_dis;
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

	public int getPre_chg_gb() {
		return pre_chg_gb;
	}

	public void setPre_chg_gb(int pre_chg_gb) {
		this.pre_chg_gb = pre_chg_gb;
	}

	public String getPre_chg_trm() {
		return pre_chg_trm;
	}

	public void setPre_chg_trm(String pre_chg_trm) {
		this.pre_chg_trm = pre_chg_trm;
	}

	public String getPre_work_nm() {
		return pre_work_nm;
	}

	public void setPre_work_nm(String pre_work_nm) {
		this.pre_work_nm = pre_work_nm;
	}

	public String getPre_task_cont() {
		return pre_task_cont;
	}

	public void setPre_task_cont(String pre_task_cont) {
		this.pre_task_cont = pre_task_cont;
	}

	public String getPre_add_file_1() {
		return pre_add_file_1;
	}

	public void setPre_add_file_1(String pre_add_file_1) {
		this.pre_add_file_1 = pre_add_file_1;
	}

	public String getPre_add_file_2() {
		return pre_add_file_2;
	}

	public void setPre_add_file_2(String pre_add_file_2) {
		this.pre_add_file_2 = pre_add_file_2;
	}

	public String getPre_add_file_3() {
		return pre_add_file_3;
	}

	public void setPre_add_file_3(String pre_add_file_3) {
		this.pre_add_file_3 = pre_add_file_3;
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
		return "TsWorkChgHistoryDTO [flag=" + flag + ", his_tot_cnt=" + his_tot_cnt + ", sch_dt_cnt=" + sch_dt_cnt
				+ ", memo_yn=" + memo_yn + ", next_cnt=" + next_cnt + ", part_gbn=" + part_gbn + ", ins_ymd_dis="
				+ ins_ymd_dis + ", ins_ymd=" + ins_ymd + ", work_grp_id=" + work_grp_id + ", chg_gb=" + chg_gb
				+ ", chg_trm=" + chg_trm + ", work_nm=" + work_nm + ", task_cont=" + task_cont + ", add_file_1="
				+ add_file_1 + ", add_file_2=" + add_file_2 + ", add_file_3=" + add_file_3 + ", ins_usr_id="
				+ ins_usr_id + ", ins_usr_ip=" + ins_usr_ip + ", ins_date=" + ins_date + ", upd_usr_id=" + upd_usr_id
				+ ", upd_usr_ip=" + upd_usr_ip + ", upd_date=" + upd_date + ", pre_ins_ymd_dis=" + pre_ins_ymd_dis
				+ ", pre_ins_ymd=" + pre_ins_ymd + ", pre_work_grp_id=" + pre_work_grp_id + ", pre_chg_gb=" + pre_chg_gb
				+ ", pre_chg_trm=" + pre_chg_trm + ", pre_work_nm=" + pre_work_nm + ", pre_task_cont=" + pre_task_cont
				+ ", pre_add_file_1=" + pre_add_file_1 + ", pre_add_file_2=" + pre_add_file_2 + ", pre_add_file_3="
				+ pre_add_file_3 + ", pre_ins_usr_id=" + pre_ins_usr_id + ", pre_ins_usr_ip=" + pre_ins_usr_ip
				+ ", pre_ins_date=" + pre_ins_date + ", pre_upd_usr_id=" + pre_upd_usr_id + ", pre_upd_usr_ip="
				+ pre_upd_usr_ip + ", pre_upd_date=" + pre_upd_date + "]";
	}
}