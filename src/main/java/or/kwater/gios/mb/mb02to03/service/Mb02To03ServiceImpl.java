package or.kwater.gios.mb.mb02to03.service;

import java.sql.SQLException;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.mb.mb02to03.mapper.Mb02To03Mapper;
import or.kwater.gios.web.common.dto.GiosMenuDTO;

@Service("mb02To03Service")
public class Mb02To03ServiceImpl extends EgovAbstractServiceImpl implements Mb02To03Service {
	@Resource(name = "mb02To03Mapper")
	private Mb02To03Mapper mb02To03Mapper;

	@Override
	public List<GiosMenuDTO> selectMb02To03MenuList(GiosMenuDTO giosMenuDTO) throws SQLException {
		return mb02To03Mapper.selectMb02To03MenuList(giosMenuDTO);
	}
}