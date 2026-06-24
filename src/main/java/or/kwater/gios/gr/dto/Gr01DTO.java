package or.kwater.gios.gr.dto;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

import or.kwater.gios.web.common.dto.QueryBizDTO;

/**
 * GR01 관련 DTO
 * 
 * [관련 테이블] 1. T_COMMUNICATION_LINE_INFO - 통신회선정보 2. t_gios_instance - GIOS인스턴스
 * 
 * @author 노소라
 * @version 1.0
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Gr01DTO extends QueryBizDTO {
	// --------------Input--------------
	private String searchLine; // 조회회선구분
	private String searchGbn; // 조회발전구분
	private String searchPlant; // 조회사업장코드

	// --------------Output--------------
	private int line_id; // 통신회선ID
	private String line_inst_code; // 회선구분
	private String gbn_code; // INST_GB : 발전구분
	private String plant_code_char; // INST_CD : 사업장
	private String plant_name; // INST_NM : 인스턴스명
	private String section_from; // 구간FROM
	private String section_to; // 구간TO
	private String customer_id; // 고객명
	private String subscribe_id; // 청약ID
	private String line_no; // 회선번호
	private String line_speed; // 회선속도
	private String rate_system; // 요금제
	private String base_rate; // 기본료
	private String service_name; // 서비스명
	private String an_service; // 서비스제공자
	private String trouble_contacted; // 고장연락처
	private String note; // 비고
	private String ins_date; // 등록일자
	private String upd_date; // 수정일자
	private String line_plant_name; // INST_NM : 인스턴스명
	private String chk; // 삭제체크

	public String getSearchLine() {
		return searchLine;
	}

	public void setSearchLine(String searchLine) {
		this.searchLine = searchLine;
	}

	public String getSearchGbn() {
		return searchGbn;
	}

	public void setSearchGbn(String searchGbn) {
		this.searchGbn = searchGbn;
	}

	public String getSearchPlant() {
		return searchPlant;
	}

	public void setSearchPlant(String searchPlant) {
		this.searchPlant = searchPlant;
	}

	public int getLine_id() {
		return line_id;
	}

	public void setLine_id(int line_id) {
		this.line_id = line_id;
	}

	public String getLine_inst_code() {
		return line_inst_code;
	}

	public void setLine_inst_code(String line_inst_code) {
		this.line_inst_code = line_inst_code;
	}

	public String getGbn_code() {
		return gbn_code;
	}

	public void setGbn_code(String gbn_code) {
		this.gbn_code = gbn_code;
	}

	public String getPlant_code_char() {
		return plant_code_char;
	}

	public void setPlant_code_char(String plant_code_char) {
		this.plant_code_char = plant_code_char;
	}

	public String getPlant_name() {
		return plant_name;
	}

	public void setPlant_name(String plant_name) {
		this.plant_name = plant_name;
	}

	public String getSection_from() {
		return section_from;
	}

	public void setSection_from(String section_from) {
		this.section_from = section_from;
	}

	public String getSection_to() {
		return section_to;
	}

	public void setSection_to(String section_to) {
		this.section_to = section_to;
	}

	public String getCustomer_id() {
		return customer_id;
	}

	public void setCustomer_id(String customer_id) {
		this.customer_id = customer_id;
	}

	public String getSubscribe_id() {
		return subscribe_id;
	}

	public void setSubscribe_id(String subscribe_id) {
		this.subscribe_id = subscribe_id;
	}

	public String getLine_no() {
		return line_no;
	}

	public void setLine_no(String line_no) {
		this.line_no = line_no;
	}

	public String getLine_speed() {
		return line_speed;
	}

	public void setLine_speed(String line_speed) {
		this.line_speed = line_speed;
	}

	public String getRate_system() {
		return rate_system;
	}

	public void setRate_system(String rate_system) {
		this.rate_system = rate_system;
	}

	public String getBase_rate() {
		return base_rate;
	}

	public void setBase_rate(String base_rate) {
		this.base_rate = base_rate;
	}

	public String getService_name() {
		return service_name;
	}

	public void setService_name(String service_name) {
		this.service_name = service_name;
	}

	public String getAn_service() {
		return an_service;
	}

	public void setAn_service(String an_service) {
		this.an_service = an_service;
	}

	public String getTrouble_contacted() {
		return trouble_contacted;
	}

	public void setTrouble_contacted(String trouble_contacted) {
		this.trouble_contacted = trouble_contacted;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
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

	public String getLine_plant_name() {
		return line_plant_name;
	}

	public void setLine_plant_name(String line_plant_name) {
		this.line_plant_name = line_plant_name;
	}

	public String getChk() {
		return chk;
	}

	public void setChk(String chk) {
		this.chk = chk;
	}

	@Override
	public String toString() {
		return "Gr01DTO [searchLine=" + searchLine + ", searchGbn=" + searchGbn + ", searchPlant=" + searchPlant
				+ ", line_id=" + line_id + ", line_inst_code=" + line_inst_code + ", gbn_code=" + gbn_code
				+ ", plant_code_char=" + plant_code_char + ", plant_name=" + plant_name + ", section_from="
				+ section_from + ", section_to=" + section_to + ", customer_id=" + customer_id + ", subscribe_id="
				+ subscribe_id + ", line_no=" + line_no + ", line_speed=" + line_speed + ", rate_system=" + rate_system
				+ ", base_rate=" + base_rate + ", service_name=" + service_name + ", an_service=" + an_service
				+ ", trouble_contacted=" + trouble_contacted + ", note=" + note + ", ins_date=" + ins_date
				+ ", upd_date=" + upd_date + ", line_plant_name=" + line_plant_name + ", chk=" + chk + "]";
	}
}