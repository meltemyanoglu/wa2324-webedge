<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <%@ include file="/html/cdn.html"%>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <meta charset="ISO-8859-1">
    <title>Home</title>
    <script src="${pageContext.request.contextPath}/js/prof-home.js"></script>

    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css" type="text/css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/home.css" type="text/css">
</head>
<body>
<jsp:include page="navbar.jsp" />
<div style="padding: 2%">


    <h2><c:out value="${sessionScope.professor.getName()} ${sessionScope.professor.getSurname()}"/> -
        <c:out value="${sessionScope.course.getName()}"/> <c:out value="${sessionScope.course.getAcademicyearFormatted()}"/> - Students</h2>
    <hr/>

    <div>
        <form method="post" action="<c:url value="/student/update/"/>">

        <table class="table table-striped group_desc" id="members_table">
            <tr>
                <th>Email</th>
                <th>Name</th>
                <th>Surname</th>
                <th>Master degree</th>
                <th>Group name</th>
                <th>Homeworks score</th>
                <th>Calibrated score</th>
                <th>Exam score</th>
                <th>Final score</th>
                <th style="width:20%">Notes</th>
            </tr>
            <c:forEach items="${students}" var="s" varStatus="loop">

                <tr>

                        <td >${s.getEmail()}</td>
                        <td >${s.getName()}</td>
                        <td >${s.getSurname()}</td>
                        <td >${s.getMasterID()}</td>
                        <td >${s.getGroupName()}</td>
                        <td>
                            <input type="number" step="0.1"  name="hw_score_${s.getId()}" class="form-control" value="${s.getHomeworksScore()}" >
                        </td>
                        <td>
                            <input type="number" step="0.1"  name="calibrated_score_${s.getId()}" class="form-control" value="${s.getCalibratedScore()}" >
                        </td>
                        <td>
                            <input type="number" step="0.1"  name="exam_score_${s.getId()}" class="form-control" value="${s.getExamScore()}" >
                        </td>
                        <td>
                            <input type="number" step="0.1"  name="final_score_${s.getId()}" class="form-control" value="${s.getFinalScore()}" >
                        </td>
                        <td style="width:20%">
                            <textarea rows="5" style="width:100%" name="notes_${s.getId()}" >${s.getNotes()}</textarea>
                        </td>
<%--                        <td >${s.getHomeworksScore()}</td>--%>
<%--                        <td >${s.getCalibratedScore()}</td>--%>
<%--                        <td >${s.getExamScore()}</td>--%>
<%--                        <td >${s.getFinalScore()}</td>--%>
<%--                        <td style="width:20%">${s.getNotes()}</td>--%>



                        <%--							<td >${s.getBadge()}</td>--%>
                </tr>
            </c:forEach>
        </table>
            <button type="submit" class="btn btn-primary btn-lg">Update</button>
        </form>
    </div>






</div>
<footer class="footer"><%@ include file="/html/footer.html"%></footer>
</body>
</html>