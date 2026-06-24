package or.kwater.gios.gi.gi02.mapper;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.gi.dto.GridDataDTO;

@Mapper
public interface Gi0205Mapper {
	public List<Map<String, String>> selectGiData020501_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020501_01_02(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020501_02_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020502_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020502_02_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020502_03_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020502_04_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020502_04_02(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020502_05_01(GridDataDTO gridDataDTO) throws SQLException;

	/** 22.05.19 t_tot_gentime 테이블이 없어서 삭제 => 삭제된 화면일 가능성 */
	// public List<Map<String, String>> selectGiData020502_01_05(GridDataDTO
	// gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020503_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020504_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020505_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020506_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020507_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020507_02_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020507_03_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020516_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020517_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020508_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020509_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020509_02_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020509_03_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020509_03_02(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020509_04_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020509_05_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020509_05_02(GridDataDTO gridDataDTO) throws SQLException;
	
	public List<Map<String, String>> selectGiData020509_06_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020509_06_02(GridDataDTO gridDataDTO) throws SQLException;
	
	public List<Map<String, String>> selectGiData020509_06_03(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020510_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020510_01_02(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020510_02_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020511_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020511_01_02(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020511_01_03(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020511_01_04(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020511_01_05(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020511_01_06(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020511_01_07(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020511_01_08(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020511_01_09(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020511_02_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020511_02_02(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020511_02_03(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020511_02_04(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020511_02_05(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020511_02_06(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020512_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020512_01_02(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020512_01_03(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020512_01_04(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020512_01_05(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020512_01_06(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020512_01_07(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020512_01_08(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020512_01_09(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020512_01_10(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020512_02_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020512_02_02(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020512_02_03(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020512_02_04(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020512_02_05(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020513_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020513_02_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020514_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020514_01_02(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020514_01_03(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020515_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020515_01_02(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData020515_01_03(GridDataDTO gridDataDTO) throws SQLException;
}