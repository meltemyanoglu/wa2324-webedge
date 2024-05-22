<%-- 
    Document   : delete-person-form
    Created on : May 23, 2024, 8:41:44 AM
    Author     : vladislavtihonov
--%>

<%@ page contentType="text/html;charset=utf-8" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="utf-8">
        <title>Delete Person Form</title>
    </head>
    <body>
	<h1>Delete Person Form</h1>
	<form method="POST" enctype="application/x-www-form-urlencoded" action="/movie-webapp-1.00/delete-person">
		<label for="id">Name:</label>
		<input id="id" name="id" type="text"/><br/>
		
		<button type="submit">Submit</button><br/>
		<button type="reset">Reset the form</button>
	</form>
	</body>
</html>
