<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html; charset=utf-8" language="java" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml" lang="ko" xml:lang="ko">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<meta http-equiv="X-UA-Compatible" content="ie=edge" />
<title>GIOS</title>
<link href="${pageContext.request.contextPath}/favicon.ico" rel="icon" type="image/x-icon" />
<script type="text/javascript">
	movePage = "${movePage}" || "/resources/views/ws/common/error404.xml";
	var WebSquareExternal = {
		"baseURI" : "${pageContext.request.contextPath}/websquare/",
		"w2xPath" : "${pageContext.request.contextPath}" + movePage
	};
</script>
<script type="text/javascript" src="${pageContext.request.contextPath}/javascript.wq?q=/bootloader"></script>
<script type="text/javascript">
	window.onload = init;
	var rootContext = "${pageContext.request.contextPath}";

	function init() {
		try {
			gcm.CONTEXT_PATH = "${pageContext.request.contextPath}";
			WebSquare.startApplication(WebSquareExternal.w2xPath);
		} catch (e) {
			alert(e.message);
		}
	}
</script>
<script type="text/javascript" src="${pageContext.request.contextPath}/resources/js/jquery/jquery-3.5.1.min.js"></script>
</head>
<body>
</body>
</html>