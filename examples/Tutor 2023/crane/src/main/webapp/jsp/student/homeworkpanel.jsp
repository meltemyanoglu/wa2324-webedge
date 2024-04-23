<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
	<%@ include file="/html/cdn.html"%>
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<meta charset="ISO-8859-1">
	<title>Home</title>
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css" type="text/css">
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/home.css" type="text/css">
</head>
<body>
<jsp:include page="navbar.jsp" />
<div style="padding: 2%">


	<h2><c:out value="${sessionScope.group.getName()} homework scores"/></h2>
	<hr/>


		<table class="table table-striped" id="members_table">

			<tr>
				<th >Type</th>
				<th >Date</th>

				<th >Score</th>
				<th style="width:70%">Comment</th>
<%--				<th >Download</th>--%>
			</tr>
			<c:forEach items="${homeworks}"  var="s" varStatus="loop">
				<tr>
					<td >${s.getType()}</td>
					<td >${s.getEvalutationDate()}</td>

					<td >${s.getScore()}</td>
					<td style="width:70%">${s.getComment()}</td>
<%--					<td ><button type="button" class="btn btn-primary btn-sm download">Download</button></td>--%>
				</tr>
			</c:forEach>

		</table><hr/>
		<div>
			<c:choose>
			<c:when test="${sessionScope.student.getCalibratedScore() != 0 || sessionScope.student.getFinalScore() != 0 || sessionScope.student.getExamScore() != 0 || sessionScope.student.getHomeworksScore() != 0  }">
			<div>Your global score related to the homeworks you submitted takes into account the scores obtained in each homework, the exam score, and the score each team member assigned you.</div>
			</c:when>
				<c:otherwise></c:otherwise>

			</c:choose>

			<c:choose>
					<c:when test="${sessionScope.student.getHomeworksScore() != 0}">
				<br/><div>Your homeworks score is: <b>${sessionScope.student.getHomeworksScore()}</b></div>
					</c:when>
					<c:otherwise></c:otherwise>

				</c:choose>
				<c:choose>
					<c:when test="${sessionScope.student.getCalibratedScore() != 0}">
						<br/><div>Your calibrated score is: <b>${sessionScope.student.getCalibratedScore()}</b></div>
					</c:when>
					<c:otherwise></c:otherwise>

				</c:choose>

				<c:choose>
					<c:when test="${sessionScope.student.getExamScore() != 0}">
				<br/><div>Your exam score is: <b>${sessionScope.student.getExamScore()}</b></div>
				</c:when>
					<c:otherwise></c:otherwise>

				</c:choose>

				<c:choose>
					<c:when test="${sessionScope.student.getFinalScore() != 0}">
						<br/><div>Your final score is: <b>${sessionScope.student.getFinalScore()}</b></div>
					</c:when>
					<c:otherwise></c:otherwise>

				</c:choose>

			<hr/>


		</div>





</div>
<footer class="footer"><%@ include file="/html/footer.html"%></footer>
</body>
</html>