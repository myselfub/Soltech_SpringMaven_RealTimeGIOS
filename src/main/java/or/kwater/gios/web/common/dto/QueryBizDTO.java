package or.kwater.gios.web.common.dto;

import java.sql.Date;

public class QueryBizDTO {
	private String schemaName;
	private String schemaName2;
	private String tableName;
	private int rowPerPage;
	private int pagePerPage;
	private int pageNo;
	private String searchFrom;
	private String searchTo;
	private Date searchFromD;
	private Date searchToD;
	private String condition;
	private String keyword;
	private int totalCount;
	private String isLast;

	public String getSchemaName() {
		return schemaName;
	}

	public void setSchemaName(String schemaName) {
		if ("09".equals(schemaName)) {
			this.schemaName = "RGIOS";
		} else if ("04".equals(schemaName)) {
			this.schemaName = "RGIOS_F";
		} else if ("06".equals(schemaName)) {
			this.schemaName = "RGIOS_F";
		} else if ("01".equals(schemaName)) {
			this.schemaName = "RGIOS_F";
		} else if ("99".equals(schemaName)) {
			this.schemaName = "RGIOS";
		} else {
			this.schemaName = schemaName;
		}
	}

	public String getSchemaName2() {
		return schemaName2;
	}

	public void setSchemaName2(String schemaName2) {
		this.schemaName2 = schemaName2;
	}

	public String getTableName() {
		return tableName;
	}

	public void setTableName(String tableName) {
		this.tableName = tableName;
	}

	public int getRowPerPage() {
		return rowPerPage;
	}

	public void setRowPerPage(int rowPerPage) {
		this.rowPerPage = rowPerPage;
	}

	public int getPagePerPage() {
		return pagePerPage;
	}

	public void setPagePerPage(int pagePerPage) {
		this.pagePerPage = pagePerPage;
	}

	public int getPageNo() {
		return pageNo;
	}

	public void setPageNo(int pageNo) {
		this.pageNo = pageNo;
	}

	public String getSearchFrom() {
		return searchFrom;
	}

	public void setSearchFrom(String searchFrom) {
		this.searchFrom = searchFrom;
	}

	public String getSearchTo() {
		return searchTo;
	}

	public void setSearchTo(String searchTo) {
		this.searchTo = searchTo;
	}

	public Date getSearchFromD() {
		return searchFromD;
	}

	public void setSearchFromD(Date searchFromD) {
		this.searchFromD = searchFromD;
	}

	public Date getSearchToD() {
		return searchToD;
	}

	public void setSearchToD(Date searchToD) {
		this.searchToD = searchToD;
	}

	public String getCondition() {
		return condition;
	}

	public void setCondition(String condition) {
		this.condition = condition;
	}

	public String getKeyword() {
		return keyword;
	}

	public void setKeyword(String keyword) {
		this.keyword = keyword;
	}

	public int getTotalCount() {
		return totalCount;
	}

	public void setTotalCount(int totalCount) {
		this.totalCount = totalCount;
	}

	public String getIsLast() {
		return isLast;
	}

	public void setIsLast(String isLast) {
		this.isLast = isLast;
	}

	@Override
	public String toString() {
		return "QueryBizDTO [schemaName=" + schemaName + ", schemaName2=" + schemaName2 + ", tableName=" + tableName
				+ ", rowPerPage=" + rowPerPage + ", pagePerPage=" + pagePerPage + ", pageNo=" + pageNo + ", searchFrom="
				+ searchFrom + ", searchTo=" + searchTo + ", searchFromD=" + searchFromD + ", searchToD=" + searchToD
				+ ", condition=" + condition + ", keyword=" + keyword + ", totalCount=" + totalCount + ", isLast="
				+ isLast + "]";
	}
}