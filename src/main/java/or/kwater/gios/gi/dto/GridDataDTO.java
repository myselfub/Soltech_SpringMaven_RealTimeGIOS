package or.kwater.gios.gi.dto;

import or.kwater.gios.web.common.dto.QueryBizDTO;

public class GridDataDTO extends QueryBizDTO {
	private String searchDate;
	private String prefix;
	private String gbn_code;
	private String plant_code;
	private String menu_code;
	private String table_code;

	public String getSearchDate() {
		return searchDate;
	}

	public void setSearchDate(String searchDate) {
		this.searchDate = searchDate;
	}

	public String getPrefix() {
		return prefix;
	}

	public void setPrefix(String prefix) {
		this.prefix = prefix;
	}

	public String getGbn_code() {
		return gbn_code;
	}

	public void setGbn_code(String gbn_code) {
		this.gbn_code = gbn_code;
	}

	public String getPlant_code() {
		return plant_code;
	}

	public void setPlant_code(String plant_code) {
		this.plant_code = plant_code;
	}

	public String getMenu_code() {
		return menu_code;
	}

	public void setMenu_code(String menu_code) {
		this.menu_code = menu_code;
	}

	public String getTable_code() {
		return table_code;
	}

	public void setTable_code(String table_code) {
		this.table_code = table_code;
	}

	@Override
	public String toString() {
		return "GridDataDTO [searchDate=" + searchDate + ", prefix=" + prefix + ", gbn_code=" + gbn_code
				+ ", plant_code=" + plant_code + ", menu_code=" + menu_code + ", table_code=" + table_code + "]";
	}
}