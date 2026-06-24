package or.kwater.gios.web.utils;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

/*******************************************************************************
 * DTO의 Null값 필드명들을 지우고 Map으로 만들어주는 클래스
 * 
 * @author SoltechSystem 김유빈
 * @since 2021-12-24
 * @version 1.0.0
 * @contents
 */
@Component
public class DTO2MapUtils {
	private final String SUB_STRING = "get";

	public <E> List<Map<String, Object>> removeKeyNullValueList(List<E> dtoList) {
		List<Map<String, Object>> result = new ArrayList<Map<String, Object>>();
		for (E element : dtoList) {
			result.add(removeKeyNullValue(element));
		}

		if (result.isEmpty()) {
			return null;
		}

		return result;
	}

	public <E> List<Map<String, Object>> removeKeyNullValueList(List<E> dtoList, String... exceptions) {
		List<Map<String, Object>> result = new ArrayList<Map<String, Object>>();
		for (E element : dtoList) {
			result.add(removeKeyNullValue(element, exceptions));
		}

		if (result.isEmpty()) {
			return null;
		}

		return result;
	}

	public <T> Map<String, Object> removeKeyNullValue(T dto) {
		Class<? extends Object> _class = dto.getClass();

		Method[] methods = _class.getMethods();
		Field[] fileds = _class.getDeclaredFields();

		List<String> filedsNameList = new ArrayList<String>();

		for (Field filed : fileds) {
			filedsNameList.add(filed.getName());
		}

		Map<String, Object> result = new HashMap<String, Object>();
		if (filedsNameList.isEmpty()) {
			return null;
		}
		for (Method method : methods) {
			if (method.getName().startsWith(SUB_STRING) && !"getClass".equals(method.getName())) {
				String getterFiledName = method.getName().substring(SUB_STRING.length()).toLowerCase();
				if (filedsNameList.contains(getterFiledName)) {
					try {
						Object object = method.invoke(dto);
						if (object == null || !ObjectUtils.isEmpty(object)) {
							result.put(getterFiledName, object);
						}
					} catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
						System.err.println(this.getClass().getName() + " : Exception");
						return null;
					}
				}
			}
		}

		return result;
	}

	public <T> Map<String, Object> removeKeyNullValue(T dto, String... exceptions) {
		Class<? extends Object> _class = dto.getClass();

		Method[] methods = _class.getMethods();
		Field[] fileds = _class.getDeclaredFields();

		List<String> filedsNameList = new ArrayList<String>();
		List<String> exceptionsName = new ArrayList<String>(Arrays.asList(exceptions));

		for (Field filed : fileds) {
			filedsNameList.add(filed.getName());
		}

		Map<String, Object> result = new HashMap<String, Object>();
		if (filedsNameList.isEmpty()) {
			return null;
		}
		for (Method method : methods) {
			if (method.getName().startsWith(SUB_STRING) && !"getClass".equals(method.getName())) {
				String getterFiledName = method.getName().substring(SUB_STRING.length()).toLowerCase();
				if (filedsNameList.contains(getterFiledName) && !exceptionsName.contains(getterFiledName)) {
					try {
						Object object = method.invoke(dto);
						if (object == null || !ObjectUtils.isEmpty(object)) {
							result.put(getterFiledName, object);
						}
					} catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
						System.err.println(this.getClass().getName() + " : Exception");
						return null;
					}
				}
			}
		}

		return result;
	}
}