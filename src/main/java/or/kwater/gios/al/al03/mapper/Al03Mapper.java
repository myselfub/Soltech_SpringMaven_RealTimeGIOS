package or.kwater.gios.al.al03.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.al.dto.Al03DTO;

@Mapper
public interface Al03Mapper {
	public List<Al03DTO> selectAl03ArmList(Al03DTO al03DTO) throws SQLException;

	public List<Al03DTO> selectAl03MonArmList(Al03DTO al03DTO) throws SQLException;

	public int updateAl03MonArmList(Al03DTO al03DTO) throws SQLException;

	public List<Al03DTO> selectAl03StatsArmList(Al03DTO al03DTO) throws SQLException;

	public List<Al03DTO> selectAl03SelectArmList(Al03DTO al03DTO) throws SQLException;

	public int deleteAl03ArmList(Al03DTO al03DTO) throws SQLException;
}