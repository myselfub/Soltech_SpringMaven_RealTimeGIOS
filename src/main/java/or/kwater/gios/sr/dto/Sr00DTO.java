package or.kwater.gios.sr.dto;

import or.kwater.gios.web.common.dto.QueryBizDTO;

public class Sr00DTO extends QueryBizDTO {
	private String gb_code;

	private String gbn_code;
	private String gbn_code_no;
	private String gbn_name;

	private String plant_code;
	private String plant_name;
	private String plant_code_char;

	private String tab_code;
	private String tab_name;

	private String time;

	public String getGbn_code() {
		return gbn_code;
	}

	public void setGbn_code(String gbn_code) {
		this.gbn_code = gbn_code;
	}

	public String getGbn_code_no() {
		return gbn_code_no;
	}

	public void setGbn_code_no(String gbn_code_no) {
		this.gbn_code_no = gbn_code_no;
	}

	public String getGbn_name() {
		return gbn_name;
	}

	public void setGbn_name(String gbn_name) {
		this.gbn_name = gbn_name;
	}

	public String getPlant_code() {
		return plant_code;
	}

	public void setPlant_code(String plant_code) {
		this.plant_code = plant_code;
	}

	public String getPlant_name() {
		return plant_name;
	}

	public void setPlant_name(String plant_name) {
		this.plant_name = plant_name;
	}

	public String getPlant_code_char() {
		return plant_code_char;
	}

	public void setPlant_code_char(String plant_code_char) {
		this.plant_code_char = plant_code_char;
	}

	public String getTab_code() {
		return tab_code;
	}

	public void setTab_code(String tab_code) {
		this.tab_code = tab_code;
	}

	public String getTab_name() {
		return tab_name;
	}

	public void setTab_name(String tab_name) {
		this.tab_name = tab_name;
	}

	public String getGb_code() {
		return gb_code;
	}

	public void setGb_code(String gb_code) {
		this.gb_code = gb_code;
	}

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
	}

	@Override
	public String toString() {
		return "Sr00DTO [gb_code=" + gb_code + ", gbn_code=" + gbn_code + ", gbn_code_no=" + gbn_code_no + ", gbn_name="
				+ gbn_name + ", plant_code=" + plant_code + ", plant_name=" + plant_name + ", plant_code_char="
				+ plant_code_char + ", tab_code=" + tab_code + ", tab_name=" + tab_name + ", time=" + time + "]";
	}
}