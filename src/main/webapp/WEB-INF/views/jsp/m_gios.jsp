<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html; charset=utf-8" language="java"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml" lang="ko" xml:lang="ko">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<meta name="viewport" content="width=device-width, initial-scale=0.40, minimum-scale=0.2, maximum-scale=1.0" />
<!-- <meta name="viewport" content="width=device-width, initial-scale=1.0" /> -->
<meta http-equiv="X-UA-Compatible" content="ie=edge" />
<title>GIOS</title>
<link href="${pageContext.request.contextPath}/favicon.ico" rel="icon" type="image/x-icon" />
<script type="text/javascript">
	var WebSquareExternal = {
		"baseURI" : "${pageContext.request.contextPath}/websquare/",
		"w2xPath" : "${pageContext.request.contextPath}" + "${movePage}"
	};
</script>
<script type="text/javascript" src="${pageContext.request.contextPath}/javascript.wq?q=/bootloader"></script>
<script type="text/javascript">
	window.onload = init;
	var rootContext = "${pageContext.request.contextPath}";
	var xmlPath = "${xmlPath}";
	var upperMenu = "${upperMenu}";
	<c:choose>
		<c:when test="${sessionScope.usr_id == null || '' eq sessionScope.usr_id}">
			sessionStorage.clear();
			WebSquare.session.removeSession();
		</c:when>
		<c:otherwise>
			sessionStorage.setItem("usr_id", "${sessionScope.usr_id}");
			sessionStorage.setItem("emp_no", "${sessionScope.emp_no}");
			sessionStorage.setItem("roll_grp_id", "${sessionScope.roll_grp_id}");
			sessionStorage.setItem("duty", "${sessionScope.duty}");
			sessionStorage.setItem("dept_code", "${sessionScope.dept_code}");
			WebSquare.session.setAttribute("usr_id", "${sessionScope.usr_id}");
			WebSquare.session.setAttribute("emp_no", "${sessionScope.emp_no}");
			WebSquare.session.setAttribute("roll_grp_id", "${sessionScope.roll_grp_id}");
			WebSquare.session.setAttribute("duty", "${sessionScope.duty}");
			WebSquare.session.setAttribute("dept_code", "${sessionScope.dept_code}");
		</c:otherwise>
	</c:choose>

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