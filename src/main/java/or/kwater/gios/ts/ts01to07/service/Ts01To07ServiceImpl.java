package or.kwater.gios.ts.ts01to07.service;

import java.sql.SQLException;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.ts.dto.TsAlarmDTO;
import or.kwater.gios.ts.dto.TsGiosMntnDTO;
import or.kwater.gios.ts.dto.TsMemoDTO;
import or.kwater.gios.ts.dto.TsWorkBoardDTO;
import or.kwater.gios.ts.dto.TsWorkChgHistoryDTO;
import or.kwater.gios.ts.dto.TsWorkSetDTO;
import or.kwater.gios.ts.ts01to07.mapper.Ts01To07Mapper;

@Service("ts01To07Service")
public class Ts01To07ServiceImpl extends EgovAbstractServiceImpl implements Ts01To07Service {
	@Resource(name = "ts01To07Mapper")
	private Ts01To07Mapper ts01To07Mapper;

	@Override
	public String selectTs01To07AreaCode(String gbn_code) throws SQLException {
		return ts01To07Mapper.selectTs01To07AreaCode(gbn_code);
	}

	@Override
	public String selectTs01To07Title(String gbn_code) throws SQLException {
		return ts01To07Mapper.selectTs01To07Title(gbn_code);
	}

	@Override
	public TsWorkChgHistoryDTO selectTs01To07History(TsWorkChgHistoryDTO tsWorkChgHistoryDTO) throws SQLException {
		return ts01To07Mapper.selectTs01To07History(tsWorkChgHistoryDTO);
	}

	@Override
	public TsWorkChgHistoryDTO selectTs01To07History2(TsWorkChgHistoryDTO tsWorkChgHistoryDTO) throws SQLException {
		return ts01To07Mapper.selectTs01To07History2(tsWorkChgHistoryDTO);
	}

	@Override
	public int upsertTs01To07History(TsWorkChgHistoryDTO tsWorkChgHistoryDTO) throws SQLException {
		return ts01To07Mapper.upsertTs01To07History(tsWorkChgHistoryDTO);
	}

	@Override
	public TsWorkBoardDTO selectTs01To07Board(TsWorkBoardDTO tsWorkBoardDTO) throws SQLException {
		return ts01To07Mapper.selectTs01To07Board(tsWorkBoardDTO);
	}

	@Override
	public int upsertTs01To07Board(TsWorkBoardDTO tsWorkBoardDTO) throws SQLException {
		return ts01To07Mapper.upsertTs01To07Board(tsWorkBoardDTO);
	}

	@Override
	public List<TsGiosMntnDTO> selectTs01To07Mntn(TsGiosMntnDTO tsGiosMntnDTO) throws SQLException {
		return ts01To07Mapper.selectTs01To07Mntn(tsGiosMntnDTO);
	}

	@Override
	public int upsertTs01To07Mntn(TsGiosMntnDTO tsGiosMntnDTO) throws SQLException {
		return ts01To07Mapper.upsertTs01To07Mntn(tsGiosMntnDTO);
	}

	@Override
	public TsWorkChgHistoryDTO selectHistory(TsWorkSetDTO tsWorkSetDTO) throws SQLException {
		return ts01To07Mapper.selectHistory(tsWorkSetDTO);
	}

	@Override
	public TsWorkSetDTO selectTsHistoryPrev(TsWorkSetDTO tsWorkSetDTO) throws SQLException {
		return ts01To07Mapper.selectTsHistoryPrev(tsWorkSetDTO);
	}

	@Override
	public TsWorkSetDTO selectTsHistoryNext(TsWorkSetDTO tsWorkSetDTO) throws SQLException {
		return ts01To07Mapper.selectTsHistoryNext(tsWorkSetDTO);
	}

	@Override
	public List<TsMemoDTO> selectMemoList(TsMemoDTO tsMemoDTO) throws SQLException {
		return ts01To07Mapper.selectMemoList(tsMemoDTO);
	}

	@Override
	public int insertMemo(TsMemoDTO tsMemoDTO) throws SQLException {
		return ts01To07Mapper.insertMemo(tsMemoDTO);
	}

	@Override
	public TsMemoDTO selectMemoDetail(TsMemoDTO tsMemoDTO) throws SQLException {
		return ts01To07Mapper.selectMemoDetail(tsMemoDTO);
	}

	@Override
	public TsMemoDTO selectMemoId() throws SQLException {
		return ts01To07Mapper.selectMemoId();
	}

	@Override
	public int deleteMemo(TsMemoDTO tsMemoDTO) throws SQLException {
		return ts01To07Mapper.deleteMemo(tsMemoDTO);
	}

	@Override
	public int updateMemo(TsMemoDTO tsMemoDTO) throws SQLException {
		return ts01To07Mapper.updateMemo(tsMemoDTO);
	}

	@Override
	public int checkupdateMemo(TsMemoDTO tsMemoDTO) throws SQLException {
		return ts01To07Mapper.checkupdateMemo(tsMemoDTO);
	}

	@Override
	public TsMemoDTO selectWorkGroupMember(TsMemoDTO tsMemoDTO) throws SQLException {
		return ts01To07Mapper.selectWorkGroupMember(tsMemoDTO);
	}

	@Override
	public TsWorkChgHistoryDTO selectCountData(TsWorkChgHistoryDTO tsWorkChgHistoryDTO) throws SQLException {
		return ts01To07Mapper.selectCountData(tsWorkChgHistoryDTO);
	}

	@Override
	public TsWorkChgHistoryDTO selectTsData2(TsWorkChgHistoryDTO tsWorkChgHistoryDTO) throws SQLException {
		return ts01To07Mapper.selectTsData2(tsWorkChgHistoryDTO);
	}

	@Override
	public TsWorkChgHistoryDTO selectTsData3(TsWorkChgHistoryDTO tsWorkChgHistoryDTO) throws SQLException {
		return ts01To07Mapper.selectTsData3(tsWorkChgHistoryDTO);
	}

	@Override
	public TsWorkChgHistoryDTO selectTsData4(TsWorkChgHistoryDTO tsWorkChgHistoryDTO) throws SQLException {
		return ts01To07Mapper.selectTsData4(tsWorkChgHistoryDTO);
	}

	@Override
	public List<TsAlarmDTO> selectAlarmList(TsAlarmDTO tsAlarmDTO) throws SQLException {
		return ts01To07Mapper.selectAlarmList(tsAlarmDTO);
	}
}