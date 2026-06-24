package or.kwater.gios.ts.ts08.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.ts.dto.TsDownloadDTO;

@Mapper
public interface Ts08Mapper {
	public List<TsDownloadDTO> selectTs08(TsDownloadDTO tsDownloadDTO) throws SQLException;

	public TsDownloadDTO selectTs08ByIdx(TsDownloadDTO tsDownloadDTO) throws SQLException;

	public int downloadTs08(TsDownloadDTO tsDownloadDTO) throws SQLException;

	public int deleteTs08(TsDownloadDTO tsDownloadDTO) throws SQLException;

	public int uploadTs08(TsDownloadDTO tsDownloadDTO) throws SQLException;

	public int updateTs08(TsDownloadDTO tsDownloadDTO) throws SQLException;

	public TsDownloadDTO selectDown08(TsDownloadDTO tsDownloadDTO) throws SQLException;
}