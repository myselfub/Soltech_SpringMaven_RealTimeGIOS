package or.kwater.gios.rt.rt05.service;

import java.sql.SQLException;
import java.util.List;

import or.kwater.gios.rt.dto.Rt05DTO;
import or.kwater.gios.web.common.dto.GiosMenuDTO;

public interface Rt05Service {
	public List<GiosMenuDTO> selectRt05MenuNGbnList(GiosMenuDTO giosMenuDTO) throws Exception;

	public List<GiosMenuDTO> selectRt05CustomList(Rt05DTO rt05DTO) throws SQLException;

	public Rt05DTO selectRt05CustomCount(Rt05DTO rt05DTO) throws SQLException;

	public int deleteInsertRt05(List<Rt05DTO> rt05DTOList) throws Exception;
}