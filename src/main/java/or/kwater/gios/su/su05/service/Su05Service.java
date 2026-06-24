package or.kwater.gios.su.su05.service;

import java.sql.SQLException;
import java.util.List;

import or.kwater.gios.su.dto.Su05DTO;

public interface Su05Service {
	public List<Su05DTO> selectSu05DataList() throws SQLException;

	public List<Su05DTO> selectSu05List() throws SQLException;

	public int insertSu05(Su05DTO su05dto) throws SQLException;

	public int updateSu05(Su05DTO su05dto) throws SQLException;

	public List<Su05DTO> selectSu05Data(Su05DTO su05dto) throws SQLException;

	public List<Su05DTO> selectSu050300Data(Su05DTO su05dto) throws SQLException;

	public int deleteSu05(Su05DTO su05dto) throws SQLException;
}