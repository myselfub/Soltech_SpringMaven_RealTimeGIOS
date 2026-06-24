package or.kwater.gios.sr.dto;

import java.util.List;
import java.util.Map;

import com.github.rkpunjal.sqlsafe.SQLInjectionSafe;

import or.kwater.gios.web.common.dto.QueryBizDTO;

public class Sr01DTO extends QueryBizDTO {
	private String searchTime;
	private String plant_code;
	private String plant_code_char;
	private Map<String, Object> dataMap;
	private Map<String, Object> dataAddMap;
	private String tab_code;
	private String name;
	private @SQLInjectionSafe String tag;
	private @SQLInjectionSafe List<String> tagList;
	private @SQLInjectionSafe List<String> sqlList;
	private @SQLInjectionSafe List<String> tableList;
	private String table_name;
	private String order;
	private String sql;

	public String getSearchTime() {
		return searchTime;
	}

	public void setSearchTime(String searchTime) {
		this.searchTime = searchTime;
	}

	public String getPlant_code() {
		return plant_code;
	}

	public void setPlant_code(String plant_code) {
		this.plant_code = plant_code;
	}

	public String getPlant_code_char() {
		return plant_code_char;
	}

	public void setPlant_code_char(String plant_code_char) {
		this.plant_code_char = plant_code_char;
	}

	public Map<String, Object> getDataMap() {
		return dataMap;
	}

	public void setDataMap(Map<String, Object> dataMap) {
		this.dataMap = dataMap;
	}

	public Map<String, Object> getDataAddMap() {
		return dataAddMap;
	}

	public void setDataAddMap(Map<String, Object> dataAddMap) {
		this.dataAddMap = dataAddMap;
	}

	public String getTab_code() {
		return tab_code;
	}

	public void setTab_code(String tab_code) {
		this.tab_code = tab_code;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getTag() {
		return tag;
	}

	public void setTag(String tag) {
		this.tag = tag;
	}

	public List<String> getTagList() {
		return tagList;
	}

	public void setTagList(List<String> tagList) {
		this.tagList = tagList;
	}

	public List<String> getSqlList() {
		return sqlList;
	}

	public void setSqlList(List<String> sqlList) {
		this.sqlList = sqlList;
	}

	public List<String> getTableList() {
		return tableList;
	}

	public void setTableList(List<String> tableList) {
		this.tableList = tableList;
	}

	public String getTable_name() {
		return table_name;
	}

	public void setTable_name(String table_name) {
		this.table_name = table_name;
	}

	public String getOrder() {
		return order;
	}

	public void setOrder(String order) {
		this.order = order;
	}

	public String getSql() {
		return sql;
	}

	public void setSql(String sql) {
		this.sql = sql;
	}

	@Override
	public String toString() {
		return "Sr01DTO [searchTime=" + searchTime + ", plant_code=" + plant_code + ", plant_code_char="
				+ plant_code_char + ", dataMap=" + dataMap + ", dataAddMap=" + dataAddMap + ", tab_code=" + tab_code
				+ ", name=" + name + ", tag=" + tag + ", tagList=" + tagList + ", sqlList=" + sqlList + ", tableList="
				+ tableList + ", table_name=" + table_name + ", order=" + order + ", sql=" + sql + "]";
	}
}