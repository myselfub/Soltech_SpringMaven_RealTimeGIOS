package or.kwater.gios.sr.sr01.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.annotation.Resource;
import javax.validation.Valid;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.github.rkpunjal.sqlsafe.SQLInjectionSafe;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import or.kwater.gios.sr.dto.Sr00DTO;
import or.kwater.gios.sr.dto.Sr01DTO;
import or.kwater.gios.sr.sr01.mapper.Sr01Mapper;

@Service("sr01Service")
public class Sr01ServiceImpl extends EgovAbstractServiceImpl implements Sr01Service {
	@Resource(name = "sr01Mapper")
	private Sr01Mapper sr01Mapper;
	@Autowired
	private SqlSessionFactory sqlSessionFactory;

	@Override
	public List<Sr00DTO> selectSr00PlantCodeList(Sr00DTO sr00DTO) throws SQLException {
		return sr01Mapper.selectSr00PlantCodeList(sr00DTO);
	}

	@Override
	public List<Sr00DTO> selectSr00TabList(Sr00DTO sr00DTO) throws SQLException {
		return sr01Mapper.selectSr00TabList(sr00DTO);
	}

	@Override
	public List<Sr01DTO> selectSr0101MList(Sr00DTO sr00DTO) throws SQLException {
		return sr01Mapper.selectSr0101MList(sr00DTO);
	}

	@Override
	public List<Sr01DTO> selectSr0101HList(Sr00DTO sr00DTO) throws SQLException {
		return sr01Mapper.selectSr0101HList(sr00DTO);
	}

	@Override
	public List<Sr01DTO> selectSr0101DList(Sr00DTO sr00DTO) throws SQLException {
		return sr01Mapper.selectSr0101DList(sr00DTO);
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Map<String, Object>> selectSr0101HourList(@SQLInjectionSafe @Valid Sr01DTO sr01DTO, boolean cell)
			throws Exception {
		// List<Map<String, Object>> result =
		// sr01Mapper.selectSr0101HourList(sr01dto);
		if (sr01DTO == null) {
			return new ArrayList<Map<String, Object>>();
		}
		int tableCount = 0;
		StringBuffer buffer = new StringBuffer();
		buffer.append("SELECT ");
		buffer.append("MIN(id) OVER() first_cnt, ");
		buffer.append("MAX(id) OVER() last_cnt, ");
		buffer.append("B.* ");
		buffer.append("FROM (");
		buffer.append("SELECT ");
		buffer.append("MAX(ROWNUM) OVER() AS total_cnt, ");
		buffer.append("ROWNUM AS id, ");
		buffer.append("A0.\"시간\" AS \"시간\", ");
		buffer.append("${SELECT_COLUMN} ");
		buffer.append("FROM ");

		Map<String, String> indexSortMap = new HashMap<String, String>();
		Map<String, Object> unitMap = sr01DTO.getDataMap();
		if (unitMap != null) {
			for (String unitKey : unitMap.keySet()) {
				Map<String, Object> plantMap = (Map<String, Object>) unitMap.get(unitKey);
				for (String plantKey : plantMap.keySet()) {
					String tablePrefix = "A" + tableCount++;
					if (tableCount > 1) {
						buffer.append(" LEFT JOIN ");
					}
					Map<String, Object> indexMap = (Map<String, Object>) plantMap.get(plantKey);
					List<String> tagList = new ArrayList<String>();
					buffer.append("(SELECT ");
					if (!"DAP".equals(unitKey.toUpperCase())) {
						buffer.append("TO_CHAR(f_date,'YYYYMMDDHH24') AS 시간, ");
						for (String indexKey : indexMap.keySet()) {
							Map<String, Object> labelMap = (Map<String, Object>) indexMap.get(indexKey);
							for (String labelKey : labelMap.keySet()) {
								labelKey = labelKey.replace("&lt;BR&gt;", "");
								indexSortMap.put(indexKey, tablePrefix.concat(".\"").concat(labelKey).concat("\", "));
								buffer.append("NVL(");
								buffer.append("TO_CHAR(");
								buffer.append("ROUND(");
								buffer.append("MAX(");
								buffer.append("CASE ");
								buffer.append("WHEN F_ITEM = '");
								buffer.append(labelMap.get(labelKey));
								buffer.append("' THEN f_value END), ");
								buffer.append("2), 'FM999,999,999,990.00'), 'N/A') ");
								buffer.append("AS \"");
								buffer.append(labelKey);
								buffer.append("\", ");
								tagList.add((String) labelMap.get(labelKey));
							}
						}
						if (buffer.lastIndexOf(", ") == buffer.length() - ", ".length()) {
							buffer.delete(buffer.lastIndexOf(", "), buffer.length());
						}
						buffer.append(" FROM ");
						buffer.append(sr01DTO.getSchemaName());
						buffer.append(".T_RAW_TABLE ");
						buffer.append("WHERE F_ITEM IN (");
						for (int i = 0; i < tagList.size(); i++) {
							buffer.append(tagList.get(i));
							if (i < tagList.size() - 1) {
								buffer.append(", ");
							}
						}
						if (tagList != null && tagList.size() == 0) {
							buffer.append("''");
						}
						buffer.append(") ");
						buffer.append("AND f_date BETWEEN TO_DATE('");
						buffer.append(sr01DTO.getSearchFrom());
						buffer.append("', 'YYYYMMDDHH24') ");
						buffer.append("AND TO_DATE('");
						buffer.append(sr01DTO.getSearchTo());
						buffer.append("', 'YYYYMMDDHH24') ");
						buffer.append("AND f_dam = '");
						buffer.append(plantKey.replaceAll("[0-9]", ""));
						buffer.append("' GROUP BY TO_CHAR(f_date, 'YYYYMMDDHH24')");
					} else if ("DAP".equals(unitKey.toUpperCase())) {
						buffer.append("CASE ");
						buffer.append("WHEN SUBSTR(obsdh, -2) = '24' ");
						buffer.append("THEN TO_CHAR(");
						buffer.append("TO_DATE(");
						buffer.append("SUBSTR(obsdh, 1, 8), 'YYYYMMDD') + 1, 'YYYYMMDDHH24') ");
						buffer.append("ELSE obsdh END AS 시간, ");
						for (String indexKey : indexMap.keySet()) {
							Map<String, Object> labelMap = (Map<String, Object>) indexMap.get(indexKey);
							for (String labelKey : labelMap.keySet()) {
								labelKey = labelKey.replace("&lt;BR&gt;", "");
								indexSortMap.put(indexKey, tablePrefix.concat(".\"").concat(labelKey).concat("\", "));
								buffer.append("NVL(");
								buffer.append("TO_CHAR(");
								buffer.append("ROUND(");
								buffer.append(labelMap.get(labelKey));
								buffer.append(", 2), 'FM999,999,999,990.00'), 'N/A') ");
								buffer.append("AS \"");
								buffer.append(labelKey);
								buffer.append("\", ");
								tagList.add((String) labelMap.get(labelKey));
							}
						}
						if (buffer.lastIndexOf(", ") == buffer.length() - ", ".length()) {
							buffer.delete(buffer.lastIndexOf(", "), buffer.length());
						}
						buffer.append(" FROM EXTGIOS.DUBHRDAMIF ");
						buffer.append("WHERE ");
						buffer.append("obsdh BETWEEN (");
						buffer.append("CASE ");
						buffer.append("WHEN SUBSTR('");
						buffer.append(sr01DTO.getSearchFrom());
						buffer.append("', -2) = '00' ");
						buffer.append("THEN TO_CHAR(");
						buffer.append("TO_DATE(");
						buffer.append("SUBSTR('");
						buffer.append(sr01DTO.getSearchFrom());
						buffer.append("', 1, 8), 'YYYYMMDD') - 1, 'YYYYMMDD') || '24' ");
						buffer.append("ELSE '");
						buffer.append(sr01DTO.getSearchFrom());
						buffer.append("' END) ");
						buffer.append("AND '");
						buffer.append(sr01DTO.getSearchTo());
						buffer.append("' AND damcd = '");
						if (sr01DTO.getDataAddMap() != null) {
							Map<String, String> plantCodeMap = (Map<String, String>) sr01DTO.getDataAddMap()
									.get("plant_code");
							if (plantCodeMap != null) {
								buffer.append(plantCodeMap.get(plantKey.replaceAll("[0-9]", "")));
							}
						}
						buffer.append("'");
					}
					buffer.append(") ".concat(tablePrefix).concat(" "));
					if (tableCount > 1) {
						buffer.append(" ON A" + (tableCount - 2) + ".시간 = " + tablePrefix + ".시간 ");
					}
				}
			}
		}
		/*
		 * if (buffer.lastIndexOf("LEFT JOIN ") == buffer.length() -
		 * "LEFT JOIN ".length()) {
		 * buffer.delete(buffer.lastIndexOf("LEFT JOIN "), buffer.length()); }
		 */
		buffer.append(") B ");
		if (!cell) {
			buffer.append("WHERE id BETWEEN ");
			buffer.append(sr01DTO.getPageNo());
			buffer.append(" * 30 - 29 AND ");
			buffer.append(sr01DTO.getPageNo());
			buffer.append(" * 30 ");
		}
		buffer.append("ORDER BY 시간");

		String selectColumn = "";
		String query = buffer.toString();
		for (String sortedColumn : indexSortMap.keySet().stream().sorted().collect(Collectors.toList())) {
			selectColumn += indexSortMap.get(sortedColumn);
		}
		selectColumn = selectColumn.substring(0, selectColumn.length() - ", ".length());
		query = query.replace("${SELECT_COLUMN}", selectColumn);

		List<Map<String, Object>> result = excuteQuery(query);
		for (Map<String, Object> item : result) {
			// 시간
			if (item.containsKey("시간")) {
				String value = item.get("시간").toString().substring(0, 4) + "년 ";
				value += item.get("시간").toString().substring(4, 6) + "월 ";
				value += item.get("시간").toString().substring(6, 8) + "일 ";
				value += item.get("시간").toString().substring(8) + "시";
				item.remove("시간");
				item.put("시간", value);
			}
		}

		return result;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Map<String, Object>> selectSr0101DayList(@SQLInjectionSafe @Valid Sr01DTO sr01DTO, boolean cell)
			throws Exception {
		// List<Map<String, Object>> result =
		// sr01Mapper.selectSr0101DayList(sr01dto);
		if (sr01DTO == null) {
			return new ArrayList<Map<String, Object>>();
		}
		int tableCount = 0;
		int dapCout = 2;
		StringBuffer buffer = new StringBuffer();
		buffer.append("WITH basetime AS (");
		buffer.append("SELECT ");
		buffer.append("TO_CHAR(");
		buffer.append("TO_DATE(");
		buffer.append(sr01DTO.getSearchFrom());
		buffer.append(", 'YYYYMMDD') + (LEVEL-1), ");
		buffer.append("'YYYYMMDD') ");
		buffer.append("AS \"시간\" ");
		buffer.append("FROM ");
		buffer.append("dual ");
		buffer.append("CONNECT BY LEVEL <= ");
		buffer.append("(TO_DATE(");
		buffer.append(sr01DTO.getSearchTo());
		buffer.append(", 'YYYYMMDD') - TO_DATE(");
		buffer.append(sr01DTO.getSearchFrom());
		buffer.append(", 'YYYYMMDD')) + 1)");
		buffer.append("SELECT ");
		buffer.append("MIN(id) OVER() AS first_cnt, ");
		buffer.append("MAX(id) OVER() AS last_cnt, ");
		buffer.append("total_cnt, ");
		buffer.append("id, ");
		buffer.append("\"시간\", ");
		buffer.append("${SELECT_COLUMN_OUTTER} ");
		buffer.append("FROM (");
		buffer.append("SELECT ");
		buffer.append("ROWNUM AS id, ");
		buffer.append("MAX(ROWNUM) OVER() AS total_cnt, ");
		buffer.append("T1.\"시간\", ");
		buffer.append("${SELECT_COLUMN} ");
		buffer.append("FROM ");
		buffer.append("basetime T1 ");
		buffer.append("LEFT JOIN ");
		Map<String, String> indexSortMap = new HashMap<String, String>();
		Map<String, Object> unitMap = sr01DTO.getDataMap();
		if (unitMap != null) {
			for (String unitKey : unitMap.keySet()) {
				Map<String, Object> plantMap = (Map<String, Object>) unitMap.get(unitKey);
				for (String plantKey : plantMap.keySet()) {
					Map<String, Object> indexMap = (Map<String, Object>) plantMap.get(plantKey);
					if (!"DAP".equals(unitKey.toUpperCase())) {
						for (String indexKey : indexMap.keySet()) {
							String tablePrefix = "A" + tableCount++;
							Map<String, Object> labelMap = (Map<String, Object>) indexMap.get(indexKey);
							for (String labelKey : labelMap.keySet()) {
								String table_name = "";
								if (sr01DTO.getDataAddMap() != null) {
									Map<String, String> tableNameMap = (Map<String, String>) sr01DTO.getDataAddMap()
											.get("table_name");
									if (tableNameMap != null) {
										table_name = tableNameMap.get((String) labelMap.get(labelKey));
									}
								}
								labelKey = labelKey.replace("&lt;BR&gt;", "");
								if (tableCount > 1) {
									buffer.append(" LEFT JOIN ");
								}
								buffer.append("(SELECT ");
								buffer.append("YMD, ");
								if (labelMap.get(labelKey) != null
										&& "hh__mm".equals((String) labelMap.get(labelKey))) {
									buffer.append("NVL(");
									buffer.append("TO_CHAR(");
									buffer.append("hh || ':' || mm");
									buffer.append("), 'N/A') ");
									buffer.append("AS \"");
									buffer.append(labelKey);
									buffer.append("\" ");
									indexSortMap.put(indexKey,
											tablePrefix.concat(".\"").concat(labelKey).concat("\", "));
								} else {
									buffer.append("NVL(");
									buffer.append("TO_CHAR(");
									buffer.append("ROUND(");
									buffer.append(labelMap.get(labelKey));
									buffer.append(", 2), 'FM999,999,999,990.00'), 'N/A') ");
									buffer.append("AS \"");
									buffer.append(labelKey);
									buffer.append("\" ");
									indexSortMap.put(indexKey,
											tablePrefix.concat(".\"").concat(labelKey).concat("\", "));
								}
								buffer.append(" FROM ");
								buffer.append(sr01DTO.getSchemaName());
								buffer.append(".");
								buffer.append(table_name);
								buffer.append(" WHERE ");
								buffer.append("dam_cd = '");
								buffer.append(plantKey.replaceAll("[0-9]", ""));
								buffer.append("' AND ymd BETWEEN '");
								buffer.append(sr01DTO.getSearchFrom());
								buffer.append("' AND '");
								buffer.append(sr01DTO.getSearchTo());
								buffer.append("' AND GUBUN = ");
								//buffer.append(unitKey.substring(2));
								if ("2".equals(plantKey.substring(2))) {
									buffer.append("2");
								} else {
									buffer.append("1");
								}
								if ("T_G10005".equals(table_name.toUpperCase()) || "T_G20001".equals(table_name.toUpperCase())) {
									buffer.append(" AND NO = ");
									buffer.append(unitKey.substring(2));
								}
								buffer.append(") ");
								buffer.append(tablePrefix);
								buffer.append(" ON T1.시간 = " + tablePrefix + ".YMD ");
							}
						}
					} else if ("DAP".equals(unitKey.toUpperCase())) {
						String plant_code = "";
						if (sr01DTO.getDataAddMap() != null) {
							Map<String, String> plantCodeMap = (Map<String, String>) sr01DTO.getDataAddMap()
									.get("plant_code");
							if (plantCodeMap != null) {
								plant_code = plantCodeMap.get(plantKey);
							}
						}
						if (tableCount >= 1) {
							buffer.append(" LEFT JOIN ");
						}
						buffer.append("(SELECT ");
						buffer.append("obsymd AS YMD, ");
						for (String indexKey : indexMap.keySet()) {
							Map<String, Object> labelMap = (Map<String, Object>) indexMap.get(indexKey);
							for (String labelKey : labelMap.keySet()) {
								labelKey = labelKey.replace("&lt;BR&gt;", "");
								indexSortMap.put(indexKey, "T" + String.valueOf(dapCout).concat(".\"").concat(labelKey).concat("\", "));
								buffer.append("NVL(");
								buffer.append("[DBSCHEMA].FN_SET_FM(");
								buffer.append(labelMap.get(labelKey));
								buffer.append(", 2), ");
								buffer.append("'N/A') ");
								buffer.append("AS \"");
								buffer.append(labelKey);
								buffer.append("\", ");
							}
						}
						if (buffer.lastIndexOf(", ") == buffer.length() - ", ".length()) {
							buffer.delete(buffer.lastIndexOf(", "), buffer.length());
						}
						buffer.append(" FROM ");
						buffer.append("[DBSCHEMA].DUADTDAMIF ");
						buffer.append("WHERE ");
						buffer.append("obsymd ");
						buffer.append("BETWEEN '");
						buffer.append(sr01DTO.getSearchFrom());
						buffer.append("' AND '");
						buffer.append(sr01DTO.getSearchTo());
						buffer.append("' ");
						if ("1012110".equals(plant_code)) {
							buffer.append("AND damcd = '4204612' ");
						} else if (!"1012110".equals(plant_code)) {
							buffer.append("AND damcd = '");
							buffer.append(plant_code);
							buffer.append("' ");
						}
						buffer.append(") T" + dapCout + " ");
						buffer.append("ON T1.시간 = T" + dapCout + ".ymd ");
						dapCout++;
					}
				}
			}
		}
		buffer.append(") ");
		if (!cell) {
			buffer.append("WHERE id BETWEEN ");
			buffer.append(sr01DTO.getPageNo());
			buffer.append(" * 30 - 29 AND ");
			buffer.append(sr01DTO.getPageNo());
			buffer.append(" * 30 ");
		}
		buffer.append("ORDER BY 시간");

		String selectColumn = "";
		String selectColumnOutter = "";
		String query = buffer.toString();
		for (String sortedColumn : indexSortMap.keySet().stream().sorted().collect(Collectors.toList())) {
			String column = indexSortMap.get(sortedColumn);
			selectColumn += column;
			selectColumnOutter += column.substring(column.indexOf(".") + 1);
		}
		selectColumn = selectColumn.substring(0, selectColumn.length() - ", ".length());
		query = query.replace("${SELECT_COLUMN}", selectColumn);
		selectColumnOutter = selectColumnOutter.substring(0, selectColumnOutter.length() - ", ".length());
		query = query.replace("${SELECT_COLUMN_OUTTER}", selectColumnOutter);

		List<Map<String, Object>> result = excuteQuery(query);
		for (Map<String, Object> item : result) {
			// 시간
			if (item.containsKey("시간")) {
				String value = item.get("시간").toString().substring(0, 4) + "년 ";
				value += item.get("시간").toString().substring(4, 6) + "월 ";
				value += item.get("시간").toString().substring(6, 8) + "일 ";
				item.remove("시간");
				item.put("시간", value);
			}
		}

		return result;
	}

	@Override
	public List<Sr01DTO> selectSr0102List(Sr00DTO sr00DTO) throws SQLException {
		return sr01Mapper.selectSr0102List(sr00DTO);
	}

	private List<Map<String, Object>> excuteQuery(String query) throws SQLException {
		if (query == null || "".equals(query)) {
			return new ArrayList<Map<String, Object>>();
		}
		List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
		SqlSession sqlSession = sqlSessionFactory.openSession();
		Connection conn = sqlSession.getConnection();
		try (PreparedStatement pstmt = conn.prepareStatement(query)) {
			try (ResultSet rs = pstmt.executeQuery()) {
				ResultSetMetaData metaData = rs.getMetaData();
				if (metaData != null) {
					int columnSize = metaData.getColumnCount();
					Map<String, Object> map;
					while (rs.next()) {
						map = new HashMap<String, Object>();
						for (int i = 0; i < columnSize; i++) {
							String column = metaData.getColumnName(i + 1);
							if (column != null) {
								switch (metaData.getColumnType(i + 1)) {
								case Types.DATE:
									map.put(column, rs.getDate(column));
									break;
								case Types.NUMERIC:
									map.put(column, rs.getInt(column));
									break;
								case Types.BOOLEAN:
									map.put(column, rs.getBoolean(column));
									break;
								case Types.CHAR:
									map.put(column, rs.getCharacterStream(column));
									break;
								case Types.NVARCHAR:
									map.put(column, rs.getNString(column));
									break;
								default:
									map.put(column, rs.getString(column));
									break;
								}
							}
						}
						list.add(map);
					}
				}
			} catch (SQLException sqle) {
				System.err.println(this.getClass().getName() + " : ResultSet Exception");
			}
		} catch (SQLException sqle) {
			System.err.println(this.getClass().getName() + " : SQLException");
		}

		return list;
	}
}