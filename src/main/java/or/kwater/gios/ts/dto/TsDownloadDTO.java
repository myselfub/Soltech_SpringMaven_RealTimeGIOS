package or.kwater.gios.ts.dto;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

import or.kwater.gios.web.common.dto.QueryBizDTO;

@JsonIgnoreProperties(ignoreUnknown = true)
public class TsDownloadDTO extends QueryBizDTO {
	// INPUT
	private String searchYmd1;
	private String searchYmd2;
	private String chk;

	// T_DOWNLOAD_FILES
	private int cd_idx;
	private String c_filename;
	private String c_filesize;
	private String c_send_date;
	private String flg_delete;

	// T_DOWNLOAD_INFO
	private String down_date;
	private String down_id;
	private String down_ip;

	private int downCount;

	public String getSearchYmd1() {
		return searchYmd1;
	}

	public void setSearchYmd1(String searchYmd1) {
		this.searchYmd1 = searchYmd1;
	}

	public String getSearchYmd2() {
		return searchYmd2;
	}

	public void setSearchYmd2(String searchYmd2) {
		this.searchYmd2 = searchYmd2;
	}

	public String getChk() {
		return chk;
	}

	public void setChk(String chk) {
		this.chk = chk;
	}

	public int getCd_idx() {
		return cd_idx;
	}

	public void setCd_idx(int cd_idx) {
		this.cd_idx = cd_idx;
	}

	public String getC_filename() {
		return c_filename;
	}

	public void setC_filename(String c_filename) {
		this.c_filename = c_filename;
	}

	public String getC_filesize() {
		return c_filesize;
	}

	public void setC_filesize(String c_filesize) {
		this.c_filesize = c_filesize;
	}

	public String getC_send_date() {
		return c_send_date;
	}

	public void setC_send_date(String c_send_date) {
		this.c_send_date = c_send_date;
	}

	public String getFlg_delete() {
		return flg_delete;
	}

	public void setFlg_delete(String flg_delete) {
		this.flg_delete = flg_delete;
	}

	public String getDown_date() {
		return down_date;
	}

	public void setDown_date(String down_date) {
		this.down_date = down_date;
	}

	public String getDown_id() {
		return down_id;
	}

	public void setDown_id(String down_id) {
		this.down_id = down_id;
	}

	public String getDown_ip() {
		return down_ip;
	}

	public void setDown_ip(String down_ip) {
		this.down_ip = down_ip;
	}

	public int getDownCount() {
		return downCount;
	}

	public void setDownCount(int downCount) {
		this.downCount = downCount;
	}

	@Override
	public String toString() {
		return "TsDownloadDTO [searchYmd1=" + searchYmd1 + ", searchYmd2=" + searchYmd2 + ", chk=" + chk + ", cd_idx="
				+ cd_idx + ", c_filename=" + c_filename + ", c_filesize=" + c_filesize + ", c_send_date=" + c_send_date
				+ ", flg_delete=" + flg_delete + ", down_date=" + down_date + ", down_id=" + down_id + ", down_ip="
				+ down_ip + ", downCount=" + downCount + "]";
	}
}