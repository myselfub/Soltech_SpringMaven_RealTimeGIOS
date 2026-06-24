package or.kwater.gios.gr.gr01.service;

import java.sql.SQLException;
import java.util.List;

import or.kwater.gios.gr.dto.Gr01DTO;

public interface Gr01Service {
	public List<Gr01DTO> selectGr01to010000List(Gr01DTO gr01DTO) throws SQLException;

	public List<Gr01DTO> selectGr01to010000(Gr01DTO gr01DTO) throws SQLException;

	public int insertGr01(Gr01DTO gr01DTO) throws SQLException;

	public int updateGr01(Gr01DTO gr01DTO) throws SQLException;

	public int deleteGr01(Gr01DTO gr01dto) throws SQLException;
}