<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Movie Details</title>
</head>
<body>
    <h1>Movie Details</h1>
    <h2><%= request.getAttribute("title") %></h2>
    <p><strong>Director:</strong> <%= request.getAttribute("director") %></p>
    <p><strong>Release Date:</strong> <%= request.getAttribute("releaseDate") %></p>
    <p><strong>Genre:</strong> <%= request.getAttribute("genre") %></p>
</body>
</html>
