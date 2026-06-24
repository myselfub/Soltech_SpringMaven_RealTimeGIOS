package or.kwater.gios.gi.gi04.mapper;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.gi.dto.GridDataDTO;

@Mapper
public interface Gi0402Mapper {
	public List<Map<String, String>> selectGiData040201_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData040201_01_02(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData040202_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData040203_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData040203_01_02(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData040203_01_03(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData040204_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData040204_01_02(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData040204_01_03(GridDataDTO gridDataDTO) throws SQLException;
}