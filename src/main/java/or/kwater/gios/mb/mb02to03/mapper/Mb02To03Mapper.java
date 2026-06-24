package or.kwater.gios.mb.mb02to03.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.web.common.dto.GiosMenuDTO;

@Mapper
public interface Mb02To03Mapper {
	public List<GiosMenuDTO> selectMb02To03MenuList(GiosMenuDTO giosMenuDTO) throws SQLException;
}