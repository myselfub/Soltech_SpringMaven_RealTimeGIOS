package or.kwater.gios.gr.dto;

import or.kwater.gios.web.common.dto.QueryBizDTO;

/**
 * GR 공통 관련 DTO
 * 
 * [관련 테이블]
 * 1. T_GIOS_INSTANCE - GIOS인스턴스
 * 2. T_GIOS_JANGBI	  - GIOS장비
 * 3. T_GIOS_YEABI	  - GIOS예비
 * 4. T_GIOS_SULBI	  - GIOS설비
 * 
 * @author 노소라
 * @version 1.0
 *
 */
public class Gr00DTO extends QueryBizDTO{
	// --------------Input---------------
	private String menuId;							// 조회메뉴ID
	private String instGbn;							// 조회인스턴스구분

	// --------------Output--------------
	private String menu_id;							// 메뉴ID
	private String gbn_code;						// INST_GB : 인스턴스 구분
	private String plant_code_char;					// INST_CD : 인스턴스 코드
	private String plant_name;						// INST_NM : 인스턴스명
	private String big_gbn;							// 대분류
	private String mid_gbn;							// 중분류
	private String sml_gbn;							// 소분류
	private String dsp_yn;							// 메뉴표시여부
	private String del_yn;							// 삭제여부
	private String srt_no;							// SORT_KEY - 정렬KEY

	private String f_site_gbn;						// F_SITE_GUBUN : 현장분류-(댐/보) 코드
	private String f_site_gbn_name;					// F_SITE_GUBUN_NM : 현장분류-(댐/보)
	private String f_site_area;						// 현장분류-(권역) 코드
	private String f_site_area_name;				// 현장분류-(권역)
	private String f_site_plant;					// F_SITE_POWER_PLANT : 현장분류-(발전소) 코드
	private String f_site_plant_name;				// F_SITE_POWER_PLANT_NM : 현장분류-(발전소)
	private String f_equip_major_category;			// 장비분류-(대분류) 코드
	private String f_equip_major_category_name;		// 장비분류-(대분류)
	private String f_equip_sub_category;			// 장비분류-(소분류) 코드
	private String f_equip_sub_category_name;		// 장비분류-(소분류)
	private String f_equip_host;					// 장비분류-(호스트명)

	public String getMenuId() {
		return menuId;
	}

	public void setMenuId(String menuId) {
		this.menuId = menuId;
	}

	public String getInstGbn() {
		return instGbn;
	}

	public void setInstGbn(String instGbn) {
		this.instGbn = instGbn;
	}

	public String getMenu_id() {
		return menu_id;
	}

	public void setMenu_id(String menu_id) {
		this.menu_id = menu_id;
	}

	public String getGbn_code() {
		return gbn_code;
	}

	public void setGbn_code(String gbn_code) {
		this.gbn_code = gbn_code;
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

	public String getBig_gbn() {
		return big_gbn;
	}

	public void setBig_gbn(String big_gbn) {
		this.big_gbn = big_gbn;
	}

	public String getMid_gbn() {
		return mid_gbn;
	}

	public void setMid_gbn(String mid_gbn) {
		this.mid_gbn = mid_gbn;
	}

	public String getSml_gbn() {
		return sml_gbn;
	}

	public void setSml_gbn(String sml_gbn) {
		this.sml_gbn = sml_gbn;
	}

	public String getDsp_yn() {
		return dsp_yn;
	}

	public void setDsp_yn(String dsp_yn) {
		this.dsp_yn = dsp_yn;
	}

	public String getDel_yn() {
		return del_yn;
	}

	public void setDel_yn(String del_yn) {
		this.del_yn = del_yn;
	}

	public String getSrt_no() {
		return srt_no;
	}

	public void setSrt_no(String srt_no) {
		this.srt_no = srt_no;
	}

	public String getF_site_gbn() {
		return f_site_gbn;
	}

	public void setF_site_gbn(String f_site_gbn) {
		this.f_site_gbn = f_site_gbn;
	}

	public String getF_site_gbn_name() {
		return f_site_gbn_name;
	}

	public void setF_site_gbn_name(String f_site_gbn_name) {
		this.f_site_gbn_name = f_site_gbn_name;
	}

	public String getF_site_area() {
		return f_site_area;
	}

	public void setF_site_area(String f_site_area) {
		this.f_site_area = f_site_area;
	}

	public String getF_site_area_name() {
		return f_site_area_name;
	}

	public void setF_site_area_name(String f_site_area_name) {
		this.f_site_area_name = f_site_area_name;
	}

	public String getF_site_plant() {
		return f_site_plant;
	}

	public void setF_site_plant(String f_site_plant) {
		this.f_site_plant = f_site_plant;
	}

	public String getF_site_plant_name() {
		return f_site_plant_name;
	}

	public void setF_site_plant_name(String f_site_plant_name) {
		this.f_site_plant_name = f_site_plant_name;
	}

	public String getF_equip_major_category() {
		return f_equip_major_category;
	}

	public void setF_equip_major_category(String f_equip_major_category) {
		this.f_equip_major_category = f_equip_major_category;
	}

	public String getF_equip_major_category_name() {
		return f_equip_major_category_name;
	}

	public void setF_equip_major_category_name(String f_equip_major_category_name) {
		this.f_equip_major_category_name = f_equip_major_category_name;
	}

	public String getF_equip_sub_category() {
		return f_equip_sub_category;
	}

	public void setF_equip_sub_category(String f_equip_sub_category) {
		this.f_equip_sub_category = f_equip_sub_category;
	}

	public String getF_equip_sub_category_name() {
		return f_equip_sub_category_name;
	}

	public void setF_equip_sub_category_name(String f_equip_sub_category_name) {
		this.f_equip_sub_category_name = f_equip_sub_category_name;
	}

	public String getF_equip_host() {
		return f_equip_host;
	}

	public void setF_equip_host(String f_equip_host) {
		this.f_equip_host = f_equip_host;
	}

	@Override
	public String toString() {
		return "Gr00DTO [menuId=" + menuId + ", instGbn=" + instGbn + ", menu_id=" + menu_id + ", gbn_code=" + gbn_code
				+ ", plant_code_char=" + plant_code_char + ", plant_name=" + plant_name + ", big_gbn=" + big_gbn
				+ ", mid_gbn=" + mid_gbn + ", sml_gbn=" + sml_gbn + ", dsp_yn=" + dsp_yn + ", del_yn=" + del_yn
				+ ", srt_no=" + srt_no + ", f_site_gbn=" + f_site_gbn + ", f_site_gbn_name=" + f_site_gbn_name
				+ ", f_site_area=" + f_site_area + ", f_site_area_name=" + f_site_area_name + ", f_site_plant="
				+ f_site_plant + ", f_site_plant_name=" + f_site_plant_name + ", f_equip_major_category="
				+ f_equip_major_category + ", f_equip_major_category_name=" + f_equip_major_category_name
				+ ", f_equip_sub_category=" + f_equip_sub_category + ", f_equip_sub_category_name="
				+ f_equip_sub_category_name + ", f_equip_host=" + f_equip_host + "]";
	}
}