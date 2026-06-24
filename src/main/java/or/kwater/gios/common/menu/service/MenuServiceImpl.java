package or.kwater.gios.common.menu.service;

import java.sql.SQLException;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.common.menu.mapper.MenuMapper;
import or.kwater.gios.web.common.dto.GiosMenuDTO;

@Service("menuService")
public class MenuServiceImpl extends EgovAbstractServiceImpl implements MenuService {
	@Resource(name = "menuMapper")
	private MenuMapper menuMapper;

	@Override
	public List<GiosMenuDTO> selectUrlValid(String url) throws SQLException {
		return menuMapper.selectUrlValid(url);
	}

	@Override
	public List<GiosMenuDTO> selectTopMenuList(GiosMenuDTO giosMenuDTO) throws SQLException {
		return menuMapper.selectTopMenuList(giosMenuDTO);
	}

	@Override
	public List<GiosMenuDTO> selectSubMenuList(GiosMenuDTO giosMenuDTO) throws SQLException {
		return menuMapper.selectSubMenuList(giosMenuDTO);
	}

	@Override
	public List<GiosMenuDTO> selectMenuListByUrl(String url) throws SQLException {
		return menuMapper.selectMenuListByUrl(url);
	}

	@Override
	public List<GiosMenuDTO> selectFirstChildByMenuId(GiosMenuDTO giosMenuDTO) throws SQLException {
		return menuMapper.selectFirstChildByMenuId(giosMenuDTO);
	}

	@Override
	public List<GiosMenuDTO> selectMTopMenuList(GiosMenuDTO giosMenuDTO) throws SQLException {
		return menuMapper.selectMTopMenuList(giosMenuDTO);
	}

	@Override
	public List<GiosMenuDTO> selectMSubMenuList(GiosMenuDTO giosMenuDTO) throws SQLException {
		return menuMapper.selectMSubMenuList(giosMenuDTO);
	}
}