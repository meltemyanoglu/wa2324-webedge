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
			<h1 class="display-4">LOG IN</h1>
			<hr>
		</div>
		<form action="<c:url value="/student/login/"/>"
			id="studentForm" method="post" class="form-horizontal">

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
			<!-- ---------------- MASTER DEGREE -------------------- -->
			<div class="form-group" style="padding-top: 10px;">
				<label class="col-md-2 control-label">Master Degree</label>
				<div class="col-md-4 inputGroupContainer">
					<div class="input-group"
						style="padding-top: 5px; padding-bottom: 10px">
						<span class="input-group-addon"
							style="padding-right: 10px; padding-top: 7px;"> <i
							class="fas fa-book-open fa-lg"></i>
						</span> <select name="masterdegree" id="degreebox" class="form-control" required >
						<option value=""></option>

						<c:forEach items="${masterdegrees}"  var="mg" varStatus="loop">
							<option value="${mg.getId()}" >${mg.getName()}</option>
						</c:forEach>

					</select>
					</div>
				</div>
			</div>

			<!-- ---------------- COURSE -------------------- -->
			<div class="form-group" style="padding-top: 10px;">
				<label class="col-md-1 control-label">Course</label>
				<div class="col-md-4 inputGroupContainer">
					<div class="input-group"
						style="padding-top: 5px; padding-bottom: 10px">
						<span class="input-group-addon"
							style="padding-right: 10px; padding-top: 7px;"> <i
							class="fas fa-book-open fa-lg"></i>
						</span> <select name="course" id="coursesbox" class="form-control"
							required>
						<option value=""></option>

						<c:forEach items="${courses}"  var="course" varStatus="loop">
							<option value="${course.getId()}" >${course.getName()}</option>
						</c:forEach>

					</select>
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
		<p class="mt-2 pt-1 mb-0">
			Don't have an account? <a
<%--				href="${pageContext.request.contextPath}/jsp/signup.jsp"--%>
<%--				href="${pageContext.request.contextPath}/jsp/signup.jsp"--%>
				href="<c:url value="/student/signup/"/>"
				class="link-danger">Sign up</a>
		</p>
	</div>
	<footer class="footer"><%@ include file="/html/footer.html"%></footer>
</body>
</html>