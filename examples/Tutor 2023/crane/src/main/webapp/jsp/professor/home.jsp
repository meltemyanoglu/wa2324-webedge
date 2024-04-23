<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
	<%@ include file="/html/cdn.html"%>
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<meta charset="ISO-8859-1">
	<title>Home</title>
	<script src="${pageContext.request.contextPath}/js/prof-home.js"></script>

	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css" type="text/css">
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/home.css" type="text/css">
</head>
<body>
<jsp:include page="navbar.jsp" />
<div class="container">


	<h2><c:out value="${sessionScope.professor.getName()} ${sessionScope.professor.getSurname()}"/> - <c:out value="${sessionScope.course.getName()}"/> <c:out value="${sessionScope.course.getAcademicyearFormatted()}"/></h2>
	<hr/>

	<div class="row">
		<div class="col-md-3">
			<a  class="btn btn-primary" href="<c:url value="/courses/all"/>">My courses</a>
		</div>
		<div class="col-md-3">
			<a class="btn btn-warning" href="<c:url value="/prof-home/deadlines"/>">Set deadlines</a>
		</div>
		<div class="col-md-3">
			<a class="btn btn-success" href="<c:url value="/group/list"/>">Evaluate Homeworks</a>
		</div>
		<div class="col-md-3">
			<a  class="btn btn-danger" href="<c:url value="/student/list/"/>">Check students</a>
		</div>

	</div>
	<hr/>
	<h4>Students overview</h4>
	<div id="total_id"></div>
	<div id="overview">
		<table class="table table-striped" id="table_id">

			<tr id="header">
				<th >Master Degree</th>
				<th >Students Count</th>
			</tr>
		</table>
	</div>





</div>
<footer class="footer"><%@ include file="/html/footer.html"%></footer>
</body>
</html>