package or.kwater.gios.gr.gr10.service;

import java.sql.SQLException;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.gr.dto.Gr10DTO;
import or.kwater.gios.gr.gr10.mapper.Gr10Mapper;
import or.kwater.gios.web.common.dto.GbnCodeDTO;

@Service("gr10Service")
public class Gr10ServiceImpl extends EgovAbstractServiceImpl implements Gr10Service {
	@Resource(name = "gr10Mapper")
	private Gr10Mapper gr10Mapper;

	@Override
	public List<GbnCodeDTO> selectGr100000GbnCodeList(GbnCodeDTO gbnCodeDTO) throws SQLException {
		return gr10Mapper.selectGr100000GbnCodeList(gbnCodeDTO);
	}

	@Override
	public List<Gr10DTO> selectGr100000(Gr10DTO gr10DTO) throws SQLException {
		return gr10Mapper.selectGr100000(gr10DTO);
	}

	@Override
	public List<Gr10DTO> selectMsGJReport() throws SQLException {
		return gr10Mapper.selectMsGJReport();
	}

	@Override
	public int insertGr100000(Gr10DTO gr10DTO) throws SQLException {
		return gr10Mapper.insertGr100000(gr10DTO);
	}

	@Override
	public int deleteGr100000(Gr10DTO gr10DTO) throws SQLException {
		return gr10Mapper.deleteGr100000(gr10DTO);
	}
}