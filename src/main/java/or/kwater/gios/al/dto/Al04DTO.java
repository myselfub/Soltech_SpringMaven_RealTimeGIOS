package or.kwater.gios.al.dto;

import or.kwater.gios.web.common.dto.QueryBizDTO;

public class Al04DTO extends QueryBizDTO {
	// AL040100
	// INPUT
	private String searchRadGbn;
	private String searchDamlist;
	private String searchName;

	// OUTPUT
	private String dam;
	private String receivename;
	private String phonenum;
	private String receivechk;
	private String high;
	private String mid;
	private String low;
	private String id;
	private String ans;
	private String opr;
	private String sys;

	public String getDam() {
		return dam;
	}

	public void setDam(String dam) {
		this.dam = dam;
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

	public String getSearchName() {
		return searchName;
	}

	public void setSearchName(String searchName) {
		this.searchName = searchName;
	}

	public String getReceivename() {
		return receivename;
	}

	public void setReceivename(String receivename) {
		this.receivename = receivename;
	}

	public String getPhonenum() {
		return phonenum;
	}

	public void setPhonenum(String phonenum) {
		this.phonenum = phonenum;
	}

	public String getReceivechk() {
		return receivechk;
	}

	public void setReceivechk(String receivechk) {
		this.receivechk = receivechk;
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

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getAns() {
		return ans;
	}

	public void setAns(String ans) {
		this.ans = ans;
	}

	public String getOpr() {
		return opr;
	}

	public void setOpr(String opr) {
		this.opr = opr;
	}

	public String getSys() {
		return sys;
	}

	public void setSys(String sys) {
		this.sys = sys;
	}

	@Override
	public String toString() {
		return "Al04DTO [searchRadGbn=" + searchRadGbn + ", searchDamlist=" + searchDamlist + ", searchName="
				+ searchName + ", dam=" + dam + ", receivename=" + receivename + ", phonenum=" + phonenum
				+ ", receivechk=" + receivechk + ", high=" + high + ", mid=" + mid + ", low=" + low + ", id=" + id
				+ ", ans=" + ans + ", opr=" + opr + ", sys=" + sys + "]";
	}
}