package or.kwater.gios.gr.dto;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

import or.kwater.gios.web.common.dto.QueryBizDTO;

/**
 * GR03 관련 DTO
 * 
 * [관련 테이블] 1. T_GIOS_WORKER - 근무자 2. T_GIOS_COMMUTE - 출퇴근 3. T_GIOS_ILBO - 일보
 * 4. T_GIOS_JANGBI - 장비
 * 
 * @author 노소라
 * @version 1.0
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Gr03DTO extends QueryBizDTO {
	// --------------Search--------------
	private String searchWkLoc; // 조회근무자위치
	private String searchWorkDate; // 조회근무일자
	private String searchWorkNo; // 조회작업번호
	private String searchSeq; // 조회SEQ

	// --------------Default--------------
	private String f_worker_no; // 근무자코드
	private String f_worker_name; // 근무자 명
	private String f_worker_location; // 근무자 위치
	private String f_work_date; // 근무일자
	private String f_work_code; // 근무코드

	private String f_site_gbn; // F_SITE_GUBUN : 현장분류-(댐/보) 코드
	private String f_site_area; // 현장분류-(권역) 코드
	private String f_site_plant; // F_SITE_POWER_PLANT : 현장분류-(발전소) 코드
	private String f_equip_major_category; // 장비분류-(대분류) 코드
	private String f_equip_sub_category; // 장비분류-(소분류) 코드
	private String f_equip_host; // 장비분류-(호트스명) 코드
	private String f_requestor; // 요청자
	private String f_request_date; // 요청일자
	private String f_subject; // 제목
	private String f_contents; // 내용
	private String f_complete_date; // 완료일자
	private String f_report_file; // REPORT FILE
	private String f_work_state; // 작업상태
	private String f_seq; // SEQ
	private String f_equip_no; // 장비번호
	private String f_work_no; // 작업번호
	private String date;
	/* 22.07.05 파라미터추가 HYJ */
	private String f_payment_status; // 결재상태 출력 파라미터
	private String f_ilbo_alarm_yn; // 근태접근하기위한 구분플래그
	private String f_status; // 결재상태 입력 값 파라미터
	private String f_mail_yn; // 메일 보내는지 구분하기 위한 플래그 (함수를 공통으로 사용하면서 승인요청시에만
								// 처리하기위해 변수 선언)
	private String f_usr_id; // 로그인user
	private String f_site_name; // F_SITE_GUBUN : 현장분류- 01:댐, 02:보, 03:중소규모댐,
								// 04:공통작업, 05:특이사항
	private String f_before_subject; // 전일 제목
	private String f_before_requestor; // 전일 요청자
	private String f_before_contents; // 전일 내용
	private String f_before_worker_name; // 전일 근무자명
	private String f_before_report_file; // 전일 REPORT FILE

	/* 22.12.07 파라미터추가 KYB */
	private String f_worker_role; // 근무자 직책
	private String payment_type;

	private String rowStatus;
	
	/* 23.01.12 파라미터추가 JGS */
	private Integer f_sort_no; // 정렬 num

	public String getSearchWkLoc() {
		return searchWkLoc;
	}

	public void setSearchWkLoc(String searchWkLoc) {
		this.searchWkLoc = searchWkLoc;
	}

	public String getSearchWorkDate() {
		return searchWorkDate;
	}

	public void setSearchWorkDate(String searchWorkDate) {
		this.searchWorkDate = searchWorkDate;
	}

	public String getSearchWorkNo() {
		return searchWorkNo;
	}

	public void setSearchWorkNo(String searchWorkNo) {
		this.searchWorkNo = searchWorkNo;
	}

	public String getSearchSeq() {
		return searchSeq;
	}

	public void setSearchSeq(String searchSeq) {
		this.searchSeq = searchSeq;
	}

	public String getF_worker_no() {
		return f_worker_no;
	}

	public void setF_worker_no(String f_worker_no) {
		this.f_worker_no = f_worker_no;
	}

	public String getF_worker_name() {
		return f_worker_name;
	}

	public void setF_worker_name(String f_worker_name) {
		this.f_worker_name = f_worker_name;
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

	public String getF_work_code() {
		return f_work_code;
	}

	public void setF_work_code(String f_work_code) {
		this.f_work_code = f_work_code;
	}

	public String getF_site_gbn() {
		return f_site_gbn;
	}

	public void setF_site_gbn(String f_site_gbn) {
		this.f_site_gbn = f_site_gbn;
	}

	public String getF_site_area() {
		return f_site_area;
	}

	public void setF_site_area(String f_site_area) {
		this.f_site_area = f_site_area;
	}

	public String getF_site_plant() {
		return f_site_plant;
	}

	public void setF_site_plant(String f_site_plant) {
		this.f_site_plant = f_site_plant;
	}

	public String getF_equip_major_category() {
		return f_equip_major_category;
	}

	public void setF_equip_major_category(String f_equip_major_category) {
		this.f_equip_major_category = f_equip_major_category;
	}

	public String getF_equip_sub_category() {
		return f_equip_sub_category;
	}

	public void setF_equip_sub_category(String f_equip_sub_category) {
		this.f_equip_sub_category = f_equip_sub_category;
	}

	public String getF_equip_host() {
		return f_equip_host;
	}

	public void setF_equip_host(String f_equip_host) {
		this.f_equip_host = f_equip_host;
	}

	public String getF_requestor() {
		return f_requestor;
	}

	public void setF_requestor(String f_requestor) {
		this.f_requestor = f_requestor;
	}

	public String getF_request_date() {
		return f_request_date;
	}

	public void setF_request_date(String f_request_date) {
		this.f_request_date = f_request_date;
	}

	public String getF_subject() {
		return f_subject;
	}

	public void setF_subject(String f_subject) {
		this.f_subject = f_subject;
	}

	public String getF_contents() {
		return f_contents;
	}

	public void setF_contents(String f_contents) {
		this.f_contents = f_contents;
	}

	public String getF_complete_date() {
		return f_complete_date;
	}

	public void setF_complete_date(String f_complete_date) {
		this.f_complete_date = f_complete_date;
	}

	public String getF_report_file() {
		return f_report_file;
	}

	public void setF_report_file(String f_report_file) {
		this.f_report_file = f_report_file;
	}

	public String getF_work_state() {
		return f_work_state;
	}

	public void setF_work_state(String f_work_state) {
		this.f_work_state = f_work_state;
	}

	public String getF_seq() {
		return f_seq;
	}

	public void setF_seq(String f_seq) {
		this.f_seq = f_seq;
	}

	public String getF_equip_no() {
		return f_equip_no;
	}

	public void setF_equip_no(String f_equip_no) {
		this.f_equip_no = f_equip_no;
	}

	public String getF_work_no() {
		return f_work_no;
	}

	public void setF_work_no(String f_work_no) {
		this.f_work_no = f_work_no;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getF_payment_status() {
		return f_payment_status;
	}

	public void setF_payment_status(String f_payment_status) {
		this.f_payment_status = f_payment_status;
	}

	public String getF_ilbo_alarm_yn() {
		return f_ilbo_alarm_yn;
	}

	public void setF_ilbo_alarm_yn(String f_ilbo_alarm_yn) {
		this.f_ilbo_alarm_yn = f_ilbo_alarm_yn;
	}

	public String getF_status() {
		return f_status;
	}

	public void setF_status(String f_status) {
		this.f_status = f_status;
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

	public String getF_site_name() {
		return f_site_name;
	}

	public void setF_site_name(String f_site_name) {
		this.f_site_name = f_site_name;
	}

	public String getF_before_subject() {
		return f_before_subject;
	}

	public void setF_before_subject(String f_before_subject) {
		this.f_before_subject = f_before_subject;
	}

	public String getF_before_requestor() {
		return f_before_requestor;
	}

	public void setF_before_requestor(String f_before_requestor) {
		this.f_before_requestor = f_before_requestor;
	}

	public String getF_before_contents() {
		return f_before_contents;
	}

	public void setF_before_contents(String f_before_contents) {
		this.f_before_contents = f_before_contents;
	}

	public String getF_before_worker_name() {
		return f_before_worker_name;
	}

	public void setF_before_worker_name(String f_before_worker_name) {
		this.f_before_worker_name = f_before_worker_name;
	}

	public String getF_before_report_file() {
		return f_before_report_file;
	}

	public void setF_before_report_file(String f_before_report_file) {
		this.f_before_report_file = f_before_report_file;
	}

	public String getF_worker_role() {
		return f_worker_role;
	}

	public void setF_worker_role(String f_worker_role) {
		this.f_worker_role = f_worker_role;
	}

	public String getPayment_type() {
		return payment_type;
	}

	public void setPayment_type(String payment_type) {
		this.payment_type = payment_type;
	}

	public String getRowStatus() {
		return rowStatus;
	}

	public void setRowStatus(String rowStatus) {
		this.rowStatus = rowStatus;
	}

	public Integer getF_sort_no() {
		return f_sort_no;
	}

	public void setF_sort_no(Integer f_sort_no) {
		this.f_sort_no = f_sort_no;
	}

	@Override
	public String toString() {
		return "Gr03DTO [searchWkLoc=" + searchWkLoc + ", searchWorkDate=" + searchWorkDate + ", searchWorkNo="
				+ searchWorkNo + ", searchSeq=" + searchSeq + ", f_worker_no=" + f_worker_no + ", f_worker_name="
				+ f_worker_name + ", f_worker_location=" + f_worker_location + ", f_work_date=" + f_work_date
				+ ", f_work_code=" + f_work_code + ", f_site_gbn=" + f_site_gbn + ", f_site_area=" + f_site_area
				+ ", f_site_plant=" + f_site_plant + ", f_equip_major_category=" + f_equip_major_category
				+ ", f_equip_sub_category=" + f_equip_sub_category + ", f_equip_host=" + f_equip_host + ", f_requestor="
				+ f_requestor + ", f_request_date=" + f_request_date + ", f_subject=" + f_subject + ", f_contents="
				+ f_contents + ", f_complete_date=" + f_complete_date + ", f_report_file=" + f_report_file
				+ ", f_work_state=" + f_work_state + ", f_seq=" + f_seq + ", f_equip_no=" + f_equip_no + ", f_work_no="
				+ f_work_no + ", date=" + date + ", f_payment_status=" + f_payment_status + ", f_ilbo_alarm_yn="
				+ f_ilbo_alarm_yn + ", f_status=" + f_status + ", f_mail_yn=" + f_mail_yn + ", f_usr_id=" + f_usr_id
				+ ", f_site_name=" + f_site_name + ", f_before_subject=" + f_before_subject + ", f_before_requestor="
				+ f_before_requestor + ", f_before_contents=" + f_before_contents + ", f_before_worker_name="
				+ f_before_worker_name + ", f_before_report_file=" + f_before_report_file + ", f_worker_role="
				+ f_worker_role + ", payment_type=" + payment_type + ", rowStatus=" + rowStatus + ", f_sort_no="
				+ f_sort_no + "]";
	}
}