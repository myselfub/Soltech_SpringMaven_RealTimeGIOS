package or.kwater.gios.web.utils;

import static java.lang.String.valueOf;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;

/**
 * User: 작성자 Date: 2009. 6. 18 Time: 오전 11:04:44
 */
public class CommonUtil {
	protected static Logger logger = Logger.getLogger(LoggerUtils.LOGGER_CT);

	public static String getParameter(HttpServletRequest request, String name) {
		return getParameter(request, name, "");
	}

	public static String getParameter(HttpServletRequest request, String name, String expected) {
		String result;

		String temp = request.getParameter(name);
		if (isValid(temp)) {
			result = temp;
		} else {
			result = expected;
		}

		return result;
	}

	public static boolean isValid(String str) {
		return !(str == null || "".equals(str.trim()));
	}

	public static int getStartRowNum(int currentPage, int rowsPerPage) {
		return (currentPage - 1) * rowsPerPage;
	}

	public static int getEndRowNum(int currentPage, int rowsPerPage) {
		return (currentPage - 1) * rowsPerPage + rowsPerPage;
	}

	public static String nullToEmptyStr(String str) {
		return str == null ? "" : str;
	}

	public static String getToday() {
		return getToday("yyyy-MM-dd");
	}

	public static String getToday(String format) {
		java.text.SimpleDateFormat formatter = new java.text.SimpleDateFormat(format);
		return formatter.format(new java.util.Date());
	}

	public static String getDate() {
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Calendar calendar = Calendar.getInstance();
		return formatter.format(calendar.getTime());
	}

	public static String getDateByFormat(String format) {
		SimpleDateFormat formatter = new SimpleDateFormat(format);
		Calendar calendar = Calendar.getInstance();
		return formatter.format(calendar.getTime());
	}

	public static String checkNull(String data) {
		return checkNull(data, "");
	}

	public static String checkNull(String data, String exp) {
		return data == null || "null".equalsIgnoreCase(data) ? exp : data;
	}

	/**
	 * 해당 일자 기준으로 문자열을 Date 타입으로 변환한다.
	 * 
	 * @param dateStr
	 *            날짜 문자열 (ex: 2009-07-09)
	 * @return
	 */
	public static List<String> getWeekDaysIn(String dateStr) {
		List<String> results = new ArrayList<String>(7);

		try {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(sdf.parse(dateStr));

			int dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);

			calendar.add(Calendar.DAY_OF_MONTH, -dayOfWeek);

			for (int i = 1; i <= 7; i++) {
				calendar.add(Calendar.DAY_OF_MONTH, 1);
				results.add(valueOf(calendar.get(Calendar.DAY_OF_MONTH)));
			}

		} catch (ParseException e) {
			logger.error(e.toString());
		}

		return results;
	}

	public static List<String> getDaysInStartEnd(String startDateStr, String endDateStr) {
		List<String> results = new ArrayList<String>();

		if (!isValid(startDateStr) || !isValid(endDateStr)) {
			return results;
		}

		try {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			Calendar startCalendar = Calendar.getInstance();
			Calendar endCalendar = Calendar.getInstance();

			startCalendar.setTime(sdf.parse(startDateStr));
			endCalendar.setTime(sdf.parse(endDateStr));

			if (startCalendar.getTimeInMillis() > endCalendar.getTimeInMillis()) {
				return results;
			}

			String day = null;
			String month = null;
			String monthDay = null;

			int index = 0;
			day =

					valueOf(startCalendar.get(Calendar.DAY_OF_MONTH));
			month = valueOf(startCalendar.get(Calendar.MONTH));

			monthDay = month + "/" + day;

			results.add(index++, monthDay);

			while (!endCalendar.getTime().equals(startCalendar.getTime())) {
				startCalendar.add(Calendar.DAY_OF_MONTH, 1);

				day = valueOf(startCalendar.get(Calendar.DAY_OF_MONTH));
				month = valueOf(startCalendar.get(Calendar.MONTH));

				monthDay = month + "/" + day;

				results.add(index++, monthDay);
			}

		} catch (ParseException e) {
			logger.error(e.toString());
		}

		return results;
	}

	public static List<String> getModelMonthDays(String dateStr, String monthStr) {
		List<String> results = new ArrayList<String>();
		try {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

			Calendar temp = Calendar.getInstance();
			Calendar calendar = Calendar.getInstance();

			temp.setTime(sdf.parse(dateStr));

			String day = null;
			String month = null;
			String monthDay = null;
			String year = null;
			String fulldate = null;

			day = "1";
			if ("".equals(monthStr)) {
				month = valueOf(temp.get(Calendar.MONTH) + 1);
				monthStr = month;
			}
			month = monthStr;
			year = valueOf(temp.get(Calendar.YEAR));

			fulldate = year + "-" + month + "-" + day;

			calendar.setTime(sdf.parse(fulldate));

			int index = 0;

			while (valueOf(calendar.get(Calendar.MONTH) + 1).equals(monthStr)) {
				day = valueOf(calendar.get(Calendar.DAY_OF_MONTH));

				if (day.length() < 2) {
					day = "0" + day;
				}
				monthDay = day;

				results.add(index++, monthDay);

				calendar.add(Calendar.DAY_OF_MONTH, 1);
			}

		} catch (ParseException e) {
			logger.error(e.toString());
		}
		return results;
	}

	public static String getFileExtension(String fileName) {
		String result = "";

		if (!isValid(fileName)) {
			return "";
		}

		int idx = fileName.lastIndexOf('.');
		if (idx == -1) {
			return "";
		}

		result = fileName.substring(idx + 1);

		return result;
	}

	public static String getCurrentYear() {

		Calendar calendar = Calendar.getInstance();
		return String.valueOf(calendar.get(Calendar.YEAR));
	}

	public static String getCurrentMonth() {

		Calendar calendar = Calendar.getInstance();
		return String.valueOf(calendar.get(Calendar.MONTH) + 1);
	}

	public static String addMonth(String date, int added) {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		Calendar cal = Calendar.getInstance();
		try {
			cal.setTime(sdf.parse(date));
		} catch (ParseException e) {
			logger.error(e.toString());
		}

		cal.add(Calendar.MONTH, added);

		String year = String.valueOf(cal.get(Calendar.YEAR));
		String month = String.valueOf(cal.get(Calendar.MONTH) + 1);
		String day = String.valueOf(cal.get(Calendar.DAY_OF_MONTH));

		return year + "-" + (month.length() < 2 ? "0" + month : month) + "-" + (day.length() < 2 ? "0" + day : day);
	}

	/**
	 * HTML 특수 문자를 인코딩한다. <br>
	 * &amp; -&gt; &amp;amp;<br>
	 * &quot; -&gt; &amp;quot;<br>
	 * &lt; -&gt; &amp;lt;<br>
	 * &gt; -&gt; &amp;gt;<br>
	 * 
	 * @param source
	 *            입력 문자열
	 * @return <code>String</code> 인코딩된 문자열
	 */
	public static String html2specialchars(String source) {
		if (source == null) {
			return "";
		} else {
			source = source.trim();

			source = replaceAll(source, "&", "&amp;");
			source = replaceAll(source, "\"", "&quot;");
			source = replaceAll(source, "<", "&lt;");
			source = replaceAll(source, ">", "&gt;");
			// source = replace(source, "'", "&apos;");
		}

		return source;
	}

	public static String html2specialchars2(String source) {
		if (source != null) {
			source = replaceAll(source, "&", "&amp;");
			source = replaceAll(source, "\"", "&quot;");
			source = replaceAll(source, "<", "&lt;");
			source = replaceAll(source, ">", "&gt;");
			source = replaceAll(source, " ", "&nbsp;");
			source = replaceAll(source, "\t", "&nbsp;&nbsp;&nbsp;");
			// source = replace(source, "'", "&apos;");
		}

		return source;
	}

	/**
	 * HTML 특수 문자를 인코딩한다. <br>
	 * &amp;amp; -&gt; &amp;<br>
	 * &amp;quot; -&gt; &quot;<br>
	 * &amp;lt; -&gt; &lt;<br>
	 * &amp;gt; -&gt; &gt;<br>
	 * 
	 * @param source
	 *            입력 문자열
	 * @return <code>String</code> 인코딩된 문자열
	 */
	public static String specialchars2html(String source) {
		if (source == null) {
			return "";
		} else {
			source = source.trim();
		}

		source = replaceAll(source, "&amp;", "&");
		source = replaceAll(source, "&quot;", "\"");
		source = replaceAll(source, "&lt;", "<");
		source = replaceAll(source, "&gt;", ">");
		// source = replace(source, "&apos;", "'");
		return source;
	}

	/**
	 * String.replaceAll(String regex, String replacement) 대체
	 * String.replaceAll 사용 시 regex에 특수 문자가 포함되어 있는 경우
	 * 정상적으로 처리되지 않는 경우가 있다.
	 * 
	 * @param str
	 * @param regex
	 * @param replacement
	 * @return
	 */
	public static String replaceAll(String str, String regex, String replacement) {
		if (str == null || str.length() < 1) {
			return str;
		}
		if (regex == null || regex.length() < 1) {
			return str;
		}

		StringBuffer sb = new StringBuffer(str.length() * 2);
		int idx = 0;
		int pos = 0;
		while (true) {
			idx = str.indexOf(regex, pos);
			if (idx < 0) {
				sb.append(str.substring(pos));
				break;
			}
			sb.append(str.substring(pos, idx));
			sb.append(replacement);
			pos = idx + regex.length();
		}
		return sb.toString();

	}

	public String diff() {
		return "";
	}

	public static String getSHA512(String str) throws NoSuchAlgorithmException {
		// pass
		StringBuilder sb = new StringBuilder();
		MessageDigest md = MessageDigest.getInstance("SHA-512");
		md.reset();
		md.update(str.getBytes());

		byte[] d = md.digest();

		for (int i = 0, len = d.length; i < len; i++) {
			byte t = d[i];
			String s = Integer.toHexString(t & 0xFF);

			while (s.length() < 2) {
				s = "0" + s;
			}

			sb.append(s.substring(s.length() - 2));
		}

		return sb.toString();
	}

	public static double calculateRate(double cnt, double total) {
		return calculateRate(cnt, total, 1);
	}

	public static double calculateRate(double cnt, double total, int cipher) {
		if (total == 0) {
			total = 1;
		}

		return Double.parseDouble(String.format("%." + cipher + "f", (cnt / total * 100)));
	}

	public static String convertNumber(int cnt, String unit) {
		String result = "";

		if ("K".equalsIgnoreCase(unit)) {
			if (cnt < 1000) {
				result = String.valueOf(cnt);
			} else {
				result = Math.round(cnt / 1000) + "k";
			}
		}

		return result;
	}

	public static String getSavedTeamCd(HttpServletRequest request, String paramName) {
		String result = "";

		HttpSession session = request.getSession(false);

		String paramValue = request.getParameter(paramName);
		if (isValid(paramValue)) {
			result = paramValue;

			if (session != null) {
				session.setAttribute("TEAM_CD", paramValue);
			}
		} else {
			if (session != null) {
				String teamCd = (String) session.getAttribute("TEAM_CD");

				if (isValid(teamCd)) {
					result = teamCd;
				}
			}
		}

		return result;
	}

	public static int toNum(String str) {
		try {
			return Integer.parseInt(str);
		} catch (NumberFormatException e) {
			System.err.println(CommonUtil.class.getName() + " : Parse Exception");
		}

		return 0;
	}

	public static int toNumByMin(String str, int min) {
		try {
			int n = Integer.parseInt(str);

			return n >= min ? n : min;
		} catch (NumberFormatException e) {
			System.err.println(CommonUtil.class.getName() + " : Parse Exception");
		}

		return 0;
	}

	public static int toNumByMax(String str, int max) {
		try {
			int n = Integer.parseInt(str);

			return n <= max ? n : max;
		} catch (NumberFormatException e) {
			System.err.println(CommonUtil.class.getName() + " : Parse Exception");
		}

		return 0;
	}

	/*******************************************************************************
	 * 모바일 OTP 인증을 위한 n자리 랜덤 수
	 * 
	 * @author SoltechSystem 김유빈
	 * @since 2022-07-05
	 * @param maxDigits:
	 *            최대 자리 수
	 * @return 최대 자리수 만큼의 랜덤한 숫자
	 * @version 1.0.0
	 * @contents
	 */
	public static String randomNum(int maxDigits) {
		if (maxDigits < 1) {
			maxDigits = 1;
		}
		int maxNum = 0;
		for (int i = 0; i < maxDigits; i++) {
			maxNum += 9 * (int) Math.pow(10d, (double) i);
		}
		int randNum = -1;
		try {
			randNum = (int) (SecureRandom.getInstance("SHA1PRNG").nextInt(maxNum));
		} catch (NoSuchAlgorithmException e) {
			System.err.println(CommonUtil.class.getName() + " : NoSuchAlgorithm Exception");
		}
		if (randNum < 0) {
			return null;
		}
		int diffDigits = maxDigits - String.valueOf(randNum).length();
		String randNumStr = String.valueOf(randNum);
		for (int i = 0; i < diffDigits; i++) {
			randNumStr = "0" + randNumStr;
		}
		return randNumStr;
	}

	/*******************************************************************************
	 * CKEditor Text의 HTML Tag 삭제
	 * 
	 * @author SoltechSystem 김유빈
	 * @since 2022-08-11
	 * @param text:
	 *            CKEditor.js의 getData 혹은 innterHTML 값
	 * @return 지워진 HTML Tag
	 * @version 1.0.0
	 * @contents
	 */
	public static String ckEditorTextRemoveHtmlTag(String text) {
		text = text.replaceAll("<(?i)br/>", "\n");
		text = text.replaceAll("</(?i)p>", "\n");
		text = text.replaceAll("<(/)?([a-zA-Z]*)(\\s[a-zA-Z]*=[^>]*)?(\\s)*(/)?>", "");
		text = text.replaceAll("<[^>]*>", "");
		text = text.replaceAll("&(?i)nbsp;", " ");
		text = text.replaceAll("&(?i)ensp;", "  ");
		text = text.replaceAll("&(?i)emsp;", "    ");

		return text;
	}

	/*******************************************************************************
	 * CKEditor Text의 HTML Tag 삭제 To Excel
	 * 
	 * @author SoltechSystem 정기석
	 * @since 2024-07-09
	 * @param text:
	 *            CKEditor.js의 getData 혹은 innterHTML 값
	 * @return 지워진 HTML Tag
	 * @version 1.0.0
	 * @contents
	 */
	public static String ckEditorTextRemoveHtmlTagToExcel(String text) {
		text = text.replaceAll("<(?i)br/>", "");
		text = text.replaceAll("</(?i)p>\n", "");
		text = text.replaceAll("<(/)?([a-zA-Z]*)(\\s[a-zA-Z]*=[^>]*)?(\\s)*(/)?>", "");
		text = text.replaceAll("<[^>]*>", "");
		text = text.replaceAll("&(?i)nbsp;", " ");
		text = text.replaceAll("&(?i)ensp;", "  ");
		text = text.replaceAll("&(?i)emsp;", "    ");

		return text;
	}

	/*******************************************************************************
	 * CKEditor Text의 \n 삭제
	 * 
	 * @author SoltechSystem 정기석
	 * @since 2024-07-03
	 * @param text:
	 *            ckEditorTextRemoveHtmlTag return 값
	 * @return 지워진 ckEditorTextRemoveHtmlTag의 \n 지운 값
	 * @version 1.0.0
	 * @contents
	 */
	public static String ckEditorTextRemoveN(String text) {
		String[] arr = text.split("\n");
		String result = "";
		String temp = "";

		for (int i = 0; i < arr.length; i++) {
			if (!arr[i].equals(" ")) {
				if (!arr[i].equals(temp)) {
					if (i == 0) {
						continue;
					} else {
						//text += "\n";
						result += "<br/>";
					}
					temp = arr[i];
					result += temp;
				}
			}
		}

		return result;
	}

	/*******************************************************************************
	 * 웹 취약점 - 자동화 공격(AU) 방지 - session에 저장된 시간과 비교하여 일정 시간동안 수정 금지 
	 * 
	 * @author SoltechSystem 정기석
	 * @since 2024-01-17
	 * @param session
	 * @return 수정 가능 true, 불가능 false
	 * @version 1.0.0
	 * @contents
	 */
	public static Map<String, Object> checkAU(HttpSession session) {
		Map<String, Object> result = new HashMap<String, Object>();
		Date nowDate = new Date();
		Long savedAUDate = (Long) session.getAttribute("savedAUDate");

		if (savedAUDate == null || "".equals(savedAUDate)) {
			savedAUDate = nowDate.getTime() - 10000;
		}

		if ((nowDate.getTime() - savedAUDate) > (long) (5L * 1000L)) { // ms 단위 ( 5000 )
			session.setAttribute("savedAUDate", nowDate.getTime());
			result.put("ok", true);
			result.put("msg", "등록되었습니다.");
		} else {
			result.put("ok", false);
			result.put("msg", "잠시후 시도해주세요.");
		}
		return result;
	}

	/*******************************************************************************
	 * 웹 취약점 - 불충분한 인증(IA) 방지
	 * 
	 * @author SoltechSystem 정기석
	 * @since 2024-01-30
	 * @param session
	 *            session
	 *        createUsr
	 *            조회된 유저명 or 유저사번
	 * @return 등록 가능 true, 불가능 false
	 * @version 1.0.0
	 * @contents
	 */
	public static Map<String, Object> checkIA(HttpSession session, String createUsr) {
		Map<String, Object> result = new HashMap<String, Object>();
		String name = (String) session.getAttribute("usr_id");
		String empNo = (String) session.getAttribute("emp_no");

		if (name.equals(createUsr.trim()) || empNo.equals(createUsr.trim())) {
			result.put("ok", true);
			result.put("msg", "등록되었습니다.");
		} else {
			result.put("ok", false);
			result.put("msg", "등록 권한이 없습니다.");
		}
		return result;
	}

	/*******************************************************************************
	 * 웹 취약점 - 불충분한 인가(IN) 방지
	 * 
	 * @author SoltechSystem 정기석
	 * @since 2024-01-30
	 * @param session
	 *            session
	 *        selectUsr
	 *            조회된 유저명 or 유저사번
	 *        cnd
	 *            구분 - U : 업데이트, D : 삭제
	 * @return 수정 가능 true, 불가능 false
	 * @version 1.0.0
	 * @contents
	 */
	public static Map<String, Object> checkIN(HttpSession session, String selectUsr, String cnd) {
		Map<String, Object> result = new HashMap<String, Object>();
		String name = (String) session.getAttribute("usr_id");
		String empNo = (String) session.getAttribute("emp_no");
		String roll = (String) session.getAttribute("roll_grp_id");
		String msg = "";

		if ("U".equals(cnd)) {
			msg = "수정";
		} else if ("D".equals(cnd)) {
			msg = "삭제";
		}

		if (name.equals(selectUsr.trim()) || empNo.equals(selectUsr.trim()) || "03".equals(roll)) {
			result.put("ok", true);
			result.put("msg", msg + "되었습니다.");
		} else {
			result.put("ok", false);
			result.put("msg", msg + " 권한이 없습니다.");
		}
		return result;
	}
}
