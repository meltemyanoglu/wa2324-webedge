<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
	<%@ include file="/html/cdn.html"%>
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<meta charset="ISO-8859-1">
	<title>Signup</title>
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css" type="text/css">
	<script src="${pageContext.request.contextPath}/js/signup.js"></script>

</head>
<body>
	<jsp:include page="navbar.jsp" />
	<div class="container">
		<div class="jumbotron">
			<h1 class="display-4">SIGN UP</h1>
			<hr>
		</div>



		<form action="<c:url value="/student/signup/"/>"
			id="studentForm" method="post" class="form-horizontal">

			<!-- ---------------- NOME -------------------- -->
			<div class="form-group" style="padding-top: 10px;">
				<label class="col-md-1 control-label">Name</label>
				<div class="col-md-4 inputGroupContainer">
					<div class="input-group"
						style="padding-top: 5px; padding-bottom: 10px">
						<span class="input-group-addon"
							style="padding-right: 10px; padding-top: 7px;"> <i
							class="fas fa-user fa-lg"></i>
						</span> <input type="text" required name="name" id="nome" placeholder="Name..."
							class="form-control">
					</div>
					<span class="col-md-7 control-label" id="infoNome"></span>
				</div>
			</div>

			<!-- ---------------- COGNOME -------------------- -->
			<div class="form-group" style="padding-top: 10px;">
				<label class="col-md-1 control-label">Surname</label>
				<div class="col-md-4 inputGroupContainer">
					<div class="input-group"
						style="padding-top: 5px; padding-bottom: 10px">
						<span class="input-group-addon"
							style="padding-right: 10px; padding-top: 7px;"> <i
							class="fas fa-user fa-lg"></i>
						</span> <input type="text" name="surname" id="surname" required
							placeholder="Surname..." class="form-control">
					</div>
					<span class="col-md-7 control-label" id="infoCognome"></span>
				</div>
			</div>

			<!-- ---------------- EMAIL -------------------- -->
			<div class="form-group" style="padding-top: 10px;">
				<label class="col-md-1 control-label">Email</label>
				<div class="col-md-4 inputGroupContainer">
					<div class="input-group"
						style="padding-top: 5px; padding-bottom: 10px">
						<span class="input-group-addon"
							style="padding-right: 10px; padding-top: 7px;"> <i
							class="fas fa-user fa-lg"></i>
						</span> <input type="email" name="email" id="email" required placeholder="Email..."
							class="form-control">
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
						</span> <input type="password" name="password" id="password"  oninput="setCustomValidity('')" aria-describedby="pswhelp"
									   pattern="(?=.*\d)(?=.*[a-z])(?=.*[A-Z]).{8,}" oninvalid="this.setCustomValidity('Must contain at least one number and one uppercase and lowercase letter, and at least 8 or more characters')" required
									   style="width:90%" placeholder="Password..." class="form-control">
						<small id="pswhelp" class="form-text text-muted">at least: 8 characters, 1 number, 1 uppercase letter</small>

					</div>
					<span class="col-md-7 control-label" id="infoPassword"></span>
					<div>
						<i class="fas fa-eye-slash" id="togglePassword"></i>&nbsp;Show
						password
					</div>
				</div>
			</div>


			<!-- ----------------- BADGE ---------------------- -->
			<div class="form-group" style="padding-top: 10px;">
				<label class="col-md-1 control-label">Badge</label>
				<div class="col-md-4 inputGroupContainer">
					<div class="input-group"
						style="padding-top: 5px; padding-bottom: 10px">
						<span class="input-group-addon"
							style="padding-right: 10px; padding-top: 7px;"> <i
							class="fas fa-user fa-lg"></i>
						</span> <input type="number" name="badge" id="badge"
							placeholder="Badge..." class="form-control">
					</div>
					<span class="col-md-7 control-label" id="infoBadge"></span>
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
						</span> <select name="masterdegree" id="degreebox" class="form-control"
							required>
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

			<div class="col-md-4 col-md-offset-1 mt-2 pt-2 mb-0">
				<button type="submit" class="btn btn-primary"
					>Sign-up</button>
			</div>
<%--			<%--%>
<%--			}--%>
<%--			%>--%>
<%--		</form>--%>
		<p class="mt-2 pt-1 mb-0">
			Do you already have an account? <a
				href="<c:url value="/student/login/"/>"
				class="link-danger">Login here</a>
		</p>
	</div>
	<footer class="footer"><%@ include file="/html/footer.html"%></footer>
</body>
</html>