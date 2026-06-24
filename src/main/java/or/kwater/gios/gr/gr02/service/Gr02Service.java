package or.kwater.gios.gr.gr02.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import or.kwater.gios.gr.dto.Gr0202DTO;
import or.kwater.gios.gr.dto.Gr02DTO;

public interface Gr02Service {
	public List<Gr02DTO> getGr02List(Gr02DTO gr02dto) throws SQLException;

	public Map<String, Object> getGr02Detail(Gr02DTO gr02dto) throws SQLException;

	public int registGr02(Gr02DTO gr02dto) throws SQLException;

	public int modifyGr02(Gr02DTO gr02dto) throws SQLException;

	public int deleteGr02(Gr02DTO gr02dto) throws SQLException;

	public List<Gr0202DTO> getGr0202List(Gr0202DTO gr0202dto) throws SQLException;

	public int registGr0202(Gr0202DTO gr0202dto) throws SQLException;
}