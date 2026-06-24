package or.kwater.gios.gr.gr04;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.io.FileUtils;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import egovframework.rte.fdl.property.EgovPropertyService;
import or.kwater.gios.gr.dto.Gr04DTO;
import or.kwater.gios.gr.gr04.service.Gr04Service;
import or.kwater.gios.su.dto.Su03DTO;
import or.kwater.gios.web.utils.CommonUtil;

@Controller
@RequestMapping("/gr")
public class Gr04Controller {
	@Resource(name = "gr04Service")
	private Gr04Service gr04Service;
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/*******************************************************************************
	 * 설비현황 목록 조회
	 * 
	 * @author 노소라
	 * @since 2022-02-04
	 * @serial Gr04DTO
	 * @param searchEquipNo
	 *            : 장비 번호
	 * @param searchSiteGbn
	 *            : 현장분류(대)
	 * @param searchSiteArea
	 *            : 현장분류(중)
	 * @param searchSitePlant
	 *            : 현장분류(소)
	 * @param searchMjcat
	 *            : 장비분류(대)
	 * @param searchSubCat
	 *            : 장비분류(중)
	 * @param searchEquipHost
	 *            : 장비분류(소)
	 * @param searchFromDt
	 *            : 설치기간 시작일
	 * @param searchToDt
	 *            : 설치기간 종료일
	 * @return 설비현황 목록 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr040100", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getGr040100List(@RequestParam("searchEquipNo") String searchEquipNo,
			@RequestParam("searchSiteGbn") String searchSiteGbn, @RequestParam("searchSiteArea") String searchSiteArea,
			@RequestParam("searchSitePlant") String searchSitePlant, @RequestParam("searchMjCat") String searchMjCat,
			@RequestParam("searchSubCat") String searchSubCat, @RequestParam("searchEquipHost") String searchEquipHost,
			@RequestParam("searchFromDate") String searchFromDate, @RequestParam("searchToDate") String searchToDate,
			@RequestParam("searchDtType") String searchDtType, @RequestParam("searchDelYn") String searchDelYn)
			throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Gr04DTO gr04dto = new Gr04DTO();

		gr04dto.setSearchEquipNo(Integer.parseInt(searchEquipNo));
		gr04dto.setSearchSiteGbn(searchSiteGbn);
		gr04dto.setSearchSiteArea(searchSiteArea);
		gr04dto.setSearchSitePlant(searchSitePlant);
		gr04dto.setSearchMjCat(searchMjCat);
		gr04dto.setSearchSubCat(searchSubCat);
		gr04dto.setSearchEquipHost(searchEquipHost);
		gr04dto.setSearchFromDate(searchFromDate);
		gr04dto.setSearchToDate(searchToDate);
		gr04dto.setSearchDtType(searchDtType);
		gr04dto.setSearchDelYn(searchDelYn);
		gr04dto.setSchemaName("09");

		result.put("sulbiList", gr04Service.selectGr040100List(gr04dto));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 엑셀 파일 import 등록
	 * 
	 * @author 노소라
	 * @since 2022-02-07
	 * @serial Gr04DTO
	 * @param :
	 * @return 엑셀 파일 import 등록
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@SuppressWarnings("unused")
	@RequestMapping(value = "/gr040100/import-file", method = RequestMethod.POST)
	@ResponseBody
	public String excelImport(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> importData) throws Exception {
		boolean isFail = false;
		int rows_total;
		Row row = null;
		Gr04DTO gr04dto = new Gr04DTO();
		ObjectMapper mapper = new ObjectMapper();
		gr04dto = mapper.convertValue(importData.get("reportImport"), Gr04DTO.class);
		gr04dto.setSchemaName("09");

		Boolean bServer = Boolean.parseBoolean(gr04dto.getFilePath());
		String sFilePath = propertiesService.getString("grFilePath");
		String sFileName = gr04dto.getFileName();
		String result = "";

		if(!(Boolean) CommonUtil.checkAU(session).get("ok")) {
			return "F";
		}

		//로컬호스트 (개발서버)
		if (bServer) {
			sFilePath = "C:\\upload\\gr\\g0703\\";
		}
		sFileName = sFilePath + sFileName;

		List<Gr04DTO> dataSheet = new ArrayList<Gr04DTO>();

		if (sFileName.split("\\.")[1].trim().indexOf("xlsx") > -1) {
			try (XSSFWorkbook xWorkBook = new XSSFWorkbook(new FileInputStream(new File(sFileName)))) {
				XSSFSheet xSheet = xWorkBook.getSheetAt(0);
				XSSFCell xCell = null;

				for (int i = 1; i < xSheet.getLastRowNum(); i++) {
					Gr04DTO dataSet = new Gr04DTO();
					row = xSheet.getRow(i);

					int f_equip_no = -1;

					xCell = (XSSFCell) row.getCell(0);
					String db_gbn = xCell.getStringCellValue();

					dataSet.setDbGbn(db_gbn);

					if (db_gbn.equalsIgnoreCase("U") || db_gbn.equalsIgnoreCase("D")) {
						xCell = (XSSFCell) row.getCell(1);
						f_equip_no = (int) xCell.getNumericCellValue();
					} else if (db_gbn.equalsIgnoreCase("I")) {
						f_equip_no = (int) gr04Service.selectGr040100Seq(gr04dto);
					}

					if (f_equip_no == -1)
						break;
					if (!db_gbn.equalsIgnoreCase("D") || f_equip_no > 0) {
						dataSet.setF_equip_no(f_equip_no);

						xCell = (XSSFCell) row.getCell(2); // 댐/보/중소규모코드
						String f_site_gbn = xCell.getStringCellValue();
						dataSet.setF_site_gbn(f_site_gbn);

						xCell = (XSSFCell) row.getCell(3); // 댐/보/중소규모코드명
						String f_site_gbn_nm = xCell.getStringCellValue();
						dataSet.setF_site_gbn_name(f_site_gbn_nm);

						xCell = (XSSFCell) row.getCell(4); // 본사코드
						String f_site_area = xCell.getStringCellValue();
						dataSet.setF_site_area(f_site_area);

						xCell = (XSSFCell) row.getCell(5); // 본사코드명
						String f_site_area_name = xCell.getStringCellValue();
						dataSet.setF_site_area_name(f_site_area_name);

						xCell = (XSSFCell) row.getCell(6); // 발전소코드
						String f_site_plant = xCell.getStringCellValue();
						dataSet.setF_site_plant(f_site_plant);

						xCell = (XSSFCell) row.getCell(7); // 발전소코드명
						String f_site_plant_name = xCell.getStringCellValue();
						dataSet.setF_site_plant_name(f_site_plant_name);

						xCell = (XSSFCell) row.getCell(8); // 대분류
						String f_equip_major_category = xCell.getStringCellValue();
						dataSet.setF_equip_major_category(f_equip_major_category);

						xCell = (XSSFCell) row.getCell(9); // 대분류명
						String f_equip_major_category_name = xCell.getStringCellValue();
						dataSet.setF_equip_major_category_name(f_equip_major_category_name);

						xCell = (XSSFCell) row.getCell(10); // 소분류
						String f_equip_sub_category = xCell.getStringCellValue();
						dataSet.setF_equip_sub_category(f_equip_sub_category);

						xCell = (XSSFCell) row.getCell(11); // 소분류명
						String f_equip_sub_category_name = xCell.getStringCellValue();
						dataSet.setF_equip_sub_category_name(f_equip_sub_category_name);

						xCell = (XSSFCell) row.getCell(12); // 호스트명
						String f_equip_host = xCell.getStringCellValue();
						dataSet.setF_equip_host(f_equip_host);

						xCell = (XSSFCell) row.getCell(13); // 제작사
						String f_company = xCell.getStringCellValue();
						dataSet.setF_company(f_company);

						xCell = (XSSFCell) row.getCell(14); // 운영체제
						String f_os = xCell.getStringCellValue();
						dataSet.setF_os(f_os);

						xCell = (XSSFCell) row.getCell(15); // 모델명
						String f_model = xCell.getStringCellValue();
						dataSet.setF_model(f_model);

						xCell = (XSSFCell) row.getCell(16); // os라이센스
						String f_os_license = xCell.getStringCellValue();
						dataSet.setF_os_license(f_os_license);

						xCell = (XSSFCell) row.getCell(17); // 시스템s/n
						String f_system_sn = xCell.getStringCellValue();
						dataSet.setF_system_sn(f_system_sn);

						xCell = (XSSFCell) row.getCell(18); // 수량
						int f_count = (int) xCell.getNumericCellValue();
						dataSet.setF_count(f_count);

						xCell = (XSSFCell) row.getCell(19); // 설치위치
						String f_setup_location = xCell.getStringCellValue();
						dataSet.setF_setup_location(f_setup_location);

						xCell = (XSSFCell) row.getCell(20); // 설치일
						String f_setup_date = xCell.getStringCellValue();
						f_setup_date.replaceAll("-", "/");
						dataSet.setF_setup_date(f_setup_date);

						xCell = (XSSFCell) row.getCell(21); // 변경일
						String f_change_date = xCell.getStringCellValue();
						f_change_date.replaceAll("-", "/");
						dataSet.setF_change_date(f_change_date);

						xCell = (XSSFCell) row.getCell(22); // 기반시설대상
						String f_infrastructure_yn = xCell.getStringCellValue();
						dataSet.setF_infrastructure_yn(f_infrastructure_yn);

						xCell = (XSSFCell) row.getCell(23); // 진단여부
						String f_diagnosisl_yn = xCell.getStringCellValue();
						dataSet.setF_diagnosisl_yn(f_diagnosisl_yn);

						xCell = (XSSFCell) row.getCell(24); // 규격
						String f_standard = xCell.getStringCellValue();
						dataSet.setF_standard(f_standard);

						xCell = (XSSFCell) row.getCell(25); // 설치sw1
						String f_sw_01 = xCell.getStringCellValue();
						dataSet.setF_sw_01(f_sw_01);

						xCell = (XSSFCell) row.getCell(26); // 설치sw2
						String f_sw_02 = xCell.getStringCellValue();
						dataSet.setF_sw_02(f_sw_02);

						xCell = (XSSFCell) row.getCell(27); // 설치sw3
						String f_sw_03 = xCell.getStringCellValue();
						dataSet.setF_sw_03(f_sw_03);

						xCell = (XSSFCell) row.getCell(28); // 설치sw4
						String f_sw_04 = xCell.getStringCellValue();
						dataSet.setF_sw_04(f_sw_04);

						xCell = (XSSFCell) row.getCell(29); // 설치sw5
						String f_sw_05 = xCell.getStringCellValue();
						dataSet.setF_sw_05(f_sw_05);

						xCell = (XSSFCell) row.getCell(30); // 설치sw6
						String f_sw_06 = xCell.getStringCellValue();
						dataSet.setF_sw_06(f_sw_06);

						xCell = (XSSFCell) row.getCell(31); // 삭제여부
						String f_del_yn = xCell.getStringCellValue();
						dataSet.setF_del_yn(f_del_yn);

						xCell = (XSSFCell) row.getCell(32); // IP
						String f_ip = xCell.getStringCellValue();
						dataSet.setF_ip(f_ip);

					} else if (db_gbn.equalsIgnoreCase("D")) {
						dataSet.setF_equip_no(f_equip_no);
					}
					dataSheet.add(i - 1, dataSet);
				}
			} catch (IOException ioe) {
				System.err.println(this.getClass().getName() + " : Excel Exception");
				isFail = true;
			}
		} else {
			File file = new File(sFileName);
			try (FileInputStream inStream = new FileInputStream(file)) {
				POIFSFileSystem fileSystem = new POIFSFileSystem(inStream);

				try (HSSFWorkbook workbook = new HSSFWorkbook(fileSystem)) {
					HSSFSheet sheet = workbook.getSheetAt(0);
					HSSFCell cell = null;

					for (int i = 1; i < sheet.getLastRowNum(); i++) {
						Gr04DTO dataSet = new Gr04DTO();
						row = sheet.getRow(i);
						if (null == row) break;

						int f_equip_no = -1;

						cell = (HSSFCell) row.getCell(0);
						String db_gbn = cell.getStringCellValue();

						dataSet.setDbGbn(db_gbn);

						if (db_gbn.equalsIgnoreCase("U") || db_gbn.equalsIgnoreCase("D")) {
							cell = (HSSFCell) row.getCell(1);
							f_equip_no = (int) cell.getNumericCellValue();
						} else if (db_gbn.equalsIgnoreCase("I")) {
							f_equip_no = (int) gr04Service.selectGr040100Seq(gr04dto);
						}

						if (f_equip_no == -1)
							break;
						if (!db_gbn.equalsIgnoreCase("D") || f_equip_no > 0) {
							dataSet.setF_equip_no(f_equip_no);

							cell = (HSSFCell) row.getCell(2); // 댐/보/중소규모코드
							String f_site_gbn = cell.getStringCellValue();
							dataSet.setF_site_gbn(f_site_gbn);

							cell = (HSSFCell) row.getCell(3); // 댐/보/중소규모코드명
							String f_site_gbn_nm = cell.getStringCellValue();
							dataSet.setF_site_gbn_name(f_site_gbn_nm);

							cell = (HSSFCell) row.getCell(4); // 본사코드
							String f_site_area = cell.getStringCellValue();
							dataSet.setF_site_area(f_site_area);

							cell = (HSSFCell) row.getCell(5); // 본사코드명
							String f_site_area_name = cell.getStringCellValue();
							dataSet.setF_site_area_name(f_site_area_name);

							cell = (HSSFCell) row.getCell(6); // 발전소코드
							String f_site_plant = cell.getStringCellValue();
							dataSet.setF_site_plant(f_site_plant);

							cell = (HSSFCell) row.getCell(7); // 발전소코드명
							String f_site_plant_name = cell.getStringCellValue();
							dataSet.setF_site_plant_name(f_site_plant_name);

							cell = (HSSFCell) row.getCell(8); // 대분류
							String f_equip_major_category = cell.getStringCellValue();
							dataSet.setF_equip_major_category(f_equip_major_category);

							cell = (HSSFCell) row.getCell(9); // 대분류명
							String f_equip_major_category_name = cell.getStringCellValue();
							dataSet.setF_equip_major_category_name(f_equip_major_category_name);

							cell = (HSSFCell) row.getCell(10); // 소분류
							String f_equip_sub_category = cell.getStringCellValue();
							dataSet.setF_equip_sub_category(f_equip_sub_category);

							cell = (HSSFCell) row.getCell(11); // 소분류명
							String f_equip_sub_category_name = cell.getStringCellValue();
							dataSet.setF_equip_sub_category_name(f_equip_sub_category_name);

							cell = (HSSFCell) row.getCell(12); // 호스트명
							String f_equip_host = cell.getStringCellValue();
							dataSet.setF_equip_host(f_equip_host);

							cell = (HSSFCell) row.getCell(13); // 제작사
							String f_company = cell.getStringCellValue();
							dataSet.setF_company(f_company);

							cell = (HSSFCell) row.getCell(14); // 운영체제
							String f_os = cell.getStringCellValue();
							dataSet.setF_os(f_os);

							cell = (HSSFCell) row.getCell(15); // 모델명
							String f_model = cell.getStringCellValue();
							dataSet.setF_model(f_model);

							cell = (HSSFCell) row.getCell(16); // os라이센스
							String f_os_license = cell.getStringCellValue();
							dataSet.setF_os_license(f_os_license);

							cell = (HSSFCell) row.getCell(17); // 시스템s/n
							String f_system_sn = cell.getStringCellValue();
							dataSet.setF_system_sn(f_system_sn);

							cell = (HSSFCell) row.getCell(18); // 수량
							int f_count = (int) cell.getNumericCellValue();
							dataSet.setF_count(f_count);

							cell = (HSSFCell) row.getCell(19); // 설치위치
							String f_setup_location = cell.getStringCellValue();
							dataSet.setF_setup_location(f_setup_location);

							cell = (HSSFCell) row.getCell(20); // 설치일
							String f_setup_date = cell.getStringCellValue();
							f_setup_date.replaceAll("-", "/");
							dataSet.setF_setup_date(f_setup_date);

							cell = (HSSFCell) row.getCell(21); // 변경일
							String f_change_date = cell.getStringCellValue();
							f_change_date.replaceAll("-", "/");
							dataSet.setF_change_date(f_change_date);

							cell = (HSSFCell) row.getCell(22); // 기반시설대상
							String f_infrastructure_yn = cell.getStringCellValue();
							dataSet.setF_infrastructure_yn(f_infrastructure_yn);

							cell = (HSSFCell) row.getCell(23); // 진단여부
							String f_diagnosisl_yn = cell.getStringCellValue();
							dataSet.setF_diagnosisl_yn(f_diagnosisl_yn);

							cell = (HSSFCell) row.getCell(24); // 규격
							String f_standard = cell.getStringCellValue();
							dataSet.setF_standard(f_standard);

							cell = (HSSFCell) row.getCell(25); // 설치sw1
							String f_sw_01 = cell.getStringCellValue();
							dataSet.setF_sw_01(f_sw_01);

							cell = (HSSFCell) row.getCell(26); // 설치sw2
							String f_sw_02 = cell.getStringCellValue();
							dataSet.setF_sw_02(f_sw_02);

							cell = (HSSFCell) row.getCell(27); // 설치sw3
							String f_sw_03 = cell.getStringCellValue();
							dataSet.setF_sw_03(f_sw_03);

							cell = (HSSFCell) row.getCell(28); // 설치sw4
							String f_sw_04 = cell.getStringCellValue();
							dataSet.setF_sw_04(f_sw_04);

							cell = (HSSFCell) row.getCell(29); // 설치sw5
							String f_sw_05 = cell.getStringCellValue();
							dataSet.setF_sw_05(f_sw_05);

							cell = (HSSFCell) row.getCell(30); // 설치sw6
							String f_sw_06 = cell.getStringCellValue();
							dataSet.setF_sw_06(f_sw_06);

							cell = (HSSFCell) row.getCell(31); // 삭제여부
							String f_del_yn = cell.getStringCellValue();
							dataSet.setF_del_yn(f_del_yn);

							cell = (HSSFCell) row.getCell(32); // IP
							String f_ip = cell.getStringCellValue();
							dataSet.setF_ip(f_ip);

						} else if (db_gbn.equalsIgnoreCase("D")) {
							dataSet.setF_equip_no(f_equip_no);
						}
						dataSheet.add(i - 1, dataSet);
					}
				} catch (IOException ioe) {
					System.err.println(this.getClass().getName() + " : Excel Exception");
					isFail = true;
				}
			} catch (IOException ioe) {
				System.err.println(this.getClass().getName() + " : FileStream Exception");
				isFail = true;
			}
		}

		if (isFail) {
			return "F";
		} else {
			// insert sql
			gr04Service.insertExcelData(dataSheet);
			return "S";
		}
	}

	/*******************************************************************************
	 * 설비현황 상세 조회
	 * 
	 * @author 노소라
	 * @since 2022-02-08
	 * @serial Gr04DTO
	 * @param searchEquipNo
	 *            : 조회 설비번호
	 * @return 설비현황 상세 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr040101", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getSulbiDetail(@RequestParam("searchEquipNo") int searchEquipNo)
			throws Exception {
		Map<String, Object> result = new HashMap<>();
		Gr04DTO gr04dto = new Gr04DTO();

		gr04dto.setSearchEquipNo(searchEquipNo);
		gr04dto.setSchemaName("09");
		gr04dto.setFilePath("/upload/gr");

		result.put("sulbiDetail", gr04Service.selectGr040101SulbiDetail(gr04dto));
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 설비현황 수정
	 * 
	 * @author 노소라
	 * @since 2022-02-08
	 * @serial Gr04DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/gr040101", method = RequestMethod.PUT)
	@ResponseBody
	public ResponseEntity<Object> updateSulbi(@RequestBody Map<String, Map<String, Object>> updateData)
			throws Exception {
		Gr04DTO gr04dto = new Gr04DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);

		gr04dto = objMapper.convertValue(updateData.get("sulbiDetail"), Gr04DTO.class);
		gr04dto.setSchemaName("09");

		gr04Service.updateGr040101Sulbi(gr04dto);
		gr04Service.updateGr040101SulbiIp(gr04dto);
		// 장비 호스트 변경
		gr04Service.updateGr040101JangbiHost(gr04dto);

		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
	}

	/*******************************************************************************
	 * 설비현황 삭제
	 * 
	 * @author 노소라
	 * @since 2022-02-08
	 * @serial Gr04DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/gr040101/delete", method = RequestMethod.PUT)
	@ResponseBody
	public ResponseEntity<Object> deleteSulbi(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> deleteData) throws Exception {
		Gr04DTO gr04dto = new Gr04DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);

		gr04dto = objMapper.convertValue(deleteData.get("sulbiDetail"), Gr04DTO.class);
		gr04dto.setSchemaName("09");

		gr04Service.deleteGr040101Sulbi(gr04dto);
		gr04Service.deleteGr040101SulbiIp(gr04dto);
		gr04Service.deleteGr040101Jangbi(gr04dto);

		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
	}

	/*******************************************************************************
	 * 설비현황 복구
	 * 
	 * @author 정기석
	 * @since 2023-11-24
	 * @serial Gr04DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/gr040101/restore", method = RequestMethod.PUT)
	@ResponseBody
	public ResponseEntity<Object> restoreSulbi(@RequestBody Map<String, Map<String, Object>> restoreData)
			throws Exception {
		Gr04DTO gr04dto = new Gr04DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);

		gr04dto = objMapper.convertValue(restoreData.get("sulbiDetail"), Gr04DTO.class);
		gr04dto.setSchemaName("09");

		gr04Service.restoreGr040101Sulbi(gr04dto);
		gr04Service.restoreGr040101SulbiIp(gr04dto);
		gr04Service.restoreGr040101Jangbi(gr04dto);

		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
	}

	/*******************************************************************************
	 * 설비현황 등록
	 * 
	 * @author 노소라
	 * @since 2022-02-09
	 * @serial Gr04DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/gr040101", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> insertSulbi(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> registData) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Gr04DTO gr04dto = new Gr04DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);

		gr04dto = objMapper.convertValue(registData.get("sulbiDetail"), Gr04DTO.class);

		result = CommonUtil.checkAU(session);
		if ((Boolean) result.get("ok")) {
			try {
				int equipNo = (int) gr04Service.selectGr040101EquipNo(gr04dto);
				gr04dto.setF_equip_no(equipNo);
				gr04dto.setSchemaName("09");

				gr04Service.insertGr040101Sulbi(gr04dto);
				gr04Service.insertGr040101SulbiIp(gr04dto);

				return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
			} catch (Exception e) {
				e.printStackTrace();
				result.put("ok", false);
				result.put("msg", "등록에 실패했습니다.");
				return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
			}
		}

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 장비 목록 조회
	 * 
	 * @author 노소라
	 * @since 2022-02-04
	 * @serial Gr04DTO
	 * @param searchEquipNo
	 *            : 장비 번호
	 * @param searchSiteGbn
	 *            : 현장분류(대)
	 * @param searchSiteArea
	 *            : 현장분류(중)
	 * @param searchSitePlant
	 *            : 현장분류(소)
	 * @param searchMjcat
	 *            : 장비분류(대)
	 * @param searchSubCat
	 *            : 장비분류(중)
	 * @param searchHost
	 *            : 장비분류(소)
	 * @return 설비현황 목록 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr040102", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getGr040102List(@RequestParam("searchEquipNo") String searchEquipNo,
			@RequestParam("searchSiteGbn") String searchSiteGbn, @RequestParam("searchSiteArea") String searchSiteArea,
			@RequestParam("searchSitePlant") String searchSitePlant, @RequestParam("searchMjCat") String searchMjCat,
			@RequestParam("searchSubCat") String searchSubCat, @RequestParam("searchEquipHost") String searchEquipHost)
			throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Gr04DTO gr04dto = new Gr04DTO();

		gr04dto.setSearchEquipNo((int) Integer.parseInt(searchEquipNo));
		gr04dto.setSearchSiteGbn(searchSiteGbn);
		gr04dto.setSearchSiteArea(searchSiteArea);
		gr04dto.setSearchSitePlant(searchSitePlant);
		gr04dto.setSearchMjCat(searchMjCat);
		gr04dto.setSearchSubCat(searchSubCat);
		gr04dto.setSearchEquipHost(searchEquipHost);
		gr04dto.setSchemaName("09");

		result.put("jangbiList", gr04Service.selectGr040102JangbiList(gr04dto));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 엑셀 파일 import 등록
	 * 
	 * @author 노소라
	 * @since 2022-02-07
	 * @serial Gr04DTO
	 * @param :
	 * @return 엑셀 파일 import 등록
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@SuppressWarnings("unused")
	@RequestMapping(value = "/gr040101/import-file", method = RequestMethod.POST)
	@ResponseBody
	public String jangbiExcelImport(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> importData) throws Exception {
		boolean isFail = false;
		int rows_total;
		Row row = null;
		Gr04DTO gr04dto = new Gr04DTO();
		ObjectMapper mapper = new ObjectMapper();
		gr04dto = mapper.convertValue(importData.get("reportImport"), Gr04DTO.class);
		gr04dto.setSchemaName("09");

		Boolean bServer = Boolean.parseBoolean(gr04dto.getFilePath());
		String sFilePath = propertiesService.getString("grFilePath");
		String sFileName = gr04dto.getFileName();
		String result = "";

		if(!(Boolean) CommonUtil.checkAU(session).get("ok")) {
			return "F";
		}

		//로컬호스트 (개발서버)
		if (bServer) {
			sFilePath = "C:\\upload\\gr\\g0703\\";
		}
		sFileName = sFilePath + sFileName;

		List<Gr04DTO> dataSheet = new ArrayList<Gr04DTO>();

		if (sFileName.split("\\.")[1].trim().indexOf("xlsx") > -1) {
			try (XSSFWorkbook xWorkBook = new XSSFWorkbook(new FileInputStream(new File(sFileName)))) {
				XSSFSheet xSheet = xWorkBook.getSheetAt(0);
				XSSFCell xCell = null;

				for (int i = 1; i < xSheet.getLastRowNum(); i++) {
					Gr04DTO dataSet = new Gr04DTO();
					row = xSheet.getRow(i);

					int f_equip_no = -1;

					xCell = (XSSFCell) row.getCell(0);
					String db_gbn = xCell.getStringCellValue();

					dataSet.setDbGbn(db_gbn);

					if (db_gbn.equalsIgnoreCase("U") || db_gbn.equalsIgnoreCase("D")) {
						xCell = (XSSFCell) row.getCell(1);
						f_equip_no = (int) xCell.getNumericCellValue();
					} else if (db_gbn.equalsIgnoreCase("I")) {
						f_equip_no = (int) gr04Service.selectGr040100Seq(gr04dto);
					}

					if (f_equip_no == -1)
						break;
					if (!db_gbn.equalsIgnoreCase("D") || f_equip_no > 0) {
						dataSet.setF_equip_no(f_equip_no);

						xCell = (XSSFCell) row.getCell(2); // 댐/보/중소규모코드
						String f_site_gbn = xCell.getStringCellValue();
						dataSet.setF_site_gbn(f_site_gbn);

						xCell = (XSSFCell) row.getCell(3); // 댐/보/중소규모코드명
						String f_site_gbn_name = xCell.getStringCellValue();
						dataSet.setF_site_gbn_name(f_site_gbn_name);

						xCell = (XSSFCell) row.getCell(4); // 본사코드
						String f_site_area = xCell.getStringCellValue();
						dataSet.setF_site_area(f_site_area);

						xCell = (XSSFCell) row.getCell(5); // 본사코드명
						String f_site_area_name = xCell.getStringCellValue();
						dataSet.setF_site_area_name(f_site_area_name);

						xCell = (XSSFCell) row.getCell(6); // 발전소코드
						String f_site_plant = xCell.getStringCellValue();
						dataSet.setF_site_plant(f_site_plant);

						xCell = (XSSFCell) row.getCell(7); // 발전소코드명
						String f_site_plant_name = xCell.getStringCellValue();
						dataSet.setF_site_plant_name(f_site_plant_name);

						xCell = (XSSFCell) row.getCell(8); // 대분류
						String f_equip_major_category = xCell.getStringCellValue();
						dataSet.setF_equip_major_category(f_equip_major_category);

						xCell = (XSSFCell) row.getCell(9); // 대분류명
						String f_equip_major_category_name = xCell.getStringCellValue();
						dataSet.setF_equip_major_category_name(f_equip_major_category_name);

						xCell = (XSSFCell) row.getCell(10); // 소분류
						String f_equip_sub_category = xCell.getStringCellValue();
						dataSet.setF_equip_sub_category(f_equip_sub_category);

						xCell = (XSSFCell) row.getCell(11); // 소분류명
						String f_equip_sub_category_name = xCell.getStringCellValue();
						dataSet.setF_equip_sub_category_name(f_equip_sub_category_name);

						xCell = (XSSFCell) row.getCell(12); // 호스트명
						String f_equip_host = xCell.getStringCellValue();
						dataSet.setF_equip_host(f_equip_host);

						xCell = (XSSFCell) row.getCell(13); // 삭제여부
						String f_del_yn = xCell.getStringCellValue();
						dataSet.setF_del_yn(f_del_yn);

					} else if (db_gbn.equalsIgnoreCase("D")) {
						dataSet.setF_equip_no(f_equip_no);
					}

					dataSheet.add(i - 1, dataSet);
				}
			} catch (IOException ioe) {
				System.err.println(this.getClass().getName() + " : Excel Exception");
				isFail = true;
			}
		} else {
			File file = new File(sFileName);
			try (FileInputStream inStream = new FileInputStream(file)) {
				POIFSFileSystem fileSystem = new POIFSFileSystem(inStream);

				try (HSSFWorkbook workbook = new HSSFWorkbook(fileSystem)) {
					HSSFSheet sheet = workbook.getSheetAt(0);
					HSSFCell cell = null;

					for (int i = 1; i < sheet.getLastRowNum(); i++) {
						Gr04DTO dataSet = new Gr04DTO();
						row = sheet.getRow(i);
						if (null == row) break;

						int f_equip_no = -1;

						cell = (HSSFCell) row.getCell(0);
						String db_gbn = cell.getStringCellValue();

						dataSet.setDbGbn(db_gbn);

						if (db_gbn.equalsIgnoreCase("U") || db_gbn.equalsIgnoreCase("D")) {
							cell = (HSSFCell) row.getCell(1);
							f_equip_no = (int) cell.getNumericCellValue();
						} else if (db_gbn.equalsIgnoreCase("I")) {
							f_equip_no = (int) gr04Service.selectGr040100Seq(gr04dto);
						}

						if (f_equip_no == -1)
							break;
						if (!db_gbn.equalsIgnoreCase("D") || f_equip_no > 0) {
							dataSet.setF_equip_no(f_equip_no);

							cell = (HSSFCell) row.getCell(2); // 댐/보/중소규모코드
							String f_site_gbn = cell.getStringCellValue();
							dataSet.setF_site_gbn(f_site_gbn);

							cell = (HSSFCell) row.getCell(3); // 댐/보/중소규모코드명
							String f_site_gbn_name = cell.getStringCellValue();
							dataSet.setF_site_gbn_name(f_site_gbn_name);

							cell = (HSSFCell) row.getCell(4); // 본사코드
							String f_site_area = cell.getStringCellValue();
							dataSet.setF_site_area(f_site_area);

							cell = (HSSFCell) row.getCell(5); // 본사코드명
							String f_site_area_name = cell.getStringCellValue();
							dataSet.setF_site_area_name(f_site_area_name);

							cell = (HSSFCell) row.getCell(6); // 발전소코드
							String f_site_plant = cell.getStringCellValue();
							dataSet.setF_site_plant(f_site_plant);

							cell = (HSSFCell) row.getCell(7); // 발전소코드명
							String f_site_plant_name = cell.getStringCellValue();
							dataSet.setF_site_plant_name(f_site_plant_name);

							cell = (HSSFCell) row.getCell(8); // 대분류
							String f_equip_major_category = cell.getStringCellValue();
							dataSet.setF_equip_major_category(f_equip_major_category);

							cell = (HSSFCell) row.getCell(9); // 대분류명
							String f_equip_major_category_name = cell.getStringCellValue();
							dataSet.setF_equip_major_category_name(f_equip_major_category_name);

							cell = (HSSFCell) row.getCell(10); // 소분류
							String f_equip_sub_category = cell.getStringCellValue();
							dataSet.setF_equip_sub_category(f_equip_sub_category);

							cell = (HSSFCell) row.getCell(11); // 소분류명
							String f_equip_sub_category_name = cell.getStringCellValue();
							dataSet.setF_equip_sub_category_name(f_equip_sub_category_name);

							cell = (HSSFCell) row.getCell(12); // 호스트명
							String f_equip_host = cell.getStringCellValue();
							dataSet.setF_equip_host(f_equip_host);

							cell = (HSSFCell) row.getCell(13); // 삭제여부
							String f_del_yn = cell.getStringCellValue();
							dataSet.setF_del_yn(f_del_yn);

						} else if (db_gbn.equalsIgnoreCase("D")) {
							dataSet.setF_equip_no(f_equip_no);
						}
						dataSheet.add(i - 1, dataSet);
					}
				} catch (IOException ioe) {
					System.err.println(this.getClass().getName() + " : Excel Exception");
					isFail = true;
				}
			} catch (IOException ioe) {
				System.err.println(this.getClass().getName() + " : FileStream Exception");
				isFail = true;
			}
		}

		if (isFail) {
			return "F";
		} else {
			// insert sql
			gr04Service.insertJangbiExcelData(dataSheet);
			return "S";
		}
	}

	/*******************************************************************************
	 * 동일 장비 조회
	 * 
	 * @author 노소라
	 * @since 2022-02-11
	 * @serial Gr04DTO
	 * @param searchSiteGbn
	 *            : 현장분류(대)
	 * @param searchSiteArea
	 *            : 현장분류(중)
	 * @param searchSitePlant
	 *            : 현장분류(소)
	 * @param searchMjcat
	 *            : 장비분류(대)
	 * @param searchSubCat
	 *            : 장비분류(중)
	 * @param searchHost
	 *            : 장비분류(소)
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/gr040102/hasSameJangbi", method = RequestMethod.GET)
	@ResponseBody
	public String selectHasSameJangbi(@RequestParam("searchSiteGbn") String searchSiteGbn,
			@RequestParam("searchSiteArea") String searchSiteArea,
			@RequestParam("searchSitePlant") String searchSitePlant, @RequestParam("searchMjCat") String searchMjCat,
			@RequestParam("searchSubCat") String searchSubCat, @RequestParam("searchEquipHost") String searchEquipHost)
			throws Exception {
		Gr04DTO gr04dto = new Gr04DTO();
		String result = "";

		gr04dto.setSearchSiteGbn(searchSiteGbn);
		gr04dto.setSearchSiteArea(searchSiteArea);
		gr04dto.setSearchSitePlant(searchSitePlant);
		gr04dto.setSearchMjCat(searchMjCat);
		gr04dto.setSearchSubCat(searchSubCat);
		gr04dto.setSearchEquipHost(searchEquipHost);
		gr04dto.setSchemaName("09");

		int cnt = (int) gr04Service.selectGr040101SameJangbi(gr04dto);

		if (cnt > 0) {
			result = "Y";
		} else {
			result = "N";
		}

		return result;
	}

	/*******************************************************************************
	 * 장비 등록
	 * 
	 * @author 노소라
	 * @since 2022-02-10
	 * @serial Gr04DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/gr040102", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> insertJangbi(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> registData) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Gr04DTO gr04dto = new Gr04DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);

		result = CommonUtil.checkAU(session);
		if ((Boolean) result.get("ok")) {
			gr04dto = objMapper.convertValue(registData.get("jangbiDetail"), Gr04DTO.class);
			gr04dto.setSchemaName("09");
			gr04Service.insertGr040101Jangbi(gr04dto);

			return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
		}

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 장비 host 수정
	 * 
	 * @author 노소라
	 * @since 2022-02-10
	 * @serial Gr04DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/gr040102", method = RequestMethod.PUT)
	@ResponseBody
	public ResponseEntity<Object> updateJangbiHost(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> updateData) throws Exception {
		Gr04DTO gr04dto = new Gr04DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);

		gr04dto = objMapper.convertValue(updateData.get("jangbiDetail"), Gr04DTO.class);
		gr04dto.setSchemaName("09");
		gr04Service.updateGr040101JangbiHost(gr04dto);

		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
	}

	/*******************************************************************************
	 * 장비 삭제
	 * 
	 * @author 노소라
	 * @since 2022-02-11
	 * @serial Gr04DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/gr040102/delete", method = RequestMethod.PUT)
	@ResponseBody
	public ResponseEntity<Object> deleteJangbi(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> updateData) throws Exception {
		Gr04DTO gr04dto = new Gr04DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);

		gr04dto = objMapper.convertValue(updateData.get("jangbiDetail"), Gr04DTO.class);
		gr04dto.setSchemaName("09");
		gr04Service.deleteGr040101Jangbi(gr04dto);

		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
	}

	/*******************************************************************************
	 * 고장/복구 현황 및 점검정비 이력 조회
	 * 
	 * @author 노소라
	 * @since 2022-02-11
	 * @serial Gr04DTO
	 * @param searchEquipNo
	 *            : 장비 번호
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/gr040103", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getGr040103History(@RequestParam("searchEquipNo") String searchEquipNo)
			throws Exception {
		Gr04DTO gr04dto = new Gr04DTO();
		Map<String, Object> result = new HashMap<String, Object>();

		gr04dto.setSearchEquipNo((int) Integer.parseInt(searchEquipNo));
		gr04dto.setSchemaName("09");
		result.put("gojangHistory", gr04Service.selectGr040103GojangHistory(gr04dto));

		gr04dto.setSearchEquipNo((int) Integer.parseInt(searchEquipNo));
		gr04dto.setSchemaName("09");
		result.put("ilboHistory", gr04Service.selectGr040103IlboHistory(gr04dto));

		result.put("faqHistory", new ArrayList<Su03DTO>());

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 동일 장비 조회
	 * 
	 * @author 노소라
	 * @since 2022-02-11
	 * @serial Gr04DTO
	 * @param searchSiteGbn
	 *            : 현장분류(대)
	 * @param searchSiteArea
	 *            : 현장분류(중)
	 * @param searchSitePlant
	 *            : 현장분류(소)
	 * @param searchMjcat
	 *            : 장비분류(대)
	 * @param searchSubCat
	 *            : 장비분류(중)
	 * @param searchEquipHost
	 *            : 장비분류(소)
	 * @param searchDtType
	 *            : 조회기간 타입
	 * @param searchFaultState
	 *            : 고장상태
	 * @param searchWorkCat
	 *            : 작업분류
	 * @param searchFromDate
	 *            : 조회기간 시작일
	 * @param searchToDate
	 *            : 조회기간 종료일
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/gr040200", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getGr040200List(@RequestParam("searchDtType") String searchDtType,
			@RequestParam("searchSiteGbn") String searchSiteGbn, @RequestParam("searchSiteArea") String searchSiteArea,
			@RequestParam("searchSitePlant") String searchSitePlant, @RequestParam("searchMjCat") String searchMjCat,
			@RequestParam("searchSubCat") String searchSubCat, @RequestParam("searchEquipHost") String searchEquipHost,
			@RequestParam("searchFaultState") String searchFaultState,
			@RequestParam("searchWorkCat") String searchWorkCat, @RequestParam("searchFromDate") String searchFromDate,
			@RequestParam("searchToDate") String searchToDate) throws Exception {
		Gr04DTO gr04dto = new Gr04DTO();
		Map<String, Object> result = new HashMap<String, Object>();

		gr04dto.setSearchDtType(searchDtType);
		gr04dto.setSearchSiteGbn(searchSiteGbn);
		gr04dto.setSearchSiteArea(searchSiteArea);
		gr04dto.setSearchSitePlant(searchSitePlant);
		gr04dto.setSearchMjCat(searchMjCat);
		gr04dto.setSearchSubCat(searchSubCat);
		gr04dto.setSearchEquipHost(searchEquipHost);
		gr04dto.setSearchFaultState(searchFaultState);
		gr04dto.setSearchWorkCat(searchWorkCat);
		gr04dto.setSearchFromDate(searchFromDate);
		gr04dto.setSearchToDate(searchToDate);
		gr04dto.setSchemaName("09");

		result.put("gojangList", gr04Service.selectGr040200GojangList(gr04dto));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 엑셀 파일 import 등록(고장현황)
	 * 
	 * @author 노소라
	 * @since 2022-02-11
	 * @serial Gr04DTO
	 * @param :
	 * @return 엑셀 파일 import 등록(고장현황)
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@SuppressWarnings("unused")
	@RequestMapping(value = "/gr040200/import-file", method = RequestMethod.POST)
	@ResponseBody
	public String gojangExcelImport(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> importData) throws Exception {
		boolean isFail = false;
		int rows_total;
		Row row = null;
		Gr04DTO gr04dto = new Gr04DTO();
		ObjectMapper mapper = new ObjectMapper();
		gr04dto = mapper.convertValue(importData.get("reportImport"), Gr04DTO.class);
		gr04dto.setSchemaName("09");

		Boolean bServer = Boolean.parseBoolean(gr04dto.getFilePath());
		String sFilePath = propertiesService.getString("grFilePath");
		String sFileName = gr04dto.getFileName();
		String result = "";

		if(!(Boolean) CommonUtil.checkAU(session).get("ok")) {
			return "F";
		}

		//로컬호스트 (개발서버)
		if (bServer) {
			sFilePath = "C:\\upload\\gr\\g0703\\";
		}
		sFileName = sFilePath + sFileName;

		List<Gr04DTO> dataSheet = new ArrayList<Gr04DTO>();

		if (sFileName.split("\\.")[1].trim().indexOf("xlsx") > -1) {
			try (XSSFWorkbook xWorkBook = new XSSFWorkbook(new FileInputStream(new File(sFileName)));) {
				XSSFSheet xSheet = xWorkBook.getSheetAt(0);
				XSSFCell xCell = null;

				for (int i = 1; i < xSheet.getLastRowNum(); i++) {
					Gr04DTO dataSet = new Gr04DTO();
					row = xSheet.getRow(i);

					int f_equip_no = -1;

					xCell = (XSSFCell) row.getCell(0);
					String db_gbn = xCell.getStringCellValue();

					dataSet.setDbGbn(db_gbn);

					if (db_gbn.equalsIgnoreCase("I") || db_gbn.equalsIgnoreCase("U") || db_gbn.equalsIgnoreCase("D")) {
						xCell = (XSSFCell) row.getCell(1);
						f_equip_no = (int) xCell.getNumericCellValue();
					}

					if (f_equip_no == -1)
						break;
					if (!"0".equals(Integer.toString(f_equip_no))) {
						dataSet.setF_equip_no(f_equip_no);

						xCell = (XSSFCell) row.getCell(2); // 댐/보/중소규모코드
						String f_site_gbn = xCell.getStringCellValue();
						dataSet.setF_site_gbn(f_site_gbn);

						xCell = (XSSFCell) row.getCell(3); // 본사코드
						String f_site_area = xCell.getStringCellValue();
						dataSet.setF_site_area(f_site_area);

						xCell = (XSSFCell) row.getCell(4); // 발전소코드
						String f_site_plant = xCell.getStringCellValue();
						dataSet.setF_site_plant(f_site_plant);

						xCell = (XSSFCell) row.getCell(5); // 대분류
						String f_equip_major_category = xCell.getStringCellValue();
						dataSet.setF_equip_major_category(f_equip_major_category);

						xCell = (XSSFCell) row.getCell(6); // 소분류
						String f_equip_sub_category = xCell.getStringCellValue();
						dataSet.setF_equip_sub_category(f_equip_sub_category);

						xCell = (XSSFCell) row.getCell(7); // 호스트명
						String f_equip_host = xCell.getStringCellValue();
						dataSet.setF_equip_host(f_equip_host);

						xCell = (XSSFCell) row.getCell(8); // SEQ
						int f_seq = (int) xCell.getNumericCellValue();
						dataSet.setF_seq(f_seq);

						xCell = (XSSFCell) row.getCell(9); // 요청자
						String f_requestor = xCell.getStringCellValue();
						dataSet.setF_requestor(f_requestor);

						xCell = (XSSFCell) row.getCell(10); // 요청일
						String f_request_date = xCell.getStringCellValue();
						dataSet.setF_request_date(f_request_date);

						xCell = (XSSFCell) row.getCell(11); // 작업분류
						String f_work_category = xCell.getStringCellValue();
						dataSet.setF_work_category(f_work_category);

						xCell = (XSSFCell) row.getCell(12); // 제목
						String f_subject = xCell.getStringCellValue();
						dataSet.setF_subject(f_subject);

						xCell = (XSSFCell) row.getCell(13); // 고장상태
						String f_fault_state = xCell.getStringCellValue();
						dataSet.setF_fault_state(f_fault_state);

						xCell = (XSSFCell) row.getCell(14); // 고장내용
						String f_fault_contents = xCell.getStringCellValue();
						dataSet.setF_fault_contents(f_fault_contents);

						xCell = (XSSFCell) row.getCell(15); // 작업자
						String f_worker_no = xCell.getStringCellValue();
						dataSet.setF_worker_no(f_worker_no);

						xCell = (XSSFCell) row.getCell(16); // 완료일
						String f_complete_date = xCell.getStringCellValue();
						dataSet.setF_complete_date(f_complete_date);

						xCell = (XSSFCell) row.getCell(17); // 조치결과
						String f_action_result = xCell.getStringCellValue();
						dataSet.setF_action_result(f_action_result);

						xCell = (XSSFCell) row.getCell(18); // 작업사진
						String f_work_photo = xCell.getStringCellValue();
						dataSet.setF_work_photo(f_work_photo);

						xCell = (XSSFCell) row.getCell(19); // 보고서
						String f_report_file = xCell.getStringCellValue();
						dataSet.setF_report_file(f_report_file);

						xCell = (XSSFCell) row.getCell(20); // 예비품번호1
						String f_spare_no_01 = xCell.getStringCellValue();
						dataSet.setF_spare_no_01(f_spare_no_01);

						xCell = (XSSFCell) row.getCell(21); // 예비품번호2
						String f_spare_no_02 = xCell.getStringCellValue();
						dataSet.setF_spare_no_02(f_spare_no_02);

						xCell = (XSSFCell) row.getCell(22); // 예비품번호3
						String f_spare_no_03 = xCell.getStringCellValue();
						dataSet.setF_spare_no_03(f_spare_no_03);

						xCell = (XSSFCell) row.getCell(23); // 예비품번호4
						String f_spare_no_04 = xCell.getStringCellValue();
						dataSet.setF_spare_no_04(f_spare_no_04);

						xCell = (XSSFCell) row.getCell(24); // 예비품번호5
						String f_spare_no_05 = xCell.getStringCellValue();
						dataSet.setF_spare_no_05(f_spare_no_05);

						xCell = (XSSFCell) row.getCell(25); // 예비품번호6
						String f_spare_no_06 = xCell.getStringCellValue();
						dataSet.setF_spare_no_06(f_spare_no_06);

						xCell = (XSSFCell) row.getCell(26); // 예비품번호7
						String f_spare_no_07 = xCell.getStringCellValue();
						dataSet.setF_spare_no_07(f_spare_no_07);

						xCell = (XSSFCell) row.getCell(27); // 예비품번호8
						String f_spare_no_08 = xCell.getStringCellValue();
						dataSet.setF_spare_no_08(f_spare_no_08);

						xCell = (XSSFCell) row.getCell(28); // 예비품번호9
						String f_spare_no_09 = xCell.getStringCellValue();
						dataSet.setF_spare_no_09(f_spare_no_09);

						xCell = (XSSFCell) row.getCell(29); // 예비품번호10
						String f_spare_no_10 = xCell.getStringCellValue();
						dataSet.setF_spare_no_10(f_spare_no_10);

						xCell = (XSSFCell) row.getCell(30); // 삭제여부
						String f_del_yn = xCell.getStringCellValue();
						dataSet.setF_del_yn(f_del_yn);

						xCell = (XSSFCell) row.getCell(31); // 작업사진경로
						String f_work_photo_path = xCell.getStringCellValue();
						dataSet.setF_work_photo_path(f_work_photo_path);

						xCell = (XSSFCell) row.getCell(32); // 보고서경로
						String f_report_file_path = xCell.getStringCellValue();
						dataSet.setF_report_file_path(f_report_file_path);

					}
					dataSheet.add(i - 1, dataSet);
				}
			} catch (IOException e) {
				System.err.println(this.getClass().getName() + " : Excel Exception");
				isFail = true;
			}
		} else {
			File file = new File(sFileName);
			try (FileInputStream inStream = new FileInputStream(file)) {
				POIFSFileSystem fileSystem = new POIFSFileSystem(inStream);

				try (HSSFWorkbook workbook = new HSSFWorkbook(fileSystem)) {
					HSSFSheet sheet = workbook.getSheetAt(0);
					HSSFCell cell = null;

					for (int i = 1; i < sheet.getLastRowNum(); i++) {
						Gr04DTO dataSet = new Gr04DTO();
						row = sheet.getRow(i);
						if (null == row) break;

						int f_equip_no = -1;

						cell = (HSSFCell) row.getCell(0);
						String db_gbn = cell.getStringCellValue();

						dataSet.setDbGbn(db_gbn);

						if (db_gbn.equalsIgnoreCase("I") || db_gbn.equalsIgnoreCase("U")
								|| db_gbn.equalsIgnoreCase("D")) {
							cell = (HSSFCell) row.getCell(1);
							f_equip_no = (int) cell.getNumericCellValue();
						}

						if (f_equip_no == -1)
							break;
						if (!"0".equals(Integer.toString(f_equip_no))) {
							dataSet.setF_equip_no(f_equip_no);

							cell = (HSSFCell) row.getCell(2); // 댐/보/중소규모코드
							String f_site_gbn = cell.getStringCellValue();
							dataSet.setF_site_gbn(f_site_gbn);

							cell = (HSSFCell) row.getCell(3); // 본사코드
							String f_site_area = cell.getStringCellValue();
							dataSet.setF_site_area(f_site_area);

							cell = (HSSFCell) row.getCell(4); // 발전소코드
							String f_site_plant = cell.getStringCellValue();
							dataSet.setF_site_plant(f_site_plant);

							cell = (HSSFCell) row.getCell(5); // 대분류
							String f_equip_major_category = cell.getStringCellValue();
							dataSet.setF_equip_major_category(f_equip_major_category);

							cell = (HSSFCell) row.getCell(6); // 소분류
							String f_equip_sub_category = cell.getStringCellValue();
							dataSet.setF_equip_sub_category(f_equip_sub_category);

							cell = (HSSFCell) row.getCell(7); // 호스트명
							String f_equip_host = cell.getStringCellValue();
							dataSet.setF_equip_host(f_equip_host);

							cell = (HSSFCell) row.getCell(8); // SEQ
							int f_seq = (int) cell.getNumericCellValue();
							dataSet.setF_seq(f_seq);

							cell = (HSSFCell) row.getCell(9); // 요청자
							String f_requestor = cell.getStringCellValue();
							dataSet.setF_requestor(f_requestor);

							cell = (HSSFCell) row.getCell(10); // 요청일
							String f_request_date = cell.getStringCellValue();
							dataSet.setF_request_date(f_request_date);

							cell = (HSSFCell) row.getCell(11); // 작업분류
							String f_work_category = cell.getStringCellValue();
							dataSet.setF_work_category(f_work_category);

							cell = (HSSFCell) row.getCell(12); // 제목
							String f_subject = cell.getStringCellValue();
							dataSet.setF_subject(f_subject);

							cell = (HSSFCell) row.getCell(13); // 고장상태
							String f_fault_state = cell.getStringCellValue();
							dataSet.setF_fault_state(f_fault_state);

							cell = (HSSFCell) row.getCell(14); // 고장내용
							String f_fault_contents = cell.getStringCellValue();
							dataSet.setF_fault_contents(f_fault_contents);

							cell = (HSSFCell) row.getCell(15); // 작업자
							String f_worker_no = cell.getStringCellValue();
							dataSet.setF_worker_no(f_worker_no);

							cell = (HSSFCell) row.getCell(16); // 완료일
							String f_complete_date = cell.getStringCellValue();
							dataSet.setF_complete_date(f_complete_date);

							cell = (HSSFCell) row.getCell(17); // 조치결과
							String f_action_result = cell.getStringCellValue();
							dataSet.setF_action_result(f_action_result);

							cell = (HSSFCell) row.getCell(18); // 작업사진
							String f_work_photo = cell.getStringCellValue();
							dataSet.setF_work_photo(f_work_photo);

							cell = (HSSFCell) row.getCell(19); // 보고서
							String f_report_file = cell.getStringCellValue();
							dataSet.setF_report_file(f_report_file);

							cell = (HSSFCell) row.getCell(20); // 예비품번호1
							String f_spare_no_01 = cell.getStringCellValue();
							dataSet.setF_spare_no_01(f_spare_no_01);

							cell = (HSSFCell) row.getCell(21); // 예비품번호2
							String f_spare_no_02 = cell.getStringCellValue();
							dataSet.setF_spare_no_02(f_spare_no_02);

							cell = (HSSFCell) row.getCell(22); // 예비품번호3
							String f_spare_no_03 = cell.getStringCellValue();
							dataSet.setF_spare_no_03(f_spare_no_03);

							cell = (HSSFCell) row.getCell(23); // 예비품번호4
							String f_spare_no_04 = cell.getStringCellValue();
							dataSet.setF_spare_no_04(f_spare_no_04);

							cell = (HSSFCell) row.getCell(24); // 예비품번호5
							String f_spare_no_05 = cell.getStringCellValue();
							dataSet.setF_spare_no_05(f_spare_no_05);

							cell = (HSSFCell) row.getCell(25); // 예비품번호6
							String f_spare_no_06 = cell.getStringCellValue();
							dataSet.setF_spare_no_06(f_spare_no_06);

							cell = (HSSFCell) row.getCell(26); // 예비품번호7
							String f_spare_no_07 = cell.getStringCellValue();
							dataSet.setF_spare_no_07(f_spare_no_07);

							cell = (HSSFCell) row.getCell(27); // 예비품번호8
							String f_spare_no_08 = cell.getStringCellValue();
							dataSet.setF_spare_no_08(f_spare_no_08);

							cell = (HSSFCell) row.getCell(28); // 예비품번호9
							String f_spare_no_09 = cell.getStringCellValue();
							dataSet.setF_spare_no_09(f_spare_no_09);

							cell = (HSSFCell) row.getCell(29); // 예비품번호10
							String f_spare_no_10 = cell.getStringCellValue();
							dataSet.setF_spare_no_10(f_spare_no_10);

							cell = (HSSFCell) row.getCell(30); // 삭제여부
							String f_del_yn = cell.getStringCellValue();
							dataSet.setF_del_yn(f_del_yn);

							cell = (HSSFCell) row.getCell(31); // 작업사진경로
							String f_work_photo_path = cell.getStringCellValue();
							dataSet.setF_work_photo_path(f_work_photo_path);

							cell = (HSSFCell) row.getCell(32); // 보고서경로
							String f_report_file_path = cell.getStringCellValue();
							dataSet.setF_report_file_path(f_report_file_path);

						}
						dataSheet.add(i - 1, dataSet);
					}
				} catch (IOException ioe) {
					System.err.println(this.getClass().getName() + " : Excel Exception");
					isFail = true;
				}
			} catch (IOException ioe) {
				System.err.println(this.getClass().getName() + " : FileStream Exception");
				isFail = true;
			}
		}

		if (isFail) {
			return "F";
		} else {
			// insert sql
			gr04Service.insertGojangExcelData(dataSheet);
			return "S";
		}
	}

	/*******************************************************************************
	 * 고장 및 조치 현황 등록
	 * 
	 * @author 노소라
	 * @since 2022-02-11
	 * @serial Gr04DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/gr040201", method = RequestMethod.POST)

	@ResponseBody
	public ResponseEntity<Map<String, Object>> insertGr040201Gojang(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> insertData) throws Exception {
		Map<String, Object> au = new HashMap<String, Object>();
		Gr04DTO gr04dto = new Gr04DTO();
		Gr04DTO requestParam = new Gr04DTO();
		Map<String, Object> result = new HashMap<>();

		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);

		au = CommonUtil.checkAU(session);
		if ((Boolean) result.get("ok")) {
			gr04dto = objMapper.convertValue(insertData.get("gojangDetail"), Gr04DTO.class);
			gr04dto.setSchemaName("09");
			requestParam = objMapper.convertValue(insertData.get("gojangDetail"), Gr04DTO.class);
			requestParam.setSchemaName("09");
			result = gr04Service.selectGr040201LastSeq(requestParam);

			if (result == null) {
				gr04dto.setF_equip_no(gr04Service.selectGr040101EquipNo(requestParam));
				gr04dto.setF_seq(1);
			} else {
				if (result.get("F_SEQ") == null) {
					gr04dto.setF_equip_no(gr04Service.selectGr040101EquipNo(requestParam));
					gr04dto.setF_seq(1);
				} else {
					gr04dto.setF_equip_no(((BigDecimal) result.get("F_EQUIP_NO")).intValue());
					gr04dto.setF_seq(((BigDecimal) result.get("F_SEQ")).intValue() + 1);
				}
			}
			gr04Service.insertGr040200Gojang(gr04dto);
			return new ResponseEntity<Map<String, Object>>(au, HttpStatus.CREATED);
		}
		return new ResponseEntity<Map<String, Object>>(au, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 고장 및 조치 현황 수정
	 * 
	 * @author 노소라
	 * @since 2022-02-15
	 * @serial Gr04DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/gr040201", method = RequestMethod.PUT)
	@ResponseBody
	public ResponseEntity<Object> updateGr040201Gojang(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> updateData) throws Exception {
		Gr04DTO gr04dto = new Gr04DTO();

		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);

		gr04dto = objMapper.convertValue(updateData.get("gojangDetail"), Gr04DTO.class);
		gr04dto.setSchemaName("09");

		gr04Service.updateGr040200Gojang(gr04dto);

		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
	}

	/*******************************************************************************
	 * 고장 및 조치 현황 상세 조회
	 * 
	 * @author 노소라
	 * @since 2022-02-14
	 * @serial Gr04DTO
	 * @param searchEquipNo
	 *            : 장비 번호
	 * @param searchSeq
	 *            : 시퀀스 번호
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/gr040201", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> updateGr040201GojangDetail(
			@RequestParam("searchEquipNo") int searchEquipNo, @RequestParam("searchSeq") int searchSeq) throws Exception {
		Map<String, Object> result = new HashMap<>();
		Gr04DTO gr04dto = new Gr04DTO();

		gr04dto.setSearchEquipNo(searchEquipNo);
		gr04dto.setSearchSeq(searchSeq);
		gr04dto.setSchemaName("09");

		result.put("gojangDetail", gr04Service.selectGr040201GojangDetail(gr04dto));
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 예비품 조회
	 * 
	 * @author 노소라
	 * @since 2022-02-15
	 * @serial Gr04DTO
	 * @param searchSiteGbn
	 *            : 현장분류(대)
	 * @param searchSiteArea
	 *            : 현장분류(중)
	 * @param searchSitePlant
	 *            : 현장분류(소)
	 * @param searchMjcat
	 *            : 장비분류(대)
	 * @param searchSubCat
	 *            : 장비분류(중)
	 * @param searchEquipHost
	 *            : 장비분류(소)
	 * @param searchProdCat
	 *            : 제품분류
	 * @param searchModelName
	 *            : 모델명
	 * @param searchSpareName
	 *            : 예비품 번호
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/gr040300", method = RequestMethod.GET)

	@ResponseBody
	public ResponseEntity<Map<String, Object>> selectGr040202YeabiList(
			@RequestParam("searchSiteGbn") String searchSiteGbn, @RequestParam("searchSiteArea") String searchSiteArea,
			@RequestParam("searchSitePlant") String searchSitePlant, @RequestParam("searchMjCat") String searchMjCat,
			@RequestParam("searchSubCat") String searchSubCat, @RequestParam("searchEquipHost") String searchEquipHost,
			@RequestParam("searchProdCat") String searchProdCat,
			@RequestParam("searchModelName") String searchModelName,
			@RequestParam("searchSpareName") String searchSpareName,
			@RequestParam(value = "searchDtType", required = false) String searchDtType,
			@RequestParam(value = "searchFromDate", required = false) String searchFromDate,
			@RequestParam(value = "searchToDate", required = false) String searchToDate,
			@RequestParam(value = "searchFromDate1", required = false) String searchFromDate1,
			@RequestParam(value = "searchToDate1", required = false) String searchToDate1) throws Exception {
		Map<String, Object> result = new HashMap<>();
		Gr04DTO gr04dto = new Gr04DTO();

		gr04dto.setSearchSiteGbn(searchSiteGbn);
		gr04dto.setSearchSiteArea(searchSiteArea);
		gr04dto.setSearchSitePlant(searchSitePlant);
		gr04dto.setSearchMjCat(searchMjCat);
		gr04dto.setSearchSubCat(searchSubCat);
		gr04dto.setSearchEquipHost(searchEquipHost);
		gr04dto.setSearchProdCat(searchProdCat);
		gr04dto.setSearchModelName(searchModelName);
		gr04dto.setSearchDtType(searchDtType);
		gr04dto.setSearchFromDate(searchFromDate);
		gr04dto.setSearchToDate(searchToDate);
		gr04dto.setSearchFromDate1(searchFromDate1);
		gr04dto.setSearchToDate1(searchToDate1);
		gr04dto.setSchemaName("09");

		gr04dto.setSearchSpareName(searchSpareName.isEmpty() ? 0 : Integer.parseInt(searchSpareName));

		result.put("yeabiList", gr04Service.selectGr040300List(gr04dto));

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 엑셀 파일 import 등록(예비품 현황)
	 * 
	 * @author 노소라
	 * @since 2022-02-15
	 * @serial Gr04DTO
	 * @param :
	 * @return 엑셀 파일 import 등록(예비품 현황)
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@SuppressWarnings("unused")
	@RequestMapping(value = "/gr040300/import-file", method = RequestMethod.POST)
	@ResponseBody
	public String yeabiExcelImport(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> importData) throws Exception {
		boolean isFail = false;
		int rows_total;
		Row row = null;
		Gr04DTO gr04dto = new Gr04DTO();
		ObjectMapper mapper = new ObjectMapper();
		gr04dto = mapper.convertValue(importData.get("reportImport"), Gr04DTO.class);
		gr04dto.setSchemaName("09");

		Boolean bServer = Boolean.parseBoolean(gr04dto.getFilePath());
		String sFilePath = propertiesService.getString("grFilePath");
		String sFileName = gr04dto.getFileName();
		String result = "";

		if(!(Boolean) CommonUtil.checkAU(session).get("ok")) {
			return "F";
		}

		//로컬호스트 (개발서버)
		if (bServer) {
			sFilePath = "C:\\upload\\gr\\g0703\\";
		}
		sFileName = sFilePath + sFileName;

		List<Gr04DTO> dataSheet = new ArrayList<Gr04DTO>();

		if (sFileName.split("\\.")[1].trim().indexOf("xlsx") > -1) {
			try (XSSFWorkbook xWorkBook = new XSSFWorkbook(new FileInputStream(new File(sFileName)))) {
				XSSFSheet xSheet = xWorkBook.getSheetAt(0);
				XSSFCell xCell = null;

				for (int i = 1; i < xSheet.getLastRowNum(); i++) {
					Gr04DTO dataSet = new Gr04DTO();
					row = xSheet.getRow(i);

					int f_spare_name = -1;

					xCell = (XSSFCell) row.getCell(0);
					String db_gbn = xCell.getStringCellValue();

					dataSet.setDbGbn(db_gbn);

					if (db_gbn.equalsIgnoreCase("U") || db_gbn.equalsIgnoreCase("D")) {
						xCell = (XSSFCell) row.getCell(1);
						f_spare_name = (int) xCell.getNumericCellValue();
					} else if (db_gbn.equalsIgnoreCase("I")) {
						f_spare_name = 0;
					}

					if (f_spare_name == -1) {
						break;
					} else if (!(db_gbn.equalsIgnoreCase("D")) || f_spare_name != -1) {
						dataSet.setF_spare_name(f_spare_name);

						xCell = (XSSFCell) row.getCell(2); // 댐/보/중소규모코드
						String f_site_gbn = xCell.getStringCellValue();
						dataSet.setF_site_gbn(f_site_gbn);

						xCell = (XSSFCell) row.getCell(3); // 본사코드
						String f_site_area = xCell.getStringCellValue();
						dataSet.setF_site_area(f_site_area);

						xCell = (XSSFCell) row.getCell(4); // 발전소코드
						String f_site_plant = xCell.getStringCellValue();
						dataSet.setF_site_plant(f_site_plant);

						xCell = (XSSFCell) row.getCell(5); // 대분류
						String f_equip_major_category = xCell.getStringCellValue();
						dataSet.setF_equip_major_category(f_equip_major_category);

						xCell = (XSSFCell) row.getCell(6); // 소분류
						String f_equip_sub_category = xCell.getStringCellValue();
						dataSet.setF_equip_sub_category(f_equip_sub_category);

						xCell = (XSSFCell) row.getCell(7); // 호스트명
						String f_equip_host = xCell.getStringCellValue();
						dataSet.setF_equip_host(f_equip_host);

						xCell = (XSSFCell) row.getCell(8);
						String f_product_category = xCell.getStringCellValue();
						dataSet.setF_product_category(f_product_category);

						xCell = (XSSFCell) row.getCell(9);
						String f_model_nm = xCell.getStringCellValue();
						dataSet.setF_model_name(f_model_nm);

						xCell = (XSSFCell) row.getCell(10);
						String f_product_company = xCell.getStringCellValue();
						dataSet.setF_product_company(f_product_company);

						xCell = (XSSFCell) row.getCell(11);
						String f_product_sn = xCell.getStringCellValue();
						dataSet.setF_product_sn(f_product_sn);

						xCell = (XSSFCell) row.getCell(12);
						String f_input_date = xCell.getStringCellValue();
						dataSet.setF_input_date(f_input_date);

						xCell = (XSSFCell) row.getCell(13);
						String f_input_contents = xCell.getStringCellValue();
						dataSet.setF_input_contents(f_input_contents);

						xCell = (XSSFCell) row.getCell(14);
						String f_input_worker = xCell.getStringCellValue();
						dataSet.setF_input_worker(f_input_worker);

						xCell = (XSSFCell) row.getCell(15);
						String f_output_date = xCell.getStringCellValue();
						dataSet.setF_output_date(f_output_date);

						xCell = (XSSFCell) row.getCell(16);
						String f_output_contents = xCell.getStringCellValue();
						dataSet.setF_output_contents(f_output_contents);

						xCell = (XSSFCell) row.getCell(17);
						String f_output_worker = xCell.getStringCellValue();
						dataSet.setF_output_worker(f_output_worker);

						xCell = (XSSFCell) row.getCell(18);
						String f_storage_place = xCell.getStringCellValue();
						dataSet.setF_storage_place(f_storage_place);

						xCell = (XSSFCell) row.getCell(19);
						int f_apply_state_no = (int) xCell.getNumericCellValue();
						dataSet.setF_apply_state_no(Integer.toString(f_apply_state_no));

						xCell = (XSSFCell) row.getCell(20);
						String f_apply_state = xCell.getStringCellValue();
						dataSet.setF_apply_state(f_apply_state);

						xCell = (XSSFCell) row.getCell(21);
						String f_standard = xCell.getStringCellValue();
						dataSet.setF_standard(f_standard);

						xCell = (XSSFCell) row.getCell(22);
						String f_sw_01 = xCell.getStringCellValue();
						dataSet.setF_sw_01(f_sw_01);

						xCell = (XSSFCell) row.getCell(23);
						String f_sw_02 = xCell.getStringCellValue();
						dataSet.setF_sw_02(f_sw_02);

						xCell = (XSSFCell) row.getCell(24);
						String f_sw_03 = xCell.getStringCellValue();
						dataSet.setF_sw_03(f_sw_03);

						xCell = (XSSFCell) row.getCell(25);
						String f_sw_04 = xCell.getStringCellValue();
						dataSet.setF_sw_04(f_sw_04);

						xCell = (XSSFCell) row.getCell(26);
						String f_sw_05 = xCell.getStringCellValue();
						dataSet.setF_sw_05(f_sw_05);

						xCell = (XSSFCell) row.getCell(27);
						String f_sw_06 = xCell.getStringCellValue();
						dataSet.setF_sw_06(f_sw_06);

						xCell = (XSSFCell) row.getCell(28);
						String f_photo_01 = xCell.getStringCellValue();
						dataSet.setF_photo_01(f_photo_01);

						xCell = (XSSFCell) row.getCell(29);
						String f_photo_02 = xCell.getStringCellValue();
						dataSet.setF_photo_02(f_photo_02);

						xCell = (XSSFCell) row.getCell(30);
						String f_photo_03 = xCell.getStringCellValue();
						dataSet.setF_photo_03(f_photo_03);

						xCell = (XSSFCell) row.getCell(31);
						String f_photo_04 = xCell.getStringCellValue();
						dataSet.setF_photo_04(f_photo_04);

						xCell = (XSSFCell) row.getCell(32);
						String f_del_yn = xCell.getStringCellValue();
						dataSet.setF_del_yn(f_del_yn);

						xCell = (XSSFCell) row.getCell(33);
						String f_photo_path_01 = xCell.getStringCellValue();
						dataSet.setF_photo_path_01(f_photo_path_01);

						xCell = (XSSFCell) row.getCell(34);
						String f_photo_path_02 = xCell.getStringCellValue();
						dataSet.setF_photo_path_02(f_photo_path_02);

						xCell = (XSSFCell) row.getCell(35);
						String f_photo_path_03 = xCell.getStringCellValue();
						dataSet.setF_photo_path_03(f_photo_path_03);

						xCell = (XSSFCell) row.getCell(36);
						String f_photo_path_04 = xCell.getStringCellValue();
						dataSet.setF_photo_path_04(f_photo_path_04);
					} else {
						dataSet.setF_spare_name(f_spare_name);
					}
					dataSheet.add(i - 1, dataSet);
				}
			} catch (IOException ioe) {
				System.err.println(this.getClass().getName() + " : Excel Exception");
				isFail = true;
			}
		} else {
			File file = new File(sFileName);
			try (FileInputStream inStream = new FileInputStream(file)) {
				POIFSFileSystem fileSystem = new POIFSFileSystem(inStream);

				try (HSSFWorkbook workbook = new HSSFWorkbook(fileSystem)) {
					HSSFSheet sheet = workbook.getSheetAt(0);
					HSSFCell cell = null;

					for (int i = 1; i < sheet.getLastRowNum(); i++) {
						Gr04DTO dataSet = new Gr04DTO();
						row = sheet.getRow(i);
						if (null == row) break;

 						int f_spare_name = -1;

						cell = (HSSFCell) row.getCell(0);
						String db_gbn = cell.getStringCellValue();

						dataSet.setDbGbn(db_gbn);

						if (db_gbn.equalsIgnoreCase("U") || db_gbn.equalsIgnoreCase("D")) {
							cell = (HSSFCell) row.getCell(1);
							f_spare_name = (int) cell.getNumericCellValue();
						} else if (db_gbn.equalsIgnoreCase("I")) {
							f_spare_name = 0;
						}

						if (f_spare_name == -1) {
							break;
						} else if (!(db_gbn.equalsIgnoreCase("D")) || f_spare_name != -1) {

							dataSet.setF_spare_name(f_spare_name);

							cell = (HSSFCell) row.getCell(2); // 댐/보/중소규모코드
							String f_site_gbn = cell.getStringCellValue();
							dataSet.setF_site_gbn(f_site_gbn);

							cell = (HSSFCell) row.getCell(3); // 본사코드
							String f_site_area = cell.getStringCellValue();
							dataSet.setF_site_area(f_site_area);

							cell = (HSSFCell) row.getCell(4); // 발전소코드
							String f_site_plant = cell.getStringCellValue();
							dataSet.setF_site_plant(f_site_plant);

							cell = (HSSFCell) row.getCell(5); // 대분류
							String f_equip_major_category = cell.getStringCellValue();
							dataSet.setF_equip_major_category(f_equip_major_category);

							cell = (HSSFCell) row.getCell(6); // 소분류
							String f_equip_sub_category = cell.getStringCellValue();
							dataSet.setF_equip_sub_category(f_equip_sub_category);

							cell = (HSSFCell) row.getCell(7); // 호스트명
							String f_equip_host = cell.getStringCellValue();
							dataSet.setF_equip_host(f_equip_host);

							cell = (HSSFCell) row.getCell(8); // 제품분류
							String f_product_category = cell.getStringCellValue();
							dataSet.setF_product_category(f_product_category);

							cell = (HSSFCell) row.getCell(9); // 모델명
							String f_model_nm = cell.getStringCellValue();
							dataSet.setF_model_name(f_model_nm);

							cell = (HSSFCell) row.getCell(10); // 제작사
							String f_product_company = cell.getStringCellValue();
							dataSet.setF_product_company(f_product_company);

							cell = (HSSFCell) row.getCell(11); // 제품 S/N
							String f_product_sn = cell.getStringCellValue();
							dataSet.setF_product_sn(f_product_sn);

							cell = (HSSFCell) row.getCell(12); // 입고일
							if (!"".equals(cell.toString())) {
								String f_input_date = cell.toString().substring(cell.toString().length()-4, cell.toString().length()) + cell.toString().substring(3, 5) + cell.toString().substring(0, 2);
								dataSet.setF_input_date(f_input_date);
							}

							cell = (HSSFCell) row.getCell(13); // 입고사유
							String f_input_contents = cell.getStringCellValue();
							dataSet.setF_input_contents(f_input_contents);

							cell = (HSSFCell) row.getCell(14); // 입고자
							String f_input_worker = cell.getStringCellValue();
							dataSet.setF_input_worker(f_input_worker);

							cell = (HSSFCell) row.getCell(15); // 출고일
							if (!"".equals(cell.toString())) {
								String f_output_date = cell.toString().substring(cell.toString().length()-4, cell.toString().length()) + cell.toString().substring(3, 5) + cell.toString().substring(0, 2);
								dataSet.setF_output_date(f_output_date);
							}

							cell = (HSSFCell) row.getCell(16); // 출고사유
							String f_output_contents = cell.getStringCellValue();
							dataSet.setF_output_contents(f_output_contents);

							cell = (HSSFCell) row.getCell(17); // 출고자
							String f_output_worker = cell.getStringCellValue();
							dataSet.setF_output_worker(f_output_worker);

							cell = (HSSFCell) row.getCell(18); // 보관장소
							String f_storage_place = cell.getStringCellValue();
							dataSet.setF_storage_place(f_storage_place);

							cell = (HSSFCell) row.getCell(19); // 적용상태(장비번호)
							int f_apply_state_no = (int) cell.getNumericCellValue();
							dataSet.setF_apply_state_no(Integer.toString(f_apply_state_no));

							cell = (HSSFCell) row.getCell(20); // 적용상태(상태)
							String f_apply_state = cell.getStringCellValue();
							dataSet.setF_apply_state(f_apply_state);

							cell = (HSSFCell) row.getCell(21); // 규격
							String f_standard = cell.getStringCellValue();
							dataSet.setF_standard(f_standard);

							cell = (HSSFCell) row.getCell(22); // 설치 S/W 1
							String f_sw_01 = cell.getStringCellValue();
							dataSet.setF_sw_01(f_sw_01);

							cell = (HSSFCell) row.getCell(23); // 설치 S/W 2
							String f_sw_02 = cell.getStringCellValue();
							dataSet.setF_sw_02(f_sw_02);

							cell = (HSSFCell) row.getCell(24); // 설치 S/W 3
							String f_sw_03 = cell.getStringCellValue();
							dataSet.setF_sw_03(f_sw_03);

							cell = (HSSFCell) row.getCell(25); // 설치 S/W 4
							String f_sw_04 = cell.getStringCellValue();
							dataSet.setF_sw_04(f_sw_04);

							cell = (HSSFCell) row.getCell(26); // 설치 S/W 5
							String f_sw_05 = cell.getStringCellValue();
							dataSet.setF_sw_05(f_sw_05);

							cell = (HSSFCell) row.getCell(27); // 설치 S/W 6
							String f_sw_06 = cell.getStringCellValue();
							dataSet.setF_sw_06(f_sw_06);

							cell = (HSSFCell) row.getCell(28); // 사진1
							String f_photo_01 = cell.getStringCellValue();
							dataSet.setF_photo_01(f_photo_01);

							cell = (HSSFCell) row.getCell(29); // 사진2
							String f_photo_02 = cell.getStringCellValue();
							dataSet.setF_photo_02(f_photo_02);

							cell = (HSSFCell) row.getCell(30); // 사진3
							String f_photo_03 = cell.getStringCellValue();
							dataSet.setF_photo_03(f_photo_03);

							cell = (HSSFCell) row.getCell(31); // 사진4
							String f_photo_04 = cell.getStringCellValue();
							dataSet.setF_photo_04(f_photo_04);

							cell = (HSSFCell) row.getCell(32); // 삭제여부
							String f_del_yn = cell.getStringCellValue();
							dataSet.setF_del_yn(f_del_yn);

							cell = (HSSFCell) row.getCell(33); // 사진1 경로
							String f_photo_path_01 = cell.getStringCellValue();
							dataSet.setF_photo_path_01(f_photo_path_01);

							cell = (HSSFCell) row.getCell(34); // 사진2 경로
							String f_photo_path_02 = cell.getStringCellValue();
							dataSet.setF_photo_path_02(f_photo_path_02);

							cell = (HSSFCell) row.getCell(35); // 사진3 경로
							String f_photo_path_03 = cell.getStringCellValue();
							dataSet.setF_photo_path_03(f_photo_path_03);

							cell = (HSSFCell) row.getCell(36); // 사진4 경로
							String f_photo_path_04 = cell.getStringCellValue();
							dataSet.setF_photo_path_04(f_photo_path_04);
						} else {
							dataSet.setF_spare_name(f_spare_name);
						}
						dataSheet.add(i - 1, dataSet);
					}
				} catch (IOException ioe) {
					System.err.println(this.getClass().getName() + " : Excel Exception");
					isFail = true;
				}
			} catch (IOException ioe) {
				System.err.println(this.getClass().getName() + " : FileStream Exception");
				isFail = true;
			}
		}

		if (isFail) {
			return "F";
		} else {
			// insert sql
			gr04Service.insertYeabiExcelData(dataSheet);
			return "S";
		}
	}

	/*******************************************************************************
	 * 예비 현황 상세조회
	 * 
	 * @author 노소라
	 * @since 2022-02-16
	 * @serial Gr04DTO
	 * @param :
	 * @return 예비 현황 상세조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr040301", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getYeabiDetail(@RequestParam("searchSpareName") int searchSpareName)
			throws Exception {
		Map<String, Object> result = new HashMap<>();
		Gr04DTO gr04dto = new Gr04DTO();

		gr04dto.setSearchSpareName(searchSpareName);
		gr04dto.setSchemaName("09");

		result.put("yeabiDetail", gr04Service.selectGr040301YeabiDetail(gr04dto));
		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 예비 호스트 count 조회
	 * 
	 * @author 노소라
	 * @since 2022-02-16
	 * @serial Gr04DTO
	 * @param searchEquipHost
	 *            : 장비분류(소)
	 * @return 예비 호스트 count 조회
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@RequestMapping(value = "/gr040301/hostCnt", method = RequestMethod.GET)
	@ResponseBody
	public String getYeabiHostCnt(@RequestParam("searchEquipHost") String searchEquipHost) throws Exception {
		Gr04DTO gr04dto = new Gr04DTO();
		gr04dto.setSearchEquipHost(searchEquipHost);
		gr04dto.setSchemaName("09");

		int resultCnt = (int) gr04Service.selectGr040301HostCnt(gr04dto);

		return (resultCnt > 0 ? Integer.toString(resultCnt) : "0");
	}

	/*******************************************************************************
	 * 예비품 등록
	 * 
	 * @author 노소라
	 * @since 2022-02-16
	 * @serial Gr04DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/gr040301", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> insertYeabi(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> registData) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		Gr04DTO gr04dto = new Gr04DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);
		gr04dto = objMapper.convertValue(registData.get("yeabiDetail"), Gr04DTO.class);
		gr04dto.setSchemaName("09");

		result = CommonUtil.checkAU(session);
		if ((Boolean) result.get("ok")) {
			gr04Service.insertGr040301Yeabi(gr04dto);
			return new ResponseEntity<Map<String, Object>>(result, HttpStatus.CREATED);
		}

		return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
	}

	/*******************************************************************************
	 * 예비품 수정
	 * 
	 * @author 노소라
	 * @since 2022-02-16
	 * @serial Gr04DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/gr040301", method = RequestMethod.PUT)
	@ResponseBody
	public ResponseEntity<Object> updateYeabi(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> updateData) throws Exception {
		Gr04DTO gr04dto = new Gr04DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);

		gr04dto = objMapper.convertValue(updateData.get("yeabiDetail"), Gr04DTO.class);
		gr04dto.setSchemaName("09");

		gr04Service.updateGr040301Yeabi(gr04dto);

		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
	}

	/*******************************************************************************
	 * 예비품 삭제
	 * 
	 * @author 노소라
	 * @since 2022-02-16
	 * @serial Gr04DTO
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/gr040301/delete", method = RequestMethod.PUT)
	@ResponseBody
	public ResponseEntity<Object> deleteYeabi(HttpSession session,
			@RequestBody Map<String, Map<String, Object>> deleteData) throws Exception {
		Gr04DTO gr04dto = new Gr04DTO();
		ObjectMapper objMapper = new ObjectMapper().configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);

		gr04dto = objMapper.convertValue(deleteData.get("yeabiDetail"), Gr04DTO.class);
		gr04dto.setSchemaName("09");

		gr04Service.deleteGr040301Yeabi(gr04dto);

		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
	}

	/*******************************************************************************
	 * 이미지 미리보기
	 * 
	 * @author 정기석
	 * @since 2022-08-17
	 * @param
	 * @return
	 * @throws Exception
	 * @version 1.0.0
	 * @return
	 * @contents
	 */
	@RequestMapping(value = "/get-image", method = RequestMethod.GET)
	@ResponseBody
	public String showImage(@RequestParam("fileName") String fileName) throws Exception {
		String path = propertiesService.getString("grFilePath");

		if (path == null || path.length() < 1) {
			System.err.println(this.getClass().getName() + " : File Exception");
			throw new IOException("File Path Exception");
		}
		fileName = fileName.replaceAll("\r", "").replaceAll("\n", "").replaceAll("/", "").replace("\\", "")
				.replaceAll("&", "");
		File file = new File(path + fileName);
		if (file == null || !file.exists()) {
			System.err.println(this.getClass().getName() + " : File Exception");
			throw new IOException("File Path Exception");
		}
		try {
			byte[] imgByte = FileUtils.readFileToByteArray(file);
			String imgString = new String(Base64.getEncoder().encode(imgByte), StandardCharsets.UTF_8);
			imgString = "data:image/png;base64," + imgString;
			return imgString;
		} catch (IOException e) {
			System.err.println(this.getClass().getName() + " : File Exception");
			return "";
		}
	}
}