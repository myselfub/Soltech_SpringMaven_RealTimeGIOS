package or.kwater.gios.gi.dto;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GridCustomDTO {
	/* ----- Common ----- */
	private String gbn_code;
	private String plant_code;
	private String menu_code;
	private String table_code;
	private String column_id;
	private String dsp_name;
	private String col_span;
	private String row_span;
	private String column_srt_y;
	private String column_srt_x;
	private String rowheader_yn;

	/* ----- Column ----- */
	private String gbn_name;
	private String plant_name;
	private String menu_name;

	/* ----- Custom ----- */
	private String usr_id;
	private String custom_no;
	private String custom_name;
	private String column_bundle;
	private String ref_column_id;
	private String gridview2_column_id;
	private String gridview2_dsp_name;
	private String gridview2_col_span;
	private String gridview2_row_span;
	private String gridview2_column_srt_y;
	private String gridview2_column_srt_x;
	private String gridview2_rowheader_yn;

	private int max_column_srt_y;
	private String dsp_names;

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

	public String getColumn_id() {
		return column_id;
	}

	public void setColumn_id(String column_id) {
		this.column_id = column_id;
	}

	public String getDsp_name() {
		return dsp_name;
	}

	public void setDsp_name(String dsp_name) {
		this.dsp_name = dsp_name;
	}

	public String getCol_span() {
		return col_span;
	}

	public void setCol_span(String col_span) {
		this.col_span = col_span;
	}

	public String getRow_span() {
		return row_span;
	}

	public void setRow_span(String row_span) {
		this.row_span = row_span;
	}

	public String getColumn_srt_y() {
		return column_srt_y;
	}

	public void setColumn_srt_y(String column_srt_y) {
		this.column_srt_y = column_srt_y;
	}

	public String getColumn_srt_x() {
		return column_srt_x;
	}

	public void setColumn_srt_x(String column_srt_x) {
		this.column_srt_x = column_srt_x;
	}

	public String getRowheader_yn() {
		return rowheader_yn;
	}

	public void setRowheader_yn(String rowheader_yn) {
		this.rowheader_yn = rowheader_yn;
	}

	public String getGbn_name() {
		return gbn_name;
	}

	public void setGbn_name(String gbn_name) {
		this.gbn_name = gbn_name;
	}

	public String getPlant_name() {
		return plant_name;
	}

	public void setPlant_name(String plant_name) {
		this.plant_name = plant_name;
	}

	public String getMenu_name() {
		return menu_name;
	}

	public void setMenu_name(String menu_name) {
		this.menu_name = menu_name;
	}

	public String getUsr_id() {
		return usr_id;
	}

	public void setUsr_id(String usr_id) {
		this.usr_id = usr_id;
	}

	public String getCustom_no() {
		return custom_no;
	}

	public void setCustom_no(String custom_no) {
		this.custom_no = custom_no;
	}

	public String getCustom_name() {
		return custom_name;
	}

	public void setCustom_name(String custom_name) {
		this.custom_name = custom_name;
	}

	public String getColumn_bundle() {
		return column_bundle;
	}

	public void setColumn_bundle(String column_bundle) {
		this.column_bundle = column_bundle;
	}

	public String getRef_column_id() {
		return ref_column_id;
	}

	public void setRef_column_id(String ref_column_id) {
		this.ref_column_id = ref_column_id;
	}

	public String getGridview2_column_id() {
		return gridview2_column_id;
	}

	public void setGridview2_column_id(String gridview2_column_id) {
		this.gridview2_column_id = gridview2_column_id;
	}

	public String getGridview2_dsp_name() {
		return gridview2_dsp_name;
	}

	public void setGridview2_dsp_name(String gridview2_dsp_name) {
		this.gridview2_dsp_name = gridview2_dsp_name;
	}

	public String getGridview2_col_span() {
		return gridview2_col_span;
	}

	public void setGridview2_col_span(String gridview2_col_span) {
		this.gridview2_col_span = gridview2_col_span;
	}

	public String getGridview2_row_span() {
		return gridview2_row_span;
	}

	public void setGridview2_row_span(String gridview2_row_span) {
		this.gridview2_row_span = gridview2_row_span;
	}

	public String getGridview2_column_srt_y() {
		return gridview2_column_srt_y;
	}

	public void setGridview2_column_srt_y(String gridview2_column_srt_y) {
		this.gridview2_column_srt_y = gridview2_column_srt_y;
	}

	public String getGridview2_column_srt_x() {
		return gridview2_column_srt_x;
	}

	public void setGridview2_column_srt_x(String gridview2_column_srt_x) {
		this.gridview2_column_srt_x = gridview2_column_srt_x;
	}

	public String getGridview2_rowheader_yn() {
		return gridview2_rowheader_yn;
	}

	public void setGridview2_rowheader_yn(String gridview2_rowheader_yn) {
		this.gridview2_rowheader_yn = gridview2_rowheader_yn;
	}

	public int getMax_column_srt_y() {
		return max_column_srt_y;
	}

	public void setMax_column_srt_y(int max_column_srt_y) {
		this.max_column_srt_y = max_column_srt_y;
	}

	public String getDsp_names() {
		return dsp_names;
	}

	public void setDsp_names(String dsp_names) {
		this.dsp_names = dsp_names;
	}

	@Override
	public String toString() {
		return "GridCustomDTO [gbn_code=" + gbn_code + ", plant_code=" + plant_code + ", menu_code=" + menu_code
				+ ", table_code=" + table_code + ", column_id=" + column_id + ", dsp_name=" + dsp_name + ", col_span="
				+ col_span + ", row_span=" + row_span + ", column_srt_y=" + column_srt_y + ", column_srt_x="
				+ column_srt_x + ", rowheader_yn=" + rowheader_yn + ", gbn_name=" + gbn_name + ", plant_name="
				+ plant_name + ", menu_name=" + menu_name + ", usr_id=" + usr_id + ", custom_no=" + custom_no
				+ ", custom_name=" + custom_name + ", column_bundle=" + column_bundle + ", ref_column_id="
				+ ref_column_id + ", gridview2_column_id=" + gridview2_column_id + ", gridview2_dsp_name="
				+ gridview2_dsp_name + ", gridview2_col_span=" + gridview2_col_span + ", gridview2_row_span="
				+ gridview2_row_span + ", gridview2_column_srt_y=" + gridview2_column_srt_y
				+ ", gridview2_column_srt_x=" + gridview2_column_srt_x + ", gridview2_rowheader_yn="
				+ gridview2_rowheader_yn + ", max_column_srt_y=" + max_column_srt_y + ", dsp_names=" + dsp_names + "]";
	}
}