<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html" pageEncoding="UTF-8" %>
<%@ include file="/html/cdn.html"%>
<!DOCTYPE html>
<html lang="en">
<head>
	<meta charset="utf-8">
	<title></title>
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">


	<meta name="viewport" content="width=device-width, initial-scale=1">
	<meta charset="ISO-8859-1">
	<title>Login</title>
<%--	<script src="${pageContext.request.contextPath}/js/login.js"></script>--%>
</head>
<body>
<nav class="navbar navbar-inverse">
	<div class="container-fluid">
		<a class="navbar-brand" href="<c:url value="/"/>"> <img
			aria-hidden="true" alt="Logo ateneo" src="${pageContext.request.contextPath}/media/logostart_nav.png"
			id="theme-logo" height="70px;">
		</a>
		<c:choose>
			<c:when test="${professor != null}">

				<div class="nav navbar-nav navbar-right">

				</div>

			</c:when>
			<c:otherwise>
				<div class="nav navbar-nav navbar-right">

				</div>

			</c:otherwise>
		</c:choose>

<%--		<%--%>
<%--		var student = request.getSession().getAttribute("name");--%>
<%--		if (student != null) {--%>
<%--		%>--%>

<%--		<%--%>
<%--		} else {--%>
<%--		%>--%>
<%--		--%>
<%--		<%--%>
<%--		}--%>
<%--		%>--%>
	</div>
</nav>
</body>
</html>