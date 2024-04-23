<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <%@ include file="/html/cdn.html"%>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <meta charset="ISO-8859-1">
    <title>Gorups list</title>
    <script src="${pageContext.request.contextPath}/js/groupslist.js"></script>

    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css" type="text/css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/home.css" type="text/css">
</head>
<body>
<jsp:include page="navbar.jsp" />
<div class="container">

    <h2>Groups List - <c:out value="${sessionScope.course.getName()}"/> <c:out value="${sessionScope.course.getAcademicyearFormatted()}"/></h2>
    <div><b>Confirm</b> saves the evaluations without publishing them. Remember to Confirm before publish.</div>
    <hr/>

    <c:forEach items="${groups}"  var="group" varStatus="loop">

        <div>
                <h4 style="text-align: center;display: inline-block">${group.getName()}</h4>
<%--            <iframe name="escape" style="display:none;"></iframe>--%>

            <form id="groupForm_${group.getName()}" action="<c:url value="/homeworkscore/insert/"/>" method="POST"   name="groupEvalSubmit">
                <input type="hidden" value="${group.getName()}" name="group" id="${group.getName()}">
                <div class="row" style="margin:10px 0">
                    <div class="col-md-6">
<%--                        <input type="text" id="type_${loop.index}" placeholder="Homework type..." >--%>

                                <textarea required class="form-control" rows="1" name="type" placeholder="Homework Type" id="type_${group.getName()}" ></textarea>
                    </div>
                    <div class="col-md-6">
                        <input type="number" required style="height: 100%" id="score_${group.getName()}" placeholder="score" step="0.1" name="score" min="0" max="100">


<%--                        <input type="password" name="password" id="password"  oninput="setCustomValidity('')"--%>
<%--                               pattern="(?=.*\d)(?=.*[a-z])(?=.*[A-Z]).{8,}" oninvalid="this.setCustomValidity('Must contain at least one number and one uppercase and lowercase letter, and at least 8 or more characters')" required--%>
<%--                               placeholder="Password..." class="form-control">--%>
<%--                        <textarea placeholder="Score" rows="1" class="form-control" name="score_${loop.index}"></textarea>--%>
                    </div>

                </div>
                <div class="row" style="margin:10px 0">
                    <div class="col-md-12">
<%--                        <input type="text" id="comment_${loop.index}" placeholder="Comment..."  >--%>

                        <textarea class="form-control" placeholder="Homework Comment" name="comment" id="comment_${group.getName()}"  rows="10"></textarea>
                    </div>
                </div>
                <div id="alert_div_${group.getName()}"></div>

            <button style="margin: 20px 0" class="btn btn-primary" id="confirm_${group.getName()}" type="submit" name="submitscore" >Confirm Evaluation</button>
            <button  class="btn btn-danger" name="publish_scores" id="publish_scores_${group.getName()}">Publish</button>
            </form>

    <hr/>
        </div>


        </c:forEach>
<%--    <table class="table table-striped group_desc" id="members_table">--%>
<%--        <tr>--%>
<%--        <th>Name</th>--%>
<%--        <th>Type</th>--%>
<%--        <th>Score</th>--%>
<%--        <th>Comment</th>--%>
<%--    </tr>--%>


<%--    <c:forEach items="${groups}"  var="group" varStatus="loop">--%>
<%--        <tr>--%>
<%--            <td >${group.getName()}</td>--%>
<%--            <td><textarea class="form-control" name="type_${loop.index}" ></textarea></td>--%>
<%--            <td><textarea class="form-control" name="score_${loop.index}"></textarea></td>--%>
<%--            <td><textarea class="form-control" name="comment_${loop.index}"  rows="15"></textarea></td>--%>
<%--                &lt;%&ndash;				<td ><button type="button" class="btn btn-primary btn-sm">Evaluate</button></td>&ndash;%&gt;--%>
<%--        </tr>--%>
<%--    </c:forEach>--%>
<%--    </table>--%>
</div>


</body>
</html>
