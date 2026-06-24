package or.kwater.gios.gi.gi05.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.gi.dto.GridCustomDTO;

@Mapper
public interface Gi05Mapper {
	public List<GridCustomDTO> selectGi05SbxList(GridCustomDTO gridCustomDTO) throws SQLException;

	public int selectGi05MaxColumnSrtY(GridCustomDTO gridCustomDTO) throws SQLException;

	public List<GridCustomDTO> selectGi05GridColumnList(GridCustomDTO gridCustomDTO) throws SQLException;

	public List<GridCustomDTO> selectGi05GridColumnSubList(GridCustomDTO gridCustomDTO) throws SQLException;

	public List<GridCustomDTO> selectGi05CustomList(GridCustomDTO gridCustomDTO) throws SQLException;

	public GridCustomDTO selectGi05MenuId(GridCustomDTO gridCustomDTO) throws SQLException;

	public GridCustomDTO selectGi05CustomCount(GridCustomDTO gridCustomDTO) throws SQLException;

	public int insertGi05(List<GridCustomDTO> gridCustomDTO) throws SQLException;

	public int deleteGi05(GridCustomDTO gridCustomDTO) throws SQLException;
}