<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Welcome, $<%= session.getAttribute("username") %>!</title>
</head>
<body>

<h1>Welcome to your Movie Master User Page, <%= session.getAttribute("username") %>!</h1>

<p>Personal information:</p>
<ul>
  <li>Email: <%= session.getAttribute("email") %></li>
  <li>Name: <%= session.getAttribute("name") %></li>
  <li>Surname: <%= session.getAttribute("surname") %></li>
  <li>Username: <%= session.getAttribute("username") %></li>
</ul>

<h2>Your Watchlist</h2>
<% 
  // Assuming you have a mechanism to store user's watchlist (e.g., session, database)
  String[] watchlist = (String[]) session.getAttribute("watchlist");
  
  if (watchlist != null) {
%>
   <ul>
     <% for (String movie : watchlist) { %>
       <li><%= movie %></li>
     <% } %>
   </ul>
<% 
  } else {
%>
   <p>Your watchlist is currently empty.</p>
<% 
  } 
%>

<br/>
<a href="index.jsp">Go to Home Page</a>
<a href="create-rates-form.jsp">Create new rating for the movie</a>

<%-- Error Handling (cast exception) --%>
<% 
  // In case there's an issue casting session attribute to String[]
  Throwable t = (Throwable) request.getAttribute("javax.servlet.error.exception");
  if (t != null && t.getClass().getName().equals("java.lang.ClassCastException")) {
%>
  <p style="color: red">An error occurred while displaying your watchlist. Please try again later.</p>
<% 
  } 
%>

</body>
</html>
