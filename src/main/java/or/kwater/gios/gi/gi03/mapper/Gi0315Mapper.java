package or.kwater.gios.gi.gi03.mapper;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.gi.dto.GridDataDTO;

@Mapper
public interface Gi0315Mapper {
	public List<Map<String, String>> selectGiData031501_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData031502_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData031503_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData031504_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData031505_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData031505_02_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData031506_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData031506_02_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData031506_03_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData031506_04_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData031506_05_01(GridDataDTO gridDataDTO) throws SQLException;
}