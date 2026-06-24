package or.kwater.gios.tm.tm01to04.service;

import java.sql.SQLException;
import java.util.List;

import or.kwater.gios.tm.dto.TmTagListDTO;

public interface Tm01To04Service {
	public List<TmTagListDTO> selectTm01To04TagList(TmTagListDTO tmTagListDTO) throws SQLException;

	public List<TmTagListDTO> selectTm01To04TagGroup(TmTagListDTO tmTagListDTO) throws SQLException;

	@Deprecated
	public List<TmTagListDTO> selectTm01To04GroupList(TmTagListDTO tmTagListDTO) throws SQLException;

	@Deprecated
	public List<TmTagListDTO> selectTm01To04GroupTag(TmTagListDTO tmTagListDTO) throws SQLException;

	public List<TmTagListDTO> selectTmGrpRoot() throws SQLException;

	public List<TmTagListDTO> selectTmGrpGroupTag(TmTagListDTO tmTagListDTO) throws SQLException;

	public List<TmTagListDTO> selectTmGrpTag(TmTagListDTO tmTagListDTO) throws SQLException;

	public int upsertTmGrp(List<TmTagListDTO> tmTagListDTOList) throws Exception;

	public int deleteTmGrp(TmTagListDTO tmTagListDTO) throws SQLException;
}