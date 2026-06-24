package or.kwater.gios.rt.dto;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Rt05DTO {
	private String usr_id;
	private String custom_no;
	private String custom_name;
	private String custom_index;
	private String layout_id;

	public String getUsr_id() {
		return usr_id;
	}

	public void setUsr_id(String usr_id) {
		this.usr_id = usr_id;
	}

	public String getCustom_no() {
		return custom_no;
	}

	public void setCustom_no(String custom_no) {
		this.custom_no = custom_no;
	}

	public String getCustom_name() {
		return custom_name;
	}

	public void setCustom_name(String custom_name) {
		this.custom_name = custom_name;
	}

	public String getCustom_index() {
		return custom_index;
	}

	public void setCustom_index(String custom_index) {
		this.custom_index = custom_index;
	}

	public String getLayout_id() {
		return layout_id;
	}

	public void setLayout_id(String layout_id) {
		this.layout_id = layout_id;
	}

	@Override
	public String toString() {
		return "Rt05DTO [usr_id=" + usr_id + ", custom_no=" + custom_no + ", custom_name=" + custom_name
				+ ", custom_index=" + custom_index + ", layout_id=" + layout_id + "]";
	}
}