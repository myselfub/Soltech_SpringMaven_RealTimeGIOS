package or.kwater.gios.ts.dto;

import or.kwater.gios.web.common.dto.QueryBizDTO;

public class TsAlarmDTO extends QueryBizDTO {
	// INPUT
	private String search_date;
	private String area_code;

	// OUTPUT
	private String no;
	private String date_in;
	private String date_last;
	private String node_name;
	private String tag_no;
	private String value;
	private String state;
	private String msg;
	private String priority;

	public String getSearch_date() {
		return search_date;
	}

	public void setSearch_date(String search_date) {
		this.search_date = search_date;
	}

	public String getArea_code() {
		return area_code;
	}

	public void setArea_code(String area_code) {
		this.area_code = area_code;
	}

	public String getNo() {
		return no;
	}

	public void setNo(String no) {
		this.no = no;
	}

	public String getDate_in() {
		return date_in;
	}

	public void setDate_in(String date_in) {
		this.date_in = date_in;
	}

	public String getDate_last() {
		return date_last;
	}

	public void setDate_last(String date_last) {
		this.date_last = date_last;
	}

	public String getNode_name() {
		return node_name;
	}

	public void setNode_name(String node_name) {
		this.node_name = node_name;
	}

	public String getTag_no() {
		return tag_no;
	}

	public void setTag_no(String tag_no) {
		this.tag_no = tag_no;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public String getPriority() {
		return priority;
	}

	public void setPriority(String priority) {
		this.priority = priority;
	}

	@Override
	public String toString() {
		return "TsAlarmDTO [search_date=" + search_date + ", area_code=" + area_code + ", no=" + no + ", date_in="
				+ date_in + ", date_last=" + date_last + ", node_name=" + node_name + ", tag_no=" + tag_no + ", value="
				+ value + ", state=" + state + ", msg=" + msg + ", priority=" + priority + "]";
	}

}
