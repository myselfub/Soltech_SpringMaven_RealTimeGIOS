package or.kwater.gios.common.menu.service;

import java.sql.SQLException;
import java.util.List;

import or.kwater.gios.web.common.dto.GiosMenuDTO;

public interface MenuService {
	public List<GiosMenuDTO> selectUrlValid(String url) throws SQLException;

	public List<GiosMenuDTO> selectTopMenuList(GiosMenuDTO giosMenuDTO) throws SQLException;

	public List<GiosMenuDTO> selectSubMenuList(GiosMenuDTO giosMenuDTO) throws SQLException;

	public List<GiosMenuDTO> selectMenuListByUrl(String url) throws SQLException;

	public List<GiosMenuDTO> selectFirstChildByMenuId(GiosMenuDTO giosMenuDTO) throws SQLException;

	public List<GiosMenuDTO> selectMTopMenuList(GiosMenuDTO giosMenuDTO) throws SQLException;

	public List<GiosMenuDTO> selectMSubMenuList(GiosMenuDTO giosMenuDTO) throws SQLException;
}