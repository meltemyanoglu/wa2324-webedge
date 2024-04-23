<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html" pageEncoding="UTF-8" %>
<%--<%@ page contentType="text/html;charset=UTF-8" language="java" %>--%>
<!DOCTYPE html>
<html>
<head>
    <%@ include file="/html/cdn.html"%>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <meta charset="ISO-8859-1">
    <title>Home</title>
    <script src="${pageContext.request.contextPath}/js/home.js"></script>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css" type="text/css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/home.css" type="text/css">
</head>
<body>
<div class="container">
    <div style="padding: 3%">
        <div style="display: inline-block">
            <img width="50" height="50" style="margin-left: 20px"
                    src="<c:url value="/load"><c:param name="group" value="${group.getName()}"/></c:url>"/>
        </div>
        <h2 style="display: inline-block"><c:out value="${group.name}"/></h2>
        <hr>
        <p><c:out value="${group.getDescription()}"/></p>
        <div>
            <h4>Members List</h4>

            <table class="table table-striped group_desc" id="members_table">

                <tr>
                    <th >Email</th>
                    <th >Name</th>
                    <th >Surname</th>
                    <%--						<th >Badge</th>--%>
                </tr>
                <c:forEach items="${members}"  var="s" varStatus="loop">
                    <tr id="${s.getId()}">
                        <td >${s.getEmail()}</td>
                        <td >${s.getName()}</td>
                        <td >${s.getSurname()}</td>

                            <%--							<td >${s.getBadge()}</td>--%>
                    </tr>
                </c:forEach>

            </table>
            	<p>
            		<a href="${pageContext.request.contextPath}"
            		   style="position: absolute; bottom: 15vh; right: 1vw">Return
            			to Homepage</a>
            	</p>
        </div>
    </div>
</div>
</body>
</html>