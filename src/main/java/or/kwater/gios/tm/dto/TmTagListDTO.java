package or.kwater.gios.tm.dto;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

import or.kwater.gios.web.common.dto.QueryBizDTO;

@JsonIgnoreProperties(ignoreUnknown = true)
public class TmTagListDTO extends QueryBizDTO {
	private String root;
	private String group_name;
	private String tagname;
	private String description;
	private String pen_index;
	private String range_high;
	private String range_low;
	private String unit;
	private String pen_color;
	private String pen_width;
	private String cal_type;
	private String cal_value;
	private String nodename;

	public String getRoot() {
		return root;
	}

	public void setRoot(String root) {
		this.root = root;
	}

	public String getGroup_name() {
		return group_name;
	}

	public void setGroup_name(String group_name) {
		this.group_name = group_name;
	}

	public String getTagname() {
		return tagname;
	}

	public void setTagname(String tagname) {
		this.tagname = tagname;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getPen_index() {
		return pen_index;
	}

	public void setPen_index(String pen_index) {
		this.pen_index = pen_index;
	}

	public String getRange_high() {
		return range_high;
	}

	public void setRange_high(String range_high) {
		this.range_high = range_high;
	}

	public String getRange_low() {
		return range_low;
	}

	public void setRange_low(String range_low) {
		this.range_low = range_low;
	}

	public String getUnit() {
		return unit;
	}

	public void setUnit(String unit) {
		this.unit = unit;
	}

	public String getPen_color() {
		return pen_color;
	}

	public void setPen_color(String pen_color) {
		this.pen_color = pen_color;
	}

	public String getPen_width() {
		return pen_width;
	}

	public void setPen_width(String pen_width) {
		this.pen_width = pen_width;
	}

	public String getCal_type() {
		return cal_type;
	}

	public void setCal_type(String cal_type) {
		this.cal_type = cal_type;
	}

	public String getCal_value() {
		return cal_value;
	}

	public void setCal_value(String cal_value) {
		this.cal_value = cal_value;
	}

	public String getNodename() {
		return nodename;
	}

	public void setNodename(String nodename) {
		this.nodename = nodename;
	}

	@Override
	public String toString() {
		return "TmTagListDTO [root=" + root + ", group_name=" + group_name + ", tagname=" + tagname + ", description="
				+ description + ", pen_index=" + pen_index + ", range_high=" + range_high + ", range_low=" + range_low
				+ ", unit=" + unit + ", pen_color=" + pen_color + ", pen_width=" + pen_width + ", cal_type=" + cal_type
				+ ", cal_value=" + cal_value + ", nodename=" + nodename + "]";
	}
}