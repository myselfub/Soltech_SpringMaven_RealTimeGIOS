package or.kwater.gios.rt.rt01to04.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.web.common.dto.GiosMenuDTO;

@Mapper
public interface Rt01To04Mapper {
	public List<GiosMenuDTO> selectRt01To04UrlValid(String gbn) throws SQLException;

	public List<GiosMenuDTO> selectRt01To04MenuList(String gbn) throws SQLException;
}