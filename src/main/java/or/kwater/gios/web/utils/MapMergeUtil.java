package or.kwater.gios.web.utils;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

import or.kwater.gios.gi.dto.GridDataDTO;

/*******************************************************************************
 * Map, MapList 병합 클래스
 * 
 * @author SoltechSystem 김유빈
 * @since 2022-04-13
 * @version 1.0.0
 * @contents
 */
@Component
public class MapMergeUtil {
	private String PREFIX;
	private final Set<String> excludedString = new HashSet<String>();
	private final Map<String, String> changeValue = new HashMap<String, String>();

	@Autowired
	private ApplicationContext applicationContext;

	public MapMergeUtil() {
		changeValue.put("ZA", "최대");
		changeValue.put("ZB", "최소");
		changeValue.put("ZC", "합계");
		changeValue.put("ZD", "평균");
		changeValue.put("ZE", "최대시");
		changeValue.put("08소계", "소계");
		changeValue.put("16소계", "소계");
		changeValue.put("24소계", "소계");

		this.PREFIX = "gi";
		excludedString.add("title");
		excludedString.add("lvl");
	}

	/*******************************************************************************
	 * Mapper 동적 호출
	 * 
	 * @author SoltechSystem 김유빈
	 * @param code
	 *            : 호출될 Mapper Class의 이름, dto : SQL Param, t : 호출될 Mapper Class,
	 *            option : 옵션
	 * @since 2022-04-01
	 * @return 병합된 SQL Data
	 * @version 1.0.0
	 * @contents
	 */
	@SuppressWarnings("unchecked")
	public <T extends Object> Map<String, List<Map<String, String>>> callMapperAuto(String code, GridDataDTO dto, T t,
			Map<String, String> option) throws Exception {
		Map<String, List<Map<String, String>>> result = new HashMap<String, List<Map<String, String>>>();

		String[] tName = t.toString().split("\\.");
		char[] classNameArr = tName[tName.length - 1].toCharArray();
		classNameArr[0] = Character.toLowerCase(classNameArr[0]);
		String mapperName = new String(classNameArr);
		T instance = (T) applicationContext.getBean(mapperName, t);

		Map<String, Map<String, Method>> methodMap = new HashMap<String, Map<String, Method>>();
		Method[] methods = instance.getClass().getMethods();
		for (Method method : methods) {
			if (method.getName().contains(code)) {
				String[] methodNameArray = method.getName().split("_");
				if (methodNameArray != null && methodNameArray[1] != null
						&& methodMap.get(methodNameArray[1]) == null) {
					Map<String, Method> methodMapInner = new HashMap<String, Method>();
					methodMapInner.put(methodNameArray[2], method);
					methodMap.put(methodNameArray[1], methodMapInner);
				} else if (methodNameArray != null && methodNameArray[1] != null
						&& methodMap.get(methodNameArray[1]) != null) {
					if (methodNameArray[2] != null
							&& methodMap.get(methodNameArray[1]).get(methodNameArray[2]) == null) {
						Map<String, Method> methodMapInner = methodMap.get(methodNameArray[1]);
						methodMapInner.put(methodNameArray[2], method);
					}
				}
			}
		}
		List<String> methodMapList = new ArrayList<>(methodMap.keySet());
		Collections.sort(methodMapList);
		for (String tableCode : methodMapList) {
			List<Map<String, String>> outterResult = new ArrayList<Map<String, String>>();
			int size = methodMap.get(tableCode).keySet().size();
			for (String sqlNo : methodMap.get(tableCode).keySet()) {
				try {
					Object object = methodMap.get(tableCode).get(sqlNo).invoke(instance, dto);
					if (object == null || !ObjectUtils.isEmpty(object)) {
						if (object instanceof List<?>) {
							if (((List<?>) object).size() <= 0) {
								((List<Map<String, String>>) object).add(new HashMap<String, String>());
							}
							if (((List<?>) object).size() > 0) {
								boolean isInstance = false;
								for (int i = 0; i < ((List<?>) object).size(); i++) {
									isInstance = ((List<?>) object).get(i) instanceof Map<?, ?> ? true : false;
									if (isInstance) {
										break;
									}
								}
								if (isInstance) {
									List<Map<String, String>> innerResult = (List<Map<String, String>>) object;
									if (outterResult != null && outterResult.size() > 0) {
										outterResult = mergeNotEmptyKeysMapList(outterResult, innerResult);
									} else {
										outterResult = innerResult;
										if (size <= 1) {
											outterResult = mergeNotEmptyKeysMapList(outterResult, innerResult);
										}
									}
								} else {
									System.err.println(this.getClass().getName() + " : Object Not InstanceOf Map");
								}
							} else {
								System.err.println(this.getClass().getName() + " : Object Size Zero");
							}
						} else {
							System.err.println(this.getClass().getName() + " : Object Not InstanceOf List");
						}
					}
				} catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
					System.err.println(this.getClass().getName() + " : Exception");
					e.printStackTrace();
					return null;
				}
			}
			if (option != null && option.get("future") != null && "true".equalsIgnoreCase(option.get("future"))
					&& outterResult != null) {
				futureDataToBlank(outterResult, option.get("future-date"));
			}
			outterResult = mergedMapListChangeKey(outterResult, PREFIX + "_y_", option);
			result.put("dataList".concat(tableCode), outterResult);
		}

		return result;
	}

	/*******************************************************************************
	 * Map 단순 병합
	 * 
	 * @author SoltechSystem 김유빈
	 * @param map1
	 *            : 병합할 Map1 map2 : 병합할 Map2
	 * @since 2022-04-01
	 * @return 병합된 Map
	 * @version 1.0.0
	 * @contents map1과 map2가 같은 Key값이 있으면 map2의 Value를 따라감
	 */
	public Map<String, String> mergeMap(Map<String, String> map1, Map<String, String> map2) {
		Map<String, String> result = new HashMap<String, String>();
		Iterator<String> iterator1 = map1.keySet().iterator();
		Iterator<String> iterator2 = map2.keySet().iterator();
		while (iterator1.hasNext() || iterator2.hasNext()) {
			if (iterator1.hasNext()) {
				String iterator1Key = iterator1.next();
				result.put(iterator1Key, (String) map1.get(iterator1Key));
			}
			if (iterator2.hasNext()) {
				String iterator2Key = iterator2.next();
				result.put(iterator2Key, (String) map2.get(iterator2Key));
			}
		}

		if (result.isEmpty()) {
			return null;
		}

		return result;
	}

	/*******************************************************************************
	 * List<Map>의 Key 병합
	 * 
	 * @author SoltechSystem 김유빈
	 * @param mapList1
	 *            : 병합할 Map의 List1 mapList2 : 병합할 Map의 List2
	 * @since 2022-04-01
	 * @return 병합된 Key
	 * @version 1.0.0
	 * @contents
	 */
	public List<String> mergeNotEmptyKeys(List<Map<String, String>> mapList1, List<Map<String, String>> mapList2) {
		int maxSize = mapList1.size() > mapList2.size() ? mapList1.size() : mapList2.size();
		Set<String> result = new HashSet<String>();

		for (int i = 0; i < maxSize; i++) {
			Map<String, String> map1 = null;
			Map<String, String> map2 = null;
			if (mapList1.size() > i) {
				map1 = (Map<String, String>) mapList1.get(i);
			}
			if (mapList2.size() > i) {
				map2 = (Map<String, String>) mapList2.get(i);
			}
			if (map1 != null) {
				result.addAll(map1.keySet());
			}
			if (map2 != null) {
				result.addAll(map2.keySet());
			}
		}

		if (result.isEmpty()) {
			return null;
		}

		return new ArrayList<String>(result);
	}

	/*******************************************************************************
	 * List<Map> 단순 병합
	 * 
	 * @author SoltechSystem 김유빈
	 * @param mapList1
	 *            : 병합할 Map의 List1 mapList2 : 병합할 Map의 List2
	 * @since 2022-04-01
	 * @return 병합된 List<Map>
	 * @version 1.0.0
	 * @contents mapList1과 mapList2가 같은 Key값이 있으면 mapList2의 Value를 따라감
	 */
	public List<Map<String, String>> mergeMapList(List<Map<String, String>> mapList1,
			List<Map<String, String>> mapList2) {
		List<Map<String, String>> result = new ArrayList<Map<String, String>>();
		int maxSize = mapList1.size() > mapList2.size() ? mapList1.size() : mapList2.size();

		for (int i = 0; i < maxSize; i++) {
			Map<String, String> map = new HashMap<String, String>();
			Map<String, String> map1 = null;
			Map<String, String> map2 = null;
			if (mapList1.size() > i) {
				map1 = (Map<String, String>) mapList1.get(i);
			}
			if (mapList2.size() > i) {
				map2 = (Map<String, String>) mapList2.get(i);
			}
			if (map1 != null) {
				Set<String> set = map1.keySet();
				for (String str : set) {
					map.put(str, map1.get(str));
				}
			}
			if (map2 != null) {
				Set<String> set = map2.keySet();
				for (String str : set) {
					map.put(str, map2.get(str));
				}
			}
			result.add(map);
		}

		if (result.isEmpty()) {
			return null;
		}

		return result;
	}

	public List<Map<String, String>> mergeNotEmptyKeysMapList(List<Map<String, String>> gi_01,
			List<Map<String, String>> gi_02) {
		List<Map<String, String>> result = new ArrayList<Map<String, String>>();
		int maxSize = gi_01.size() > gi_02.size() ? gi_01.size() : gi_02.size();
		List<String> notEmptyKeys = mergeNotEmptyKeys(gi_01, gi_02);
		//System.out.println(notEmptyKeys);
		Map<Integer, String> equalHH = new HashMap<Integer, String>();
		List<Map<String, String>> greaterList = gi_01.size() >= gi_02.size() ? gi_01 : gi_02;
		List<Map<String, String>> lessList = gi_01.size() < gi_02.size() ? gi_01 : gi_02;
		for (int i = 0; i < greaterList.size(); i++) {
			if (greaterList.get(i) != null && greaterList.get(i).containsKey("hh")
					&& greaterList.get(i).get("hh") != null && !"".equals(greaterList.get(i).get("hh").trim())) {
				equalHH.put(i, greaterList.get(i).get("hh"));
			}
		}
		if (equalHH.size() > 0 && greaterList.size() != lessList.size()) {
			boolean isContains = false;
			for (Map<String, String> map : lessList) {
				isContains = equalHH.containsValue(map.get("hh"));
				if (isContains) {
					break;
				}
			}
			if (isContains) {
				List<Map<String, String>> newList = new ArrayList<Map<String, String>>();
				for (int i = 0; i < greaterList.size(); i++) {
					if (equalHH.get(i) != null) {
						boolean isAdd = false;
						for (Map<String, String> map : lessList) {
							if (map.get("hh") != null && map.get("hh").equals(equalHH.get(i))) {
								newList.add(map);
								isAdd = true;
								break;
							}
						}
						if (!isAdd) {
							newList.add(new HashMap<String, String>());
						}
					} else {
						newList.add(new HashMap<String, String>());
					}
				}
				if (gi_01.size() >= gi_02.size()) {
					gi_02 = newList;
				} else {
					gi_01 = newList;
				}
			}
		}

		for (int i = 0; i < maxSize; i++) {
			Map<String, String> map = new HashMap<String, String>();
			Map<String, String> map1 = gi_01 != null && gi_01.size() > i ? (Map<String, String>) gi_01.get(i) : null;
			Map<String, String> map2 = gi_02 != null && gi_02.size() > i ? (Map<String, String>) gi_02.get(i) : null;
			if (notEmptyKeys != null) {
				for (String key : notEmptyKeys) {
					map.put(key, map1 != null && map1.get(key) != null && !"".equals(String.valueOf(map1.get(key)))
							? String.valueOf(map1.get(key))
							: map2 != null && map2.get(key) != null ? String.valueOf(map2.get(key)) : "");
				}
			}
			result.add(map);
		}

		if (result.isEmpty()) {
			return null;
		}

		return result;
	}

	/*******************************************************************************
	 * Map의 Key값을 GridView에 맵핑되는 Key로 변경
	 * 
	 * @author SoltechSystem 김유빈
	 * @param mergedMapList
	 *            : 변환할 Map의 List, prefix : 변환할 Key의 Prefix , option :
	 *            changeType-변환할 옵션(후에 다른옵션이 추가될 수도 있기에 적용)/changeValue-hh의 컬럼변경
	 *            옵션
	 * @since 2022-04-01
	 * @return Key값이 변경된 Map의 List
	 * @version 1.0.0
	 * @contents
	 */
	public List<Map<String, String>> mergedMapListChangeKey(List<Map<String, String>> mergedMapList, String prefix,
			Map<String, String> option) {
		String changeType = option != null && option.get("changeType") != null ? option.get("changeType") : "";
		List<Map<String, String>> result = new ArrayList<Map<String, String>>();
		if (mergedMapList != null && mergedMapList.size() > 0) {
			boolean contains = false;
			try {
				contains = mergedMapList.get(0).keySet().stream().filter(str -> "HH".equalsIgnoreCase(str))
						.collect(Collectors.toList()).size() > 0;
			} catch (NullPointerException e) {
				try {
					contains = mergedMapList.get(1).keySet().stream().filter(str -> "HH".equalsIgnoreCase(str))
							.collect(Collectors.toList()).size() > 0;
				} catch (NullPointerException npe) {
				}
			}
			for (Map<String, String> mergedMap : mergedMapList) {
				Map<String, String> map = new HashMap<String, String>();
				if (mergedMap != null) {
					for (String key : mergedMap.keySet()) {
						String value = key;
						if (changeType != null && "EXCEL".equalsIgnoreCase(changeType)) {
							if (key.startsWith(PREFIX + "_y_")) {
								String[] keySplit = key.split("_");
								value = String.valueOf(key.split("_")[keySplit.length - 1]);
							} else if (excludedString.contains(key.toUpperCase())) {
								value = key.toUpperCase();
							} else {
								String keyUpper = key.toUpperCase();
								int strInt = 0;
								int chNum = 0;
								int charLength = keyUpper.length();
								for (int j = 0; j < charLength; j++) {
									char ch = keyUpper.charAt(charLength - j - 1);
									if (contains) {
										if ("HH".equalsIgnoreCase(key)) {
											strInt = 0;
											break;
										}
									}
									chNum = (int) (ch - 'A' + 1);
									chNum *= Math.pow(26, j);
									strInt += chNum;
								}
								// HH가 있으면 HH가 0, B가 1
								// 아니면 A가 0 B가 1
								if (strInt > 0) {
									strInt--;
								}
								value = String.valueOf(strInt);
							}
						}
						String mapKey = prefix != null && !"".equals(prefix)
								? (!excludedString.contains(value) ? prefix.concat(value) : value) : value;
						String mapValue = "";
						if (option != null && option.get("cahngeValue") != null
								&& "true".equalsIgnoreCase(option.get("cahngeValue"))) {
							mapValue = mergedMap != null && mergedMap.get(key) != null
									? mergedMapListChangeValue(key, String.valueOf(mergedMap.get(key))) : "-";
						} else {
							mapValue = mergedMap != null && mergedMap.get(key) != null
									? String.valueOf(mergedMap.get(key)) : "";
						}
						map.put(mapKey, mapValue);
					}
				}
				result.add(map);
			}
		} else {
			result = mergedMapList;
		}

		if (result.isEmpty()) {
			return null;
		}

		return result;
	}

	/*******************************************************************************
	 * 
	 * 
	 * @author SoltechSystem 김유빈
	 * @param gi_01
	 *            : , gi_02 : , prefix : , type :
	 * @since 2022-04-01
	 * @return
	 * @version 1.0.0
	 * @contents @Deprecated(사용안함)
	 */
	@Deprecated
	@SuppressWarnings("unused")
	private List<Map<String, String>> mergeNotEmptyKeysMapListOld(List<Map<String, String>> gi_01,
			List<Map<String, String>> gi_02, String prefix, String type) {
		List<Map<String, String>> result = new ArrayList<Map<String, String>>();
		int maxSize = gi_01.size() > gi_02.size() ? gi_01.size() : gi_02.size();
		List<String> notEmptyKeys = mergeNotEmptyKeys(gi_01, gi_02);
		Map<Integer, String> equalHH = new HashMap<Integer, String>();

		for (int i = 0; i < maxSize; i++) {
			Map<String, String> map = new HashMap<String, String>();
			Map<String, String> map1 = gi_01 != null && gi_01.size() > i ? (Map<String, String>) gi_01.get(i) : null;
			Map<String, String> map2 = gi_02 != null && gi_02.size() > i ? (Map<String, String>) gi_02.get(i) : null;
			if (notEmptyKeys != null) {
				for (String key : notEmptyKeys) {
					String value = key;
					if (type != null && "EXCEL".equalsIgnoreCase(type)) {
						if (key.startsWith(PREFIX + "_y_")) {
							String[] keySplit = key.split("_");
							value = String.valueOf(key.split("_")[keySplit.length - 1]);
						} else if (excludedString.contains(key.toUpperCase())) {
							value = key.toUpperCase();
						} else {
							String keyUpper = key.toUpperCase();
							int strInt = 0;
							int chNum = 0;
							int charLength = keyUpper.length();
							boolean contains = notEmptyKeys.stream().filter(str -> "HH".equalsIgnoreCase(str))
									.collect(Collectors.toList()).size() > 0;
							for (int j = 0; j < charLength; j++) {
								char ch = keyUpper.charAt(charLength - j - 1);
								if (contains) {
									if ("HH".equalsIgnoreCase(key)) {
										strInt = 0;
										break;
									}
								}
								chNum = (int) (ch - 'A' + 1);
								chNum *= Math.pow(26, j);
								strInt += chNum;
							}
							/*
							 * HH가 있으면 HH가 0, B가 1 아니면 A가 0 B가 1
							 */
							if (strInt > 0) {
								strInt--;
							}
							value = String.valueOf(strInt);
						}
					}
					map.put(prefix != null && !"".equals(prefix)
							? (!excludedString.contains(value) ? prefix.concat(value) : value) : value,
							map1 != null && map1.get(key) != null ? String.valueOf(map1.get(key))
									: map2 != null && map2.get(key) != null ? String.valueOf(map2.get(key)) : "");
				}
				result.add(map);
			}
		}

		if (result.isEmpty()) {
			return null;
		}

		return result;
	}

	/*******************************************************************************
	 * HH 컬럼의 Value 수정 (ZA->최대, ZB->최소, ...), 공백("") 데이터 "-"로 수정
	 * 
	 * @author SoltechSystem 김유빈
	 * @param key
	 *            : Map의 Key값(HH), value : Map의 Value값(00, 01, ... ZA, ZB, ...)
	 * @since 2022-08-02
	 * @return 변경된 HH의 Value
	 * @version 1.0.0
	 * @contents
	 */
	private String mergedMapListChangeValue(String key, String value) {
		String result = null;
		boolean isChanged = false;
		if ("HH".equalsIgnoreCase(key)) {
			if (changeValue.keySet().contains(value)) {
				result = changeValue.get(value);
				isChanged = true;
			}
		}
		if (!isChanged) {
			result = value == null || (value != null && "".equals(value)) ? "-" : value;
		}

		return result;
	}

	/*******************************************************************************
	 * 미래데이터 공백처리
	 * 
	 * @author SoltechSystem 김유빈
	 * @param list
	 *            : 변경할 List, ymd : 조회한 날짜
	 * @since 2022-08-02
	 * @return 값이 변경된 List (Call By Reference)
	 * @version 1.0.0
	 * @contents
	 */
	private void futureDataToBlank(List<Map<String, String>> list, String ymd) {
		boolean month = false;
		Date now = new Date();
		SimpleDateFormat sdfYmd = new SimpleDateFormat("yyyyMMdd");
		int nowInt = Integer.valueOf(sdfYmd.format(now));
		SimpleDateFormat sdf = null;
		if (ymd.length() == 6) {
			sdf = new SimpleDateFormat("dd");
			ymd += sdf.format(now);
			month = true;
		} else if (ymd.length() == 4) {
			sdf = new SimpleDateFormat("MMdd");
			ymd += sdf.format(now);
			return;
		}
		int ymdInt = Integer.parseInt(ymd);
		if (ymdInt >= nowInt) {
			int nowDate = -1;
			SimpleDateFormat sdfDate = null;
			if (!month) {
				sdfDate = new SimpleDateFormat("HH");
			} else {
				sdfDate = new SimpleDateFormat("dd");
			}
			nowDate = Integer.valueOf(sdfDate.format(now));
			boolean isValueChange = false;
			for (int i = 0; i < list.size(); i++) {
				Map<String, String> map = list.get(i);
				boolean isContains = map.containsKey("hh") || map.containsKey("HH");
				if (isContains) {
					int mapHH = -1;
					try {
						mapHH = Integer.valueOf(map.get("hh") != null ? map.get("hh") : map.get("HH"));
					} catch (NumberFormatException nfe) {
						break;
					}
					if (mapHH > nowDate) {
						isValueChange = true;
					}
				}
				if (isValueChange || (isContains && ymdInt > nowInt)) {
					for (String key : map.keySet()) {
						if (!"HH".equalsIgnoreCase(key)) {
							map.put(key, " ");
						}
					}
				}
			}
		}
	}

	/*******************************************************************************
	 * Excel의 열번호(A, B, C, ...) => 숫자
	 * 
	 * @author SoltechSystem 김유빈
	 * @param colStr
	 *            : Excel의 열번호(A, B, C, ...)
	 * @since 2022-04-01
	 * @return Excel의 열번호(A, B, C, ...)에 매칭되는 숫자(0부터 시작)
	 * @version 1.0.0
	 * @contents
	 */
	public int excelColStrToNum(String colStr) {
		int colStrLength = colStr.length();
		int num = 0;
		int result = 0;
		for (int i = 0; i < colStrLength; i++) {
			char ch = colStr.charAt(colStrLength - i - 1);
			num = (int) (ch - 'A' + 1);
			num *= Math.pow(26, i);
			result += num;
		}
		return result;
	}

	/*******************************************************************************
	 * 숫자 => Excel의 열번호(A, B, C, ...)
	 * 
	 * @author SoltechSystem 김유빈
	 * @param colIndex
	 *            : 숫자
	 * @since 2022-04-01
	 * @return 숫자(0부터 시작)에 매칭되는 Excel의 열번호(A, B, C, ...)
	 * @version 1.0.0
	 * @contents
	 */
	public String excelColIndexToStr(int colIndex) {
		if (colIndex <= 0) {
			return null;
		}
		String columnStr = "";
		colIndex--;
		do {
			if (columnStr.length() > 0) {
				colIndex--;
			}
			columnStr = ((char) (colIndex % 26 + (int) 'A')) + columnStr;
			colIndex = (int) ((colIndex - colIndex % 26) / 26);
		} while (colIndex > 0);
		return columnStr;
	}
}