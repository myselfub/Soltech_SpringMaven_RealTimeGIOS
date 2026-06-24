package or.kwater.gios.web.common.dto;

public class GbnCodeDTO {
	private String area_code;
	private String area_code_no;
	private String area_name;
	private String gbn_code;
	private String gbn_code_no;
	private String gbn_name;
	private String plant_code;
	private String plant_code_char;
	private String plant_code_com;
	private String plant_name;
	private String power_code;
	private String power_name;
	private String gen_code;
	private String gen_code_char;
	private String gen_name;

	public String getArea_code() {
		return area_code;
	}

	public void setArea_code(String area_code) {
		this.area_code = area_code;
	}

	public String getArea_code_no() {
		return area_code_no;
	}

	public void setArea_code_no(String area_code_no) {
		this.area_code_no = area_code_no;
	}

	public String getArea_name() {
		return area_name;
	}

	public void setArea_name(String area_name) {
		this.area_name = area_name;
	}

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

	public String getPlant_code_char() {
		return plant_code_char;
	}

	public void setPlant_code_char(String plant_code_char) {
		this.plant_code_char = plant_code_char;
	}

	public String getPlant_code_com() {
		return plant_code_com;
	}

	public void setPlant_code_com(String plant_code_com) {
		this.plant_code_com = plant_code_com;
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

	public String getGen_code() {
		return gen_code;
	}

	public void setGen_code(String gen_code) {
		this.gen_code = gen_code;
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

	@Override
	public String toString() {
		return "GbnCodeDTO [area_code=" + area_code + ", area_code_no=" + area_code_no + ", area_name=" + area_name
				+ ", gbn_code=" + gbn_code + ", gbn_code_no=" + gbn_code_no + ", gbn_name=" + gbn_name + ", plant_code="
				+ plant_code + ", plant_code_char=" + plant_code_char + ", plant_code_com=" + plant_code_com
				+ ", plant_name=" + plant_name + ", power_code=" + power_code + ", power_name=" + power_name
				+ ", gen_code=" + gen_code + ", gen_code_char=" + gen_code_char + ", gen_name=" + gen_name + "]";
	}
}