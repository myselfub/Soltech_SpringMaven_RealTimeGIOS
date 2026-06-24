package or.kwater.gios.ms.dto;

import or.kwater.gios.web.common.dto.QueryBizDTO;

public class Ms03RecDTO extends QueryBizDTO {
	/* 연간 계획 수량 */
	private long year_rec_elyrs_plan_stdr_iss_qy;
	/* 계획 수량 */
	private long rec_elyrs_plan_stdr_iss_qy;
	/* 계획 단가 */
	private long rec_upc;
	/* 계획 금액 */
	private long rec_elyrs_plan_amt;
	/* 연간 계획 금액 */
	private long year_rec_elyrs_plan_amt;
	/* 실적 수량 */
	private long rec_co_qy;
	/* 실적 단가 */
	private long rec_delng_upc;
	/* 실적 금액 */
	private long rec_delng_pric;

	public long getYear_rec_elyrs_plan_stdr_iss_qy() {
		return year_rec_elyrs_plan_stdr_iss_qy;
	}

	public void setYear_rec_elyrs_plan_stdr_iss_qy(long year_rec_elyrs_plan_stdr_iss_qy) {
		this.year_rec_elyrs_plan_stdr_iss_qy = year_rec_elyrs_plan_stdr_iss_qy;
	}

	public long getYear_rec_elyrs_plan_amt() {
		return year_rec_elyrs_plan_amt;
	}

	public void setYear_rec_elyrs_plan_amt(long year_rec_elyrs_plan_amt) {
		this.year_rec_elyrs_plan_amt = year_rec_elyrs_plan_amt;
	}

	public long getRec_elyrs_plan_stdr_iss_qy() {
		return rec_elyrs_plan_stdr_iss_qy;
	}

	public void setRec_elyrs_plan_stdr_iss_qy(long rec_elyrs_plan_stdr_iss_qy) {
		this.rec_elyrs_plan_stdr_iss_qy = rec_elyrs_plan_stdr_iss_qy;
	}

	public long getRec_upc() {
		return rec_upc;
	}

	public void setRec_upc(long rec_upc) {
		this.rec_upc = rec_upc;
	}

	public long getRec_elyrs_plan_amt() {
		return rec_elyrs_plan_amt;
	}

	public void setRec_elyrs_plan_amt(long rec_elyrs_plan_amt) {
		this.rec_elyrs_plan_amt = rec_elyrs_plan_amt;
	}

	public long getRec_co_qy() {
		return rec_co_qy;
	}

	public void setRec_co_qy(long rec_co_qy) {
		this.rec_co_qy = rec_co_qy;
	}

	public long getRec_delng_upc() {
		return rec_delng_upc;
	}

	public void setRec_delng_upc(long rec_delng_upc) {
		this.rec_delng_upc = rec_delng_upc;
	}

	public long getRec_delng_pric() {
		return rec_delng_pric;
	}

	public void setRec_delng_pric(long rec_delng_pric) {
		this.rec_delng_pric = rec_delng_pric;
	}

	@Override
	public String toString() {
		return "Ms03RecDTO [year_rec_elyrs_plan_stdr_iss_qy=" + year_rec_elyrs_plan_stdr_iss_qy
				+ ", rec_elyrs_plan_stdr_iss_qy=" + rec_elyrs_plan_stdr_iss_qy + ", rec_upc=" + rec_upc
				+ ", rec_elyrs_plan_amt=" + rec_elyrs_plan_amt + ", year_rec_elyrs_plan_amt=" + year_rec_elyrs_plan_amt
				+ ", rec_co_qy=" + rec_co_qy + ", rec_delng_upc=" + rec_delng_upc + ", rec_delng_pric=" + rec_delng_pric
				+ "]";
	}
}