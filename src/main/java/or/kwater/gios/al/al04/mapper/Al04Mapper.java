package or.kwater.gios.al.al04.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.al.dto.Al04DTO;

@Mapper
public interface Al04Mapper {
	public List<Al04DTO> selectAl04UserSmsList(Al04DTO al04DTO) throws SQLException;
}