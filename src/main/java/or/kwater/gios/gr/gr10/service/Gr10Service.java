package or.kwater.gios.gr.gr10.service;

import java.sql.SQLException;
import java.util.List;

import or.kwater.gios.gr.dto.Gr10DTO;
import or.kwater.gios.web.common.dto.GbnCodeDTO;

public interface Gr10Service {
	public List<GbnCodeDTO> selectGr100000GbnCodeList(GbnCodeDTO gbnCodeDTO) throws SQLException;

	public List<Gr10DTO> selectGr100000(Gr10DTO gr10DTO) throws SQLException;

	public List<Gr10DTO> selectMsGJReport() throws SQLException;

	public int insertGr100000(Gr10DTO gr10DTO) throws SQLException;

	public int deleteGr100000(Gr10DTO gr10DTO) throws SQLException;
}