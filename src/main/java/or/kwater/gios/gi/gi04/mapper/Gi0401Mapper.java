package or.kwater.gios.gi.gi04.mapper;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.gi.dto.GridDataDTO;

@Mapper
public interface Gi0401Mapper {
	public List<Map<String, String>> selectGiData040101_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData040101_01_02(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData040102_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData040103_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData040103_01_02(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData040103_01_03(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData040104_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData040104_01_02(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData040104_01_03(GridDataDTO gridDataDTO) throws SQLException;
}