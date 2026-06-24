package or.kwater.gios.gi.gi04.mapper;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.gi.dto.GridDataDTO;

@Mapper
public interface Gi0406Mapper {
	public List<Map<String, String>> selectGiData040601_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData040602_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData040603_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData040603_01_02(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData040603_01_03(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData040604_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData040604_01_02(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData040604_01_03(GridDataDTO gridDataDTO) throws SQLException;
}