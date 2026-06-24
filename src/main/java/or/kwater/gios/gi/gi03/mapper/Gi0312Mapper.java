package or.kwater.gios.gi.gi03.mapper;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.gi.dto.GridDataDTO;

@Mapper
public interface Gi0312Mapper {
	public List<Map<String, String>> selectGiData031201_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData031202_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData031203_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData031204_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData031205_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData031205_02_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData031206_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData031206_02_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData031206_03_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData031206_04_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData031206_05_01(GridDataDTO gridDataDTO) throws SQLException;
}