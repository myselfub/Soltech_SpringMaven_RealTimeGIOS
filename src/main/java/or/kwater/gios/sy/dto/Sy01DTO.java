package or.kwater.gios.sy.dto;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Sy01DTO {
	// --------------Input--------------
	private String searchName;
	private String searchId;
	private String searchDuty;
	private String searchDel;
	private String searchArm;

	// --------------Output--------------
	private String usr_id;
	private String usr_nm;
	private String usr_pw;
	private String pre_pw;
	private String emp_no;
	private String soc_no;
	private String duty;
	private String dept;
	private String corp_phone;
	private String home_phone;
	private String mobile_phone;
	private String inline_phone;
	private String last_use_date;
	private String last_login_time;
	private String email;
	private String roll_grp_id;
	private String work_grp_id;
	private String del_yn;
	private String isactive;
	private String usr_pw_date;
	private String usr_pw_lock;
	private String ins_usr;
	private String ins_date;
	private String dsc_usr;
	private String dsc_date;
	private String upd_date;
	private String faq_alarm_yn;
	private String notice_alarm_yn;
	private String ilbo_alarm_yn;
	private String commute_alarm_yn;
	private String chk;

	public String getSearchName() {
		return searchName;
	}

	public void setSearchName(String searchName) {
		this.searchName = searchName;
	}

	public String getSearchId() {
		return searchId;
	}

	public void setSearchId(String searchId) {
		this.searchId = searchId;
	}

	public String getSearchDuty() {
		return searchDuty;
	}

	public void setSearchDuty(String searchDuty) {
		this.searchDuty = searchDuty;
	}

	public String getSearchDel() {
		return searchDel;
	}

	public void setSearchDel(String searchDel) {
		this.searchDel = searchDel;
	}

	public String getSearchArm() {
		return searchArm;
	}

	public void setSearchArm(String searchArm) {
		this.searchArm = searchArm;
	}

	public String getUsr_id() {
		return usr_id;
	}

	public void setUsr_id(String usr_id) {
		this.usr_id = usr_id;
	}

	public String getUsr_nm() {
		return usr_nm;
	}

	public void setUsr_nm(String usr_nm) {
		this.usr_nm = usr_nm;
	}

	public String getUsr_pw() {
		return usr_pw;
	}

	public void setUsr_pw(String usr_pw) {
		this.usr_pw = usr_pw;
	}

	public String getEmp_no() {
		return emp_no;
	}

	public void setEmp_no(String emp_no) {
		this.emp_no = emp_no;
	}

	public String getSoc_no() {
		return soc_no;
	}

	public void setSoc_no(String soc_no) {
		this.soc_no = soc_no;
	}

	public String getDuty() {
		return duty;
	}

	public void setDuty(String duty) {
		this.duty = duty;
	}

	public String getDept() {
		return dept;
	}

	public void setDept(String dept) {
		this.dept = dept;
	}

	public String getCorp_phone() {
		return corp_phone;
	}

	public void setCorp_phone(String corp_phone) {
		this.corp_phone = corp_phone;
	}

	public String getHome_phone() {
		return home_phone;
	}

	public void setHome_phone(String home_phone) {
		this.home_phone = home_phone;
	}

	public String getMobile_phone() {
		return mobile_phone;
	}

	public void setMobile_phone(String mobile_phone) {
		this.mobile_phone = mobile_phone;
	}

	public String getInline_phone() {
		return inline_phone;
	}

	public void setInline_phone(String inline_phone) {
		this.inline_phone = inline_phone;
	}

	public String getLast_use_date() {
		return last_use_date;
	}

	public void setLast_use_date(String last_use_date) {
		this.last_use_date = last_use_date;
	}

	public String getLast_login_time() {
		return last_login_time;
	}

	public void setLast_login_time(String last_login_time) {
		this.last_login_time = last_login_time;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getRoll_grp_id() {
		return roll_grp_id;
	}

	public void setRoll_grp_id(String roll_grp_id) {
		this.roll_grp_id = roll_grp_id;
	}

	public String getWork_grp_id() {
		return work_grp_id;
	}

	public void setWork_grp_id(String work_grp_id) {
		this.work_grp_id = work_grp_id;
	}

	public String getDel_yn() {
		return del_yn;
	}

	public void setDel_yn(String del_yn) {
		this.del_yn = del_yn;
	}

	public String getIsactive() {
		return isactive;
	}

	public void setIsactive(String isactive) {
		this.isactive = isactive;
	}

	public String getUsr_pw_date() {
		return usr_pw_date;
	}

	public void setUsr_pw_date(String usr_pw_date) {
		this.usr_pw_date = usr_pw_date;
	}

	public String getUsr_pw_lock() {
		return usr_pw_lock;
	}

	public void setUsr_pw_lock(String usr_pw_lock) {
		this.usr_pw_lock = usr_pw_lock;
	}

	public String getIns_usr() {
		return ins_usr;
	}

	public void setIns_usr(String ins_usr) {
		this.ins_usr = ins_usr;
	}

	public String getIns_date() {
		return ins_date;
	}

	public void setIns_date(String ins_date) {
		this.ins_date = ins_date;
	}

	public String getDsc_usr() {
		return dsc_usr;
	}

	public void setDsc_usr(String dsc_usr) {
		this.dsc_usr = dsc_usr;
	}

	public String getDsc_date() {
		return dsc_date;
	}

	public void setDsc_date(String dsc_date) {
		this.dsc_date = dsc_date;
	}

	public String getUpd_date() {
		return upd_date;
	}

	public void setUpd_date(String upd_date) {
		this.upd_date = upd_date;
	}

	public String getFaq_alarm_yn() {
		return faq_alarm_yn;
	}

	public void setFaq_alarm_yn(String faq_alarm_yn) {
		this.faq_alarm_yn = faq_alarm_yn;
	}

	public String getNotice_alarm_yn() {
		return notice_alarm_yn;
	}

	public void setNotice_alarm_yn(String notice_alarm_yn) {
		this.notice_alarm_yn = notice_alarm_yn;
	}

	public String getIlbo_alarm_yn() {
		return ilbo_alarm_yn;
	}

	public void setIlbo_alarm_yn(String ilbo_alarm_yn) {
		this.ilbo_alarm_yn = ilbo_alarm_yn;
	}

	public String getCommute_alarm_yn() {
		return commute_alarm_yn;
	}

	public void setCommute_alarm_yn(String commute_alarm_yn) {
		this.commute_alarm_yn = commute_alarm_yn;
	}

	public String getChk() {
		return chk;
	}

	public void setChk(String chk) {
		this.chk = chk;
	}

	public String getPre_pw() {
		return pre_pw;
	}

	public void setPre_pw(String pre_pw) {
		this.pre_pw = pre_pw;
	}

	@Override
	public String toString() {
		return "Sy01DTO [searchName=" + searchName + ", searchId=" + searchId + ", searchDuty=" + searchDuty
				+ ", searchDel=" + searchDel + ", searchArm=" + searchArm + ", usr_id=" + usr_id + ", usr_nm=" + usr_nm
				+ ", usr_pw=" + usr_pw + ", emp_no=" + emp_no + ", soc_no=" + soc_no + ", duty=" + duty + ", dept="
				+ dept + ", corp_phone=" + corp_phone + ", home_phone=" + home_phone + ", mobile_phone=" + mobile_phone
				+ ", inline_phone=" + inline_phone + ", last_use_date=" + last_use_date + ", last_login_time="
				+ last_login_time + ", email=" + email + ", roll_grp_id=" + roll_grp_id + ", work_grp_id=" + work_grp_id
				+ ", del_yn=" + del_yn + ", isactive=" + isactive + ", usr_pw_date=" + usr_pw_date + ", usr_pw_lock="
				+ usr_pw_lock + ", ins_usr=" + ins_usr + ", ins_date=" + ins_date + ", dsc_usr=" + dsc_usr
				+ ", dsc_date=" + dsc_date + ", upd_date=" + upd_date + ", faq_alarm_yn=" + faq_alarm_yn
				+ ", notice_alarm_yn=" + notice_alarm_yn + ", ilbo_alarm_yn=" + ilbo_alarm_yn + ", commute_alarm_yn="
				+ commute_alarm_yn + ", chk=" + chk + ", pre_pw=" + pre_pw + "]";
	}
}