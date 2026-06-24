package or.kwater.gios.mb.mb04.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.web.common.dto.GiosMenuDTO;

@Mapper
public interface Mb04Mapper {
	public List<GiosMenuDTO> selectMb04MenuListByUrl(GiosMenuDTO giosMenuDTO) throws SQLException;

	public List<GiosMenuDTO> selectMb04MenuList(GiosMenuDTO giosMenuDTO) throws SQLException;
}