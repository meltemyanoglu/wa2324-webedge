<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Register User</title>
</head>
<body>

<h1>Register User</h1>
	<form method="POST" enctype="application/x-www-form-urlencoded" action="/movie-webapp-1.00/register-user">
		<label for="nameId">Name:</label>
		<input id="nameID" name="name" type="text"/><br/>
		
		<label for="surnameID">Surname:</label>
		<input id="surnameID" name="surname" type="text"/><br/>
		
		<label for="username">Username:</label>
		<input id="username" name="username" type="text"/><br/>
		
		<label for="e-mail">E-mail:</label>
		<input id="e-mail" name="email" type="text"/><br/><br/>
                
		<label for="password">Password:</label>
		<input id="password" name="password" type="text"/><br/><br/>

		<button type="submit">Submit</button><br/>
		<button type="reset">Reset the form</button>
	</form>

</body>
</html>