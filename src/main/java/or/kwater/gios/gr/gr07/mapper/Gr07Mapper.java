package or.kwater.gios.gr.gr07.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.gr.dto.Gr07DTO;

@Mapper
public interface Gr07Mapper {
	public List<Gr07DTO> selectGr070102List(Gr07DTO gr07dto) throws SQLException;

	public List<Gr07DTO> selectGr070105List(Gr07DTO gr07dto) throws SQLException;

	public List<Gr07DTO> selectGr070107List(Gr07DTO gr07dto) throws SQLException;

	public List<Gr07DTO> selectGr070202List(Gr07DTO gr07dto) throws SQLException;

	public List<Gr07DTO> selectGr070302List(Gr07DTO gr07dto) throws SQLException;

	public List<Gr07DTO> selectGr070303List(Gr07DTO gr07dto) throws SQLException;

	public List<Gr07DTO> selectGr070401List(Gr07DTO gr07dto) throws SQLException;
}