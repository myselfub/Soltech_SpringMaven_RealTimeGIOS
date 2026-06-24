<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@page contentType="text/html; charset=utf-8" language="java"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml" lang="ko" xml:lang="ko">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<meta http-equiv="X-UA-Compatible" content="ie=edge" />
<title>Login</title>
<link href="${pageContext.request.contextPath}/favicon.ico" rel="icon" type="image/x-icon" />
<script type="text/javascript">
	<c:choose>
		<c:when test="${sessionScope.usr_id == null || '' eq sessionScope.usr_id}">
			location.href = "${pageContext.request.contextPath}" + "?redirect=${redirectQuery}";
			/*
			if (opener) {
				//opener.location.reload();
				window.close();
			} else {
				location.href = "${pageContext.request.contextPath}" + "?redirect=${redirectQuery}";
			}
			*/
		</c:when>
		<c:otherwise>
			window.onload = loginInit;
			function loginInit() {
				try {
					sessionStorage.setItem("usr_id", "${sessionScope.usr_id}");
					sessionStorage.setItem("emp_no", "${sessionScope.emp_no}");
					sessionStorage.setItem("roll_grp_id", "${sessionScope.roll_grp_id}");
					sessionStorage.setItem("duty", "${sessionScope.duty}");
					sessionStorage.setItem("dept_code", "${sessionScope.dept_code}");

					location.href = "${pageContext.request.contextPath}" + "/";
				} catch (e) {
					alert(e.message);
				}
			}
		</c:otherwise>
	</c:choose>
</script>
</head>
<body>
</body>
</html>