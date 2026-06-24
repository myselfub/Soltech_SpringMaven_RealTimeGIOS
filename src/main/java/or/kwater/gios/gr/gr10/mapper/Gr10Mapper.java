package or.kwater.gios.gr.gr10.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.gr.dto.Gr10DTO;
import or.kwater.gios.web.common.dto.GbnCodeDTO;

@Mapper
public interface Gr10Mapper {
	public List<GbnCodeDTO> selectGr100000GbnCodeList(GbnCodeDTO gbnCodeDTO) throws SQLException;

	public List<Gr10DTO> selectGr100000(Gr10DTO gr10DTO) throws SQLException;

	public List<Gr10DTO> selectMsGJReport() throws SQLException;

	public int insertGr100000(Gr10DTO gr10DTO) throws SQLException;

	public int deleteGr100000(Gr10DTO gr10DTO) throws SQLException;
}