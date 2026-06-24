package or.kwater.gios.sy.sy01.service;

import java.sql.SQLException;
import java.util.List;

import or.kwater.gios.sy.dto.Sy01DTO;
import or.kwater.gios.web.common.dto.GbnCodeDTO;

public interface Sy01Service {
	public List<Sy01DTO> selectSy01to010000List(Sy01DTO sy01DTO) throws SQLException;

	public List<GbnCodeDTO> selectBoxList(GbnCodeDTO gbncodeDTO) throws SQLException;

	public int insertSy01(Sy01DTO sy01DTO) throws SQLException;

	public int updateSy01(Sy01DTO sy01DTO) throws SQLException;

	public int updateSyPw(Sy01DTO sy01DTO) throws SQLException;

	public int deleteSy01(Sy01DTO sy01DTO) throws SQLException;

	public int checkDuplicateSy01(Sy01DTO sy01DTO) throws SQLException;
}