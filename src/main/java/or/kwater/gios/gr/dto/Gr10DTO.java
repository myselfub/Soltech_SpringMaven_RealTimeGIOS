package or.kwater.gios.gr.dto;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

import or.kwater.gios.web.common.dto.QueryBizDTO;

/**
 * GR10 관련 DTO
 * 
 * [관련 테이블] 1. T_GIOS_GOJANG_JEOMGEOM(신규) - 고장,점검 이력 등록 2. T_GBN_CODE - 댐, 발전소
 * 메뉴
 * 
 * @author 김유빈
 * @version 1.0
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Gr10DTO extends QueryBizDTO {
	private String gbn_code;
	private String gbn_name;
	private String plant_code_char;
	private String plant_name;
	private String power_code;
	private String power_name;
	private String gen_code_char;
	private String gen_name;
	private String contents;
	private String start_date;
	private String end_date;
	private String active;
	private String usr_id;
	private String emp_no;

	public String getGbn_code() {
		return gbn_code;
	}

	public void setGbn_code(String gbn_code) {
		this.gbn_code = gbn_code;
	}

	public String getGbn_name() {
		return gbn_name;
	}

	public void setGbn_name(String gbn_name) {
		this.gbn_name = gbn_name;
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

	public String getPower_code() {
		return power_code;
	}

	public void setPower_code(String power_code) {
		this.power_code = power_code;
	}

	public String getPower_name() {
		return power_name;
	}

	public void setPower_name(String power_name) {
		this.power_name = power_name;
	}

	public String getGen_code_char() {
		return gen_code_char;
	}

	public void setGen_code_char(String gen_code_char) {
		this.gen_code_char = gen_code_char;
	}

	public String getGen_name() {
		return gen_name;
	}

	public void setGen_name(String gen_name) {
		this.gen_name = gen_name;
	}

	public String getContents() {
		return contents;
	}

	public void setContents(String contents) {
		this.contents = contents;
	}

	public String getStart_date() {
		return start_date;
	}

	public void setStart_date(String start_date) {
		this.start_date = start_date;
	}

	public String getEnd_date() {
		return end_date;
	}

	public void setEnd_date(String end_date) {
		this.end_date = end_date;
	}

	public String getActive() {
		return active;
	}

	public void setActive(String active) {
		this.active = active;
	}

	public String getUsr_id() {
		return usr_id;
	}

	public void setUsr_id(String usr_id) {
		this.usr_id = usr_id;
	}

	public String getEmp_no() {
		return emp_no;
	}

	public void setEmp_no(String emp_no) {
		this.emp_no = emp_no;
	}

	@Override
	public String toString() {
		return "Gr10DTO [gbn_code=" + gbn_code + ", gbn_name=" + gbn_name + ", plant_code_char=" + plant_code_char
				+ ", plant_name=" + plant_name + ", power_code=" + power_code + ", power_name=" + power_name
				+ ", gen_code_char=" + gen_code_char + ", gen_name=" + gen_name + ", contents=" + contents
				+ ", start_date=" + start_date + ", end_date=" + end_date + ", active=" + active + ", usr_id=" + usr_id
				+ ", emp_no=" + emp_no + "]";
	}
}