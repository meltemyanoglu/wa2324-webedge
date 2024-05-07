<%-- 
    Document   : create-movie-form
    Created on : Apr 23, 2024, 3:35:12 PM
    Author     : vladislavtihonov
--%>

<%@ page contentType="text/html;charset=utf-8" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="utf-8">
        <title>Create Movie Form</title>
    </head>
    <body>
	<h1>Create Movie Form</h1>
	<form method="POST" enctype="application/x-www-form-urlencoded" action="/movie-webapp-1.00/create-movie">
		<label for="titleId">Title:</label>
		<input id="titleID" name="title" type="text"/><br/>
		
		<label for="directorID">Director:</label>
		<input id="directorID" name="director" type="text"/><br/>
		
		<label for="genreID">Genre:</label>
		<input id="genreID" name="genre" type="text"/><br/>
		
		<label for="releasedateID">Release date:</label>
		<input id="releasedateID" name="releasedate" type="text"/><br/><br/>
                
                <label for="trailerurlID">Trailer URL:</label>
		<input id="trailerurlID" name="trailerurl" type="text"/><br/><br/>

		<button type="submit">Submit</button><br/>
		<button type="reset">Reset the form</button>
	</form>
	</body>
</html>
