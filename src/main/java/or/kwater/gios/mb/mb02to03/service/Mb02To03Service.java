package or.kwater.gios.mb.mb02to03.service;

import java.sql.SQLException;
import java.util.List;

import or.kwater.gios.web.common.dto.GiosMenuDTO;

public interface Mb02To03Service {
	public List<GiosMenuDTO> selectMb02To03MenuList(GiosMenuDTO giosMenuDTO) throws SQLException;
}