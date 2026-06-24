package or.kwater.gios.su.dto;

import java.util.List;

import or.kwater.gios.web.common.dto.QueryBizDTO;

public class Su06DTO extends QueryBizDTO {
	// --------------Input---------------
	private String f_worker_no;
	private String exist_cre_date;
	private String flag;
	// --------------Output--------------
	private String f_worker_nm;
	private String f_worker_location;
	private String f_work_date;
	private String f_work_start;
	private String f_work_end;
	private String f_work_code;
	private String f_rep_worker_no;
	private String f_rep_worker_nm;
	private String f_cre_date;
	/* 22.07.06 파라미터추가 HYJ */
	private String f_payment_status; // 결재상태 출력
	private String f_commute_alarm_yn; // 근태접근하기위한 출력 구분플래그
	private String f_mail_yn; // 메일 보내는지 구분하기 위한 플래그 (함수를 공통으로 사용하면서 승인요청시에만
								// 처리하기위해 변수 선언)
	private String f_usr_id; // 로그인user
	private String f_date; // 근무일 입력 값 파라미터
	private String f_status; // 결재상태 입력 값 파라미터
	/* 22.07.22 파라미터추가 CBS */
	private String f_worker_level;
	private String f_work_stemp;
	private String f_work_etemp;
	private String f_work_site;
	private String f_work_reason;
	private String f_payment_date;
	/* 22.09.09 파라미터 추가 JGS */
	private String f_worker_role;
	private String f_worker_pn;
	private String f_worker_part;
	private String f_worker_work;
	/* 22.11.07 파라미터 추가 JGS */
	private List<String> f_worker_list; // 근태 update 근무자 worker_no 리스트
	/* 22.12.02 결재관련 파라미터 추가 KYB */
	private String payment_type;

	public String getF_worker_no() {
		return f_worker_no;
	}

	public void setF_worker_no(String f_worker_no) {
		this.f_worker_no = f_worker_no;
	}

	public String getExist_cre_date() {
		return exist_cre_date;
	}

	public void setExist_cre_date(String exist_cre_date) {
		this.exist_cre_date = exist_cre_date;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	public String getF_worker_nm() {
		return f_worker_nm;
	}

	public void setF_worker_nm(String f_worker_nm) {
		this.f_worker_nm = f_worker_nm;
	}

	public String getF_worker_location() {
		return f_worker_location;
	}

	public void setF_worker_location(String f_worker_location) {
		this.f_worker_location = f_worker_location;
	}

	public String getF_work_date() {
		return f_work_date;
	}

	public void setF_work_date(String f_work_date) {
		this.f_work_date = f_work_date;
	}

	public String getF_work_start() {
		return f_work_start;
	}

	public void setF_work_start(String f_work_start) {
		this.f_work_start = f_work_start;
	}

	public String getF_work_end() {
		return f_work_end;
	}

	public void setF_work_end(String f_work_end) {
		this.f_work_end = f_work_end;
	}

	public String getF_work_code() {
		return f_work_code;
	}

	public void setF_work_code(String f_work_code) {
		this.f_work_code = f_work_code;
	}

	public String getF_rep_worker_no() {
		return f_rep_worker_no;
	}

	public void setF_rep_worker_no(String f_rep_worker_no) {
		this.f_rep_worker_no = f_rep_worker_no;
	}

	public String getF_rep_worker_nm() {
		return f_rep_worker_nm;
	}

	public void setF_rep_worker_nm(String f_rep_worker_nm) {
		this.f_rep_worker_nm = f_rep_worker_nm;
	}

	public String getF_cre_date() {
		return f_cre_date;
	}

	public void setF_cre_date(String f_cre_date) {
		this.f_cre_date = f_cre_date;
	}

	public String getF_payment_status() {
		return f_payment_status;
	}

	public void setF_payment_status(String f_payment_status) {
		this.f_payment_status = f_payment_status;
	}

	public String getF_commute_alarm_yn() {
		return f_commute_alarm_yn;
	}

	public void setF_commute_alarm_yn(String f_commute_alarm_yn) {
		this.f_commute_alarm_yn = f_commute_alarm_yn;
	}

	public String getF_mail_yn() {
		return f_mail_yn;
	}

	public void setF_mail_yn(String f_mail_yn) {
		this.f_mail_yn = f_mail_yn;
	}

	public String getF_usr_id() {
		return f_usr_id;
	}

	public void setF_usr_id(String f_usr_id) {
		this.f_usr_id = f_usr_id;
	}

	public String getF_date() {
		return f_date;
	}

	public void setF_date(String f_date) {
		this.f_date = f_date;
	}

	public String getF_status() {
		return f_status;
	}

	public void setF_status(String f_status) {
		this.f_status = f_status;
	}

	public String getF_worker_level() {
		return f_worker_level;
	}

	public void setF_worker_level(String f_worker_level) {
		this.f_worker_level = f_worker_level;
	}

	public String getF_work_stemp() {
		return f_work_stemp;
	}

	public void setF_work_stemp(String f_work_stemp) {
		this.f_work_stemp = f_work_stemp;
	}

	public String getF_work_etemp() {
		return f_work_etemp;
	}

	public void setF_work_etemp(String f_work_etemp) {
		this.f_work_etemp = f_work_etemp;
	}

	public String getF_work_site() {
		return f_work_site;
	}

	public void setF_work_site(String f_work_site) {
		this.f_work_site = f_work_site;
	}

	public String getF_work_reason() {
		return f_work_reason;
	}

	public void setF_work_reason(String f_work_reason) {
		this.f_work_reason = f_work_reason;
	}

	public String getF_payment_date() {
		return f_payment_date;
	}

	public void setF_payment_date(String f_payment_date) {
		this.f_payment_date = f_payment_date;
	}

	public String getF_worker_role() {
		return f_worker_role;
	}

	public void setF_worker_role(String f_worker_role) {
		this.f_worker_role = f_worker_role;
	}

	public String getF_worker_pn() {
		return f_worker_pn;
	}

	public void setF_worker_pn(String f_worker_pn) {
		this.f_worker_pn = f_worker_pn;
	}

	public String getF_worker_part() {
		return f_worker_part;
	}

	public void setF_worker_part(String f_worker_part) {
		this.f_worker_part = f_worker_part;
	}

	public String getF_worker_work() {
		return f_worker_work;
	}

	public void setF_worker_work(String f_worker_work) {
		this.f_worker_work = f_worker_work;
	}

	public List<String> getF_worker_list() {
		return f_worker_list;
	}

	public void setF_worker_list(List<String> f_worker_list) {
		this.f_worker_list = f_worker_list;
	}

	public String getPayment_type() {
		return payment_type;
	}

	public void setPayment_type(String payment_type) {
		this.payment_type = payment_type;
	}

	@Override
	public String toString() {
		return "Su06DTO [f_worker_no=" + f_worker_no + ", exist_cre_date=" + exist_cre_date + ", flag=" + flag
				+ ", f_worker_nm=" + f_worker_nm + ", f_worker_location=" + f_worker_location + ", f_work_date="
				+ f_work_date + ", f_work_start=" + f_work_start + ", f_work_end=" + f_work_end + ", f_work_code="
				+ f_work_code + ", f_rep_worker_no=" + f_rep_worker_no + ", f_rep_worker_nm=" + f_rep_worker_nm
				+ ", f_cre_date=" + f_cre_date + ", f_payment_status=" + f_payment_status + ", f_commute_alarm_yn="
				+ f_commute_alarm_yn + ", f_mail_yn=" + f_mail_yn + ", f_usr_id=" + f_usr_id + ", f_date=" + f_date
				+ ", f_status=" + f_status + ", f_worker_level=" + f_worker_level + ", f_work_stemp=" + f_work_stemp
				+ ", f_work_etemp=" + f_work_etemp + ", f_work_site=" + f_work_site + ", f_work_reason=" + f_work_reason
				+ ", f_payment_date=" + f_payment_date + ", f_worker_role=" + f_worker_role + ", f_worker_pn="
				+ f_worker_pn + ", f_worker_part=" + f_worker_part + ", f_worker_work=" + f_worker_work
				+ ", f_worker_list=" + f_worker_list + ", payment_type=" + payment_type + "]";
	}
}