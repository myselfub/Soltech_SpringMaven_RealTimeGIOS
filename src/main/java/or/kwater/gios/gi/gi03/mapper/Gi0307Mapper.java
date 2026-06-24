package or.kwater.gios.gi.gi03.mapper;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.gi.dto.GridDataDTO;

@Mapper
public interface Gi0307Mapper {
	public List<Map<String, String>> selectGiData030701_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData030702_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData030703_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData030704_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData030705_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData030705_02_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData030706_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData030706_02_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData030706_03_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData030706_04_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData030706_05_01(GridDataDTO gridDataDTO) throws SQLException;
}