package or.kwater.gios.tm.tm01to04.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.tm.dto.TmTagListDTO;

@Mapper
public interface Tm01To04Mapper {
	public List<TmTagListDTO> selectTm01To04TagList(TmTagListDTO tmTagListDTO) throws SQLException;

	public List<TmTagListDTO> selectTm01To04TagGroup(TmTagListDTO tmTagListDTO) throws SQLException;

	@Deprecated
	public List<TmTagListDTO> selectTm01To04GroupList(TmTagListDTO tmTagListDTO) throws SQLException;

	@Deprecated
	public List<TmTagListDTO> selectTm01To04GroupTag(TmTagListDTO tmTagListDTO) throws SQLException;

	public List<TmTagListDTO> selectTmGrpRoot() throws SQLException;

	public List<TmTagListDTO> selectTmGrpGroupTag(TmTagListDTO tmTagListDTO) throws SQLException;

	public List<TmTagListDTO> selectTmGrpTag(TmTagListDTO tmTagListDTO) throws SQLException;

	public int insertTmGrp(List<TmTagListDTO> tmTagListDTOList) throws SQLException;

	public int deleteTmGrp(TmTagListDTO tmTagListDTO) throws SQLException;
}