package or.kwater.gios.ms.dto;

import or.kwater.gios.web.common.dto.QueryBizDTO;

public class Ms03DTO extends QueryBizDTO {
	/* 홍수기 시작일 */
	private String floodFrom;
	/* 홍수기 종료일 */
	private String floodTo;

	/* 발전소 코드 */
	private String elcpwstn_cd;
	/* 발전소 명 */
	private String elcpwstn_nm;
	/* 발전원 코드 */
	private String setcsc_cd;
	/* 발전원 명 */
	private String setcsc_nm;
	private String sap_acntctgr_vu;
	private String sap_acntctgr_nm;
	/* 연간 전력거래량 */
	private long fyer_epwr_delng_qy;
	/* 계획 전력거래량 */
	private long plan_epwr_delng_qy;
	/* 실적 전력거래량 */
	private long acmslt_epwr_delng_qy;
	/* 연간 정산금 */
	private long fyer_elyrs_ern;
	/* 계획 정산금 */
	private long plan_elyrs_ern;
	/* 실적 정산금 */
	private long acmslt_elyrs_ern;
	/* 시작 홍수기 전력거래량 */
	private long from_flood_epwr;
	/* 종료 홍수기 전력거래량 */
	private long to_flood_epwr;
	/* 시작 홍수기 정산금 */
	private long from_flood_ern;
	/* 종료 홍수기 정산금 */
	private long to_flood_ern;

	public String getFloodFrom() {
		return floodFrom;
	}

	public void setFloodFrom(String floodFrom) {
		this.floodFrom = floodFrom;
	}

	public String getFloodTo() {
		return floodTo;
	}

	public void setFloodTo(String floodTo) {
		this.floodTo = floodTo;
	}

	public String getElcpwstn_cd() {
		return elcpwstn_cd;
	}

	public void setElcpwstn_cd(String elcpwstn_cd) {
		this.elcpwstn_cd = elcpwstn_cd;
	}

	public String getElcpwstn_nm() {
		return elcpwstn_nm;
	}

	public void setElcpwstn_nm(String elcpwstn_nm) {
		this.elcpwstn_nm = elcpwstn_nm;
	}

	public String getSetcsc_cd() {
		return setcsc_cd;
	}

	public void setSetcsc_cd(String setcsc_cd) {
		this.setcsc_cd = setcsc_cd;
	}

	public String getSetcsc_nm() {
		return setcsc_nm;
	}

	public void setSetcsc_nm(String setcsc_nm) {
		this.setcsc_nm = setcsc_nm;
	}

	public String getSap_acntctgr_vu() {
		return sap_acntctgr_vu;
	}

	public void setSap_acntctgr_vu(String sap_acntctgr_vu) {
		this.sap_acntctgr_vu = sap_acntctgr_vu;
	}

	public String getSap_acntctgr_nm() {
		return sap_acntctgr_nm;
	}

	public void setSap_acntctgr_nm(String sap_acntctgr_nm) {
		this.sap_acntctgr_nm = sap_acntctgr_nm;
	}

	public long getFyer_epwr_delng_qy() {
		return fyer_epwr_delng_qy;
	}

	public void setFyer_epwr_delng_qy(long fyer_epwr_delng_qy) {
		this.fyer_epwr_delng_qy = fyer_epwr_delng_qy;
	}

	public long getPlan_epwr_delng_qy() {
		return plan_epwr_delng_qy;
	}

	public void setPlan_epwr_delng_qy(long plan_epwr_delng_qy) {
		this.plan_epwr_delng_qy = plan_epwr_delng_qy;
	}

	public long getAcmslt_epwr_delng_qy() {
		return acmslt_epwr_delng_qy;
	}

	public void setAcmslt_epwr_delng_qy(long acmslt_epwr_delng_qy) {
		this.acmslt_epwr_delng_qy = acmslt_epwr_delng_qy;
	}

	public long getFyer_elyrs_ern() {
		return fyer_elyrs_ern;
	}

	public void setFyer_elyrs_ern(long fyer_elyrs_ern) {
		this.fyer_elyrs_ern = fyer_elyrs_ern;
	}

	public long getPlan_elyrs_ern() {
		return plan_elyrs_ern;
	}

	public void setPlan_elyrs_ern(long plan_elyrs_ern) {
		this.plan_elyrs_ern = plan_elyrs_ern;
	}

	public long getAcmslt_elyrs_ern() {
		return acmslt_elyrs_ern;
	}

	public void setAcmslt_elyrs_ern(long acmslt_elyrs_ern) {
		this.acmslt_elyrs_ern = acmslt_elyrs_ern;
	}

	public long getFrom_flood_epwr() {
		return from_flood_epwr;
	}

	public void setFrom_flood_epwr(long from_flood_epwr) {
		this.from_flood_epwr = from_flood_epwr;
	}

	public long getTo_flood_epwr() {
		return to_flood_epwr;
	}

	public void setTo_flood_epwr(long to_flood_epwr) {
		this.to_flood_epwr = to_flood_epwr;
	}

	public long getFrom_flood_ern() {
		return from_flood_ern;
	}

	public void setFrom_flood_ern(long from_flood_ern) {
		this.from_flood_ern = from_flood_ern;
	}

	public long getTo_flood_ern() {
		return to_flood_ern;
	}

	public void setTo_flood_ern(long to_flood_ern) {
		this.to_flood_ern = to_flood_ern;
	}

	@Override
	public String toString() {
		return "Ms03DTO [floodFrom=" + floodFrom + ", floodTo=" + floodTo + ", elcpwstn_cd=" + elcpwstn_cd
				+ ", elcpwstn_nm=" + elcpwstn_nm + ", setcsc_cd=" + setcsc_cd + ", setcsc_nm=" + setcsc_nm
				+ ", sap_acntctgr_vu=" + sap_acntctgr_vu + ", sap_acntctgr_nm=" + sap_acntctgr_nm
				+ ", fyer_epwr_delng_qy=" + fyer_epwr_delng_qy + ", plan_epwr_delng_qy=" + plan_epwr_delng_qy
				+ ", acmslt_epwr_delng_qy=" + acmslt_epwr_delng_qy + ", fyer_elyrs_ern=" + fyer_elyrs_ern
				+ ", plan_elyrs_ern=" + plan_elyrs_ern + ", acmslt_elyrs_ern=" + acmslt_elyrs_ern + ", from_flood_epwr="
				+ from_flood_epwr + ", to_flood_epwr=" + to_flood_epwr + ", from_flood_ern=" + from_flood_ern
				+ ", to_flood_ern=" + to_flood_ern + "]";
	}
}