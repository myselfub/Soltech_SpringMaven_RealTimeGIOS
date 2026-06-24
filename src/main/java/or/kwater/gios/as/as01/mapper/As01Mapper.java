package or.kwater.gios.as.as01.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.su.dto.Su02DTO;

@Mapper
public interface As01Mapper {
	public List<Su02DTO> selectWLPDataList(Su02DTO su02dto) throws SQLException;
}