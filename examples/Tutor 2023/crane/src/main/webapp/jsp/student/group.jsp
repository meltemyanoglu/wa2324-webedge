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
		<h2 >New group</h2>
		<hr>
	</div>
	<p >Insert a <b>name</b>, a <b>description</b> and a list of members</p>

	<form action="<c:url value="/group/create/"/>"
		  id="groupform" method="post" class="form-horizontal">

		<!-- ---------------- GROUP NAME -------------------- -->
		<div class="form-group">
			<label class="col-md-1 control-label">Name</label>
			<div class="col-md-4 inputGroupContainer">
				<div class="input-group"
					 style="padding-top: 5px; padding-bottom: 10px">
						<span class="input-group-addon"
							  style="padding-right: 10px; padding-top: 7px;"> <i
								class="fas fa-users fa-lg"></i>
						</span> <input type="text" name="groupname" id="groupname" oninput="setCustomValidity('')"
									   oninvalid="this.setCustomValidity('Setting a name is mandatory')"

					placeholder="Enter a name..." required class="form-control">
				</div>
				<span class="col-md-7 control-label" id="infoNomeGruppo"></span>
			</div>
		</div>

		<!-- ---------------- DESCRIPTION -------------------- -->
		<div class="form-group" style="padding-top: 10px;">
			<label class="col-md-3 control-label">Description</label>
			<div class="col-md-4 inputGroupContainer">
				<div class="input-group"
					 style="padding-top: 5px; padding-bottom: 10px">
						<span class="input-group-addon"
							  style="padding-right: 10px; padding-top: 7px;"><i
								class="fas fa-edit fa-lg"></i> </span>
					<textarea rows="5" cols="50" name="description" id="description" required oninput="setCustomValidity('')"
							  oninvalid="this.setCustomValidity('Setting a description is mandatory')"
							  class="form-control" placeholder="Enter a description..."></textarea>
				</div>
				<span class="col-md-7 control-label" id="infoDescrizione"></span>
			</div>
		</div>


	<br>
	<h5 >Add the other group members</h5>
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

				<div class="col-md-4 col-md-offset-1" style="padding-left: 30px;">
					<button id="add_new_member"  class="btn btn-primary">
						Add <i class="fas fa-plus"></i>
					</button>
				</div>
			</div>
			<span class="col-md-7 control-label" id="infoEmail"></span>
		</div>
	</div>
<%--	</form>--%>


	<br>
	<br>
	<h5>MEMBERS</h5>
	<div id="error_log"></div>
	<div id="membersbox">
		<table class="table table-striped" id="members_table">

		<tr>
			<th ></th>
			<th >Email</th>
			<th >Name</th>
			<th >Surname</th>
<%--			<th >Badge</th>--%>
		</tr>
		<tr>
			<td><button type="button" class="btn btn-danger btn-sm" disabled>Remove</button></td>
			<td >${sessionScope.student.getEmail()}</td>
			<td >${sessionScope.student.getName()}</td>
			<td >${sessionScope.student.getSurname()}</td>
<%--			<td >${sessionScope.student.getBadge()}</td>--%>
			<input type="hidden" name="member" value="${sessionScope.student.getEmail()}" />
		</tr>
		</table>


	</div>
	<hr>



	<br>

<%--	<form action="/<%=application.getServletContextName()%>/remove">--%>
<%--		<button type="submit" class="btn btn-danger btn-lg" style="position: absolute; right: 270px">--%>
<%--			Delete--%>
<%--		</button>--%>
<%--	</form>--%>

	<button type="submit" form="groupform"
			id="groupformbtn" class="btn btn-success btn-lg centerbutn"  >
		Create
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