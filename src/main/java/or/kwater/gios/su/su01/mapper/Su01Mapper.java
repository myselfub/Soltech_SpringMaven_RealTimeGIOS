package or.kwater.gios.su.su01.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.su.dto.Su01DTO;

@Mapper
public interface Su01Mapper {
	public Su01DTO setNowTime() throws SQLException;

	public List<Su01DTO> getArm(Su01DTO su01DTO) throws SQLException;

	public int setArm(Su01DTO su01Dto) throws SQLException;

	public List<Su01DTO> getGridData() throws SQLException;

	public List<Su01DTO> getHistoryData() throws SQLException;
}