package or.kwater.gios.rt.rt01to04.service;

import java.sql.SQLException;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.rt.rt01to04.mapper.Rt01To04Mapper;
import or.kwater.gios.web.common.dto.GiosMenuDTO;

@Service("rt01To04Service")
public class Rt01To04ServiceImpl extends EgovAbstractServiceImpl implements Rt01To04Service {
	@Resource(name = "rt01To04Mapper")
	private Rt01To04Mapper rt01To04Mapper;

	@Override
	public List<GiosMenuDTO> selectRt01To04UrlValid(String gbn) throws SQLException {
		return rt01To04Mapper.selectRt01To04UrlValid(gbn);
	}

	@Override
	public List<GiosMenuDTO> selectRt01To04MenuList(String gbn) throws SQLException {
		return rt01To04Mapper.selectRt01To04MenuList(gbn);
	}
}