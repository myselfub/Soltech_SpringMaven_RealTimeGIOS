package or.kwater.gios.web.common.dto;

import java.sql.Date;

/*******************************************************************************
 * @author SoltechSystem
 *
 */
public class LogAopDTO {
	private String user_id;
	private String session_id;
	private String login_ip;
	private String browser;
	private String device;
	private String uri;
	private String http_method;
	private String method_name;
	private String req_data;
	private String req_data1;
	private String req_data2;
	private String req_data3;
	private String console_log;
	private Date ins_date;

	public String getUser_id() {
		return user_id;
	}

	public void setUser_id(String user_id) {
		this.user_id = user_id;
	}

	public String getSession_id() {
		return session_id;
	}

	public void setSession_id(String session_id) {
		this.session_id = session_id;
	}

	public String getLogin_ip() {
		return login_ip;
	}

	public void setLogin_ip(String login_ip) {
		this.login_ip = login_ip;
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

	public String getHttp_method() {
		return http_method;
	}

	public void setHttp_method(String http_method) {
		this.http_method = http_method;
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

	public String getReq_data1() {
		return req_data1;
	}

	public void setReq_data1(String req_data1) {
		this.req_data1 = req_data1;
	}

	public String getReq_data2() {
		return req_data2;
	}

	public void setReq_data2(String req_data2) {
		this.req_data2 = req_data2;
	}

	public String getReq_data3() {
		return req_data3;
	}

	public void setReq_data3(String req_data3) {
		this.req_data3 = req_data3;
	}

	public String getConsole_log() {
		return console_log;
	}

	public void setConsole_log(String console_log) {
		this.console_log = console_log;
	}

	public Date getIns_date() {
		return ins_date;
	}

	public void setIns_date(Date ins_date) {
		this.ins_date = ins_date;
	}

	@Override
	public String toString() {
		return "LogAopDTO [user_id=" + user_id + ", session_id=" + session_id + ", login_ip=" + login_ip + ", browser="
				+ browser + ", device=" + device + ", uri=" + uri + ", http_method=" + http_method + ", method_name="
				+ method_name + ", req_data=" + req_data + ", req_data1=" + req_data1 + ", req_data2=" + req_data2
				+ ", req_data3=" + req_data3 + ", console_log=" + console_log + ", ins_date=" + ins_date + "]";
	}
}