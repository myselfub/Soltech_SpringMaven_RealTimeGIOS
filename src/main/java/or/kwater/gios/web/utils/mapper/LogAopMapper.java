package or.kwater.gios.web.utils.mapper;

import java.sql.SQLException;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.web.common.dto.LogAopDTO;

@Mapper
public interface LogAopMapper {
	public int insertLog(LogAopDTO logAopDTO) throws SQLException;
}