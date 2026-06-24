package or.kwater.gios.ms.dto;

import or.kwater.gios.web.common.dto.QueryBizDTO;

public class Ms03DqtyDTO extends QueryBizDTO {
	/* 댐코드 */
	private String dam_cd;
	/* 일자 */
	private String obsr_de;
	/* 발전방류량 */
	private long elyrs_dqty;

	public String getDam_cd() {
		return dam_cd;
	}

	public void setDam_cd(String dam_cd) {
		this.dam_cd = dam_cd;
	}

	public String getObsr_de() {
		return obsr_de;
	}

	public void setObsr_de(String obsr_de) {
		this.obsr_de = obsr_de;
	}

	public long getElyrs_dqty() {
		return elyrs_dqty;
	}

	public void setElyrs_dqty(long elyrs_dqty) {
		this.elyrs_dqty = elyrs_dqty;
	}

	@Override
	public String toString() {
		return "Ms03DqtyDTO [dam_cd=" + dam_cd + ", obsr_de=" + obsr_de + ", elyrs_dqty=" + elyrs_dqty + "]";
	}
}
