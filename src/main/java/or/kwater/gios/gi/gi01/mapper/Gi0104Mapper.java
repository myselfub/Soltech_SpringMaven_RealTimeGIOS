package or.kwater.gios.gi.gi01.mapper;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.gi.dto.GridDataDTO;

@Mapper
public interface Gi0104Mapper {
	public List<Map<String, String>> selectGiData010400_01_01(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData010400_01_02(GridDataDTO gridDataDTO) throws SQLException;

	public List<Map<String, String>> selectGiData010400_01_03(GridDataDTO gridDataDTO) throws SQLException;
}