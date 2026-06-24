package or.kwater.gios.al.al01.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.al.dto.Al01DTO;

@Mapper
public interface Al01Mapper {
	public List<Al01DTO> selectAl01ArmList(Al01DTO al01dto) throws SQLException;

	public List<Al01DTO> selectAl01ArmList2(Al01DTO al01dto) throws SQLException;
}