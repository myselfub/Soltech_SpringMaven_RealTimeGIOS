package or.kwater.gios.mp.mp00.service;

import java.sql.SQLException;
import java.util.List;

import or.kwater.gios.web.common.dto.GiosMenuDTO;

public interface Mp00Service {
	public List<GiosMenuDTO> selectSiteMapList() throws SQLException;
}