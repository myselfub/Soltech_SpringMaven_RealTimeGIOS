package or.kwater.gios.gr.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import or.kwater.gios.web.common.dto.QueryBizDTO;

/**
 * GR0202 관련 DTO
 * 
 * [관련 테이블]
 * 1. T_GIOS_LICENSE - 라이센스 키발급 관리
 * 
 * @author 노소라
 * @version 1.0
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Gr0202DTO extends QueryBizDTO{
	// --------------Search--------------
	private String searchPrjName;	// 조회프로젝트명
	private String searchSvrName;	// 조회서버명
	private String searchFromDate;	// 조회시작일자
	private String searchToDate;	// 조회종료일자

	// --------------Default--------------
	private String lics_ymd;		// 발급일
	private String mac_addr;		// MAC ADDRESS
	private String lics_issu;		// 발급된 라이센스키
	private String ins_usr;			// 등록자
	private String req_usr;			// 요청자
	private String svr_name;		// SVR_NM : 서버명
	private String prj_name;		// PRJ_NM : 프로젝트명
	private String cpn_name;		// CPN_NM : 회사명

	public String getSearchPrjName() {
		return searchPrjName;
	}

	public void setSearchPrjName(String searchPrjName) {
		this.searchPrjName = searchPrjName;
	}

	public String getSearchSvrName() {
		return searchSvrName;
	}

	public void setSearchSvrName(String searchSvrName) {
		this.searchSvrName = searchSvrName;
	}

	public String getSearchFromDate() {
		return searchFromDate;
	}

	public void setSearchFromDate(String searchFromDate) {
		this.searchFromDate = searchFromDate;
	}

	public String getSearchToDate() {
		return searchToDate;
	}

	public void setSearchToDate(String searchToDate) {
		this.searchToDate = searchToDate;
	}

	public String getLics_ymd() {
		return lics_ymd;
	}

	public void setLics_ymd(String lics_ymd) {
		this.lics_ymd = lics_ymd;
	}

	public String getMac_addr() {
		return mac_addr;
	}

	public void setMac_addr(String mac_addr) {
		this.mac_addr = mac_addr;
	}

	public String getLics_issu() {
		return lics_issu;
	}

	public void setLics_issu(String lics_issu) {
		this.lics_issu = lics_issu;
	}

	public String getIns_usr() {
		return ins_usr;
	}

	public void setIns_usr(String ins_usr) {
		this.ins_usr = ins_usr;
	}

	public String getReq_usr() {
		return req_usr;
	}

	public void setReq_usr(String req_usr) {
		this.req_usr = req_usr;
	}

	public String getSvr_name() {
		return svr_name;
	}

	public void setSvr_name(String svr_name) {
		this.svr_name = svr_name;
	}

	public String getPrj_name() {
		return prj_name;
	}

	public void setPrj_name(String prj_name) {
		this.prj_name = prj_name;
	}

	public String getCpn_name() {
		return cpn_name;
	}

	public void setCpn_name(String cpn_name) {
		this.cpn_name = cpn_name;
	}

	@Override
	public String toString() {
		return "Gr0202DTO [searchPrjName=" + searchPrjName + ", searchSvrName=" + searchSvrName + ", searchFromDate="
				+ searchFromDate + ", searchToDate=" + searchToDate + ", lics_ymd=" + lics_ymd + ", mac_addr="
				+ mac_addr + ", lics_issu=" + lics_issu + ", ins_usr=" + ins_usr + ", req_usr=" + req_usr
				+ ", svr_name=" + svr_name + ", prj_name=" + prj_name + ", cpn_name=" + cpn_name + "]";
	}
}