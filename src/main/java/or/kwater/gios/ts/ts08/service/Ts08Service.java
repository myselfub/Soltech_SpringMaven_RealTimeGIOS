package or.kwater.gios.ts.ts08.service;

import java.sql.SQLException;
import java.util.List;

import or.kwater.gios.ts.dto.TsDownloadDTO;

public interface Ts08Service {
	public List<TsDownloadDTO> selectTs08(TsDownloadDTO tsDownloadDTO) throws SQLException;

	public TsDownloadDTO selectTs08ByIdx(TsDownloadDTO tsDownloadDTO) throws SQLException;

	public int downloadTs08(TsDownloadDTO tsDownloadDTO) throws SQLException;

	public int deleteTs08(TsDownloadDTO tsDownloadDTO) throws SQLException;

	public int uploadTs08(TsDownloadDTO tsDownloadDTO) throws SQLException;

	public int updateTs08(TsDownloadDTO tsDownloadDTO) throws SQLException;

	public TsDownloadDTO selectDown08(TsDownloadDTO tsDownloadDTO) throws SQLException;
}