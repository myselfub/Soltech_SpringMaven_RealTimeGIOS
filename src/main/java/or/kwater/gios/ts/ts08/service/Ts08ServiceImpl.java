package or.kwater.gios.ts.ts08.service;

import java.sql.SQLException;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.ts.dto.TsDownloadDTO;
import or.kwater.gios.ts.ts08.mapper.Ts08Mapper;

@Service("ts08Service")
public class Ts08ServiceImpl extends EgovAbstractServiceImpl implements Ts08Service {
	@Resource(name = "ts08Mapper")
	private Ts08Mapper ts08Mapper;

	@Override
	public List<TsDownloadDTO> selectTs08(TsDownloadDTO tsDownloadDTO) throws SQLException {
		return ts08Mapper.selectTs08(tsDownloadDTO);
	}

	@Override
	public TsDownloadDTO selectTs08ByIdx(TsDownloadDTO tsDownloadDTO) throws SQLException {
		return ts08Mapper.selectTs08ByIdx(tsDownloadDTO);
	}

	@Override
	public int downloadTs08(TsDownloadDTO tsDownloadDTO) throws SQLException {
		return ts08Mapper.downloadTs08(tsDownloadDTO);
	}

	@Override
	public int deleteTs08(TsDownloadDTO tsDownloadDTO) throws SQLException {
		return ts08Mapper.deleteTs08(tsDownloadDTO);
	}

	@Override
	public int uploadTs08(TsDownloadDTO tsDownloadDTO) throws SQLException {
		return ts08Mapper.uploadTs08(tsDownloadDTO);
	}

	@Override
	public int updateTs08(TsDownloadDTO tsDownloadDTO) throws SQLException {
		return ts08Mapper.updateTs08(tsDownloadDTO);
	}

	@Override
	public TsDownloadDTO selectDown08(TsDownloadDTO tsDownloadDTO) throws SQLException {
		return ts08Mapper.selectDown08(tsDownloadDTO);
	}
}