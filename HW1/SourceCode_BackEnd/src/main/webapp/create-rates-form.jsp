<%-- 
    Document   : create-rates-form
    Created on : Apr 27, 2024, 09:20:12 PM
    Author     : Kejsi Bimaj
--%>

<%@ page contentType="text/html;charset=utf-8" %>
<!DOCTYPE html>
<html>
<head>
	<meta charset="utf-8">
	<title>Submit Rate</title>
</head>
<body>
<h1>Submit Rate</h1>
<form method="POST" enctype="application/x-www-form-urlencoded" action="/movie-webapp-1.00/createrates">
	<label for="useremail">User Email:</label>
	<input id="useremail" name="useremail" type="email" required/><br/>

	<label for="movieId">Movie ID:</label>
	<input id="movieId" name="movieId" type="text" required/><br/>

	<label for="score">Score:</label>
	<input id="score" name="score" type="number" min="1" max="10" required/><br/>

	<label for="review">Review:</label>
	<textarea id="review" name="review" rows="4" cols="50" required></textarea><br/><br/>

	<button type="submit">Submit</button><br/>
	<button type="reset">Reset the form</button>
</form>
</body>
</html>