package or.kwater.gios.rt.rt05.service;

import java.sql.SQLException;
import java.util.List;

import javax.annotation.Resource;

import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.session.SqlSession;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.rt.dto.Rt05DTO;
import or.kwater.gios.rt.rt05.mapper.Rt05Mapper;
import or.kwater.gios.web.common.dto.GiosMenuDTO;

@Service("rt05Service")
public class Rt05ServiceImpl extends EgovAbstractServiceImpl implements Rt05Service {
	@Resource(name = "rt05Mapper")
	private Rt05Mapper rt05Mapper;
	@Resource(name = "sqlSession")
	private SqlSession sqlSession;

	@Override
	public List<GiosMenuDTO> selectRt05MenuNGbnList(GiosMenuDTO giosMenuDTO) throws Exception {
		List<GiosMenuDTO> giosMenuDTOList = rt05Mapper.selectRt05MenuNGbnList(giosMenuDTO);
		if (giosMenuDTOList == null || giosMenuDTOList.isEmpty() || "4".equals(giosMenuDTOList.get(0).getMenu_lvl())) {
			giosMenuDTOList = rt05Mapper.selectRt05PlantList(giosMenuDTO);
		}
		return giosMenuDTOList;
	}

	@Override
	public List<GiosMenuDTO> selectRt05CustomList(Rt05DTO rt05DTO) throws SQLException {
		return rt05Mapper.selectRt05CustomList(rt05DTO);
	}

	@Override
	public Rt05DTO selectRt05CustomCount(Rt05DTO rt05DTO) throws SQLException {
		return rt05Mapper.selectRt05CustomCount(rt05DTO);
	}

	@Override
	public int deleteInsertRt05(List<Rt05DTO> rt05DTOList) throws Exception {
		int insertCount = 0;
		if (rt05DTOList != null && !rt05DTOList.isEmpty()) {
			if (rt05DTOList.get(0).getCustom_no() != null) {
				insertCount += rt05Mapper.deleteRt05(rt05DTOList.get(0));
			}
			if (!StringUtils.isEmpty(rt05DTOList.get(0).getLayout_id())) {
				insertCount += rt05Mapper.insertRt05(rt05DTOList);
			}
		}
		return insertCount;
	}
}