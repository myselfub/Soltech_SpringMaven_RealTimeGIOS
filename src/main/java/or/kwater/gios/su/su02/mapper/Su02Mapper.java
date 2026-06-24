package or.kwater.gios.su.su02.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.su.dto.Su02DTO;

@Mapper
public interface Su02Mapper {
	public List<Su02DTO> selectGridDataList1(Su02DTO su02dto) throws SQLException;

	public List<Su02DTO> selectGridDataList2(Su02DTO su02dto) throws SQLException;

	public List<Su02DTO> selectGridDataList3(Su02DTO su02dto) throws SQLException;

	public List<Su02DTO> selectGridCalcDataList(Su02DTO su02dto) throws SQLException;

	public int updateGridDataList3(Su02DTO su02dto) throws SQLException;

	public int deleteSaveData(Su02DTO su02dto) throws SQLException;
}