package or.kwater.gios.ts.dto;

import java.util.Date;

import or.kwater.gios.web.common.dto.QueryBizDTO;

public class TsMemoDTO extends QueryBizDTO {
	private String part_gbn;

	private String usr_id;
	private String memo_id;
	private String memo_gb;
	private String memo_ins_date;
	private String memo_ins_id;
	private String work_grp_id;
	private String memo_cont;
	private String memo_conf_yn;
	private String ins_usr_id;
	private String ins_usr_ip;
	private Date ins_date;
	private String upd_usr_id;
	private String upd_usr_ip;
	private Date upd_date;

	private String memo_division;
	private String memo_date;
	private String memo_contents;
	private String memo_writer;
	private String memo_group;
	private String memo_user;
	private String memo_groupmember;

	private String group_memid;
	private String group_member;

	public String getPart_gbn() {
		return part_gbn;
	}

	public void setPart_gbn(String part_gbn) {
		this.part_gbn = part_gbn;
	}

	public String getUsr_id() {
		return usr_id;
	}

	public void setUsr_id(String usr_id) {
		this.usr_id = usr_id;
	}

	public String getMemo_id() {
		return memo_id;
	}

	public void setMemo_id(String memo_id) {
		this.memo_id = memo_id;
	}

	public String getMemo_gb() {
		return memo_gb;
	}

	public void setMemo_gb(String memo_gb) {
		this.memo_gb = memo_gb;
	}

	public String getMemo_ins_date() {
		return memo_ins_date;
	}

	public void setMemo_ins_date(String memo_ins_date) {
		this.memo_ins_date = memo_ins_date;
	}

	public String getMemo_ins_id() {
		return memo_ins_id;
	}

	public void setMemo_ins_id(String memo_ins_id) {
		this.memo_ins_id = memo_ins_id;
	}

	public String getMemo_cont() {
		return memo_cont;
	}

	public void setMemo_cont(String memo_cont) {
		this.memo_cont = memo_cont;
	}

	public String getMemo_conf_yn() {
		return memo_conf_yn;
	}

	public void setMemo_conf_yn(String memo_conf_yn) {
		this.memo_conf_yn = memo_conf_yn;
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

	public String getMemo_division() {
		return memo_division;
	}

	public void setMemo_division(String memo_division) {
		this.memo_division = memo_division;
	}

	public String getMemo_date() {
		return memo_date;
	}

	public void setMemo_date(String memo_date) {
		this.memo_date = memo_date;
	}

	public String getMemo_writer() {
		return memo_writer;
	}

	public void setMemo_writer(String memo_writer) {
		this.memo_writer = memo_writer;
	}

	public String getMemo_group() {
		return memo_group;
	}

	public void setMemo_group(String memo_group) {
		this.memo_group = memo_group;
	}

	public String getMemo_user() {
		return memo_user;
	}

	public void setMemo_user(String memo_user) {
		this.memo_user = memo_user;
	}

	public String getMemo_groupmember() {
		return memo_groupmember;
	}

	public void setMemo_groupmember(String memo_groupmember) {
		this.memo_groupmember = memo_groupmember;
	}

	public String getMemo_contents() {
		return memo_contents;
	}

	public void setMemo_contents(String memo_contents) {
		this.memo_contents = memo_contents;
	}

	public String getWork_grp_id() {
		return work_grp_id;
	}

	public void setWork_grp_id(String work_grp_id) {
		this.work_grp_id = work_grp_id;
	}

	public String getGroup_memid() {
		return group_memid;
	}

	public void setGroup_memid(String group_memid) {
		this.group_memid = group_memid;
	}

	public String getGroup_member() {
		return group_member;
	}

	public void setGroup_member(String group_member) {
		this.group_member = group_member;
	}
}