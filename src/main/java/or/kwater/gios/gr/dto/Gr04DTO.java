package or.kwater.gios.gr.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import or.kwater.gios.web.common.dto.QueryBizDTO;

/**
 * GR04 관련 DTO
 * 
 * [관련 테이블] 1. T_GIOS_JANGBI - 장비 2. T_GIOS_SULBI - 설비(기기이력)관리 3.
 * T_GIOS_SULBI_IP - 설비IP 주소 4. T_GIOS_GOJANG - 고장이력 5. T_GIOS_ILBO - 일보 6.
 * T_GIOS_WORKER - 근무자 7. T_GIOS_YEABI - 예비품
 * 
 * @author 노소라
 * @version 1.0
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Gr04DTO extends QueryBizDTO {
	// --------------Search--------------
	private Integer searchEquipNo; // 조회장비번호
	private Integer searchSeq; // 조회고장SEQ

	private String searchSiteGbn; // 조회현장분류-(댐/보) 코드
	private String searchSiteArea; // 조회현장분류-(권역) 코드
	private String searchSitePlant; // 조회현장분류-(발전소) 코드
	private String searchMjCat; // 조회장비분류-(대분류) 코드
	private String searchSubCat; // 조회장비분류-(소분류) 코드
	private String searchEquipHost; // 조회장비분류-(호스트명) 코드
	private String searchDtType; // 조회일자타입
	private String searchDelYn; // 조회삭제여부
	private String searchFromDate; // 조회시작일자
	private String searchToDate; // 조회종료일자
	private String searchFromDate1; // 조회시작일자
	private String searchToDate1; // 조회종료일자

	private String dbGbn; // 조회DB구분코드
	private String fileName;
	private String filePath;

	private String searchFaultState; // 조회고장상태
	private String searchWorkCat; // 조회작업분류

	private String searchProdCat; // 조회제품분류
	private String searchModelName; // 조회모델명
	private Integer searchSpareName; // 조회예비품번호

	// --------------Default--------------

	private int f_equip_no; // 장비번호
	private String f_site_gbn; // F_SITE_GUBUN : 현장분류-(댐/보) 코드
	private String f_site_gbn_name; // F_SITE_GUBUN_NM : 현장분류-(댐/보)
	private String f_site_area; // 현장분류-(권역) 코드
	private String f_site_area_name; // 현장분류-(권역)
	private String f_site_plant; // F_SITE_POWER_PLANT : 현장분류-(발전소) 코드
	private String f_site_plant_name; // F_SITE_POWER_PLANT_NM : 현장분류-(발전소)
	private String f_equip_major_category; // 장비분류-(대분류) 코드
	private String f_equip_major_category_name; // 장비분류-(대분류)
	private String f_equip_sub_category; // 장비분류-(소분류) 코드
	private String f_equip_sub_category_name; // 장비분류-(소분류)
	private String f_equip_host; // 장비분류-(호스트명)
	private String f_company; // 제작사
	private String f_os; // 운영체제
	private String f_model; // 모델명
	private String f_os_license; // OS라이센스
	private String f_system_sn; // 시스템 S/N
	private int f_count; // 수량
	private String f_setup_location; // 설치위치
	private String f_setup_date; // 설치일
	private String str_f_setup_date; // 설치일
	private String f_change_date; // 변경일
	private String str_f_change_date; // 변경일
	private String f_infrastructure_yn; // 기반시설대상
	private String f_diagnosisl_yn; // 진단여부
	private String f_standard; // 규격
	private String f_sw_01; // 설치 S/W 1
	private String f_sw_02; // 설치 S/W 2
	private String f_sw_03; // 설치 S/W 3
	private String f_sw_04; // 설치 S/W 4
	private String f_sw_05; // 설치 S/W 5
	private String f_sw_06; // 설치 S/W 6
	private String f_photo_01; // 사진 1
	private String f_photo_02; // 사진 2
	private String f_photo_03; // 사진 3
	private String f_photo_04; // 사진 4
	private String f_photo_path_01; // 사진 1 경로
	private String f_photo_path_02; // 사진 2 경로
	private String f_photo_path_03; // 사진 3 경로
	private String f_photo_path_04; // 사진 4 경로
	private String f_del_yn; // 삭제여부
	private String f_ip; // IP

	private int f_seq; // 고장SEQ
	private String f_requestor; // 요청자
	private String f_subject; // 제목
	private String f_complete_date; // 완료일
	private String f_worker_name; // 작업자 명
	private String f_work_category; // 작업분류
	private String f_fault_state; // 고장상태
	private String f_work_photo; // 작업사진
	private String f_report_file; // 보고서
	private String f_report_file_path; // 보고서 경로
	private String f_work_date; // 작업일
	private String f_work_no; // 작업번호
	private String f_worker_no; // 근무자 번호
	private String str_menu_id; // 고장메뉴ID
	private String f_request_date; // 요청일
	private String f_fault_contents; // 고장내용
	private String f_action_result; // 조치결과
	private String f_work_photo_path; // 작업사진경로
	private String f_spare_no_01; // 예비품번호1
	private String f_spare_no_02; // 예비품번호2
	private String f_spare_no_03; // 예비품번호3
	private String f_spare_no_04; // 예비품번호4
	private String f_spare_no_05; // 예비품번호5
	private String f_spare_no_06; // 예비품번호6
	private String f_spare_no_07; // 예비품번호7
	private String f_spare_no_08; // 예비품번호8
	private String f_spare_no_09; // 예비품번호9
	private String f_spare_no_10; // 예비품번호10

	private int f_spare_name; // F_SPARE_NM : 예비품번호
	private String f_product_category; // 제품분류
	private String f_model_name; // F_MODEL_NM : 모델명
	private String f_input_date; // 입고일
	private String f_output_date; // 출고일
	private String f_input_worker; // 입고자
	private String f_output_worker; // 출고자
	private String f_storage_place; // 보관장소
	private String f_apply_state; // 적용상태(상태)
	private String f_product_company; // 제작사
	private String f_product_sn; // 제품 S/N
	private String f_input_contents; // 입고사유
	private String f_output_contents; // 출고사유
	private String f_apply_state_no; // 적용상태(장비번호)

	private String ischangedimg01; // 이미지1변경구분
	private String ischangedimg02; // 이미지2변경구분
	private String ischangedimg03; // 이미지3변경구분
	private String ischangedimg04; // 이미지4변경구분
	private String ischangedimg; // 이미지변경구분
	private String ischangedreport; // 보고서변경구분

	public Integer getSearchEquipNo() {
		return searchEquipNo;
	}

	public void setSearchEquipNo(Integer searchEquipNo) {
		this.searchEquipNo = searchEquipNo;
	}

	public Integer getSearchSeq() {
		return searchSeq;
	}

	public void setSearchSeq(Integer searchSeq) {
		this.searchSeq = searchSeq;
	}

	public String getSearchSiteGbn() {
		return searchSiteGbn;
	}

	public void setSearchSiteGbn(String searchSiteGbn) {
		this.searchSiteGbn = searchSiteGbn;
	}

	public String getSearchSiteArea() {
		return searchSiteArea;
	}

	public void setSearchSiteArea(String searchSiteArea) {
		this.searchSiteArea = searchSiteArea;
	}

	public String getSearchSitePlant() {
		return searchSitePlant;
	}

	public void setSearchSitePlant(String searchSitePlant) {
		this.searchSitePlant = searchSitePlant;
	}

	public String getSearchMjCat() {
		return searchMjCat;
	}

	public void setSearchMjCat(String searchMjCat) {
		this.searchMjCat = searchMjCat;
	}

	public String getSearchSubCat() {
		return searchSubCat;
	}

	public void setSearchSubCat(String searchSubCat) {
		this.searchSubCat = searchSubCat;
	}

	public String getSearchEquipHost() {
		return searchEquipHost;
	}

	public void setSearchEquipHost(String searchEquipHost) {
		this.searchEquipHost = searchEquipHost;
	}

	public String getSearchDtType() {
		return searchDtType;
	}

	public void setSearchDtType(String searchDtType) {
		this.searchDtType = searchDtType;
	}

	public String getSearchDelYn() {
		return searchDelYn;
	}

	public void setSearchDelYn(String searchDelYn) {
		this.searchDelYn = searchDelYn;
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

	public String getSearchFromDate1() {
		return searchFromDate1;
	}

	public void setSearchFromDate1(String searchFromDate1) {
		this.searchFromDate1 = searchFromDate1;
	}

	public String getSearchToDate1() {
		return searchToDate1;
	}

	public void setSearchToDate1(String searchToDate1) {
		this.searchToDate1 = searchToDate1;
	}

	public String getDbGbn() {
		return dbGbn;
	}

	public void setDbGbn(String dbGbn) {
		this.dbGbn = dbGbn;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public String getSearchFaultState() {
		return searchFaultState;
	}

	public void setSearchFaultState(String searchFaultState) {
		this.searchFaultState = searchFaultState;
	}

	public String getSearchWorkCat() {
		return searchWorkCat;
	}

	public void setSearchWorkCat(String searchWorkCat) {
		this.searchWorkCat = searchWorkCat;
	}

	public String getSearchProdCat() {
		return searchProdCat;
	}

	public void setSearchProdCat(String searchProdCat) {
		this.searchProdCat = searchProdCat;
	}

	public String getSearchModelName() {
		return searchModelName;
	}

	public void setSearchModelName(String searchModelName) {
		this.searchModelName = searchModelName;
	}

	public Integer getSearchSpareName() {
		return searchSpareName;
	}

	public void setSearchSpareName(Integer searchSpareName) {
		this.searchSpareName = searchSpareName;
	}

	public int getF_equip_no() {
		return f_equip_no;
	}

	public void setF_equip_no(int f_equip_no) {
		this.f_equip_no = f_equip_no;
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

	public String getF_company() {
		return f_company;
	}

	public void setF_company(String f_company) {
		this.f_company = f_company;
	}

	public String getF_os() {
		return f_os;
	}

	public void setF_os(String f_os) {
		this.f_os = f_os;
	}

	public String getF_model() {
		return f_model;
	}

	public void setF_model(String f_model) {
		this.f_model = f_model;
	}

	public String getF_os_license() {
		return f_os_license;
	}

	public void setF_os_license(String f_os_license) {
		this.f_os_license = f_os_license;
	}

	public String getF_system_sn() {
		return f_system_sn;
	}

	public void setF_system_sn(String f_system_sn) {
		this.f_system_sn = f_system_sn;
	}

	public int getF_count() {
		return f_count;
	}

	public void setF_count(int f_count) {
		this.f_count = f_count;
	}

	public String getF_setup_location() {
		return f_setup_location;
	}

	public void setF_setup_location(String f_setup_location) {
		this.f_setup_location = f_setup_location;
	}

	public String getF_setup_date() {
		return f_setup_date;
	}

	public void setF_setup_date(String f_setup_date) {
		this.f_setup_date = f_setup_date;
	}

	public String getStr_f_setup_date() {
		return str_f_setup_date;
	}

	public void setStr_f_setup_date(String str_f_setup_date) {
		this.str_f_setup_date = str_f_setup_date;
	}

	public String getF_change_date() {
		return f_change_date;
	}

	public void setF_change_date(String f_change_date) {
		this.f_change_date = f_change_date;
	}

	public String getStr_f_change_date() {
		return str_f_change_date;
	}

	public void setStr_f_change_date(String str_f_change_date) {
		this.str_f_change_date = str_f_change_date;
	}

	public String getF_infrastructure_yn() {
		return f_infrastructure_yn;
	}

	public void setF_infrastructure_yn(String f_infrastructure_yn) {
		this.f_infrastructure_yn = f_infrastructure_yn;
	}

	public String getF_diagnosisl_yn() {
		return f_diagnosisl_yn;
	}

	public void setF_diagnosisl_yn(String f_diagnosisl_yn) {
		this.f_diagnosisl_yn = f_diagnosisl_yn;
	}

	public String getF_standard() {
		return f_standard;
	}

	public void setF_standard(String f_standard) {
		this.f_standard = f_standard;
	}

	public String getF_sw_01() {
		return f_sw_01;
	}

	public void setF_sw_01(String f_sw_01) {
		this.f_sw_01 = f_sw_01;
	}

	public String getF_sw_02() {
		return f_sw_02;
	}

	public void setF_sw_02(String f_sw_02) {
		this.f_sw_02 = f_sw_02;
	}

	public String getF_sw_03() {
		return f_sw_03;
	}

	public void setF_sw_03(String f_sw_03) {
		this.f_sw_03 = f_sw_03;
	}

	public String getF_sw_04() {
		return f_sw_04;
	}

	public void setF_sw_04(String f_sw_04) {
		this.f_sw_04 = f_sw_04;
	}

	public String getF_sw_05() {
		return f_sw_05;
	}

	public void setF_sw_05(String f_sw_05) {
		this.f_sw_05 = f_sw_05;
	}

	public String getF_sw_06() {
		return f_sw_06;
	}

	public void setF_sw_06(String f_sw_06) {
		this.f_sw_06 = f_sw_06;
	}

	public String getF_photo_01() {
		return f_photo_01;
	}

	public void setF_photo_01(String f_photo_01) {
		this.f_photo_01 = f_photo_01;
	}

	public String getF_photo_02() {
		return f_photo_02;
	}

	public void setF_photo_02(String f_photo_02) {
		this.f_photo_02 = f_photo_02;
	}

	public String getF_photo_03() {
		return f_photo_03;
	}

	public void setF_photo_03(String f_photo_03) {
		this.f_photo_03 = f_photo_03;
	}

	public String getF_photo_04() {
		return f_photo_04;
	}

	public void setF_photo_04(String f_photo_04) {
		this.f_photo_04 = f_photo_04;
	}

	public String getF_photo_path_01() {
		return f_photo_path_01;
	}

	public void setF_photo_path_01(String f_photo_path_01) {
		this.f_photo_path_01 = f_photo_path_01;
	}

	public String getF_photo_path_02() {
		return f_photo_path_02;
	}

	public void setF_photo_path_02(String f_photo_path_02) {
		this.f_photo_path_02 = f_photo_path_02;
	}

	public String getF_photo_path_03() {
		return f_photo_path_03;
	}

	public void setF_photo_path_03(String f_photo_path_03) {
		this.f_photo_path_03 = f_photo_path_03;
	}

	public String getF_photo_path_04() {
		return f_photo_path_04;
	}

	public void setF_photo_path_04(String f_photo_path_04) {
		this.f_photo_path_04 = f_photo_path_04;
	}

	public String getF_del_yn() {
		return f_del_yn;
	}

	public void setF_del_yn(String f_del_yn) {
		this.f_del_yn = f_del_yn;
	}

	public String getF_ip() {
		return f_ip;
	}

	public void setF_ip(String f_ip) {
		this.f_ip = f_ip;
	}

	public int getF_seq() {
		return f_seq;
	}

	public void setF_seq(int f_seq) {
		this.f_seq = f_seq;
	}

	public String getF_requestor() {
		return f_requestor;
	}

	public void setF_requestor(String f_requestor) {
		this.f_requestor = f_requestor;
	}

	public String getF_subject() {
		return f_subject;
	}

	public void setF_subject(String f_subject) {
		this.f_subject = f_subject;
	}

	public String getF_complete_date() {
		return f_complete_date;
	}

	public void setF_complete_date(String f_complete_date) {
		this.f_complete_date = f_complete_date;
	}

	public String getF_worker_name() {
		return f_worker_name;
	}

	public void setF_worker_name(String f_worker_name) {
		this.f_worker_name = f_worker_name;
	}

	public String getF_work_category() {
		return f_work_category;
	}

	public void setF_work_category(String f_work_category) {
		this.f_work_category = f_work_category;
	}

	public String getF_fault_state() {
		return f_fault_state;
	}

	public void setF_fault_state(String f_fault_state) {
		this.f_fault_state = f_fault_state;
	}

	public String getF_work_photo() {
		return f_work_photo;
	}

	public void setF_work_photo(String f_work_photo) {
		this.f_work_photo = f_work_photo;
	}

	public String getF_report_file() {
		return f_report_file;
	}

	public void setF_report_file(String f_report_file) {
		this.f_report_file = f_report_file;
	}

	public String getF_report_file_path() {
		return f_report_file_path;
	}

	public void setF_report_file_path(String f_report_file_path) {
		this.f_report_file_path = f_report_file_path;
	}

	public String getF_work_date() {
		return f_work_date;
	}

	public void setF_work_date(String f_work_date) {
		this.f_work_date = f_work_date;
	}

	public String getF_work_no() {
		return f_work_no;
	}

	public void setF_work_no(String f_work_no) {
		this.f_work_no = f_work_no;
	}

	public String getF_worker_no() {
		return f_worker_no;
	}

	public void setF_worker_no(String f_worker_no) {
		this.f_worker_no = f_worker_no;
	}

	public String getStr_menu_id() {
		return str_menu_id;
	}

	public void setStr_menu_id(String str_menu_id) {
		this.str_menu_id = str_menu_id;
	}

	public String getF_request_date() {
		return f_request_date;
	}

	public void setF_request_date(String f_request_date) {
		this.f_request_date = f_request_date;
	}

	public String getF_fault_contents() {
		return f_fault_contents;
	}

	public void setF_fault_contents(String f_fault_contents) {
		this.f_fault_contents = f_fault_contents;
	}

	public String getF_action_result() {
		return f_action_result;
	}

	public void setF_action_result(String f_action_result) {
		this.f_action_result = f_action_result;
	}

	public String getF_work_photo_path() {
		return f_work_photo_path;
	}

	public void setF_work_photo_path(String f_work_photo_path) {
		this.f_work_photo_path = f_work_photo_path;
	}

	public String getF_spare_no_01() {
		return f_spare_no_01;
	}

	public void setF_spare_no_01(String f_spare_no_01) {
		this.f_spare_no_01 = f_spare_no_01;
	}

	public String getF_spare_no_02() {
		return f_spare_no_02;
	}

	public void setF_spare_no_02(String f_spare_no_02) {
		this.f_spare_no_02 = f_spare_no_02;
	}

	public String getF_spare_no_03() {
		return f_spare_no_03;
	}

	public void setF_spare_no_03(String f_spare_no_03) {
		this.f_spare_no_03 = f_spare_no_03;
	}

	public String getF_spare_no_04() {
		return f_spare_no_04;
	}

	public void setF_spare_no_04(String f_spare_no_04) {
		this.f_spare_no_04 = f_spare_no_04;
	}

	public String getF_spare_no_05() {
		return f_spare_no_05;
	}

	public void setF_spare_no_05(String f_spare_no_05) {
		this.f_spare_no_05 = f_spare_no_05;
	}

	public String getF_spare_no_06() {
		return f_spare_no_06;
	}

	public void setF_spare_no_06(String f_spare_no_06) {
		this.f_spare_no_06 = f_spare_no_06;
	}

	public String getF_spare_no_07() {
		return f_spare_no_07;
	}

	public void setF_spare_no_07(String f_spare_no_07) {
		this.f_spare_no_07 = f_spare_no_07;
	}

	public String getF_spare_no_08() {
		return f_spare_no_08;
	}

	public void setF_spare_no_08(String f_spare_no_08) {
		this.f_spare_no_08 = f_spare_no_08;
	}

	public String getF_spare_no_09() {
		return f_spare_no_09;
	}

	public void setF_spare_no_09(String f_spare_no_09) {
		this.f_spare_no_09 = f_spare_no_09;
	}

	public String getF_spare_no_10() {
		return f_spare_no_10;
	}

	public void setF_spare_no_10(String f_spare_no_10) {
		this.f_spare_no_10 = f_spare_no_10;
	}

	public int getF_spare_name() {
		return f_spare_name;
	}

	public void setF_spare_name(int f_spare_name) {
		this.f_spare_name = f_spare_name;
	}

	public String getF_product_category() {
		return f_product_category;
	}

	public void setF_product_category(String f_product_category) {
		this.f_product_category = f_product_category;
	}

	public String getF_model_name() {
		return f_model_name;
	}

	public void setF_model_name(String f_model_name) {
		this.f_model_name = f_model_name;
	}

	public String getF_input_date() {
		return f_input_date;
	}

	public void setF_input_date(String f_input_date) {
		this.f_input_date = f_input_date;
	}

	public String getF_output_date() {
		return f_output_date;
	}

	public void setF_output_date(String f_output_date) {
		this.f_output_date = f_output_date;
	}

	public String getF_input_worker() {
		return f_input_worker;
	}

	public void setF_input_worker(String f_input_worker) {
		this.f_input_worker = f_input_worker;
	}

	public String getF_output_worker() {
		return f_output_worker;
	}

	public void setF_output_worker(String f_output_worker) {
		this.f_output_worker = f_output_worker;
	}

	public String getF_storage_place() {
		return f_storage_place;
	}

	public void setF_storage_place(String f_storage_place) {
		this.f_storage_place = f_storage_place;
	}

	public String getF_apply_state() {
		return f_apply_state;
	}

	public void setF_apply_state(String f_apply_state) {
		this.f_apply_state = f_apply_state;
	}

	public String getF_product_company() {
		return f_product_company;
	}

	public void setF_product_company(String f_product_company) {
		this.f_product_company = f_product_company;
	}

	public String getF_product_sn() {
		return f_product_sn;
	}

	public void setF_product_sn(String f_product_sn) {
		this.f_product_sn = f_product_sn;
	}

	public String getF_input_contents() {
		return f_input_contents;
	}

	public void setF_input_contents(String f_input_contents) {
		this.f_input_contents = f_input_contents;
	}

	public String getF_output_contents() {
		return f_output_contents;
	}

	public void setF_output_contents(String f_output_contents) {
		this.f_output_contents = f_output_contents;
	}

	public String getF_apply_state_no() {
		return f_apply_state_no;
	}

	public void setF_apply_state_no(String f_apply_state_no) {
		this.f_apply_state_no = f_apply_state_no;
	}

	public String getIschangedimg01() {
		return ischangedimg01;
	}

	public void setIschangedimg01(String ischangedimg01) {
		this.ischangedimg01 = ischangedimg01;
	}

	public String getIschangedimg02() {
		return ischangedimg02;
	}

	public void setIschangedimg02(String ischangedimg02) {
		this.ischangedimg02 = ischangedimg02;
	}

	public String getIschangedimg03() {
		return ischangedimg03;
	}

	public void setIschangedimg03(String ischangedimg03) {
		this.ischangedimg03 = ischangedimg03;
	}

	public String getIschangedimg04() {
		return ischangedimg04;
	}

	public void setIschangedimg04(String ischangedimg04) {
		this.ischangedimg04 = ischangedimg04;
	}

	public String getIschangedimg() {
		return ischangedimg;
	}

	public void setIschangedimg(String ischangedimg) {
		this.ischangedimg = ischangedimg;
	}

	public String getIschangedreport() {
		return ischangedreport;
	}

	public void setIschangedreport(String ischangedreport) {
		this.ischangedreport = ischangedreport;
	}

	@Override
	public String toString() {
		return "Gr04DTO [searchEquipNo=" + searchEquipNo + ", searchSeq=" + searchSeq + ", searchSiteGbn="
				+ searchSiteGbn + ", searchSiteArea=" + searchSiteArea + ", searchSitePlant=" + searchSitePlant
				+ ", searchMjCat=" + searchMjCat + ", searchSubCat=" + searchSubCat + ", searchEquipHost="
				+ searchEquipHost + ", searchDtType=" + searchDtType + ", searchDelYn=" + searchDelYn
				+ ", searchFromDate=" + searchFromDate + ", searchToDate=" + searchToDate + ", searchFromDate1="
				+ searchFromDate1 + ", searchToDate1=" + searchToDate1 + ", dbGbn=" + dbGbn + ", fileName=" + fileName
				+ ", filePath=" + filePath + ", searchFaultState=" + searchFaultState + ", searchWorkCat="
				+ searchWorkCat + ", searchProdCat=" + searchProdCat + ", searchModelName=" + searchModelName
				+ ", searchSpareName=" + searchSpareName + ", f_equip_no=" + f_equip_no + ", f_site_gbn=" + f_site_gbn
				+ ", f_site_gbn_name=" + f_site_gbn_name + ", f_site_area=" + f_site_area + ", f_site_area_name="
				+ f_site_area_name + ", f_site_plant=" + f_site_plant + ", f_site_plant_name=" + f_site_plant_name
				+ ", f_equip_major_category=" + f_equip_major_category + ", f_equip_major_category_name="
				+ f_equip_major_category_name + ", f_equip_sub_category=" + f_equip_sub_category
				+ ", f_equip_sub_category_name=" + f_equip_sub_category_name + ", f_equip_host=" + f_equip_host
				+ ", f_company=" + f_company + ", f_os=" + f_os + ", f_model=" + f_model + ", f_os_license="
				+ f_os_license + ", f_system_sn=" + f_system_sn + ", f_count=" + f_count + ", f_setup_location="
				+ f_setup_location + ", f_setup_date=" + f_setup_date + ", str_f_setup_date=" + str_f_setup_date
				+ ", f_change_date=" + f_change_date + ", str_f_change_date=" + str_f_change_date
				+ ", f_infrastructure_yn=" + f_infrastructure_yn + ", f_diagnosisl_yn=" + f_diagnosisl_yn
				+ ", f_standard=" + f_standard + ", f_sw_01=" + f_sw_01 + ", f_sw_02=" + f_sw_02 + ", f_sw_03="
				+ f_sw_03 + ", f_sw_04=" + f_sw_04 + ", f_sw_05=" + f_sw_05 + ", f_sw_06=" + f_sw_06 + ", f_photo_01="
				+ f_photo_01 + ", f_photo_02=" + f_photo_02 + ", f_photo_03=" + f_photo_03 + ", f_photo_04="
				+ f_photo_04 + ", f_photo_path_01=" + f_photo_path_01 + ", f_photo_path_02=" + f_photo_path_02
				+ ", f_photo_path_03=" + f_photo_path_03 + ", f_photo_path_04=" + f_photo_path_04 + ", f_del_yn="
				+ f_del_yn + ", f_ip=" + f_ip + ", f_seq=" + f_seq + ", f_requestor=" + f_requestor + ", f_subject="
				+ f_subject + ", f_complete_date=" + f_complete_date + ", f_worker_name=" + f_worker_name
				+ ", f_work_category=" + f_work_category + ", f_fault_state=" + f_fault_state + ", f_work_photo="
				+ f_work_photo + ", f_report_file=" + f_report_file + ", f_report_file_path=" + f_report_file_path
				+ ", f_work_date=" + f_work_date + ", f_work_no=" + f_work_no + ", f_worker_no=" + f_worker_no
				+ ", str_menu_id=" + str_menu_id + ", f_request_date=" + f_request_date + ", f_fault_contents="
				+ f_fault_contents + ", f_action_result=" + f_action_result + ", f_work_photo_path=" + f_work_photo_path
				+ ", f_spare_no_01=" + f_spare_no_01 + ", f_spare_no_02=" + f_spare_no_02 + ", f_spare_no_03="
				+ f_spare_no_03 + ", f_spare_no_04=" + f_spare_no_04 + ", f_spare_no_05=" + f_spare_no_05
				+ ", f_spare_no_06=" + f_spare_no_06 + ", f_spare_no_07=" + f_spare_no_07 + ", f_spare_no_08="
				+ f_spare_no_08 + ", f_spare_no_09=" + f_spare_no_09 + ", f_spare_no_10=" + f_spare_no_10
				+ ", f_spare_name=" + f_spare_name + ", f_product_category=" + f_product_category + ", f_model_name="
				+ f_model_name + ", f_input_date=" + f_input_date + ", f_output_date=" + f_output_date
				+ ", f_input_worker=" + f_input_worker + ", f_output_worker=" + f_output_worker + ", f_storage_place="
				+ f_storage_place + ", f_apply_state=" + f_apply_state + ", f_product_company=" + f_product_company
				+ ", f_product_sn=" + f_product_sn + ", f_input_contents=" + f_input_contents + ", f_output_contents="
				+ f_output_contents + ", f_apply_state_no=" + f_apply_state_no + ", ischangedimg01=" + ischangedimg01
				+ ", ischangedimg02=" + ischangedimg02 + ", ischangedimg03=" + ischangedimg03 + ", ischangedimg04="
				+ ischangedimg04 + ", ischangedimg=" + ischangedimg + ", ischangedreport=" + ischangedreport + "]";
	}
}