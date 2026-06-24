package or.kwater.gios.ts.ts01to07.mapper;

import java.sql.SQLException;
import java.util.List;

import egovframework.rte.psl.dataaccess.mapper.Mapper;
import or.kwater.gios.ts.dto.TsAlarmDTO;
import or.kwater.gios.ts.dto.TsGiosMntnDTO;
import or.kwater.gios.ts.dto.TsMemoDTO;
import or.kwater.gios.ts.dto.TsWorkBoardDTO;
import or.kwater.gios.ts.dto.TsWorkChgHistoryDTO;
import or.kwater.gios.ts.dto.TsWorkSetDTO;

@Mapper
public interface Ts01To07Mapper {
	public String selectTs01To07AreaCode(String gbn_code) throws SQLException;

	public String selectTs01To07Title(String gbn_code) throws SQLException;

	public TsWorkChgHistoryDTO selectTs01To07History(TsWorkChgHistoryDTO tsWorkChgHistoryDTO) throws SQLException;

	public TsWorkChgHistoryDTO selectTs01To07History2(TsWorkChgHistoryDTO tsWorkChgHistoryDTO) throws SQLException;

	public int upsertTs01To07History(TsWorkChgHistoryDTO tsWorkChgHistoryDTO) throws SQLException;

	public TsWorkBoardDTO selectTs01To07Board(TsWorkBoardDTO tsWorkBoardDTO) throws SQLException;

	public int upsertTs01To07Board(TsWorkBoardDTO tsWorkBoardDTO) throws SQLException;

	public List<TsGiosMntnDTO> selectTs01To07Mntn(TsGiosMntnDTO tsGiosMntnDTO) throws SQLException;

	public int upsertTs01To07Mntn(TsGiosMntnDTO tsGiosMntnDTO) throws SQLException;

	public TsWorkSetDTO selectTsHistoryPrev(TsWorkSetDTO tsWorkSetDTO) throws SQLException;

	public TsWorkSetDTO selectTsHistoryNext(TsWorkSetDTO tsWorkSetDTO) throws SQLException;

	public TsWorkChgHistoryDTO selectHistory(TsWorkSetDTO tsWorkSetDTO) throws SQLException;

	public TsMemoDTO selectMemoDetail(TsMemoDTO tsMemoDTO) throws SQLException;

	public List<TsMemoDTO> selectMemoList(TsMemoDTO tsMemoDTO) throws SQLException;

	public TsMemoDTO selectMemoId() throws SQLException;

	public int insertMemo(TsMemoDTO tsMemoDTO) throws SQLException;

	public int deleteMemo(TsMemoDTO tsMemoDTO) throws SQLException;

	public int updateMemo(TsMemoDTO tsMemoDTO) throws SQLException;

	public int checkupdateMemo(TsMemoDTO tsMemoDTO) throws SQLException;

	public TsMemoDTO selectWorkGroupMember(TsMemoDTO tsMemoDTO) throws SQLException;

	public TsWorkChgHistoryDTO selectCountData(TsWorkChgHistoryDTO tsWorkChgHistoryDTO) throws SQLException;

	public TsWorkChgHistoryDTO selectTsData2(TsWorkChgHistoryDTO tsWorkChgHistoryDTO) throws SQLException;

	public TsWorkChgHistoryDTO selectTsData3(TsWorkChgHistoryDTO tsWorkChgHistoryDTO) throws SQLException;

	public TsWorkChgHistoryDTO selectTsData4(TsWorkChgHistoryDTO tsWorkChgHistoryDTO) throws SQLException;

	public List<TsAlarmDTO> selectAlarmList(TsAlarmDTO tsAlarmDTO) throws SQLException;
}