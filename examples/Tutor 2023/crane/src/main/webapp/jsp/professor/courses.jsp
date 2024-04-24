<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <%@ include file="/html/cdn.html"%>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <meta charset="ISO-8859-1">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css" type="text/css">
    <script src="${pageContext.request.contextPath}/js/course.js"></script>

    <title>Courses</title>
</head>
<body>
<jsp:include page="navbar.jsp" />

<div>
    <div class="container">
    <h2><c:out value="${sessionScope.professor.getName()} ${sessionScope.professor.getSurname()}"/></h2><hr/>
        <h5>Courses List</h5>

        <c:forEach items="${courses}"  var="course" varStatus="loop">
        <div style="margin:10px">
            <a class="btn btn-primary" href="<c:url value="/prof-home/course/${course.getId()}"/>" >${course.getName()} - ${course.getAcademicyearFormatted()}</a>
        </div>
        </c:forEach>

        <hr/>
        <h5>Add course</h5>
        <c:choose>
            <c:when test="${message.error}">
                <div class="msgmargin">
                    <div class="alert alert-danger" role="alert">
                                <span>
                                    <c:out value="${message.message}"/>
                                </span>
                    </div>
                </div>
            </c:when>
            <c:otherwise></c:otherwise>
        </c:choose>
        <form action="<c:url value="/courses/insert/"/>" method="POST" id="addNewCourse">
<%--            <div class="form-group classform">--%>
<%--                <label for="acronym">Course acronym</label>--%>
<%--                <input type="text" class="form-control" required id="acronym" name="acronym" aria-describedby="emailHelp" placeholder="Enter acronym">--%>

<%--            </div>--%>
            <div class="form-group classform">
                <label for="name">Course name</label>
                <input type="text" class="form-control" required  id="name" name="name" placeholder="Course name">
            </div>
<%--            <div class="form-group classform">--%>
<%--                <label for="cfu">Course CFU</label>--%>
<%--                <input type="number" class="form-control" required id="cfu" name="cfu" min=1" max="24" placeholder="Course CFU">--%>
<%--            </div>--%>
            <div>
                <h6 class="classform">Select the master degrees</h6>
                <c:forEach items="${degrees}"  var="deg" varStatus="loop">
                    <div>
                        <input class="form-check-input" type="checkbox" value="${deg.getId()}" name="mg_list" id="mdegree_${deg.getId()}">
                        <label class="form-check-label" for="mdegree_${loop.index}">
                                ${deg.getName()}
                        </label>
                        <div style="margin-bottom:10px">
                            <input class="form-control" type="number" disabled min=1 max=24 placeholder="cfu" required name="cfu_mg" id="cfu_mg_${deg.getId()}">

                        </div>

                    </div>

                </c:forEach>
            </div>

            <hr/>
            <div class="classform">
                <h6>Academic year</h6>
                <div class="row">
                    <div class="col-md-2">
                        <input type="number" class="form-control" name="year_from" id="academic-year-from" placeholder="Year" required min="2020" max="2030">
                    </div>
                    <div class="col-md-2">
                        <input type="number" class="form-control" name="year_to" id="academic-year-to" placeholder="Year" required min="2020" max="2030">
                    </div>
                </div>

            </div><hr/>
            <div class="classform"><h6>Set a time interval where registration is allowed</h6></div>

            <div style="margin-top: 20px">FROM:</div>
            <div class="row classform">
                <div class="col-md-2">
                    <input type="number" class="form-control" id="reg_day" name="reg_day" placeholder="Day" required min="1" max="31">
                </div>
                <div class="col-md-4">
                    <select id="reg_month" name="reg_month" class="form-control" required>
                        <option selected>Choose...</option>
                        <option value="1">January</option>
                        <option value="2">February</option>
                        <option value="3">March</option>
                        <option value="4">April</option>
                        <option value="5">May</option>
                        <option value="6">June</option>
                        <option value="7">July</option>
                        <option value="8">August</option>
                        <option value="9">September</option>
                        <option value="10">October</option>
                        <option value="11">November</option>
                        <option value="12">December</option>
                    </select>                </div>
                <div class="col-md-2">
                    <input type="number"  id="reg_year" name="reg_year" class="form-control" placeholder="Year" min="2023" max="2030" required>
                </div>
                <div class="col-md-4">
                </div>
                </div>
            <div -top>TO:</div>

            <div class="row classform">

                <div class="col-md-2">
                    <input type="number" class="form-control" id="reg_day_end" name="reg_day_end" placeholder="Day" required min="1" max="31">
                </div>
                <div class="col-md-4">
                    <select id="reg_month_end"  name="reg_month_end" required class="form-control">
                        <option selected>Choose...</option>
                        <option value="1">January</option>
                        <option value="2">February</option>
                        <option value="3">March</option>
                        <option value="4">April</option>
                        <option value="5">May</option>
                        <option value="6">June</option>
                        <option value="7">July</option>
                        <option value="8">August</option>
                        <option value="9">September</option>
                        <option value="10">October</option>
                        <option value="11">November</option>
                        <option value="12">December</option>
                    </select>                </div>
                <div class="col-md-2">
                    <input type="number"  id="reg_year_end" name="reg_year_end" class="form-control" placeholder="Year" required min="2023" max="2030">
                </div>
                <div class="col-md-4">
                </div>
                </div>
            <hr/>


            <div><h6>Set a time interval where group creation is allowed</h6></div>
            <div style="margin-top: 20px">FROM:</div>

            <div class="row classform">

                <div class="col-md-2">
                    <input type="number" class="form-control" id="group_day" name="group_day" placeholder="Day" required min="1" max="31">
                </div>
                <div class="col-md-4">
                    <select id="group_month" name="group_month" required class="form-control">
                        <option selected>Choose...</option>
                        <option value="1">January</option>
                        <option value="2">February</option>
                        <option value="3">March</option>
                        <option value="4">April</option>
                        <option value="5">May</option>
                        <option value="6">June</option>
                        <option value="7">July</option>
                        <option value="8">August</option>
                        <option value="9">September</option>
                        <option value="10">October</option>
                        <option value="11">November</option>
                        <option value="12">December</option>
                    </select>                </div>
                <div class="col-md-2">
                    <input type="number"  id="group_year" name="group_year" class="form-control" placeholder="Year" required min="2023" max="2030">
                </div>
                <div class="col-md-4">
                </div>
                </div>
            <div style="margin-top: 20px">TO:</div>

            <div class="row classform">

                <div class="col-md-2">
                    <input type="number" class="form-control" id="group_day_end" name="group_day_end" placeholder="Day" required min="1" max="31">
                </div>
                <div class=" col-md-4">
                    <select id="group_month_end" name="group_month_end" required class="form-control">
                        <option selected>Choose...</option>
                        <option value="1">January</option>
                        <option value="2">February</option>
                        <option value="3">March</option>
                        <option value="4">April</option>
                        <option value="5">May</option>
                        <option value="6">June</option>
                        <option value="7">July</option>
                        <option value="8">August</option>
                        <option value="9">September</option>
                        <option value="10">October</option>
                        <option value="11">November</option>
                        <option value="12">December</option>
                    </select>                </div>
                <div class=" col-md-2">
                    <input type="number"  id="group_year_end" name="group_year_end" class="form-control" placeholder="Year" min="2023" max="2030" required >
                </div>
                <div class=" col-md-4">
                </div>
                </div>


                <hr/>




            <div><h6>Set a time interval where students evaluation is allowed</h6></div>
            <div style="margin-top: 20px">FROM:</div>

            <div class="row classform">
                <div class="col-md-2">
                    <input type="number" class="form-control" id="assess_day" name="assess_day" placeholder="Day" required min="1" max="31">
                </div>
                <div class="col-md-4">
                    <select id="assess_month" name="assess_month" required  class="form-control">
                        <option selected>Choose...</option>
                        <option value="1">January</option>
                        <option value="2">February</option>
                        <option value="3">March</option>
                        <option value="4">April</option>
                        <option value="5">May</option>
                        <option value="6">June</option>
                        <option value="7">July</option>
                        <option value="8">August</option>
                        <option value="9">September</option>
                        <option value="10">October</option>
                        <option value="11">November</option>
                        <option value="12">December</option>
                    </select>                </div>
                <div class="col-md-2">
                    <input type="number"  id="assess_year"  name="assess_year" class="form-control" placeholder="Year" required min="2023" max="2030">
                </div>
                <div class="col-md-4"></div>
            </div>
            <div style="margin-top: 20px">TO:</div>

            <div class="row classform">
                <div class="col-md-2">
                    <input type="number" class="form-control" id="assess_day_end" name="assess_day_end" placeholder="Day" required min="1" max="31">
                </div>
                <div class="col-md-4">
                    <select id="assess_month_end" name="assess_month_end" class="form-control" required>
                        <option selected>Choose...</option>
                        <option value="1">January</option>
                        <option value="2">February</option>
                        <option value="3">March</option>
                        <option value="4">April</option>
                        <option value="5">May</option>
                        <option value="6">June</option>
                        <option value="7">July</option>
                        <option value="8">August</option>
                        <option value="9">September</option>
                        <option value="10">October</option>
                        <option value="11">November</option>
                        <option value="12">December</option>
                    </select>                </div>
                <div class="col-md-2">
                    <input type="number"  id="assess_year_end" name="assess_year_end" class="form-control" placeholder="Year" required min="2023" max="2030">
                </div>
                <div class="col-md-4"></div>

            </div>


            <button style="margin-top:20px" type="submit" class="btn btn-primary">Submit</button>
        </form>
    </div>
</div>
<footer class="footer"><%@ include file="/html/footer.html"%></footer>

</body>
</html>
