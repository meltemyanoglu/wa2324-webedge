<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Login</title>
</head>
<body>

<h1>Login</h1>
	<form method="POST" action="/movie-webapp-1.00/user-login">
    	<label for="email">email:</label>
        <input name="email" type="text"/><br/><br/>
            
        <label for="password">password:</label>
        <input name="password" type="password"/><br/><br/>
        <button type="submit">Submit</button><br/>

    </form>

        <c:choose>
            <c:when test="${message.error}">
            <p><c:out value="${message.message}"/></p>
            </c:when>
            <c:otherwise></c:otherwise>
        </c:choose>

</body>
</html>