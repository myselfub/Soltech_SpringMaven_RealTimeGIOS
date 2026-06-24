package or.kwater.gios.al.al04.service;

import java.sql.SQLException;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.al.al04.mapper.Al04Mapper;
import or.kwater.gios.al.dto.Al04DTO;

@Service("Al04Service")
public class Al04ServiceImpl extends EgovAbstractServiceImpl implements Al04Service {
	@Resource(name = "al04Mapper")
	private Al04Mapper al04Mapper;

	@Override
	public List<Al04DTO> selectAl04UserSmsList(Al04DTO al04DTO) throws SQLException {
		return al04Mapper.selectAl04UserSmsList(al04DTO);
	}
}