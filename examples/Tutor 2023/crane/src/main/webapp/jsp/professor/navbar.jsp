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
					<ul class="list">
						<li style="padding-right: 30px">
							<c:choose>
							<c:when test="${sessionScope.course != null}">
							<a
								href="<c:url value="/prof-home/course/${sessionScope.course.getId()}"/>"
								class="nav-item nav-link"> <span class="fas fa-user"></span>
								&nbsp;${professor.getName()} ${professor.getSurname()}
						</a>
							</c:when>
									<c:otherwise><a
											href="<c:url value="/courses/all"/>"
											class="nav-item nav-link"> <span class="fas fa-user"></span>
										&nbsp;${professor.getName()} ${professor.getSurname()}
									</a></c:otherwise></c:choose>
						</li>
						<li style="padding-right: 30px"><a
								href="<c:url value="/professor/logout/"/>"
								class="nav-item nav-link"> <span class="fas fa-user"></span>
							&nbsp;Logout
						</a></li>

<%--						<li><button type="button" class="nav-item nav-link"--%>
<%--									data-bs-toggle="modal" data-bs-target="#logoutpopup"--%>
<%--									style="background-color: transparent; border: none;">--%>
<%--							<span class="fas fa-sign-out-alt"></span>&nbsp;Logout--%>
<%--						</button>--%>
<%--							<div class="modal" id="logoutpopup" tabindex="-1" role="dialog">--%>
<%--								<div class="modal-dialog" role="document">--%>
<%--									<div class="modal-content">--%>
<%--										<div class="modal-header">--%>
<%--											<h5 class="modal-title">Logout</h5>--%>
<%--											<a role="button" class="close" href="#" data-dismiss="modal"--%>
<%--											   aria-label="Close" onclick="$('#logoutpopup').modal('hide')">--%>
<%--												<span aria-hidden="true">&times;</span>--%>
<%--											</a>--%>
<%--										</div>--%>
<%--										<div class="modal-body">--%>
<%--											<p>Are you sure to logout?</p>--%>
<%--										</div>--%>
<%--										<div class="modal-footer">--%>
<%--											<a class="btn btn-primary" role="button" onclick="clear()"--%>
<%--											   href="<c:url value="/student/logout/"/>">Yes</a>--%>
<%--											<a class="btn btn-secondary" role="button" href="#"--%>
<%--											   onclick="$('#logoutpopup').modal('hide')">No</a>--%>
<%--										</div>--%>
<%--									</div>--%>
<%--								</div>--%>
<%--							</div></li>--%>
					</ul>
				</div>

			</c:when>
			<c:otherwise>
				<div class="nav navbar-nav navbar-right">
					<ul class="list">
						<li style="padding-right: 30px"><a
								href="<c:url value="/professor/login/"/>"
								class="nav-item nav-link"> <span class="fas fa-user"></span>
							&nbsp;Login
						</a></li>
						<li>
<%--						<li><a--%>
<%--								href="<c:url value="/professor/signup/"/>"--%>
<%--								class="nav-item nav-link"> <span class="fas fa-sign-in-alt"></span>--%>
<%--							&nbsp;Sign-up--%>
<%--						</a></li>--%>
					</ul>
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