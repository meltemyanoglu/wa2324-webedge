<%@ page contentType="text/html;charset=utf-8" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="utf-8">
        <title>Add Award Form</title>
    </head>
    <body>
        <h1>Add Award Form</h1>
        <form method="POST" enctype="application/x-www-form-urlencoded" action="/movie-webapp-1.00/add-award">
            <label for="awardID">Award ID:</label>
            <input id="awardID" name="awardId" type="text"/><br/>
            
            <label for="movieID">Movie ID:</label>
            <input id="movieID" name="movieId" type="text"/><br/>
            
            <label for="personID">Person ID:</label>
            <input id="personID" name="personId" type="text"/><br/>
            
            <label for="category">Category:</label>
            <input id="category" name="category" type="text"/><br/><br/>
                    
            <label for="year">Year:</label>
            <input id="year" name="year" type="text"/><br/><br/>
    
            <label for="winnername">Winner Name: </label>
            <input id="winnername" name="winnerName" type="text"/><br/><br/>
                    
            <label for="genre">Genre: </label>
            <input id="genre" name="genre" type="text"/><br/><br/>
    
            <button type="submit">Submit</button><br/>
            <button type="reset">Reset the form</button>
        </form>
        </body>
    </html>