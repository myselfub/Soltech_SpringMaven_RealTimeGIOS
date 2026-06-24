package or.kwater.gios.ts.dto;

import or.kwater.gios.web.common.dto.QueryBizDTO;

public class TsWorkBoardDTO extends QueryBizDTO {
	private String ins_ymd;
	private String big_note;
	private String sml_note;
	private String slu_note;
	private String etc_note;

	public String getIns_ymd() {
		return ins_ymd;
	}

	public void setIns_ymd(String ins_ymd) {
		this.ins_ymd = ins_ymd;
	}

	public String getBig_note() {
		return big_note;
	}

	public void setBig_note(String big_note) {
		this.big_note = big_note;
	}

	public String getSml_note() {
		return sml_note;
	}

	public void setSml_note(String sml_note) {
		this.sml_note = sml_note;
	}

	public String getSlu_note() {
		return slu_note;
	}

	public void setSlu_note(String slu_note) {
		this.slu_note = slu_note;
	}

	public String getEtc_note() {
		return etc_note;
	}

	public void setEtc_note(String etc_note) {
		this.etc_note = etc_note;
	}

	@Override
	public String toString() {
		return "TsWorkBoardDTO [ins_ymd=" + ins_ymd + ", big_note=" + big_note + ", sml_note=" + sml_note
				+ ", slu_note=" + slu_note + ", etc_note=" + etc_note + "]";
	}
}