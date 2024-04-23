<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
	<%@ include file="/html/cdn.html"%>
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<meta charset="ISO-8859-1">
	<title>Home</title>
	<script src="${pageContext.request.contextPath}/js/home.js"></script>
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css" type="text/css">
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/home.css" type="text/css">
</head>
<body>
<jsp:include page="navbar.jsp" />
<div class="container">


	<h2><c:out value="${sessionScope.student.getName()} ${sessionScope.student.getSurname()}"/> - <c:out value="${sessionScope.course.getName()}"/> - <c:out value="${sessionScope.course.getAcademicyearFormatted()}"/> </h2>
	<hr/>
	<c:choose>
		<c:when test="${sessionScope.group != null}">
			<h3>Your group: ${sessionScope.group.getName()}</h3>
			<div class="group_desc">${sessionScope.group.getDescription()}</div>
			<div>

<%--				<c:choose>--%>
<%--					<c:when test="${evaluation_open}">--%>
<%--						<h5>Team members evaluation is open</h5>--%>
<%--						<div class="group_desc">--%>
<%--							<a class="btn btn-primary btn-lg" href="<c:url value="/evaluation/"/>" role="button">Evaluate you team mates</a>--%>
<%--						</div>--%>
<%--					</c:when>--%>
<%--					<c:otherwise>--%>
<%--					</c:otherwise>--%>
<%--				</c:choose>--%>





				<h5>Members</h5>
				<table class="table table-striped group_desc" id="members_table">

					<tr>
						<th></th>
						<th >Email</th>
						<th >Name</th>
						<th >Surname</th>
<%--						<th >Badge</th>--%>
					</tr>
					<c:forEach items="${sessionScope.members}"  var="s" varStatus="loop">
						<tr id="${s.getId()}">
							<td>

								<button type="button" class="btn btn-danger btn-sm remove_member">Remove</button>
									<%--								<c:choose>--%>
<%--								<c:when test="${s.getEmail() == sessionScope.student.getEmail()}"><button disabled type="button" class="btn btn-danger btn-sm remove_member">Remove</button></c:when>--%>
<%--								<c:otherwise><button type="button" class="btn btn-danger btn-sm remove_member">Remove</button></c:otherwise>--%>
<%--								</c:choose>--%>
							</td>


							<td >${s.getEmail()}</td>
							<td >${s.getName()}</td>
							<td >${s.getSurname()}</td>
							<input type="hidden" name="member" value="${s.getEmail()}" />

						<%--							<td >${s.getBadge()}</td>--%>
						</tr>
					</c:forEach>

				</table>
				<div id="error"></div>
				<a class="btn btn-primary" href="<c:url value="/group/addmember"/>" role="button">Add team member</a>

				<hr/>

				<c:choose>
					<c:when test="${deadlines[2] == 'false' || deadlines[2] == false}">
						<h5>Team members evaluation is open</h5>
						<div class="group_desc inline">
							<c:choose>
								<c:when test="${empty evaluations}">
									<a class="btn btn-primary" href="<c:url value="/evaluation/"/>" role="button">Evaluate your team mates</a>
									<div>Evaluation open until:  ${daysUntilDeadline[2]}.</div>
								</c:when>
								<c:otherwise><a class="btn btn-primary" href="<c:url value="/evaluation/"/>" role="button">Update evaluation</a></c:otherwise>
							</c:choose>


						</div>
					</c:when>
					<c:otherwise><h5>Team members evaluation is closed</h5></c:otherwise>
				</c:choose>
				<hr/>
				<c:choose>
					<c:when test="${not empty homeworks}">
						<h5>Homework scores available</h5>
						<div class="group_desc inline">

						<a class="btn btn-primary" href="<c:url value="/homeworkscore/"/>" role="button">Check your scores</a>
						</div>
						<%--						<table class="table table-striped" id="members_table">--%>

<%--							<tr>--%>
<%--								<th >Type</th>--%>
<%--								<th >Score</th>--%>
<%--								<th >Comment</th>--%>
<%--							</tr>--%>
<%--							<c:forEach items="${hwscores}"  var="s" varStatus="loop">--%>
<%--								<tr>--%>
<%--									<td >${s.getType()}</td>--%>
<%--									<td >${s.getScore()}</td>--%>
<%--									<td >${s.getComment()}</td>--%>
<%--								</tr>--%>
<%--							</c:forEach>--%>

<%--						</table><hr/>--%>
					</c:when>
					<c:otherwise><h5>No homework scores available</h5><hr/></c:otherwise>
				</c:choose>


			</div>

		</c:when>
		<c:otherwise>
			<div>
				<h6>You do not belong to any grpup.</h6>
				<hr/>
				<c:choose>
					<c:when test="${deadlines[1] == false || deadlines[1] == 'false'}">
					<div>
						<a class="btn btn-primary btn-lg" href="<c:url value="/group/"/>" role="button">Create a new group</a>

						<div>
							Group creation available until: ${daysUntilDeadline[1]}.
						</div>
					</div>
					</c:when>
					<c:otherwise>Group creation is closed.</c:otherwise>
				</c:choose>



			</div>


		</c:otherwise>
	</c:choose>

</div>
<footer class="footer"><%@ include file="/html/footer.html"%></footer>
</body>
</html>