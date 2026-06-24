package or.kwater.gios.tm.tm01to04.service;

import java.sql.SQLException;
import java.util.List;

import javax.annotation.Resource;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.tm.dto.TmTagListDTO;
import or.kwater.gios.tm.tm01to04.mapper.Tm01To04Mapper;

@Service("tm01To04Service")
public class Tm01To04ServiceImpl extends EgovAbstractServiceImpl implements Tm01To04Service {
	@Resource(name = "tm01To04Mapper")
	private Tm01To04Mapper tm01To04Mapper;

	@Override
	public List<TmTagListDTO> selectTm01To04TagList(TmTagListDTO tmTagListDTO) throws SQLException {
		return tm01To04Mapper.selectTm01To04TagList(tmTagListDTO);
	}

	@Override
	public List<TmTagListDTO> selectTm01To04TagGroup(TmTagListDTO tmTagListDTO) throws SQLException {
		return tm01To04Mapper.selectTm01To04TagGroup(tmTagListDTO);
	}

	@Deprecated
	@Override
	public List<TmTagListDTO> selectTm01To04GroupList(TmTagListDTO tmTagListDTO) throws SQLException {
		return tm01To04Mapper.selectTm01To04GroupList(tmTagListDTO);
	}

	@Deprecated
	@Override
	public List<TmTagListDTO> selectTm01To04GroupTag(TmTagListDTO tmTagListDTO) throws SQLException {
		return tm01To04Mapper.selectTm01To04GroupTag(tmTagListDTO);
	}

	@Override
	public List<TmTagListDTO> selectTmGrpRoot() throws SQLException {
		return tm01To04Mapper.selectTmGrpRoot();
	}

	@Override
	public List<TmTagListDTO> selectTmGrpGroupTag(TmTagListDTO tmTagListDTO) throws SQLException {
		return tm01To04Mapper.selectTmGrpGroupTag(tmTagListDTO);
	}

	@Override
	public List<TmTagListDTO> selectTmGrpTag(TmTagListDTO tmTagListDTO) throws SQLException {
		return tm01To04Mapper.selectTmGrpTag(tmTagListDTO);
	}

	@Override
	public int upsertTmGrp(List<TmTagListDTO> tmTagListDTOList) throws Exception {
		int insertCount = 0;
		if (tmTagListDTOList != null && !tmTagListDTOList.isEmpty()) {
			if (!StringUtils.isEmpty(tmTagListDTOList.get(0).getRoot())
					&& !StringUtils.isEmpty(tmTagListDTOList.get(0).getGroup_name())) {
				insertCount += tm01To04Mapper.deleteTmGrp(tmTagListDTOList.get(0));
			}
			if (!StringUtils.isEmpty(tmTagListDTOList.get(0).getTagname())) {
				insertCount += tm01To04Mapper.insertTmGrp(tmTagListDTOList);
			}
		}
		return insertCount;
	}

	@Override
	public int deleteTmGrp(TmTagListDTO tmTagListDTO) throws SQLException {
		return tm01To04Mapper.deleteTmGrp(tmTagListDTO);
	}
}