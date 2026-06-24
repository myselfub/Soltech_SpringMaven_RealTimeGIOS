
package or.kwater.gios.mb.mb04.service;

import java.sql.SQLException;
import java.util.List;

import or.kwater.gios.web.common.dto.GiosMenuDTO;

public interface Mb04Service {
	public List<GiosMenuDTO> selectMb04MenuListByUrl(GiosMenuDTO giosMenuDTO) throws SQLException;

	public List<GiosMenuDTO> selectMb04MenuList(GiosMenuDTO giosMenuDTO) throws SQLException;
}