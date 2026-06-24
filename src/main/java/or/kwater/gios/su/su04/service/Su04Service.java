package or.kwater.gios.su.su04.service;

import java.sql.SQLException;
import java.util.List;

import or.kwater.gios.su.dto.Su04DTO;

public interface Su04Service {
	public List<Su04DTO> selectSu04List(Su04DTO su04DTO) throws Exception;

	public Su04DTO selectSu04(Su04DTO su04DTO) throws SQLException;

	public int insertSu04(Su04DTO su04DTO) throws Exception;

	public int updateViewsSu04(Su04DTO su04DTO) throws SQLException;

	public int updateSu04(Su04DTO su04DTO) throws SQLException;

	public int deleteSu04(Su04DTO su04DTO) throws SQLException;

	public List<Su04DTO> selectSuCount(Su04DTO su04DTO) throws Exception;
}