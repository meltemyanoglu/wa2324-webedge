<%@page import="java.util.ArrayList"%>
<%@page import="java.util.List"%>
<%@page import="it.unipd.bc.model.Studente"%>
<jsp:useBean id="sf" class="it.unipd.bc.facade.StudentFacade"
	scope="request" />
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1" errorPage="../error.jsp"%>
<!DOCTYPE html>
<html>
<head>
<meta name="viewport" content="width=device-width, initial-scale=1">
<meta charset="ISO-8859-1">
<title>Group</title>
<%@ include file="cdn.html"%>
</head>
<body>
	<jsp:include page="navbar.jsp" />
	
	<script>
	window.onload = function() {
		/* var groupname = sessionStorage.getItem("groupname");
		if (groupname != null) {
			$("#groupname").val(groupname);
			$("#groupform").bootstrapValidator('validate')
		} */

		var description = sessionStorage.getItem("description");
		if (description == "[object HTMLTextAreaElement]" || description == null) {
			description = "";
		}
		$("#description").val(description);
	}
	function salvaInfo() {
		var groupname = $("#groupname").val();
		sessionStorage.setItem("groupname", groupname);
		var description = $("#description").val();
		sessionStorage.setItem("description", description);
	}
	function submit() {
		sessionStorage.clear();



		document.getElementById("groupformbtn").submit();
	}
	
	$(document).ready(function() {
		$('#groupform').bootstrapValidator({
			feedbackIcons: {
				valid: 'fas fa-check',
				invalid: 'fas fa-times',
				validating: 'fas fa-redo'
			},
			fields: {
				groupname: {
					container: '#infoNomeGruppo',
					validators: {
						notEmpty: {
							message: 'The group name field cannot be empty'
						},
						regexp: {
							regexp: /^[a-zA-Z0-9]{2,50}$/,
							message: 'Enter 2 to 50 characters'
						}
					}
				}
			}
		});
		$('#groupmembersform').bootstrapValidator({
			feedbackIcons: {
				valid: 'fas fa-check',
				invalid: 'fas fa-times',
				validating: 'fas fa-redo'
			},
			fields: {
				email: {
					container: '#infoEmail',
					validators: {
						notEmpty: {
							message: 'The email field cannot be empty'
						},
						regexp: {
							regexp: /^\w+([0-9\.-]?\w+)*@\w+([\.-]?\w+)*(\.\w{2,3})+$/,
							message: 'Enter a valid email'
						}
					}
				}
			}
		});

		var groupname = sessionStorage.getItem("groupname");
		if (groupname != null) {
			$("#groupname").val(groupname);
			$("#groupform").bootstrapValidator("validate")

			if($('#groupform')[0].checkValidity()){
				$("#groupformbtn").prop('disabled', false);
			} else {
				$("#groupformbtn").prop('disabled', true);
			}
		}

		
		$("#groupform").change(function() {
			if($('#groupform')[0].checkValidity()){
				$("#groupformbtn").prop('disabled', false);
			} else {
				$("#groupformbtn").prop('disabled', true);
			}
		});
	});
	</script>
	
	<div class="container">
		<div class="page-heafder">
			<h1 class="display-4">GROUP INFO</h1>
			<hr>
		</div>
		<p class="lead">Here you have to insert all the group info</p>

		<form action="/<%=application.getServletContextName()%>/creategroup"
			id="groupform" method="post" class="form-horizontal">

			<!-- ---------------- NOME GRUPPO -------------------- -->
			<div class="form-group">
				<label class="col-md-1 control-label">Group Name</label>
				<div class="col-md-4 inputGroupContainer">
					<div class="input-group"
						style="padding-top: 5px; padding-bottom: 10px">
						<span class="input-group-addon"
							style="padding-right: 10px; padding-top: 7px;"> <i
							class="fas fa-users fa-lg"></i>
						</span> <input type="text" name="groupname" id="groupname"
							placeholder="Group name..." class="form-control">
					</div>
					<span class="col-md-7 control-label" id="infoNomeGruppo"></span>
				</div>
			</div>

			<!-- ---------------- DESCRIZIONE -------------------- -->
			<div class="form-group" style="padding-top: 10px;">
				<label class="col-md-3 control-label">Description</label>
				<div class="col-md-4 inputGroupContainer">
					<div class="input-group"
						style="padding-top: 5px; padding-bottom: 10px">
						<span class="input-group-addon"
							style="padding-right: 10px; padding-top: 7px;"><i
							class="fas fa-edit fa-lg"></i> </span>
						<textarea rows="5" cols="50" name="description" id="description"
							class="form-control" placeholder="Enter a description..."></textarea>
					</div>
					<span class="col-md-7 control-label" id="infoDescrizione"></span>
				</div>
			</div>
		</form>

		<br>
		<p class="lead">Add the other group members</p>

		<%
			if(session.getAttribute("partecipants") == null) {
				List<String[]> partecipants = new ArrayList<String[]>();
				String[] userInfo = new String[4];
				Studente user = (Studente) session.getAttribute("user");
				userInfo[0] = Integer.toString(user.getBadge());
				userInfo[1] = user.getName();
				userInfo[2] = user.getSurname();
				userInfo[3] = user.getEmail();
				partecipants.add(userInfo);
				session.setAttribute("partecipants", partecipants);
			}
		%>

		<form action="/<%=application.getServletContextName()%>/addmembers"
			id="groupmembersform" method="post" class="form-horizontal">

			<!-- ---------------- PARTECIPANTS -------------------- -->
			<div class="form-group">
				<label class="col-md-2 control-label">Member's email</label>
				<div class="col-md-6 inputGroupContainer">
					<div class="input-group"
						style="padding-top: 5px; padding-bottom: 10px">
						<span class="input-group-addon"
							style="padding-right: 10px; padding-top: 7px;"><i
							class="fas fa-user-plus fa-lg"></i> </span> <input type="text"
							name="email" id="email" placeholder="Member..."
							class="form-control">

						<div class="col-md-4 col-md-offset-1" style="padding-left: 30px;">
							<button type="submit" class="btn btn-primary" onclick="salvaInfo()">
								Add <i class="fas fa-plus"></i>
							</button>
						</div>
					</div>
					<span class="col-md-7 control-label" id="infoEmail"></span>
				</div>
			</div>
		</form>
		
		<br>
		<br>
		<p class="lead">MEMBERS</p>
		<hr>

		<table class="table table-striped">
			<tr>
				<td style="width: 150px;">Badge</td>
				<td style="width: 150px;">Name</td>
				<td style="width: 150px;">Surname</td>
				<td style="width: 150px;">Email</td>
			</tr>
			<%
			List<String[]> partecipants = (List<String[]>) session.getAttribute("partecipants");
			for(int i = 0; i < partecipants.size(); i++) {
			%>
			<tr>
				<td><%= partecipants.get(i)[0] %></td>
				<td><%= partecipants.get(i)[1] %></td>
				<td><%= partecipants.get(i)[2] %></td>
				<td><%= partecipants.get(i)[3] %></td>
			</tr>
			<%
			}
			%>
		</table>
		
		<br>
		
		<form action="/<%=application.getServletContextName()%>/remove">
		<button type="submit" class="btn btn-danger btn-lg" style="position: absolute; right: 270px">
				Delete
		</button>
		</form>
		
		<button type="submit" form="groupform" disabled
		id="groupformbtn" class="btn btn-success btn-lg" style="position: absolute; right: 150px" onclick="submit()">
				Create
		</button>
		
		<p>
			<a href="home.jsp"
				style="position: absolute; bottom: 15vh; right: 1vw">Return
				to Homepage</a>
		</p>
	</div>

	<footer class="footer"><%@ include file="../../html/footer.html"%></footer>
</body>
</html>