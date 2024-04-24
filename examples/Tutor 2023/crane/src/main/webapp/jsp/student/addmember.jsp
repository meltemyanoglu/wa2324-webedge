<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html" pageEncoding="UTF-8" %>


<!DOCTYPE html>
<html>
<head>
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<meta charset="ISO-8859-1">
	<title>Group creation</title>
	<%@ include file="../../html/cdn.html"%>
	<script src="${pageContext.request.contextPath}/js/group.js"></script>
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/group.css" type="text/css">
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css" type="text/css">

</head>
<body>
<jsp:include page="navbar.jsp" />



<div class="container">
	<div >
		<h2 >New member</h2>
		<hr>
	</div>
	<p >Insert a new member</p>

	<form action="<c:url value="/group/addmember/"/>"
		  id="addmemberform" method="post" class="form-horizontal">

	<h5 >Add a new member</h5>
<%--	<form action="<c:url value="/student/info/"/>"--%>
<%--		  id="groupmembersform" method="post" class="form-horizontal">--%>

	<!-- ---------------- PARTECIPANTS -------------------- -->
	<div class="form-group">
		<label class="col-md-2 control-label">Member's email</label>
		<div class="col-md-6 inputGroupContainer">
			<div class="input-group"
				 style="padding-top: 5px; padding-bottom: 10px">
					<span class="input-group-addon"
						  style="padding-right: 10px; padding-top: 7px;"><i
							class="fas fa-user-plus fa-lg"></i> </span>
				<input type="text"
					   name="email" id="email" placeholder="Member..."
					   class="form-control">


			</div>
			<span class="col-md-7 control-label" id="infoEmail"></span>
		</div>
	</div>

	<button type="submit" form="addmemberform"
			id="addmemberformsubmit" class="btn btn-success btn-lg centerbutn"  >
		Add
	</button>
	</form>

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
	<p>
		<a href="home.jsp"
		   style="position: absolute; bottom: 15vh; right: 1vw">Return
			to Homepage</a>
	</p>

</div>

<footer class="footer"><%@ include file="../../html/footer.html"%></footer>
</body>
</html>