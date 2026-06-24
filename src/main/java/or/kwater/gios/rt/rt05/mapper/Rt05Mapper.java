package or.kwater.gios.rt.rt05.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.rt.dto.Rt05DTO;
import or.kwater.gios.web.common.dto.GiosMenuDTO;

@Mapper
public interface Rt05Mapper {
	public List<GiosMenuDTO> selectRt05MenuNGbnList(GiosMenuDTO giosMenuDTO) throws SQLException;

	public List<GiosMenuDTO> selectRt05PlantList(GiosMenuDTO giosMenuDTO) throws SQLException;

	public List<GiosMenuDTO> selectRt05CustomList(Rt05DTO rt05DTO) throws SQLException;

	public Rt05DTO selectRt05CustomCount(Rt05DTO rt05DTO) throws SQLException;

	public int insertRt05(List<Rt05DTO> rt05DTOList) throws SQLException;

	public int deleteRt05(Rt05DTO rt05DTO) throws SQLException;
}