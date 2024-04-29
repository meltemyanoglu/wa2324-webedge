<%-- 
    Document   : create-person-form
    Created on : Apr 23, 2024, 3:35:12 PM
    Author     : vladislavtihonov
--%>

<%@ page contentType="text/html;charset=utf-8" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="utf-8">
        <title>Create Person Form</title>
    </head>
    <body>
	<h1>Create Person Form</h1>
	<form method="POST" enctype="application/x-www-form-urlencoded" action="/movie-webapp-1.00/create-person">
		<label for="nameId">Name:</label>
		<input id="nameID" name="name" type="text"/><br/>
		
		<label for="surnameID">Surname:</label>
		<input id="surnameID" name="surname" type="text"/><br/>
		
		<label for="shortBioID">Short Bio:</label>
		<input id="shortBioID" name="shortBio" type="text"/><br/>
		
		<label for="roleID">Role:</label>
		<input id="roleID" name="role" type="text"/><br/><br/>
                
                <label for="birthplaceID">Birth place:</label>
		<input id="birthplaceID" name="birthplace" type="text"/><br/><br/>

		<label for="birthdateID">Birth date: </label>
		<input id="birthdateID" name="birthdate" type="text"/><br/><br/>
                
		<label for="photolinkID">link to the photo: </label>
		<input id="photolinkID" name="photolink" type="text"/><br/><br/>

		<button type="submit">Submit</button><br/>
		<button type="reset">Reset the form</button>
	</form>
	</body>
</html>
