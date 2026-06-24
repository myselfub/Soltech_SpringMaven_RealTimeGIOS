package or.kwater.gios.gr.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import or.kwater.gios.web.common.dto.QueryBizDTO;

/**
 * GR06 관련 DTO
 * 
 * [관련 테이블]
 * 1. MI_ENERGYMETER
 * 2. T_G20001_K
 * 3. MI_POWERSTATION
 * 4. MI_POWERGENERATOR
 * 5. MI_MODEM
 * 6. LP_EM
 * 
 * @author 노소라
 * @version 1.0
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Gr06DTO extends QueryBizDTO {
	// --------------Search--------------
	private String searchPerspot;
	private String searchGroup;
	private String searchPlant;
	private String searchMethod;
	private String searchRegion;
	private String searchLevel;
	private String searchModel;
	private String searchDivision;
	private String searchFromDate;
	private String searchToDate;
	private String searchMeterId;
	private String searchType;

	// --------------Default--------------
	private String perspot;
	private String group;
	private String plant;
	private String meter;
	private String method;
	private String region;
	private String level;
	private String model;
	private String division;

	private String portno;
	private String telno;
	private String installdate;

	private String meterid;
	private String name;

	private String yyyymmdd;
	private String hh;
	private String ch1_value;
	private String ch2_value;
	private String ch3_value;
	private String ch4_value;
	private String ch5_value;
	private String ch6_value;
	private String forward_value;
	private String reverse_value;
	private String pfactor_value;
	private String flag;

	public String getSearchPerspot() {
		return searchPerspot;
	}

	public void setSearchPerspot(String searchPerspot) {
		this.searchPerspot = searchPerspot;
	}

	public String getSearchGroup() {
		return searchGroup;
	}

	public void setSearchGroup(String searchGroup) {
		this.searchGroup = searchGroup;
	}

	public String getSearchPlant() {
		return searchPlant;
	}

	public void setSearchPlant(String searchPlant) {
		this.searchPlant = searchPlant;
	}

	public String getSearchMethod() {
		return searchMethod;
	}

	public void setSearchMethod(String searchMethod) {
		this.searchMethod = searchMethod;
	}

	public String getSearchRegion() {
		return searchRegion;
	}

	public void setSearchRegion(String searchRegion) {
		this.searchRegion = searchRegion;
	}

	public String getSearchLevel() {
		return searchLevel;
	}

	public void setSearchLevel(String searchLevel) {
		this.searchLevel = searchLevel;
	}

	public String getSearchModel() {
		return searchModel;
	}

	public void setSearchModel(String searchModel) {
		this.searchModel = searchModel;
	}

	public String getSearchDivision() {
		return searchDivision;
	}

	public void setSearchDivision(String searchDivision) {
		this.searchDivision = searchDivision;
	}

	public String getSearchFromDate() {
		return searchFromDate;
	}

	public void setSearchFromDate(String searchFromDate) {
		this.searchFromDate = searchFromDate;
	}

	public String getSearchToDate() {
		return searchToDate;
	}

	public void setSearchToDate(String searchToDate) {
		this.searchToDate = searchToDate;
	}

	public String getSearchMeterId() {
		return searchMeterId;
	}

	public void setSearchMeterId(String searchMeterId) {
		this.searchMeterId = searchMeterId;
	}

	public String getSearchType() {
		return searchType;
	}

	public void setSearchType(String searchType) {
		this.searchType = searchType;
	}

	public String getPerspot() {
		return perspot;
	}

	public void setPerspot(String perspot) {
		this.perspot = perspot;
	}

	public String getGroup() {
		return group;
	}

	public void setGroup(String group) {
		this.group = group;
	}

	public String getPlant() {
		return plant;
	}

	public void setPlant(String plant) {
		this.plant = plant;
	}

	public String getMeter() {
		return meter;
	}

	public void setMeter(String meter) {
		this.meter = meter;
	}

	public String getMethod() {
		return method;
	}

	public void setMethod(String method) {
		this.method = method;
	}

	public String getRegion() {
		return region;
	}

	public void setRegion(String region) {
		this.region = region;
	}

	public String getLevel() {
		return level;
	}

	public void setLevel(String level) {
		this.level = level;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public String getDivision() {
		return division;
	}

	public void setDivision(String division) {
		this.division = division;
	}
	public String getPortno() {
		return portno;
	}

	public void setPortno(String portno) {
		this.portno = portno;
	}

	public String getTelno() {
		return telno;
	}

	public void setTelno(String telno) {
		this.telno = telno;
	}

	public String getInstalldate() {
		return installdate;
	}

	public void setInstalldate(String installdate) {
		this.installdate = installdate;
	}

	public String getMeterid() {
		return meterid;
	}

	public void setMeterid(String meterid) {
		this.meterid = meterid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getYyyymmdd() {
		return yyyymmdd;
	}

	public void setYyyymmdd(String yyyymmdd) {
		this.yyyymmdd = yyyymmdd;
	}

	public String getHh() {
		return hh;
	}

	public void setHh(String hh) {
		this.hh = hh;
	}

	public String getCh1_value() {
		return ch1_value;
	}

	public void setCh1_value(String ch1_value) {
		this.ch1_value = ch1_value;
	}

	public String getCh2_value() {
		return ch2_value;
	}

	public void setCh2_value(String ch2_value) {
		this.ch2_value = ch2_value;
	}

	public String getCh3_value() {
		return ch3_value;
	}

	public void setCh3_value(String ch3_value) {
		this.ch3_value = ch3_value;
	}

	public String getCh4_value() {
		return ch4_value;
	}

	public void setCh4_value(String ch4_value) {
		this.ch4_value = ch4_value;
	}

	public String getCh5_value() {
		return ch5_value;
	}

	public void setCh5_value(String ch5_value) {
		this.ch5_value = ch5_value;
	}

	public String getCh6_value() {
		return ch6_value;
	}

	public void setCh6_value(String ch6_value) {
		this.ch6_value = ch6_value;
	}

	public String getForward_value() {
		return forward_value;
	}

	public void setForward_value(String forward_value) {
		this.forward_value = forward_value;
	}

	public String getReverse_value() {
		return reverse_value;
	}

	public void setReverse_value(String reverse_value) {
		this.reverse_value = reverse_value;
	}

	public String getPfactor_value() {
		return pfactor_value;
	}

	public void setPfactor_value(String pfactor_value) {
		this.pfactor_value = pfactor_value;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	@Override
	public String toString() {
		return "Gr06DTO [searchPerspot=" + searchPerspot + ", searchGroup=" + searchGroup + ", searchPlant="
				+ searchPlant + ", searchMethod=" + searchMethod + ", searchRegion=" + searchRegion + ", searchLevel="
				+ searchLevel + ", searchModel=" + searchModel + ", searchDivision=" + searchDivision
				+ ", searchFromDate=" + searchFromDate + ", searchToDate=" + searchToDate + ", searchMeterId="
				+ searchMeterId + ", searchType=" + searchType + ", perspot=" + perspot + ", group=" + group
				+ ", plant=" + plant + ", meter=" + meter + ", method=" + method + ", region=" + region + ", level="
				+ level + ", model=" + model + ", division=" + division + ", portno=" + portno + ", telno=" + telno
				+ ", installdate=" + installdate + ", meterid=" + meterid + ", name=" + name + ", yyyymmdd=" + yyyymmdd
				+ ", hh=" + hh + ", ch1_value=" + ch1_value + ", ch2_value=" + ch2_value + ", ch3_value=" + ch3_value
				+ ", ch4_value=" + ch4_value + ", ch5_value=" + ch5_value + ", ch6_value=" + ch6_value
				+ ", forward_value=" + forward_value + ", reverse_value=" + reverse_value + ", pfactor_value="
				+ pfactor_value + ", flag=" + flag + "]";
	}
}