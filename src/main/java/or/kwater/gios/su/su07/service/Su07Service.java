package or.kwater.gios.su.su07.service;

import java.sql.SQLException;
import java.util.List;

import or.kwater.gios.su.dto.Su07DTO;

public interface Su07Service {
	public List<Su07DTO> selectDamList(Su07DTO su07DTO) throws SQLException;

	public List<Su07DTO> select(Su07DTO su07DTO) throws SQLException;

	public List<Su07DTO> selectSo(Su07DTO su07DTO) throws SQLException;

	public int insert(Su07DTO su07DTO) throws SQLException;
}