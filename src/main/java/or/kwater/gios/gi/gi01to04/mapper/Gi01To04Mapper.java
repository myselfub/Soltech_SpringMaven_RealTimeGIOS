package or.kwater.gios.gi.gi01to04.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.gi.dto.GridCustomDTO;
import or.kwater.gios.web.common.dto.GiosMenuDTO;

@Mapper
public interface Gi01To04Mapper {
	public String selectGi01To04GbnCode(String gbn_code) throws SQLException;

	public List<GridCustomDTO> selectGi01To04GridColumnList(GridCustomDTO gridCustomDTO) throws SQLException;

	public List<String> selectGi01To04TableCode(GridCustomDTO gridCustomDTO) throws SQLException;

	public List<GiosMenuDTO> selectGi01To04MenuList(String gbnNplant) throws SQLException;
}