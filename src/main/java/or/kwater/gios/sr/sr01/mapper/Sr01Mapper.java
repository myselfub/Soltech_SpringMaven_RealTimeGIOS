package or.kwater.gios.sr.sr01.mapper;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.sr.dto.Sr00DTO;
import or.kwater.gios.sr.dto.Sr01DTO;

@Mapper
public interface Sr01Mapper {
	public List<Sr00DTO> selectSr00PlantCodeList(Sr00DTO sr00DTO) throws SQLException;

	public List<Sr00DTO> selectSr00TabList(Sr00DTO sr00DTO) throws SQLException;

	public List<Sr01DTO> selectSr01List(Sr00DTO sr00DTO) throws SQLException;

	public List<Sr01DTO> selectSr0101MList(Sr00DTO sr00DTO) throws SQLException;

	public List<Sr01DTO> selectSr0101HList(Sr00DTO sr00DTO) throws SQLException;

	public List<Sr01DTO> selectSr0101DList(Sr00DTO sr00DTO) throws SQLException;

	public List<Map<String, Object>> selectSr0101HourList(Sr01DTO sr01DTO) throws SQLException;

	public List<Map<String, Object>> selectSr0101DayList(Sr01DTO sr01DTO) throws SQLException;

	public List<Sr01DTO> selectSr0102List(Sr00DTO sr00DTO) throws SQLException;
}