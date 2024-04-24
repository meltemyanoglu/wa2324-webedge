<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html" pageEncoding="UTF-8" %>
<%@ include file="../html/cdn.html"%>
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
<h4>Members without group</h4>
<div style="max-height: 300px; overflow-y: auto">

	<c:forEach var="student" items="${students}">
		<div style="margin: 10px 0"><c:out value="${student.email}"/></div>

	</c:forEach>

</div>
</body>
</html>