package or.kwater.gios.web.common.dto;

public class GiosMenuDTO extends QueryBizDTO {
	private String menu_id;
	private String menu_name;
	private String menu_desc;
	private String menu_lvl;
	private String upp_menu_id;
	private String url;
	private String view_name;
	private String roll_code;
	private String srt_no;
	private String dsp_yn;
	private String del_yn;

	private String usr_id;

	public String getMenu_id() {
		return menu_id;
	}

	public void setMenu_id(String menu_id) {
		this.menu_id = menu_id;
	}

	public String getMenu_name() {
		return menu_name;
	}

	public void setMenu_name(String menu_name) {
		this.menu_name = menu_name;
	}

	public String getMenu_desc() {
		return menu_desc;
	}

	public void setMenu_desc(String menu_desc) {
		this.menu_desc = menu_desc;
	}

	public String getMenu_lvl() {
		return menu_lvl;
	}

	public void setMenu_lvl(String menu_lvl) {
		this.menu_lvl = menu_lvl;
	}

	public String getUpp_menu_id() {
		return upp_menu_id;
	}

	public void setUpp_menu_id(String upp_menu_id) {
		this.upp_menu_id = upp_menu_id;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public String getView_name() {
		return view_name;
	}

	public void setView_name(String view_name) {
		this.view_name = view_name;
	}

	public String getRoll_code() {
		return roll_code;
	}

	public void setRoll_code(String roll_code) {
		this.roll_code = roll_code;
	}

	public String getSrt_no() {
		return srt_no;
	}

	public void setSrt_no(String srt_no) {
		this.srt_no = srt_no;
	}

	public String getDsp_yn() {
		return dsp_yn;
	}

	public void setDsp_yn(String dsp_yn) {
		this.dsp_yn = dsp_yn;
	}

	public String getDel_yn() {
		return del_yn;
	}

	public void setDel_yn(String del_yn) {
		this.del_yn = del_yn;
	}

	public String getUsr_id() {
		return usr_id;
	}

	public void setUsr_id(String usr_id) {
		this.usr_id = usr_id;
	}

	@Override
	public String toString() {
		return "GiosMenuDTO [menu_id=" + menu_id + ", menu_name=" + menu_name + ", menu_desc=" + menu_desc
				+ ", menu_lvl=" + menu_lvl + ", upp_menu_id=" + upp_menu_id + ", url=" + url + ", viewName=" + view_name
				+ ", roll_code=" + roll_code + ", srt_no=" + srt_no + ", dsp_yn=" + dsp_yn + ", del_yn=" + del_yn
				+ ", usr_id=" + usr_id + "]";
	}
}