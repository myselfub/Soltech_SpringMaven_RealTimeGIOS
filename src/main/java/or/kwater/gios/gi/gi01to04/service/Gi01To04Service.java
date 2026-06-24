package or.kwater.gios.gi.gi01to04.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import or.kwater.gios.gi.dto.GridCustomDTO;
import or.kwater.gios.gi.dto.GridDataDTO;
import or.kwater.gios.web.common.dto.GiosMenuDTO;

public interface Gi01To04Service {
	public String selectGi01To04GbnCode(String gbn_code) throws SQLException;

	public List<GiosMenuDTO> selectGi01To04MenuList(String gbnNplant_code) throws SQLException;

	public Map<String, List<GridCustomDTO>> selectGi01To04GridColumnList(GridCustomDTO gridCustomDTO, String ymd)
			throws Exception;

	public Map<String, List<Map<String, String>>> selectGiData(GridDataDTO gridDataDTO) throws Exception;
}