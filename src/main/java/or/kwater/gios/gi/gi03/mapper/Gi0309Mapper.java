package or.kwater.gios.gi.gi03.mapper;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.gi.dto.GridDataDTO;

@Mapper
public interface Gi0309Mapper {
	public List<Map<String, String>> selectGiData030901_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData030902_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData030903_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData030904_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData030905_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData030905_02_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData030906_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData030906_02_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData030906_03_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData030906_04_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData030906_05_01(GridDataDTO gridDataDTO) throws SQLException;
}