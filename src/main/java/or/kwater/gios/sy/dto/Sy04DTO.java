package or.kwater.gios.sy.dto;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

import or.kwater.gios.web.common.dto.QueryBizDTO;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Sy04DTO extends QueryBizDTO {
	// --------------Input--------------
	private String search_From;
	private String search_To;
	private String date_Type;
	private String search_Type;
	private String search_Name;

	// --------------Output--------------
	private String num;
	private String ins_date;
	private String cnt;
	private String user_id;
	private String login_ip;
	private String session_id;
	private String method_name;
	private String req_data;
	private String console_log;
	private String menu_id;
	private String menu_name;
	private String url;
	private String device;
	private String browser;

	private String usr_nm;

	public String getSearch_From() {
		return search_From;
	}

	public void setSearch_From(String search_From) {
		this.search_From = search_From;
	}

	public String getSearch_To() {
		return search_To;
	}

	public void setSearch_To(String search_To) {
		this.search_To = search_To;
	}

	public String getDate_Type() {
		return date_Type;
	}

	public void setDate_Type(String date_Type) {
		this.date_Type = date_Type;
	}

	public String getSearch_Type() {
		return search_Type;
	}

	public void setSearch_Type(String search_Type) {
		this.search_Type = search_Type;
	}

	public String getSearch_Name() {
		return search_Name;
	}

	public void setSearch_Name(String search_Name) {
		this.search_Name = search_Name;
	}

	public String getNum() {
		return num;
	}

	public void setNum(String num) {
		this.num = num;
	}

	public String getIns_date() {
		return ins_date;
	}

	public void setIns_date(String ins_date) {
		this.ins_date = ins_date;
	}

	public String getCnt() {
		return cnt;
	}

	public void setCnt(String cnt) {
		this.cnt = cnt;
	}

	public String getUser_id() {
		return user_id;
	}

	public void setUser_id(String user_id) {
		this.user_id = user_id;
	}

	public String getLogin_ip() {
		return login_ip;
	}

	public void setLogin_ip(String login_ip) {
		this.login_ip = login_ip;
	}

	public String getSession_id() {
		return session_id;
	}

	public void setSession_id(String session_id) {
		this.session_id = session_id;
	}

	public String getMethod_name() {
		return method_name;
	}

	public void setMethod_name(String method_name) {
		this.method_name = method_name;
	}

	public String getReq_data() {
		return req_data;
	}

	public void setReq_data(String req_data) {
		this.req_data = req_data;
	}

	public String getConsole_log() {
		return console_log;
	}

	public void setConsole_log(String console_log) {
		this.console_log = console_log;
	}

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

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public String getDevice() {
		return device;
	}

	public void setDevice(String device) {
		this.device = device;
	}

	public String getBrowser() {
		return browser;
	}

	public void setBrowser(String browser) {
		this.browser = browser;
	}

	public String getUsr_nm() {
		return usr_nm;
	}

	public void setUsr_nm(String usr_nm) {
		this.usr_nm = usr_nm;
	}

	@Override
	public String toString() {
		return "Sy04DTO [search_From=" + search_From + ", search_To=" + search_To + ", date_Type=" + date_Type
				+ ", search_Type=" + search_Type + ", search_Name=" + search_Name + ", num=" + num + ", ins_date="
				+ ins_date + ", cnt=" + cnt + ", user_id=" + user_id + ", login_ip=" + login_ip + ", session_id="
				+ session_id + ", method_name=" + method_name + ", req_data=" + req_data + ", console_log="
				+ console_log + ", menu_id=" + menu_id + ", menu_name=" + menu_name + ", url=" + url + ", device="
				+ device + ", browser=" + browser + ", usr_nm=" + usr_nm + "]";
	}
}