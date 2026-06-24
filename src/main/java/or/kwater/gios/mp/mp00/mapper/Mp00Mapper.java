package or.kwater.gios.mp.mp00.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.web.common.dto.GiosMenuDTO;

@Mapper
public interface Mp00Mapper {
	public List<GiosMenuDTO> selectSiteMapList() throws SQLException;
}