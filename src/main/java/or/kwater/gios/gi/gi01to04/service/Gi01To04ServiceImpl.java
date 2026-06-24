package or.kwater.gios.gi.gi01to04.service;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.gi.dto.GridCustomDTO;
import or.kwater.gios.gi.dto.GridDataDTO;
import or.kwater.gios.gi.gi01to04.mapper.Gi01To04Mapper;
import or.kwater.gios.web.common.dto.GiosMenuDTO;
import or.kwater.gios.web.utils.MapMergeUtil;

@Service("gi01To04Service")
public class Gi01To04ServiceImpl extends EgovAbstractServiceImpl implements Gi01To04Service {
	private final String PREFIX = "gi";
	@Autowired
	private MapMergeUtil mapMergeUtil;
	@Resource(name = "gi01To04Mapper")
	private Gi01To04Mapper gi01To04Mapper;

	@Override
	public String selectGi01To04GbnCode(String gbn_code) throws SQLException {
		return gi01To04Mapper.selectGi01To04GbnCode(gbn_code);
	}

	@Override
	public List<GiosMenuDTO> selectGi01To04MenuList(String gbnNplant_code) throws SQLException {
		return gi01To04Mapper.selectGi01To04MenuList(gbnNplant_code);
	}

	@Override
	public Map<String, List<GridCustomDTO>> selectGi01To04GridColumnList(GridCustomDTO gridCustomDTO, String ymd)
			throws Exception {
		Map<String, List<GridCustomDTO>> result = new HashMap<>();
		List<String> tableCodeList = gi01To04Mapper.selectGi01To04TableCode(gridCustomDTO);
		for (String tableCode : tableCodeList) {
			gridCustomDTO.setTable_code(tableCode);
			List<GridCustomDTO> gridColumnList = gi01To04Mapper.selectGi01To04GridColumnList(gridCustomDTO);
			for (GridCustomDTO dto : gridColumnList) {
				if ("TABLE_NAME".equalsIgnoreCase(dto.getColumn_id())) {
					if (ymd != null && !"".equals(ymd)) {
						Date today = new Date();
						SimpleDateFormat sdfHH = new SimpleDateFormat("HH");
						SimpleDateFormat sdfmm = new SimpleDateFormat("mm");
						SimpleDateFormat sdfE = new SimpleDateFormat("E");
						String dspName = dto.getDsp_name();
						if (ymd.length() >= 4) {
							dspName = dspName.replace("yyyy", ymd.substring(0, 4));
							dspName = dspName.replace("yy", ymd.substring(2, 4));
						}
						if (ymd.length() >= 6) {
							dspName = dspName.replace("MM", ymd.substring(4, 6));
						}
						if (ymd.length() >= 8) {
							dspName = dspName.replace("dd", ymd.substring(6, 8));
						}
						dspName = dspName.replace("HH", sdfHH.format(today));
						dspName = dspName.replace("mm", sdfmm.format(today));
						dspName = dspName.replace("E", sdfE.format(today));
						dto.setDsp_name(dspName);
					}
					break;
				}
			}
			result.put("dataColumnList".concat(tableCode), gridColumnList);
		}

		return result;
	}

	@Override
	public Map<String, List<Map<String, String>>> selectGiData(GridDataDTO gridDataDTO) throws Exception {
		Map<String, List<Map<String, String>>> result = null;
		Map<String, String> option = new HashMap<String, String>();
		option.put("future", "true");
		option.put("cahngeValue", "true");
		option.put("changeType", "excel");

		if (option.get("future") != null && "true".equalsIgnoreCase(option.get("future"))) {
			option.put("future-date", gridDataDTO.getSearchDate());
		}
		String code = gridDataDTO.getGbn_code().concat(gridDataDTO.getPlant_code());

		String thisName = this.getClass().getName();
		String packageName = thisName.substring(0, thisName.indexOf(PREFIX.concat(".")) + PREFIX.concat(".").length());
		char[] prefixArr = PREFIX.toCharArray();
		prefixArr[0] = Character.toUpperCase(prefixArr[0]);
		String prefixClass = new String(prefixArr);
		Class<?> _class = null;
		try {
			_class = Class.forName(packageName.concat(PREFIX).concat(gridDataDTO.getGbn_code()).concat(".mapper.")
					.concat(prefixClass).concat(code).concat("Mapper"));
		} catch (ClassNotFoundException e) {
			System.err.println(this.getClass().getName() + " : Class Not Found");
			return null;
		}

		code = code.concat(gridDataDTO.getMenu_code());
		result = mapMergeUtil.callMapperAuto(code, gridDataDTO, _class, option);

		return result;
	}
}