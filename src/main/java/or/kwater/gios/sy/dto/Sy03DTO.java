package or.kwater.gios.sy.dto;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

import or.kwater.gios.web.common.dto.QueryBizDTO;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Sy03DTO extends QueryBizDTO {
	// --------------Input--------------
	private String search_From;
	private String search_To;
	private String search_Id;

	// --------------Output--------------
	private String num;
	private String ins_date;
	private String user_id;
	private String login_ip;
	private String session_id;
	private String browser;
	private String device;
	private String uri;
	private String method_name;
	private String req_data;
	private String console_log;

	private String e_num;
	private String e_ins_date;
	private String e_user_id;
	private String e_login_ip;
	private String e_browser;
	private String e_device;
	private String e_uri;
	private String e_method_name;
	private String e_req_data;
	private String e_console_log;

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

	public String getSearch_Id() {
		return search_Id;
	}

	public void setSearch_Id(String search_Id) {
		this.search_Id = search_Id;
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

	public String getBrowser() {
		return browser;
	}

	public void setBrowser(String browser) {
		this.browser = browser;
	}

	public String getDevice() {
		return device;
	}

	public void setDevice(String device) {
		this.device = device;
	}

	public String getUri() {
		return uri;
	}

	public void setUri(String uri) {
		this.uri = uri;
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

	public String getE_num() {
		return e_num;
	}

	public void setE_num(String e_num) {
		this.e_num = e_num;
	}

	public String getE_ins_date() {
		return e_ins_date;
	}

	public void setE_ins_date(String e_ins_date) {
		this.e_ins_date = e_ins_date;
	}

	public String getE_user_id() {
		return e_user_id;
	}

	public void setE_user_id(String e_user_id) {
		this.e_user_id = e_user_id;
	}

	public String getE_login_ip() {
		return e_login_ip;
	}

	public void setE_login_ip(String e_login_ip) {
		this.e_login_ip = e_login_ip;
	}

	public String getE_browser() {
		return e_browser;
	}

	public void setE_browser(String e_browser) {
		this.e_browser = e_browser;
	}

	public String getE_device() {
		return e_device;
	}

	public void setE_device(String e_device) {
		this.e_device = e_device;
	}

	public String getE_uri() {
		return e_uri;
	}

	public void setE_uri(String e_uri) {
		this.e_uri = e_uri;
	}

	public String getE_method_name() {
		return e_method_name;
	}

	public void setE_method_name(String e_method_name) {
		this.e_method_name = e_method_name;
	}

	public String getE_req_data() {
		return e_req_data;
	}

	public void setE_req_data(String e_req_data) {
		this.e_req_data = e_req_data;
	}

	public String getE_console_log() {
		return e_console_log;
	}

	public void setE_console_log(String e_console_log) {
		this.e_console_log = e_console_log;
	}

	@Override
	public String toString() {
		return "Sy03DTO [search_From=" + search_From + ", search_To=" + search_To + ", search_Id=" + search_Id
				+ ", num=" + num + ", ins_date=" + ins_date + ", user_id=" + user_id + ", login_ip=" + login_ip
				+ ", session_id=" + session_id + ", browser=" + browser + ", device=" + device + ", uri=" + uri
				+ ", method_name=" + method_name + ", req_data=" + req_data + ", console_log=" + console_log
				+ ", e_num=" + e_num + ", e_ins_date=" + e_ins_date + ", e_user_id=" + e_user_id + ", e_login_ip="
				+ e_login_ip + ", e_browser=" + e_browser + ", e_device=" + e_device + ", e_uri=" + e_uri
				+ ", e_method_name=" + e_method_name + ", e_req_data=" + e_req_data + ", e_console_log=" + e_console_log
				+ "]";
	}
}