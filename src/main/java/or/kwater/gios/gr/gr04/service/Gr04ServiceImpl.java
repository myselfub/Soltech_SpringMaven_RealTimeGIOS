package or.kwater.gios.gr.gr04.service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.gr.dto.Gr04DTO;
import or.kwater.gios.gr.gr04.mapper.Gr04Mapper;

@Service("gr04Service")
public class Gr04ServiceImpl extends EgovAbstractServiceImpl implements Gr04Service {
	@Resource(name = "gr04Mapper")
	private Gr04Mapper gr04Mapper;

	@Override
	public List<Gr04DTO> selectGr040100List(Gr04DTO gr04dto) throws SQLException {
		return gr04Mapper.selectGr040100List(gr04dto);
	}

	@Override
	public Integer selectGr040100Seq(Gr04DTO gr04dto) throws SQLException {
		return gr04Mapper.selectGr040100Seq(gr04dto);
	}

	@Override
	public int insertExcelData(List<Gr04DTO> gr04dtos) throws Exception {
		int result = 0;
		List<Gr04DTO> list = gr04dtos;

		for (int i = 0; i < list.size(); i++) {
			Gr04DTO param = list.get(i);
			if (param != null) {
				if (param.getDbGbn().equalsIgnoreCase("I")) {
					// 장비
					// 설비
					// 설비 IP
					result += gr04Mapper.insertGr040100ExcelToJangbi(param);
					result += gr04Mapper.insertGr040100ExcelToSulbi(param);
					result += gr04Mapper.insertGr040100ExcelToSulbiIp(param);
				} else if (param.getDbGbn().equalsIgnoreCase("U")) {
					// 설비
					// 설비 IP
					result += gr04Mapper.insertGr040100ExcelToSulbi(param);
					result += gr04Mapper.insertGr040100ExcelToSulbiIp(param);
				} else if (param.getDbGbn().equalsIgnoreCase("D")) {
					// 설비
					// 설비 IP
					result += gr04Mapper.deleteGr040100ExcelToSulbi(param);
					result += gr04Mapper.deleteGr040100ExcelToSulbiIp(param);
				}
			}
		}

		return result;
	}

	@Override
	public int deleteGr040101Sulbi(Gr04DTO gr04dto) throws SQLException {
		return gr04Mapper.deleteGr040101Sulbi(gr04dto);
	}

	@Override
	public int deleteGr040101SulbiIp(Gr04DTO gr04dto) throws SQLException {
		return gr04Mapper.deleteGr040101SulbiIp(gr04dto);
	}

	@Override
	public int restoreGr040101Sulbi(Gr04DTO gr04dto) throws SQLException {
		return gr04Mapper.restoreGr040101Sulbi(gr04dto);
	}

	@Override
	public int restoreGr040101SulbiIp(Gr04DTO gr04dto) throws SQLException {
		return gr04Mapper.restoreGr040101SulbiIp(gr04dto);
	}

	@Override
	public int updateGr040101Sulbi(Gr04DTO gr04dto) throws SQLException {
		return gr04Mapper.updateGr040101Sulbi(gr04dto);
	}

	@Override
	public int updateGr040101SulbiIp(Gr04DTO gr04dto) throws SQLException {
		return gr04Mapper.updateGr040101SulbiIp(gr04dto);
	}

	@Override
	public int insertGr040101Sulbi(Gr04DTO gr04dto) throws SQLException {
		return gr04Mapper.insertGr040101Sulbi(gr04dto);
	}

	@Override
	public int insertGr040101SulbiIp(Gr04DTO gr04dto) throws SQLException {
		return gr04Mapper.insertGr040101SulbiIp(gr04dto);
	}

	@Override
	public Integer selectGr040101EquipNo(Gr04DTO gr04dto) throws SQLException {
		return gr04Mapper.selectGr040101EquipNo(gr04dto);
	}

	@Override
	public Map<String, Object> selectGr040101SulbiDetail(Gr04DTO gr04dto) throws SQLException {
		return gr04Mapper.selectGr040101SulbiDetail(gr04dto);
	}

	@Override
	public List<Gr04DTO> selectGr040102JangbiList(Gr04DTO gr04dto) throws SQLException {
		return gr04Mapper.selectGr040102JangbiList(gr04dto);
	}

	@Override
	public int insertJangbiExcelData(List<Gr04DTO> gr04dtos) throws Exception {
		int result = 0;
		List<Gr04DTO> list = new ArrayList<Gr04DTO>(gr04dtos);
		for (int i = 0; i < list.size(); i++) {
			Gr04DTO param = list.get(i);
			if (param != null) {
				if (param.getDbGbn().equalsIgnoreCase("I")) {
					result = gr04Mapper.insertGr040101Jangbi(param);
				} else if (param.getDbGbn().equalsIgnoreCase("U")) {
					result = gr04Mapper.updateGr040101JangbiHost(param);
				} else if (param.getDbGbn().equalsIgnoreCase("D")) {
					result = gr04Mapper.deleteGr040101Jangbi(param);
				}
			}
		}

		return result;
	}

	@Override
	public int insertGr040101Jangbi(Gr04DTO gr04dto) throws SQLException {
		return gr04Mapper.insertGr040101Jangbi(gr04dto);
	}

	@Override
	public int updateGr040101JangbiHost(Gr04DTO gr04dto) throws SQLException {
		return gr04Mapper.updateGr040101JangbiHost(gr04dto);
	}

	@Override
	public int deleteGr040101Jangbi(Gr04DTO gr04dto) throws SQLException {
		return gr04Mapper.deleteGr040101Jangbi(gr04dto);
	}

	@Override
	public int restoreGr040101Jangbi(Gr04DTO gr04dto) throws SQLException {
		return gr04Mapper.restoreGr040101Jangbi(gr04dto);
	}

	@Override
	public Integer selectGr040101SameJangbi(Gr04DTO gr04dto) throws SQLException {
		return gr04Mapper.selectGr040101SameJangbi(gr04dto);
	}

	@Override
	public List<Gr04DTO> selectGr040103GojangHistory(Gr04DTO gr04dto) throws SQLException {
		return gr04Mapper.selectGr040103GojangHistory(gr04dto);
	}

	@Override
	public List<Gr04DTO> selectGr040103IlboHistory(Gr04DTO gr04dto) throws SQLException {
		return gr04Mapper.selectGr040103IlboHistory(gr04dto);
	}

	@Override
	public List<Gr04DTO> selectGr040200GojangList(Gr04DTO gr04dto) throws SQLException {
		return gr04Mapper.selectGr040200GojangList(gr04dto);
	}

	@Override
	public int insertGojangExcelData(List<Gr04DTO> gr04dtos) throws Exception {
		int result = 0;
		List<Gr04DTO> list = gr04dtos;
		for (int i = 0; i < list.size(); i++) {
			Gr04DTO param = list.get(i);

			if (param.getDbGbn().equalsIgnoreCase("I")) {
				result = gr04Mapper.insertGr040200Gojang(param);
			} else if (param.getDbGbn().equalsIgnoreCase("U")) {
				result = gr04Mapper.updateGr040200Gojang(param);
			} else if (param.getDbGbn().equalsIgnoreCase("D")) {
				result = gr04Mapper.deleteGr040200Gojang(param);
			}
		}

		return result;
	}

	@Override
	public int insertGr040200Gojang(Gr04DTO gr04dto) throws SQLException {
		return gr04Mapper.insertGr040200Gojang(gr04dto);
	}

	@Override
	public int updateGr040200Gojang(Gr04DTO gr04dto) throws SQLException {
		return gr04Mapper.updateGr040200Gojang(gr04dto);
	}

	@Override
	public int deleteGr040200Gojang(Gr04DTO gr04dto) throws SQLException {
		return gr04Mapper.deleteGr040200Gojang(gr04dto);
	}

	@Override
	public Map<String, Object> selectGr040201GojangDetail(Gr04DTO gr04dto) throws SQLException {
		return gr04Mapper.selectGr040201GojangDetail(gr04dto);
	}

	@Override
	public List<Gr04DTO> selectGr040300List(Gr04DTO gr04dto) throws SQLException {
		return gr04Mapper.selectGr040300List(gr04dto);
	}

	@Override
	public Map<String, Object> selectGr040201LastSeq(Gr04DTO gr04dto) throws SQLException {
		return gr04Mapper.selectGr040201LastSeq(gr04dto);
	}

	@Override
	public int insertYeabiExcelData(List<Gr04DTO> gr04dtos) throws Exception {
		int result = 0;
		List<Gr04DTO> list = gr04dtos;
		for (int i = 0; i < list.size(); i++) {
			Gr04DTO param = list.get(i);
			if (param != null) {
				if (param.getDbGbn().equalsIgnoreCase("I")) {
					result = gr04Mapper.insertGr040301Yeabi(param);
				} else if (param.getDbGbn().equalsIgnoreCase("U")) {
					result = gr04Mapper.updateGr040301Yeabi(param);
				} else if (param.getDbGbn().equalsIgnoreCase("D")) {
					result = gr04Mapper.deleteGr040301Yeabi(param);
				}
			}
		}

		return result;
	}

	@Override
	public Map<String, Object> selectGr040301YeabiDetail(Gr04DTO gr04dto) throws SQLException {
		return gr04Mapper.selectGr040301YeabiDetail(gr04dto);
	}

	@Override
	public Integer selectGr040301HostCnt(Gr04DTO gr04dto) throws SQLException {
		return gr04Mapper.selectGr040301HostCnt(gr04dto);
	}

	@Override
	public int insertGr040301Yeabi(Gr04DTO gr04dto) throws SQLException {
		return gr04Mapper.insertGr040301Yeabi(gr04dto);
	}

	@Override
	public int updateGr040301Yeabi(Gr04DTO gr04dto) throws SQLException {
		return gr04Mapper.updateGr040301Yeabi(gr04dto);
	}

	@Override
	public int deleteGr040301Yeabi(Gr04DTO gr04dtos) throws SQLException {
		return gr04Mapper.deleteGr040301Yeabi(gr04dtos);
	}
}