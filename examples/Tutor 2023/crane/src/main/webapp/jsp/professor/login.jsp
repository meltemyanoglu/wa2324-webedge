<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
<%@ include file="/html/cdn.html"%>
<meta name="viewport" content="width=device-width, initial-scale=1">
<meta charset="ISO-8859-1">
<title>Login</title>
<script src="${pageContext.request.contextPath}/js/login.js"></script>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css" />
</head>
<body>
	<jsp:include page="navbar.jsp" />
	<div class="container">
		<div class="jumbotron">
			<h1 class="display-4">LOG IN PROFESSOR</h1>
			<hr>
		</div>

<%--		<div class="modal" id="hasfailedpopup" tabindex="-1" role="dialog">--%>
<%--			<div class="modal-dialog" role="document">--%>
<%--				<div class="modal-content">--%>
<%--					<div class="modal-header">--%>
<%--						<h5 class="modal-title">Login failed</h5>--%>
<%--					</div>--%>
<%--					<div class="modal-body">--%>
<%--						<p>You might be not registered</p>--%>
<%--					</div>--%>
<%--					<div class="modal-footer">--%>
<%--						<a class="btn btn-secondary" role="button"--%>
<%--							href="/<%=application.getContextPath()%>/login.jsp"--%>
<%--							onclick="$('#hasfailedpopup').modal('hide')">OK</a>--%>
<%--					</div>--%>
<%--				</div>--%>
<%--			</div>--%>
<%--		</div>--%>

		<form action="<c:url value="/professor/login/"/>"
			id="professorForm" method="post" class="form-horizontal">

			<!-- ---------------- EMAIL -------------------- -->
			<div class="form-group" style="padding-top: 10px;">
				<label class="col-md-1 control-label">Email</label>
				<div class="col-md-4 inputGroupContainer">
					<div class="input-group"
						style="padding-top: 5px; padding-bottom: 10px">
						<span class="input-group-addon"
							style="padding-right: 10px; padding-top: 7px;"> <i
							class="fas fa-user fa-lg"></i>
						</span> <input type="text" name="email" id="email" placeholder="Email..."
							class="form-control" required>
					</div>
					<span class="col-md-7 control-label" id="infoEmail"></span>
				</div>
			</div>
			<!-- ---------------- PASSWORD -------------------- -->
			<div class="form-group" style="padding-top: 10px;">
				<label class="col-md-1 control-label">Password</label>
				<div class="col-md-4 inputGroupContainer">
					<div class="input-group"
						 style="padding-top: 5px; padding-bottom: 10px">
						<span class="input-group-addon"
							  style="padding-right: 10px; padding-top: 7px;"> <i
								class="fas fa-lock fa-lg"></i>
						</span> <input type="password" name="password" id="password"
									   placeholder="Password..." class="form-control" required>
					</div>
					<span class="col-md-7 control-label" id="infoPassword"></span>
					<div>
						<i class="fas fa-eye-slash" id="togglePassword"></i>&nbsp;Show
						password
					</div>
				</div>
			</div>



			<div class="col-md-4 col-md-offset-1 mt-2 pt-2 mb-0">
				<button type="submit" class="btn btn-primary" >Login</button>
			</div>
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

		</form>
<%--		<p class="mt-2 pt-1 mb-0">--%>
<%--			Don't have an account? <a--%>
<%--&lt;%&ndash;				href="${pageContext.request.contextPath}/jsp/signup.jsp"&ndash;%&gt;--%>
<%--&lt;%&ndash;				href="${pageContext.request.contextPath}/jsp/signup.jsp"&ndash;%&gt;--%>
<%--				href="<c:url value="/professor/signup/"/>"--%>
<%--				class="link-danger">Sign up</a>--%>
<%--		</p>--%>
	</div>
	<footer class="footer"><%@ include file="/html/footer.html"%></footer>
</body>
</html>