package or.kwater.gios.su.su07.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.su.dto.Su07DTO;

@Mapper
public interface Su07Mapper {
	public List<Su07DTO> selectDamList(Su07DTO su07dto) throws SQLException;

	public List<Su07DTO> select(Su07DTO su07dto) throws SQLException;

	public List<Su07DTO> selectSo(Su07DTO su07dto) throws SQLException;

	public int insert(Su07DTO su07DTO) throws SQLException;
}