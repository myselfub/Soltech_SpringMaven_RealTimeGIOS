package or.kwater.gios.web.utils.mapper;

import java.sql.SQLException;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.web.common.dto.EmailDTO;

@Mapper
public interface EmailMapper {
	public int insertEmail(EmailDTO emailDTO) throws SQLException;

	public int insertCompleteEmail(EmailDTO emailDTO) throws SQLException;
}