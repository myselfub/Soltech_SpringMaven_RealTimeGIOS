package or.kwater.gios.su.su04.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.su.dto.Su04DTO;

@Mapper
public interface Su04Mapper {
	public List<Su04DTO> selectSu04List(Su04DTO su04dto) throws SQLException;

	public Su04DTO selectSu04(Su04DTO su04dto) throws SQLException;

	public int insertSu04(Su04DTO su04DTO) throws SQLException;

	public int updateViewsSu04(Su04DTO su04DTO) throws SQLException;

	public int updateSu04(Su04DTO su04DTO) throws SQLException;

	public int deleteSu04(Su04DTO su04DTO) throws SQLException;

	public List<Su04DTO> selectSuCount(Su04DTO su04DTO) throws SQLException;
}