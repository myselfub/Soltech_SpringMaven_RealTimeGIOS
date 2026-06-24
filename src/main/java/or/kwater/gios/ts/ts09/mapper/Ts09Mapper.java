package or.kwater.gios.ts.ts09.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.ts.dto.TsDemandResponseDTO;

@Mapper
public interface Ts09Mapper {
	public List<TsDemandResponseDTO> selectTs09List(TsDemandResponseDTO tsDemandResponseDTO) throws SQLException;

	public TsDemandResponseDTO selectTs09(TsDemandResponseDTO tsDemandResponseDTO) throws SQLException;

	public List<TsDemandResponseDTO> getPlant(TsDemandResponseDTO tsDemandResponseDTO) throws SQLException;

	public int deleteTs09(TsDemandResponseDTO tsDemandResponseDTO) throws SQLException;

	public int upsertTs09(TsDemandResponseDTO tsDemandResponseDTO) throws SQLException;

	public List<TsDemandResponseDTO> selectTs09Day(TsDemandResponseDTO tsDemandResponseDTO) throws SQLException;

	public List<TsDemandResponseDTO> selectTs09Month(TsDemandResponseDTO tsDemandResponseDTO) throws SQLException;

	public List<TsDemandResponseDTO> selectTs09Plant(TsDemandResponseDTO tsDemandResponseDTO) throws SQLException;
}