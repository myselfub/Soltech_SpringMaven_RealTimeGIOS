package or.kwater.gios.mp.mp00.service;

import java.sql.SQLException;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.mp.mp00.mapper.Mp00Mapper;
import or.kwater.gios.web.common.dto.GiosMenuDTO;

@Service("mp00Service")
public class Mp00ServiceImpl extends EgovAbstractServiceImpl implements Mp00Service {
	@Resource(name = "mp00Mapper")
	private Mp00Mapper mp00Mapper;

	@Override
	public List<GiosMenuDTO> selectSiteMapList() throws SQLException {
		return mp00Mapper.selectSiteMapList();
	}
}