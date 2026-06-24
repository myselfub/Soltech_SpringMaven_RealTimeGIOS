package or.kwater.gios.mb.mb04.service;

import java.sql.SQLException;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.mb.mb04.mapper.Mb04Mapper;
import or.kwater.gios.web.common.dto.GiosMenuDTO;

@Service("mb04Service")
public class Mb04ServiceImpl extends EgovAbstractServiceImpl implements Mb04Service {
	@Resource(name = "mb04Mapper")
	private Mb04Mapper mb04Mapper;

	@Override
	public List<GiosMenuDTO> selectMb04MenuListByUrl(GiosMenuDTO giosMenuDTO) throws SQLException {
		return mb04Mapper.selectMb04MenuListByUrl(giosMenuDTO);
	}

	@Override
	public List<GiosMenuDTO> selectMb04MenuList(GiosMenuDTO giosMenuDTO) throws SQLException {
		return mb04Mapper.selectMb04MenuList(giosMenuDTO);
	}
}