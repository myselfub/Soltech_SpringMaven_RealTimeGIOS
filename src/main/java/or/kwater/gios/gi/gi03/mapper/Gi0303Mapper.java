package or.kwater.gios.gi.gi03.mapper;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.gi.dto.GridDataDTO;

@Mapper
public interface Gi0303Mapper {
	public List<Map<String, String>> selectGiData030301_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData030302_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData030303_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData030304_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData030305_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData030305_02_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData030306_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData030306_02_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData030306_03_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData030306_04_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData030306_05_01(GridDataDTO gridDataDTO) throws SQLException;
}