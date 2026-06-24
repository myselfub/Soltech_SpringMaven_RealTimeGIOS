package or.kwater.gios.su.dto;

import or.kwater.gios.web.common.dto.QueryBizDTO;

public class Su00DTO extends QueryBizDTO {
	private String searchClCode;
	private String code_id;
	private String code_nm;

	public String getsearchClCode() {
		return searchClCode;
	}

	public void setsearchClCode(String searchClCode) {
		this.searchClCode = searchClCode;
	}

	public String getCode_id() {
		return code_id;
	}

	public void setCode_id(String code_id) {
		this.code_id = code_id;
	}

	public String getCode_nm() {
		return code_nm;
	}

	public void setCode_nm(String code_nm) {
		this.code_nm = code_nm;
	}

	@Override
	public String toString() {
		return "Su00DTO [searchClCode=" + searchClCode + ", code_id=" + code_id + ", code_nm=" + code_nm + "]";
	}
}