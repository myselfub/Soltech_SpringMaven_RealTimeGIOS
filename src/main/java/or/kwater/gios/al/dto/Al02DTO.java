package or.kwater.gios.al.dto;

import java.util.List;

import or.kwater.gios.web.common.dto.QueryBizDTO;

public class Al02DTO extends QueryBizDTO {
	// AL020100
	// INPUT
	private String searchRadGbn;
	private String searchTagName;
	private String searchState;
	private String searchMsg;
	private String high;
	private String mid;
	private String low;
	private String radGbn;
	private String damlist;
	private List<String> damlist_;
	private List<String> send;
	private String sort;
	private String ok;
	private String searchDamlist;
	private String searchType;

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
	private String type;
	private String reason;
	private String action;

	private String sms_damfind;
	private String sms_sendtime;
	private String sms_receivetime;
	private String sms_sendnm;
	private String sms_phonenum;
	private String sms_msgstatus;
	//2024.09.26 통신사 정보
	private String sms_agency;
	private String sms_sendresult;
	private String sms_msg;

	public String getSearchRadGbn() {
		return searchRadGbn;
	}

	public void setSearchRadGbn(String searchRadGbn) {
		this.searchRadGbn = searchRadGbn;
	}

	public String getSearchTagName() {
		return searchTagName;
	}

	public void setSearchTagName(String searchTagName) {
		this.searchTagName = searchTagName;
	}

	public String getSearchState() {
		return searchState;
	}

	public void setSearchState(String searchState) {
		this.searchState = searchState;
	}

	public String getSearchMsg() {
		return searchMsg;
	}

	public void setSearchMsg(String searchMsg) {
		this.searchMsg = searchMsg;
	}

	public String getHigh() {
		return high;
	}

	public void setHigh(String high) {
		this.high = high;
	}

	public String getMid() {
		return mid;
	}

	public void setMid(String mid) {
		this.mid = mid;
	}

	public String getLow() {
		return low;
	}

	public void setLow(String low) {
		this.low = low;
	}

	public String getRadGbn() {
		return radGbn;
	}

	public void setRadGbn(String radGbn) {
		this.radGbn = radGbn;
	}

	public String getDamlist() {
		return damlist;
	}

	public void setDamlist(String damlist) {
		this.damlist = damlist;
	}

	public List<String> getDamlist_() {
		return damlist_;
	}

	public void setDamlist_(List<String> damlist_) {
		this.damlist_ = damlist_;
	}

	public List<String> getSend() {
		return send;
	}

	public void setSend(List<String> send) {
		this.send = send;
	}

	public String getSort() {
		return sort;
	}

	public void setSort(String sort) {
		this.sort = sort;
	}

	public String getOk() {
		return ok;
	}

	public void setOk(String ok) {
		this.ok = ok;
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

	public String getSms_damfind() {
		return sms_damfind;
	}

	public void setSms_damfind(String sms_damfind) {
		this.sms_damfind = sms_damfind;
	}

	public String getSms_sendtime() {
		return sms_sendtime;
	}

	public void setSms_sendtime(String sms_sendtime) {
		this.sms_sendtime = sms_sendtime;
	}

	public String getSms_receivetime() {
		return sms_receivetime;
	}

	public void setSms_receivetime(String sms_receivetime) {
		this.sms_receivetime = sms_receivetime;
	}

	public String getSms_sendnm() {
		return sms_sendnm;
	}

	public void setSms_sendnm(String sms_sendnm) {
		this.sms_sendnm = sms_sendnm;
	}

	public String getSms_phonenum() {
		return sms_phonenum;
	}

	public void setSms_phonenum(String sms_phonenum) {
		this.sms_phonenum = sms_phonenum;
	}

	public String getSms_msgstatus() {
		return sms_msgstatus;
	}

	public void setSms_msgstatus(String sms_msgstatus) {
		this.sms_msgstatus = sms_msgstatus;
	}

	public String getSms_sendresult() {
		return sms_sendresult;
	}

	public void setSms_sendresult(String sms_sendresult) {
		this.sms_sendresult = sms_sendresult;
	}
	
	public String getSms_agency() {
		return sms_agency;
	}

	public void setSms_agency(String sms_agency) {
		this.sms_agency = sms_agency;
	}

	public String getSms_msg() {
		return sms_msg;
	}

	public void setSms_msg(String sms_msg) {
		this.sms_msg = sms_msg;
	}

	public String getSearchDamlist() {
		return searchDamlist;
	}

	public void setSearchDamlist(String searchDamlist) {
		this.searchDamlist = searchDamlist;
	}

	public String getSearchType() {
		return searchType;
	}

	public void setSearchType(String searchType) {
		this.searchType = searchType;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	@Override
	public String toString() {
		return "Al02DTO [searchRadGbn=" + searchRadGbn + ", searchTagName=" + searchTagName + ", searchState="
				+ searchState + ", searchMsg=" + searchMsg + ", high=" + high + ", mid=" + mid + ", low=" + low
				+ ", radGbn=" + radGbn + ", damlist=" + damlist + ", sort=" + sort + ", ok=" + ok + ", searchDamlist="
				+ searchDamlist + ", searchType=" + searchType + ", no=" + no + ", date_in=" + date_in + ", date_last="
				+ date_last + ", node_name=" + node_name + ", tag_no=" + tag_no + ", value=" + value + ", state="
				+ state + ", msg=" + msg + ", priority=" + priority + ", type=" + type + ", reason=" + reason
				+ ", action=" + action + ", sms_damfind=" + sms_damfind + ", sms_sendtime=" + sms_sendtime
				+ ", sms_receivetime=" + sms_receivetime + ", sms_sendnm=" + sms_sendnm + ", sms_phonenum="
				+ sms_phonenum + ", sms_msgstatus=" + sms_msgstatus + ", sms_sendresult=" + sms_sendresult
				+ ", sms_msg=" + sms_msg + "]";
	}

}