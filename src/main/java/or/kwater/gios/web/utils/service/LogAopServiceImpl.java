package or.kwater.gios.web.utils.service;

import java.sql.SQLException;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.web.common.dto.LogAopDTO;
import or.kwater.gios.web.utils.mapper.LogAopMapper;

@Service("logAopService")
public class LogAopServiceImpl extends EgovAbstractServiceImpl implements LogAopService {
	@Resource(name = "logAopMapper")
	private LogAopMapper logAopMapper;

	@Override
	public int insertLog(LogAopDTO logAopDTO) throws SQLException {
		if ("/rt/rt-db-tag".equals(logAopDTO.getUri())) {
			return 0;
		}
		if ("/rt/rt-db-alarm".equals(logAopDTO.getUri())) {
			return 0;
		}
		if ("/get-timer".equals(logAopDTO.getUri())) {
			return 0;
		}
		return logAopMapper.insertLog(logAopDTO);
	}
}