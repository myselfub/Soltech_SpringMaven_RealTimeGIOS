package or.kwater.gios.web.utils;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.mobile.device.Device;
import org.springframework.mobile.device.DeviceUtils;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import or.kwater.gios.web.common.dto.LogAopDTO;
import or.kwater.gios.web.utils.service.LogAopService;

/*******************************************************************************
 * AOP 로그 기록
 * 
 * @author SoltechSystem 김유빈
 * @since 2021-12-20
 * @version 1.0.0
 * @contents
 */
@EnableAspectJAutoProxy
@Aspect
@Component
public class LogAop {
	private static final Logger logger = LoggerFactory.getLogger(LogAop.class);

	@Resource(name = "logAopService")
	private LogAopService logAopService;

	// Controller 적용시 @EnableAspectJAutoProxy 필요
	@Pointcut("execution(* or.kwater.gios..*Controller.*(..))")
	public void controllerPointcut() {
	}

	@Pointcut("execution(* or.kwater.gios..*ServiceImpl.*(..))")
	public void servicePointcut() {
	}

	@Pointcut("execution(* or.kwater.gios..*.*(..)) or execution(* egovframework.example.cmmn.*.*(..))")
	public void debugPointcut() {
	}

	/*******************************************************************************
	 * 웹사이트 방문 로그 기록(Controller 호출 직전)
	 * 
	 * @author SoltechSystem 김유빈
	 * @param JoinPoint
	 * @since 2021-03-02
	 * @throws Exception
	 * @version 1.0.0
	 * @contents 22-07-18 김유빈 : SQL길이가 길어 INSERT 에러 문제로 DATA3, LOG3 삭제
	 */
	@Before("controllerPointcut()")
	public void beforeLog(JoinPoint jp) throws Exception {
		/*
		 * HttpServletResponse response = ((ServletRequestAttributes)
		 * RequestContextHolder.currentRequestAttributes()) .getResponse();
		 * response.setHeader("Pragma", "No-cache");
		 * response.setHeader("Cache-Control", "No-cache");
		 * response.addHeader("Cache-Control", "No-store");
		 * response.setDateHeader("Expires", 1L);
		 */

		String log = insertLog(jp, null);
		logger.info(log);
	}

	/*******************************************************************************
	 * 웹사이트 방문 로그 기록(에러 후)
	 * 
	 * @author SoltechSystem 김유빈
	 * @param JoinPoint
	 * @since 2021-03-02
	 * @throws Exception
	 * @version 1.0.0
	 * @contents
	 */
	@AfterThrowing("controllerPointcut()")
	public void afterThrowingLog(JoinPoint jp) throws Exception {
		/*
		 * if
		 * (log.concat(reqData2).concat(", Class: ").concat(classMethod).length(
		 * ) > 2000) { int ableSize = 2000 -
		 * log.concat(", Class: ").concat(classMethod).length(); if (ableSize >
		 * 0) { if (ableSize > reqData2.length()) { log = log.concat(reqData2);
		 * } else { log = log.concat(reqData2.substring(0, ableSize -
		 * 3)).concat("..."); } } else { log = log.substring(0, 2000 -
		 * Math.abs(ableSize) - 3).concat("..."); } }
		 */

		/*
		 * String consoleLog1 = ""; String consoleLog2 = ""; if (log.length() >
		 * 1000) { consoleLog1 = log.substring(0, 1000 - 1); consoleLog2 =
		 * log.substring(1000); } else { consoleLog1 = log; }
		 */
		String log = insertLog(jp, null);
		logger.error(log);
	}

	public String getClientIP(HttpServletRequest request) {
		String clientIP = request.getHeader("X-Forwarded-For");

		if (clientIP == null) {
			clientIP = request.getHeader("Proxy-Client-IP");
		}
		if (clientIP == null) {
			clientIP = request.getHeader("WL-Proxy-Client-IP");
		}
		if (clientIP == null) {
			clientIP = request.getHeader("HTTP_CLIENT_IP");
		}
		if (clientIP == null) {
			clientIP = request.getHeader("HTTP_X_FORWARDED_FOR");
		}
		if (clientIP == null) {
			clientIP = request.getRemoteAddr();
		}

		return clientIP;
	}

	public String insertLog(JoinPoint jp, Map<String, Object> param) throws Exception {
		HttpServletRequest request = null;
		try {
			request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes()).getRequest();
		} catch (Exception e) {
		}
		String point = "";
		String usr_id = "";
		Device device = null;
		String userAgent = "";
		String userIp = "";
		String userId = "";
		String sessionId = "";
		String sessionTime = "";
		if (request != null) {
			device = DeviceUtils.getCurrentDevice(request);
			userAgent = request.getHeader("User-Agent");
			userIp = getClientIP(request); // -Djava.net.preferIPv4Stack=true
			userId = (String) request.getSession().getAttribute("usr_id");
			sessionTime = Long.toHexString(request.getSession().getCreationTime());
			sessionId = (String) request.getSession().getId();
		}
		if (param != null) {
			point = (String) param.get("point");
			if (param.containsKey("usr_device")) {
				device = (Device) param.get("usr_device");
			}
			if (param.containsKey("usr_agent")) {
				userAgent = (String) param.get("usr_agent");
			}
			if (param.containsKey("usr_ip")) {
				userIp = (String) param.get("usr_ip");
			}
			if (param.containsKey("usr_id")) {
				usr_id = (String) param.get("usr_id");
			}
			if (param.containsKey("session_time")) {
				sessionTime = (String) param.get("session_time");
			}
			if (param.containsKey("session_id")) {
				sessionId = (String) param.get("session_id");
			}
		}

		if (userId == null || "".equals(userId.trim())) {
			userId = (usr_id == null || "".equals(usr_id.trim())) ? "Guest" : usr_id;
		}

		String userDevice = "";
		if (device == null) {
			String pcFilter = "(.*)win16(.*)|(.*)win32(.*)|(.*)win64(.*)|(.*)mac(.*)";
			String mobileFilter = "(.*)Android(.*)|(.*)Mobile(.*)|(.*)webOS(.*)|(.*)iPhone(.*)|(.*)iPad(.*)|(.*)iPod(.*)|"
					+ "(.*)BlackBerry(.*)|(.*)Windows CE(.*)|(.*)IEMobile(.*)|(.*)Opera Mini(.*)"
					+ "|(.*)LG(.*)|(.*)MOT(.*)|(.*)SAMSUNG(.*)|(.*)SonyEricsson(.*)";
			if (!userAgent.toLowerCase().matches(pcFilter) || userAgent.matches(mobileFilter)) {
				userDevice = "Mobile";
			} else {
				userDevice = "Desktop";
			}
		} else if (device.isMobile()) {
			userDevice = "Mobile";
		} else if (device.isTablet()) {
			userDevice = "Tablet";
		} else {
			userDevice = "Desktop";
		}

		String userBrowser = "";
		if (userAgent.indexOf("Trident") > -1) {
			userBrowser = "IE";
		} else if (userAgent.indexOf("Edge") > -1 || userAgent.indexOf("Edg") > -1) {
			userBrowser = "Edge";
		} else if (userAgent.indexOf("Whale") > -1) {
			userBrowser = "Whale"; // Naver Whale
		} else if (userAgent.indexOf("Opera") > -1 || userAgent.indexOf("OPR") > -1) {
			userBrowser = "Opera";
		} else if (userAgent.indexOf("Firefox") > -1) {
			userBrowser = "Firefox";
		} else if (userAgent.indexOf("Safari") > -1 && userAgent.indexOf("Chrome") == -1) {
			userBrowser = "Safari";
		} else if (userAgent.indexOf("Chrome") > -1) {
			userBrowser = "Chrome";
		} else {
			userBrowser = "Unknown";
		}

		String uri = "";
		String queryString = "";
		if (request != null) {
			uri = request.getRequestURI();
			queryString = request.getQueryString();
		}
		String httpMethod = "";
		if (request != null) {
			httpMethod = request.getMethod() != null ? request.getMethod() : "";
		}

		StringBuffer requestBodyBuffer = new StringBuffer();
		if (jp != null) {
			for (Object obj : jp.getArgs()) {
				if (obj instanceof Map) {
					requestBodyBuffer.append(obj.toString());
					requestBodyBuffer.append(", ");
				}
			}
			if (requestBodyBuffer.length() > 1) {
				requestBodyBuffer.deleteCharAt(requestBodyBuffer.length() - 1);
				requestBodyBuffer.deleteCharAt(requestBodyBuffer.length() - 1);
			}
		}

		String requestData = (queryString == null || "".equals(queryString)) ? requestBodyBuffer.toString()
				: queryString;
		if (requestData == null || "".equals(requestData.trim()) || "{}".equals(requestData.trim())) {
			requestData = "";
		}

		if (param != null) {
			if (param.containsKey("uri")) {
				uri = (String) param.get("uri");
			}
			if (param.containsKey("http_method")) {
				httpMethod = (String) param.get("http_method");
			}
			if (param.containsKey("request_data")) {
				requestData = (String) param.get("request_data");
			}
		}

		String[] reqDataArr = { "", "", "", "" };
		String requestDataTemp = requestData;
		int idx = 0;
		while (requestDataTemp.length() > 0) {
			if (requestDataTemp.length() > 3300) {
				reqDataArr[idx] = requestDataTemp.substring(0, 3300);
				requestDataTemp = requestDataTemp.substring(3300);
			} else {
				reqDataArr[idx] = requestDataTemp.substring(0, requestDataTemp.length());
				requestDataTemp = "";
			}
			idx++;
			if (idx > reqDataArr.length - 1) {
				break;
			}
		}
		if (requestDataTemp.length() > 0) {
			reqDataArr[reqDataArr.length - 1] += "...";
		}

		String classMethod = "";
		if (jp != null) {
			classMethod = jp.getSignature().toShortString();
		} else {
			classMethod = point;
		}

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
		String now = sdf.format(new Date());

		String log = "Time: ".concat(now).concat(", ").concat("IP: ").concat(userIp).concat(", User-ID: ")
				.concat(", Device: ").concat(userDevice).concat(", usr_id: ").concat(userId).concat(", Browser: ")
				.concat(userBrowser).concat(", Call-URI: ").concat(uri).concat("(").concat(httpMethod).concat(")")
				.concat(" / ").concat(", Class: ").concat(classMethod);

		if (log.length() > 3300) {
			log = log.substring(0, 3300) + "...";
		}

		LogAopDTO logAopDTO = new LogAopDTO();
		logAopDTO.setUser_id(userId);
		logAopDTO.setSession_id(sessionTime + sessionId);
		logAopDTO.setLogin_ip(userIp);
		logAopDTO.setDevice(userDevice);
		logAopDTO.setBrowser(userBrowser);
		logAopDTO.setUri(uri);
		logAopDTO.setHttp_method(httpMethod);
		logAopDTO.setMethod_name(classMethod);
		logAopDTO.setReq_data(reqDataArr[0]);
		logAopDTO.setReq_data1(reqDataArr[1]);
		logAopDTO.setReq_data2(reqDataArr[2]);
		logAopDTO.setReq_data3(reqDataArr[3]);
		logAopDTO.setConsole_log(log);

		try {
			logAopService.insertLog(logAopDTO);
		} catch (SQLException sqle) {
			System.err.println(this.getClass().getName() + " : Insert Exception");
			throw sqle;
		}
		if (jp == null) {
			logger.info(log);
		}

		return log;
	}
}