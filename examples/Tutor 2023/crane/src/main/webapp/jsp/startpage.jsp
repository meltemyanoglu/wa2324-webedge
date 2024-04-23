<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html" pageEncoding="UTF-8" %>
<%@ include file="/html/cdn.html"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="utf-8">
    <title>Welcome</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">


    <meta name="viewport" content="width=device-width, initial-scale=1">
    <meta charset="ISO-8859-1">
    <title>Login</title>
    <%--	<script src="${pageContext.request.contextPath}/js/login.js"></script>--%>
</head>
<body>
<%--<jsp:include page="navbar.jsp" />--%>
<div class="headerup"></div>
<div class="container">

    <div class='imgcenter'>
        <img src="${pageContext.request.contextPath}/media/cutlogostart.png" style="max-height: 50vh;" alt="The IIIA Hub Logo">
    </div>

            <div class="welcome">                <h3>Welcome! Login as a:</h3>
            </div>
            <div class="button-container">
                <a class="btn btn-danger btn-lg" href="<c:url value="/professor/login/"/>" role="button">Professor</a>

                <a class="btn btn-primary btn-lg" href="<c:url value="/student/login/"/>" role="button">Student</a>



            </div>

</div>
<footer class="footer"><%@ include file="/html/footer.html"%></footer>
</body>
</html>