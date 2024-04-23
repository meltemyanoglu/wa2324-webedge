<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1" errorPage="error.jsp"%>
<!DOCTYPE html>
<html>
<head>
<%@ include file="cdn.html" %>
<meta name="viewport" content="width=device-width, initial-scale=1">
<meta charset="ISO-8859-1">
<title>Evaluation completed</title>
</head>
<body>
<jsp:include page="student/navbar.jsp"/>
<div class="container containerMargins">
<br>
	<h1 class="display-8 text-center titleFont">Evaluation completed</h1>
</div>
<p><a href="student/home.jsp" style="position: absolute;
    bottom: 15vh; right: 1vw">Return to Homepage</a></p>
<footer class="footer"><%@ include file="footer.html"%></footer>
</body>
</html>