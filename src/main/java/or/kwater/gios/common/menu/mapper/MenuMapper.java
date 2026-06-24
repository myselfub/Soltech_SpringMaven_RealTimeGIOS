package or.kwater.gios.common.menu.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.web.common.dto.GiosMenuDTO;

@Mapper
public interface MenuMapper {
	public List<GiosMenuDTO> selectUrlValid(String url) throws SQLException;

	public List<GiosMenuDTO> selectTopMenuList(GiosMenuDTO giosMenuDTO) throws SQLException;

	public List<GiosMenuDTO> selectSubMenuList(GiosMenuDTO giosMenuDTO) throws SQLException;

	public List<GiosMenuDTO> selectMenuListByUrl(String url) throws SQLException;

	public List<GiosMenuDTO> selectFirstChildByMenuId(GiosMenuDTO giosMenuDTO);

	public List<GiosMenuDTO> selectMTopMenuList(GiosMenuDTO giosMenuDTO) throws SQLException;

	public List<GiosMenuDTO> selectMSubMenuList(GiosMenuDTO giosMenuDTO) throws SQLException;
}