package or.kwater.gios.al.dto;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

import or.kwater.gios.web.common.dto.QueryBizDTO;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Al03DTO extends QueryBizDTO {
	// AL030100
	// INPUT
	private String searchFrom1;
	private String searchTo1;
	private String searchRadGbn;
	private String searchDamlist;
	private String searchRank;

	// OUTPUT
	private String rnk;
	private String act_cnt;
	private String dam_gb;
	private String tag_no;
	private String state;
	private String value;
	private String a_egudesc;
	private String a_hihi;
	private String a_hi;
	private String a_lolo;
	private String a_lo;
	private String a_pri;
	private String msg;
	private String reason;
	private String action;
	private String t_f;
	private String chk;

	// Al0303
	private String t_date;
	private String save_date;
	private String save_id;

	private String s_rnk;
	private String s_act_cnt;
	private String s_dam_gb;
	private String s_tag_no;
	private String s_state;
	private String s_value;
	private String s_a_egudesc;
	private String s_a_hihi;
	private String s_a_hi;
	private String s_a_lolo;
	private String s_a_lo;
	private String s_pri;
	private String s_msg;
	private String s_action;
	private String s_t_f;

	public String getSearchFrom1() {
		return searchFrom1;
	}

	public void setSearchFrom1(String searchFrom1) {
		this.searchFrom1 = searchFrom1;
	}

	public String getSearchTo1() {
		return searchTo1;
	}

	public void setSearchTo1(String searchTo1) {
		this.searchTo1 = searchTo1;
	}

	public String getSearchRadGbn() {
		return searchRadGbn;
	}

	public void setSearchRadGbn(String searchRadGbn) {
		this.searchRadGbn = searchRadGbn;
	}

	public String getSearchDamlist() {
		return searchDamlist;
	}

	public void setSearchDamlist(String searchDamlist) {
		this.searchDamlist = searchDamlist;
	}

	public String getSearchRank() {
		return searchRank;
	}

	public void setSearchRank(String searchRank) {
		this.searchRank = searchRank;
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

	public String getTag_no() {
		return tag_no;
	}

	public void setTag_no(String tag_no) {
		this.tag_no = tag_no;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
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

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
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

	public String getT_f() {
		return t_f;
	}

	public void setT_f(String t_f) {
		this.t_f = t_f;
	}

	public String getChk() {
		return chk;
	}

	public void setChk(String chk) {
		this.chk = chk;
	}

	public String getT_date() {
		return t_date;
	}

	public void setT_date(String t_date) {
		this.t_date = t_date;
	}

	public String getSave_date() {
		return save_date;
	}

	public void setSave_date(String save_date) {
		this.save_date = save_date;
	}

	public String getSave_id() {
		return save_id;
	}

	public void setSave_id(String save_id) {
		this.save_id = save_id;
	}

	public String getS_rnk() {
		return s_rnk;
	}

	public void setS_rnk(String s_rnk) {
		this.s_rnk = s_rnk;
	}

	public String getS_act_cnt() {
		return s_act_cnt;
	}

	public void setS_act_cnt(String s_act_cnt) {
		this.s_act_cnt = s_act_cnt;
	}

	public String getS_dam_gb() {
		return s_dam_gb;
	}

	public void setS_dam_gb(String s_dam_gb) {
		this.s_dam_gb = s_dam_gb;
	}

	public String getS_tag_no() {
		return s_tag_no;
	}

	public void setS_tag_no(String s_tag_no) {
		this.s_tag_no = s_tag_no;
	}

	public String getS_state() {
		return s_state;
	}

	public void setS_state(String s_state) {
		this.s_state = s_state;
	}

	public String getS_value() {
		return s_value;
	}

	public void setS_value(String s_value) {
		this.s_value = s_value;
	}

	public String getS_a_egudesc() {
		return s_a_egudesc;
	}

	public void setS_a_egudesc(String s_a_egudesc) {
		this.s_a_egudesc = s_a_egudesc;
	}

	public String getS_a_hihi() {
		return s_a_hihi;
	}

	public void setS_a_hihi(String s_a_hihi) {
		this.s_a_hihi = s_a_hihi;
	}

	public String getS_a_hi() {
		return s_a_hi;
	}

	public void setS_a_hi(String s_a_hi) {
		this.s_a_hi = s_a_hi;
	}

	public String getS_a_lolo() {
		return s_a_lolo;
	}

	public void setS_a_lolo(String s_a_lolo) {
		this.s_a_lolo = s_a_lolo;
	}

	public String getS_a_lo() {
		return s_a_lo;
	}

	public void setS_a_lo(String s_a_lo) {
		this.s_a_lo = s_a_lo;
	}

	public String getS_msg() {
		return s_msg;
	}

	public void setS_msg(String s_msg) {
		this.s_msg = s_msg;
	}

	public String getS_action() {
		return s_action;
	}

	public void setS_action(String s_action) {
		this.s_action = s_action;
	}

	public String getS_t_f() {
		return s_t_f;
	}

	public void setS_t_f(String s_t_f) {
		this.s_t_f = s_t_f;
	}

	@Override
	public String toString() {
		return "Al03DTO [searchFrom1=" + searchFrom1 + ", searchTo1=" + searchTo1 + ", searchRadGbn=" + searchRadGbn
				+ ", searchDamlist=" + searchDamlist + ", searchRank=" + searchRank + ", rnk=" + rnk + ", act_cnt="
				+ act_cnt + ", dam_gb=" + dam_gb + ", tag_no=" + tag_no + ", state=" + state + ", value=" + value
				+ ", a_egudesc=" + a_egudesc + ", a_hihi=" + a_hihi + ", a_hi=" + a_hi + ", a_lolo=" + a_lolo
				+ ", a_lo=" + a_lo + ", msg=" + msg + ", reason=" + reason + ", action=" + action + ", t_f=" + t_f
				+ ", chk=" + chk + ", t_date=" + t_date + ", save_date=" + save_date + ", save_id=" + save_id
				+ ", s_rnk=" + s_rnk + ", s_act_cnt=" + s_act_cnt + ", s_dam_gb=" + s_dam_gb + ", s_tag_no=" + s_tag_no
				+ ", s_state=" + s_state + ", s_value=" + s_value + ", s_a_egudesc=" + s_a_egudesc + ", s_a_hihi="
				+ s_a_hihi + ", s_a_hi=" + s_a_hi + ", s_a_lolo=" + s_a_lolo + ", s_a_lo=" + s_a_lo + ", s_msg=" + s_msg
				+ ", s_action=" + s_action + ", s_t_f=" + s_t_f + "]";
	}

	public String getA_pri() {
		return a_pri;
	}

	public void setA_pri(String a_pri) {
		this.a_pri = a_pri;
	}

	public String getS_pri() {
		return s_pri;
	}

	public void setS_pri(String s_pri) {
		this.s_pri = s_pri;
	}
}