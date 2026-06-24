package or.kwater.gios.gr.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import or.kwater.gios.web.common.dto.QueryBizDTO;

/**
 * GR02 관련 DTO
 * 
 * [관련 테이블]
 * 1. T_SOFTWARE_INFO - 소프트웨어정보
 * 2. T_GIOS_INSTANCE - GIOS인스턴스
 * 
 * @author 노소라
 * @version 1.0
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Gr02DTO extends QueryBizDTO{
	// --------------Search--------------
	private String searchGbn;			// 조회인스턴스구분
	private String searchPlant;			// 조회인스턴스코드
	private String searchSystem;		// 조회설치시스템
	private String searchName;			// 조회소프트웨어명
	private String searchFromDate;		// 조회시작일자
	private String searchToDate;		// 조회종료일자
	private String searchDateType;		// 조회일자타입

	// --------------Default--------------
	private String sw_id;				// 소프트웨어ID
	private String gbn_code;			// INST_GB : 인스턴스구분
	private String big_gbn;				// 대분류
	private String plant_code_char;		// INST_CD : 인스턴스코드
	private String plant_name;			// INST_NM : 인스턴스명
	private String sw_class;			// 소프트웨어구분
	private String sw_name;				// 소프트웨어명
	private String purchase_date;		// 구입일자
	private String install_date;		// 설치일자
	private String install_system;		// 설치시스템
	private String install_quantity;	// 설치수량
	private String license_type;		// 라이센스키타입
	private String license_key;			// 라이센스키
	private String license_term;		// 라이센스기간
	private String note;				// 비고

	public String getSearchGbn() {
		return searchGbn;
	}

	public void setSearchGbn(String searchGbn) {
		this.searchGbn = searchGbn;
	}

	public String getSearchPlant() {
		return searchPlant;
	}

	public void setSearchPlant(String searchPlant) {
		this.searchPlant = searchPlant;
	}

	public String getSearchSystem() {
		return searchSystem;
	}

	public void setSearchSystem(String searchSystem) {
		this.searchSystem = searchSystem;
	}

	public String getSearchName() {
		return searchName;
	}

	public void setSearchName(String searchName) {
		this.searchName = searchName;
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

	public String getSearchDateType() {
		return searchDateType;
	}

	public void setSearchDateType(String searchDateType) {
		this.searchDateType = searchDateType;
	}

	public String getSw_id() {
		return sw_id;
	}

	public void setSw_id(String sw_id) {
		this.sw_id = sw_id;
	}

	public String getGbn_code() {
		return gbn_code;
	}

	public void setGbn_code(String gbn_code) {
		this.gbn_code = gbn_code;
	}

	public String getBig_gbn() {
		return big_gbn;
	}

	public void setBig_gbn(String big_gbn) {
		this.big_gbn = big_gbn;
	}

	public String getPlant_code_char() {
		return plant_code_char;
	}

	public void setPlant_code_char(String plant_code_char) {
		this.plant_code_char = plant_code_char;
	}

	public String getPlant_name() {
		return plant_name;
	}

	public void setPlant_name(String plant_name) {
		this.plant_name = plant_name;
	}

	public String getSw_class() {
		return sw_class;
	}

	public void setSw_class(String sw_class) {
		this.sw_class = sw_class;
	}

	public String getSw_name() {
		return sw_name;
	}

	public void setSw_name(String sw_name) {
		this.sw_name = sw_name;
	}

	public String getPurchase_date() {
		return purchase_date;
	}

	public void setPurchase_date(String purchase_date) {
		this.purchase_date = purchase_date;
	}

	public String getInstall_date() {
		return install_date;
	}

	public void setInstall_date(String install_date) {
		this.install_date = install_date;
	}

	public String getInstall_system() {
		return install_system;
	}

	public void setInstall_system(String install_system) {
		this.install_system = install_system;
	}

	public String getInstall_quantity() {
		return install_quantity;
	}

	public void setInstall_quantity(String install_quantity) {
		this.install_quantity = install_quantity;
	}

	public String getLicense_type() {
		return license_type;
	}

	public void setLicense_type(String license_type) {
		this.license_type = license_type;
	}

	public String getLicense_key() {
		return license_key;
	}

	public void setLicense_key(String license_key) {
		this.license_key = license_key;
	}

	public String getLicense_term() {
		return license_term;
	}

	public void setLicense_term(String license_term) {
		this.license_term = license_term;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	@Override
	public String toString() {
		return "Gr02DTO [searchGbn=" + searchGbn + ", searchPlant=" + searchPlant + ", searchSystem=" + searchSystem
				+ ", searchName=" + searchName + ", searchFromDate=" + searchFromDate + ", searchToDate=" + searchToDate
				+ ", searchDateType=" + searchDateType + ", sw_id=" + sw_id + ", gbn_code=" + gbn_code + ", big_gbn="
				+ big_gbn + ", plant_code_char=" + plant_code_char + ", plant_name=" + plant_name + ", sw_class="
				+ sw_class + ", sw_name=" + sw_name + ", purchase_date=" + purchase_date + ", install_date="
				+ install_date + ", install_system=" + install_system + ", install_quantity=" + install_quantity
				+ ", license_type=" + license_type + ", license_key=" + license_key + ", license_term=" + license_term
				+ ", note=" + note + "]";
	}
}