package or.kwater.gios.gi.gi04.mapper;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.gi.dto.GridDataDTO;

@Mapper
public interface Gi0404Mapper {
	public List<Map<String, String>> selectGiData040401_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData040401_01_02(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData040402_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData040403_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData040403_01_02(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData040404_01_01(GridDataDTO gridDataDTO) throws SQLException;
}