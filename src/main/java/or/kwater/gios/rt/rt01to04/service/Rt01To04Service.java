package or.kwater.gios.rt.rt01to04.service;

import java.sql.SQLException;
import java.util.List;

import or.kwater.gios.web.common.dto.GiosMenuDTO;

public interface Rt01To04Service {
	public List<GiosMenuDTO> selectRt01To04UrlValid(String gbn) throws SQLException;

	public List<GiosMenuDTO> selectRt01To04MenuList(String gbn) throws SQLException;
}