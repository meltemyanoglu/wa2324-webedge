<%-- 
    Document   : create-rates-form
    Created on : Apr 27, 2024, 09:20:12 PM
    Author     : Kejsi Bimaj
--%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<title>Rating Confirmation</title>
</head>
<body>
<h1>Rating Confirmation</h1>
<%

	String userEmail = (String) session.getAttribute("useremail");
	String movieId = (String) session.getAttribute("movieId");
	String score = (String) session.getAttribute("score");
	String review = (String) session.getAttribute("review");
	Boolean errorFlag = (Boolean) session.getAttribute("errorFlag");
%>

<c:choose>
	<c:when test="${errorFlag != null && errorFlag}">
		<p>There was an error processing your rating. Please try again.</p>
	</c:when>
	<c:otherwise>
		<p>Thank you, <%= userEmail %>! Your rating has been submitted successfully.</p>
		<p>Movie ID: <%= movieId %></p>
		<p>Score: <%= score %></p>
		<p>Review: <%= review %></p>
	</c:otherwise>
</c:choose>

<a href="<%= request.getContextPath() %>/index.jsp">Go back to home page</a>
</body>
</html>
