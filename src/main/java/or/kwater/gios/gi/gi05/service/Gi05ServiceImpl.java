package or.kwater.gios.gi.gi05.service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.gi.dto.GridCustomDTO;
import or.kwater.gios.gi.dto.GridDataDTO;
import or.kwater.gios.gi.gi01to04.service.Gi01To04Service;
import or.kwater.gios.gi.gi05.mapper.Gi05Mapper;

@Service("gi05Service")
public class Gi05ServiceImpl extends EgovAbstractServiceImpl implements Gi05Service {
	@Resource(name = "gi05Mapper")
	private Gi05Mapper gi05Mapper;
	@Resource(name = "gi01To04Service")
	private Gi01To04Service gi01To04Service;

	@Override
	public List<GridCustomDTO> selectGi05SbxList(GridCustomDTO gridCustomDTO) throws SQLException {
		return gi05Mapper.selectGi05SbxList(gridCustomDTO);
	}

	@Override
	public List<GridCustomDTO> selectGi05GridColumnList(GridCustomDTO gridCustomDTO) throws SQLException {
		gridCustomDTO.setMax_column_srt_y(gi05Mapper.selectGi05MaxColumnSrtY(gridCustomDTO));
		return gi05Mapper.selectGi05GridColumnList(gridCustomDTO);
	}

	@Override
	public List<GridCustomDTO> selectGi05GridColumnSubList(GridCustomDTO gridCustomDTO) throws SQLException {
		return gi05Mapper.selectGi05GridColumnSubList(gridCustomDTO);
	}

	@Override
	public List<GridCustomDTO> selectGi05CustomList(GridCustomDTO gridCustomDTO) throws SQLException {
		return gi05Mapper.selectGi05CustomList(gridCustomDTO);
	}

	@Override
	public List<Map<String, String>> selectGi05Data(String prefix, String ymd, String searchTo, String gbn_code,
			String plant_code, String menu_code, String table_code, Map<String, String> columnMapping)
			throws Exception {
		GridDataDTO gridDataDTO = new GridDataDTO();
		gridDataDTO.setPrefix(prefix);
		gridDataDTO.setSearchDate(ymd);
		if (searchTo != null && !"".equals(searchTo)) {
			gridDataDTO.setSearchFrom(ymd);
			gridDataDTO.setSearchTo(searchTo);
		} else {
			gridDataDTO.setSearchTo(ymd);
		}

		GridCustomDTO gridCustomDTO = new GridCustomDTO();
		gridCustomDTO.setGbn_code(gbn_code);
		gridCustomDTO = gi05Mapper.selectGi05MenuId(gridCustomDTO);
		gridDataDTO.setGbn_code(gridCustomDTO.getGbn_code());
		gridDataDTO.setPlant_code(plant_code);
		gridDataDTO.setMenu_code(menu_code);

		Map<String, List<Map<String, String>>> queryResult = gi01To04Service.selectGiData(gridDataDTO);
		List<Map<String, String>> result = new ArrayList<Map<String, String>>();
		if (queryResult != null) {
			for (String queryKey : queryResult.keySet()) {
				if (!queryKey.contains(String.valueOf(table_code))) {
					// queryResult.remove(queryKey);
				} else {
					List<Map<String, String>> queryMapList = queryResult.get(queryKey);
					for (Map<String, String> queryMap : queryMapList) {
						Map<String, String> resultMap = new HashMap<String, String>();
						for (String columnKey : columnMapping.keySet()) {
							String[] columnKeySplit = columnKey.split("_");
							String queryMapKey = "gi_y_" + columnKeySplit[columnKeySplit.length - 1];
							if (queryMap.get(queryMapKey) != null) {
								resultMap.put(columnMapping.get(columnKey), queryMap.get(queryMapKey));
							} else if (queryMap.get(columnKey) != null) {
								resultMap.put(columnMapping.get(columnKey), queryMap.get(columnKey));
							} else {
								resultMap.put(columnMapping.get(columnKey), "");
							}
						}
						result.add(resultMap);
					}
				}
			}
		}

		return result;
	}

	@Override
	public GridCustomDTO selectGi05CustomCount(GridCustomDTO gridCustomDTO) throws SQLException {
		return gi05Mapper.selectGi05CustomCount(gridCustomDTO);
	}

	@Override
	public int deleteInsertGi05(List<GridCustomDTO> gridCustomDTOList) throws Exception {
		int insertCount = 0;
		if (gridCustomDTOList != null && !gridCustomDTOList.isEmpty()) {
			if (gridCustomDTOList.get(0).getCustom_no() != null) {
				insertCount += gi05Mapper.deleteGi05(gridCustomDTOList.get(0));
			}
			if (!StringUtils.isEmpty(gridCustomDTOList.get(0).getColumn_id())) {
				insertCount += gi05Mapper.insertGi05(gridCustomDTOList);
			}
		}
		return insertCount;
	}
}