package or.kwater.gios.al.dto;

import or.kwater.gios.web.common.dto.QueryBizDTO;

public class Al01DTO extends QueryBizDTO {
	// AL010000
	// INPUT
	private Integer day = 7;

	// OUTPUT
	private String no;
	private String date_last;
	private String tag_no;
	private String value;
	private String state;
	private String msg;
	private String priority;

	// OUTPUT2
	private String rnk;
	private String act_cnt;
	private String dam_gb;
	private String a_egudesc;
	private String a_hihi;
	private String a_hi;
	private String a_lolo;
	private String a_lo;

	public Integer getDay() {
		return day;
	}

	public void setDay(Integer day) {
		this.day = day;
	}

	public String getNo() {
		return no;
	}

	public void setNo(String no) {
		this.no = no;
	}

	public String getDate_last() {
		return date_last;
	}

	public void setDate_last(String date_last) {
		this.date_last = date_last;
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

	public String getRnk() {
		return rnk;
	}

	public void setRnk(String rnk) {
		this.rnk = rnk;
	}

	public String getAct_cnt() {
		return act_cnt;
	}

	public void setAct_cnt(String act_cnt) {
		this.act_cnt = act_cnt;
	}

	public String getDam_gb() {
		return dam_gb;
	}

	public void setDam_gb(String dam_gb) {
		this.dam_gb = dam_gb;
	}

	public String getA_egudesc() {
		return a_egudesc;
	}

	public void setA_egudesc(String a_egudesc) {
		this.a_egudesc = a_egudesc;
	}

	public String getA_hihi() {
		return a_hihi;
	}

	public void setA_hihi(String a_hihi) {
		this.a_hihi = a_hihi;
	}

	public String getA_hi() {
		return a_hi;
	}

	public void setA_hi(String a_hi) {
		this.a_hi = a_hi;
	}

	public String getA_lolo() {
		return a_lolo;
	}

	public void setA_lolo(String a_lolo) {
		this.a_lolo = a_lolo;
	}

	public String getA_lo() {
		return a_lo;
	}

	public void setA_lo(String a_lo) {
		this.a_lo = a_lo;
	}

	@Override
	public String toString() {
		return "Al01DTO [day=" + day + ", no=" + no + ", date_last=" + date_last + ", tag_no=" + tag_no + ", value="
				+ value + ", state=" + state + ", msg=" + msg + ", priority=" + priority + ", rnk=" + rnk + ", act_cnt="
				+ act_cnt + ", dam_gb=" + dam_gb + ", a_egudesc=" + a_egudesc + ", a_hihi=" + a_hihi + ", a_hi=" + a_hi
				+ ", a_lolo=" + a_lolo + ", a_lo=" + a_lo + "]";
	}
}