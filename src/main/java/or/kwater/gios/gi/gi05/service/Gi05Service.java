package or.kwater.gios.gi.gi05.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import or.kwater.gios.gi.dto.GridCustomDTO;

public interface Gi05Service {
	public List<GridCustomDTO> selectGi05SbxList(GridCustomDTO gridCustomDTO) throws SQLException;

	public List<GridCustomDTO> selectGi05GridColumnList(GridCustomDTO gridCustomDTO) throws SQLException;

	public List<GridCustomDTO> selectGi05GridColumnSubList(GridCustomDTO gridCustomDTO) throws SQLException;

	public List<GridCustomDTO> selectGi05CustomList(GridCustomDTO gridCustomDTO) throws SQLException;

	public List<Map<String, String>> selectGi05Data(String prefix, String ymd, String searchTo, String gbn_code,
			String plant_code, String menu_code, String table_code, Map<String, String> columnMapping) throws Exception;

	public GridCustomDTO selectGi05CustomCount(GridCustomDTO gridCustomDTO) throws SQLException;

	public int deleteInsertGi05(List<GridCustomDTO> gridCustomDTOList) throws Exception;
}