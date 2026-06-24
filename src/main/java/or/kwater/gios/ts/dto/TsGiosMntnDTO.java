package or.kwater.gios.ts.dto;

import java.util.Date;

import or.kwater.gios.web.common.dto.QueryBizDTO;

public class TsGiosMntnDTO extends QueryBizDTO {
	private String part_gbn;
	private String mntn_id;
	private String mntn_nm;
	private String mntn_cnts;
	private String fr_ymd;
	private String to_ymd;
	private String disp_yn;
	private String ins_usr_id;
	private String ins_usr_ip;
	private Date ins_date;
	private String upd_usr_id;
	private String upd_usr_ip;
	private Date upd_date;

	public String getPart_gbn() {
		return part_gbn;
	}

	public void setPart_gbn(String part_gbn) {
		this.part_gbn = part_gbn;
	}

	public String getMntn_id() {
		return mntn_id;
	}

	public void setMntn_id(String mntn_id) {
		this.mntn_id = mntn_id;
	}

	public String getMntn_nm() {
		return mntn_nm;
	}

	public void setMntn_nm(String mntn_nm) {
		this.mntn_nm = mntn_nm;
	}

	public String getMntn_cnts() {
		return mntn_cnts;
	}

	public void setMntn_cnts(String mntn_cnts) {
		this.mntn_cnts = mntn_cnts;
	}

	public String getFr_ymd() {
		return fr_ymd;
	}

	public void setFr_ymd(String fr_ymd) {
		this.fr_ymd = fr_ymd;
	}

	public String getTo_ymd() {
		return to_ymd;
	}

	public void setTo_ymd(String to_ymd) {
		this.to_ymd = to_ymd;
	}

	public String getDisp_yn() {
		return disp_yn;
	}

	public void setDisp_yn(String disp_yn) {
		this.disp_yn = disp_yn;
	}

	public String getIns_usr_id() {
		return ins_usr_id;
	}

	public void setIns_usr_id(String ins_usr_id) {
		this.ins_usr_id = ins_usr_id;
	}

	public String getIns_usr_ip() {
		return ins_usr_ip;
	}

	public void setIns_usr_ip(String ins_usr_ip) {
		this.ins_usr_ip = ins_usr_ip;
	}

	public Date getIns_date() {
		return ins_date;
	}

	public void setIns_date(Date ins_date) {
		this.ins_date = ins_date;
	}

	public String getUpd_usr_id() {
		return upd_usr_id;
	}

	public void setUpd_usr_id(String upd_usr_id) {
		this.upd_usr_id = upd_usr_id;
	}

	public String getUpd_usr_ip() {
		return upd_usr_ip;
	}

	public void setUpd_usr_ip(String upd_usr_ip) {
		this.upd_usr_ip = upd_usr_ip;
	}

	public Date getUpd_date() {
		return upd_date;
	}

	public void setUpd_date(Date upd_date) {
		this.upd_date = upd_date;
	}

	@Override
	public String toString() {
		return "TsGiosMntnDTO [part_gbn=" + part_gbn + ", mntn_id=" + mntn_id + ", mntn_nm=" + mntn_nm + ", mntn_cnts="
				+ mntn_cnts + ", fr_ymd=" + fr_ymd + ", to_ymd=" + to_ymd + ", disp_yn=" + disp_yn + ", ins_usr_id="
				+ ins_usr_id + ", ins_usr_ip=" + ins_usr_ip + ", ins_date=" + ins_date + ", upd_usr_id=" + upd_usr_id
				+ ", upd_usr_ip=" + upd_usr_ip + ", upd_date=" + upd_date + "]";
	}
}