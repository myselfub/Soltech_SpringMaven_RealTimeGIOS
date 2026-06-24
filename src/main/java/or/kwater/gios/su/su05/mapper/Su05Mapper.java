package or.kwater.gios.su.su05.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.su.dto.Su05DTO;

@Mapper
public interface Su05Mapper {
	public List<Su05DTO> selectSu05DataList() throws SQLException;

	public List<Su05DTO> selectSu05List() throws SQLException;

	public int insertSu05(Su05DTO su05dto) throws SQLException;

	public int updateSu05(Su05DTO su05dto) throws SQLException;

	public List<Su05DTO> selectSu05Data(Su05DTO su05dto) throws SQLException;

	public List<Su05DTO> selectSu050300Data(Su05DTO su05dto) throws SQLException;

	public int deleteSu05(Su05DTO su05dto) throws SQLException;
}