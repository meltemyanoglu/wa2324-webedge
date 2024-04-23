<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html" pageEncoding="UTF-8" %>


<!DOCTYPE html>
<html>
<head>
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<meta charset="ISO-8859-1">
	<title>Group creation</title>
	<%@ include file="../html/cdn.html"%>
<%--	<script src="${pageContext.request.contextPath}/js/group.js"></script>--%>
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/group.css" type="text/css">
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css" type="text/css">

</head>
<body>
<%--<jsp:include page="navbar.jsp" />--%>



<div class="container">
	<div >
		<h2 >New group for Web application</h2>
		<hr>
	</div>
	<p >Insert a <b>name</b>, a <b>description</b> and the numnber of members and a logo</p>

	<form method="post" action="<c:url value="group/create"/> "
		  id="groupform" enctype="multipart/form-data" class="form-horizontal">

		<!-- ---------------- GROUP NAME -------------------- -->
		<div class="form-group">
			<label class="col-md-1 control-label">Name</label>
			<div class="col-md-4 inputGroupContainer">
				<div class="input-group"
					 style="padding-top: 5px; padding-bottom: 10px">
						<span class="input-group-addon"
							  style="padding-right: 10px; padding-top: 7px;"> <i
								class="fas fa-users fa-lg"></i>
						</span>
					<input type="text" name="groupname" id="groupname" oninput="setCustomValidity('')"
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
		<!-- ---------------- MEMBERS NUMBER -------------------- -->
		<div class="form-group" style="padding-top: 10px;">
			<label class="col-md-3 control-label">Number of Members</label>
			<div class="col-md-4 inputGroupContainer">
				<div class="input-group"
					 style="padding-top: 5px; padding-bottom: 10px">
						<span class="input-group-addon"
							  style="padding-right: 10px; padding-top: 7px;"><i
								class="fas fa-user fa-lg"></i> </span>
					<input type="number" min="2" max="10" name="membersNumber" id="membersNumber"  required oninput="setCustomValidity('')"
						   oninvalid="this.setCustomValidity('Set a valid number from 2 to 10')"
						   class="form-control" placeholder="Enter a valid number of members">
				</div>
			</div>
		</div>

		<br><!-- ---------------- GROUP IMG -------------------- -->
		<div class="form-group" style="padding-top: 10px;">
			<label class="col-md-3 control-label">Group logo</label>
			<div class="col-md-4 inputGroupContainer">
				<div class="input-group"
					 style="padding-top: 5px; padding-bottom: 10px">
						<span class="input-group-addon"
							  style="padding-right: 10px; padding-top: 7px;">
<i
		class="fas fa-image fa-lg"></i> 						</span>
					<input type="file" name="photo" required
						   class="form-control" accept="image/png, image/jpeg, .jpg, .jpeg, .png" placeholder="Add a png file">
				</div>
			</div>
		</div>

		<br>


		<button type="submit" form="groupform"
				id="groupformbtn" class="btn btn-success btn-lg centerbutn"  >
			Create
		</button>
	</form>



	<hr/>
	<form method="get" action="<c:url value="home"/> "
		  id="searchgroupform" enctype="multipart/form-data" class="form-horizontal">

		<!-- ---------------- GROUP NAME -------------------- -->
		<div class="form-group">
			<label class="col-md-1 control-label">Name</label>
			<div class="col-md-4 inputGroupContainer">
				<div class="input-group"
					 style="padding-top: 5px; padding-bottom: 10px">
						<span class="input-group-addon"
							  style="padding-right: 10px; padding-top: 7px;"> <i
								class="fas fa-users fa-lg"></i>
						</span>
					<input type="text" name="groupnamesearch" oninput="setCustomValidity('')"
						   oninvalid="this.setCustomValidity('Setting a name is mandatory')"

						   placeholder="Enter a name..." required class="form-control">
				</div>
			</div>
		</div>




		<button type="submit" form="searchgroupform"
				 class="btn btn-success btn-lg centerbutn"  >
			Search
		</button>
	</form><hr/>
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

<%--	<p>--%>
<%--		<a href="home.jsp"--%>
<%--		   style="position: absolute; bottom: 15vh; right: 1vw">Return--%>
<%--			to Homepage</a>--%>
<%--	</p>--%>
	<jsp:include page="memberslist.jsp" />

</div>

<footer class="footer"><%@ include file="../html/footer.html"%></footer>
</body>
</html>