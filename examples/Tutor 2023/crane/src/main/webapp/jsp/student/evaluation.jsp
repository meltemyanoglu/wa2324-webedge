<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
	<%@ include file="/html/cdn.html"%>
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<meta charset="ISO-8859-1">
	<title>Home</title>
	<script src="${pageContext.request.contextPath}/js/evaluation.js"></script>
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/home.css">
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/evaluate.css">
</head>
<body>
<jsp:include page="navbar.jsp" />
<div class="container">


		<h2><c:out value="${student.getName()} ${student.getSurname()}"/> - Evaluate team members</h2>

	<form action="<c:url value="/evaluation/insert/"/>"
		  id="evaluateForm" method="POST" class="form-horizontal">
		<table class="table table-striped group_desc" id="members_table">

			<tr>
				<th >Email</th>
				<th >Name</th>
				<th >Surname</th>
<%--				<th >Badge</th>--%>
				<th >Score</th>
				<th >Comment</th>
			</tr>
			<c:forEach items="${members}"  var="s" varStatus="loop">
			<tr>
				<td >${s.getEmail()}</td>
				<td >${s.getName()}</td>
				<td >${s.getSurname()}</td>
<%--				<td >${s.getBadge()}</td>--%>
				<td>
					<div class="form-check form-check-inline">
						<input class="form-check-input" required type="radio" name="${s.getId()}" id="inlineRadio1" value="1">
						<label class="form-check-label" for="inlineRadio1">1</label>
					</div>
					<div class="form-check form-check-inline">
						<input class="form-check-input" required type="radio" name="${s.getId()}" id="inlineRadio2" value="2">
						<label class="form-check-label" for="inlineRadio2">2</label>
					</div>
					<div class="form-check form-check-inline">
						<input class="form-check-input" required type="radio" name="${s.getId()}" id="inlineRadio3" value="3" >
						<label class="form-check-label" for="inlineRadio3">3</label>
					</div>
					<div class="form-check form-check-inline">
						<input class="form-check-input" required type="radio" name="${s.getId()}" id="inlineRadio4" value="4" >
						<label class="form-check-label" for="inlineRadio3">4</label>
					</div>
					<div class="form-check form-check-inline">
						<input class="form-check-input" required type="radio" name="${s.getId()}" id="inlineRadio5" value="5" >
						<label class="form-check-label" for="inlineRadio3">5</label>
					</div>

				</td>
				<td><textarea class="form-control" name="comment_${s.getId()}"  rows="15"></textarea></td>
<%--				<td ><button type="button" class="btn btn-primary btn-sm">Evaluate</button></td>--%>
			</tr>
			</c:forEach>
		</table>

		<c:choose>
			<c:when test="${message.error}">
				<div class="msgmargin">
					<div class="alert alert-danger" role="alert">
                                <span>
                                    <c:out value="${message.message}"/>
                                </span>
					</div>
				</div>
			</c:when>
			<c:otherwise></c:otherwise>
		</c:choose>
		<button type="submit" form="evaluateForm"
				id="groupformbtn" class="btn btn-success btn-lg centerbutn"  >
			Confirm
		</button>
	</form>
</div>
<footer class="footer"><%@ include file="/html/footer.html"%></footer>
</body>
</html>


<%--<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>--%>
<%--<%@ page contentType="text/html" pageEncoding="UTF-8" %>--%>

<%--<!DOCTYPE html>--%>
<%--<html>--%>
<%--<head>--%>
<%--	<%@ include file="/html/cdn.html"%>--%>
<%--	<meta name="viewport" content="width=device-width, initial-scale=1">--%>
<%--	<meta charset="ISO-8859-1">--%>
<%--	<title>Home</title>--%>
<%--	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">--%>
<%--	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/home.css">--%>
<%--</head>--%>
<%--<body>--%>
<%--<jsp:include page="navbar.jsp" />--%>
<%--<div class="container">--%>


<%--	<h2><c:out value="${student.getName()} ${student.getSurname()}"/> - Evaluate team members</h2>--%>
<%--	<table class="table table-striped group_desc" id="members_table">--%>

<%--		<tr>--%>
<%--			<th >Email</th>--%>
<%--			<th >Name</th>--%>
<%--			<th >Surname</th>--%>
<%--			<th >Badge</th>--%>
<%--		</tr>--%>
<%--		<c:forEach items="${members}"  var="s" varStatus="loop">--%>
<%--		<tr>--%>
<%--			<td >${s.getEmail()}</td>--%>
<%--			<td >${s.getName()}</td>--%>
<%--			<td >${s.getSurname()}</td>--%>
<%--			<td >${s.getBadge()}</td>--%>
<%--		</tr>--%>
<%--		</c:forEach>--%>
<%--	<hr/>--%>

<%--</div>--%>
<%--<footer class="footer"><%@ include file="/html/footer.html"%></footer>--%>
<%--</body>--%>
<%--</html>--%>