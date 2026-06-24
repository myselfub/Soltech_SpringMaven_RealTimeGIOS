package or.kwater.gios.sr.sr01.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import javax.validation.Valid;

import com.github.rkpunjal.sqlsafe.SQLInjectionSafe;

import or.kwater.gios.sr.dto.Sr00DTO;
import or.kwater.gios.sr.dto.Sr01DTO;

public interface Sr01Service {
	public List<Sr00DTO> selectSr00PlantCodeList(Sr00DTO sr00DTO) throws SQLException;

	public List<Sr00DTO> selectSr00TabList(Sr00DTO sr00DTO) throws SQLException;

	public List<Sr01DTO> selectSr0101MList(Sr00DTO sr00DTO) throws SQLException;

	public List<Sr01DTO> selectSr0101HList(Sr00DTO sr00DTO) throws SQLException;

	public List<Sr01DTO> selectSr0101DList(Sr00DTO sr00DTO) throws SQLException;

	public List<Map<String, Object>> selectSr0101HourList(@SQLInjectionSafe @Valid Sr01DTO sr01DTO, boolean cell)
			throws Exception;

	public List<Map<String, Object>> selectSr0101DayList(@SQLInjectionSafe @Valid Sr01DTO sr01DTO, boolean cell)
			throws Exception;

	public List<Sr01DTO> selectSr0102List(Sr00DTO sr00DTO) throws SQLException;
}