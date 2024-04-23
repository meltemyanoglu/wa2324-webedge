package it.unipd.dei.webapp.students_webapp.servlet;

import it.unipd.dei.webapp.students_webapp.dao.*;
import it.unipd.dei.webapp.students_webapp.resource.Course;
import it.unipd.dei.webapp.students_webapp.resource.MasterDegree;
import it.unipd.dei.webapp.students_webapp.resource.Message;
import it.unipd.dei.webapp.students_webapp.resource.Professor;
import it.unipd.dei.webapp.students_webapp.utils.ErrorCode;
import jakarta.mail.MessagingException;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.json.JSONObject;

import java.io.IOException;
import java.sql.SQLException;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Properties;


@WebServlet(name = "CoursesServlet", value = "/courses/")

public class CoursesServlet extends AbstractDatabaseServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String op = request.getRequestURI();
        op = op.substring(op.lastIndexOf("courses") + 8);
        switch (op ){
            case "list":
                listOperations(request, response);
                break;
            case "all":
                try{
                    HttpSession session = request.getSession();
                    Professor professor = (Professor) session.getAttribute("professor");
                    ArrayList<Course> course_list = getCourses(professor);
                    session.setAttribute("courses",course_list);
                    // needed in the form to create a new course in the courses.jsp page
                    ArrayList<MasterDegree> mg = new MasterDegreeDAO(getDataSource().getConnection()).getAllMasterDegrees();
                    request.setAttribute("degrees",mg);

                    // list of courses of a professor
                    request.setAttribute("courses",course_list);
                    request.getRequestDispatcher("/jsp/professor/courses.jsp").forward(request,response);

                } catch (SQLException e){
                    //something unexpected happened: we write it into the logger
                    writeError(response, ErrorCode.INTERNAL_ERROR);
                    logger.error("stacktrace:", e);
                }

                break;

        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String op = request.getRequestURI();
        op = op.substring(op.lastIndexOf("courses") + 8);
        switch (op ){
//            case "all":
//                request.getRequestDispatcher("/jsp/professor/courses.jsp").forward(request,response);
//                break;

            case "update-deadlines/":
                updateOperations(request,response);
                break;
            case "insert/":
                insertOperations(request,response);

                break;

        }
    }

    public ArrayList<Course> getCourses(Professor professor){
        ArrayList<Course> course;
        try {
            course = new CourseProfessorDAO(getDataSource().getConnection(),professor).getAllCourses();
        } catch (SQLException e) {
            logger.error("stacktrace:", e);
//            writeError(response, ErrorCode.INTERNAL_ERROR);
            return null;
        }
        return course;
    }


    public void updateOperations(HttpServletRequest req, HttpServletResponse res) throws IOException,ServletException {

        HttpSession session = req.getSession();
        // insert three new deadlines for a course
        try {

            int reg_day = Integer.parseInt(req.getParameter("reg_day"));
            int reg_year = Integer.parseInt(req.getParameter("reg_year"));
            int reg_day_end = Integer.parseInt(req.getParameter("reg_day_end"))+1;
            int reg_year_end = Integer.parseInt(req.getParameter("reg_year_end"));
            int reg_month = Integer.parseInt(req.getParameter("reg_month"));
            int reg_month_end = Integer.parseInt(req.getParameter("reg_month_end"));



            int group_day = Integer.parseInt(req.getParameter("group_day"));
            int group_year = Integer.parseInt(req.getParameter("group_year"));
            int group_day_end = Integer.parseInt(req.getParameter("group_day_end"))+1;
            int group_year_end = Integer.parseInt(req.getParameter("group_year_end"));
            int group_month = Integer.parseInt(req.getParameter("group_month"));
            int group_month_end = Integer.parseInt(req.getParameter("group_month_end"));


            int assess_day = Integer.parseInt(req.getParameter("assess_day"));
            int assess_year = Integer.parseInt(req.getParameter("assess_year"));
            int assess_day_end = Integer.parseInt(req.getParameter("assess_day_end"))+1;
            int assess_year_end = Integer.parseInt(req.getParameter("assess_year_end"));
            int assess_month = Integer.parseInt(req.getParameter("assess_month"));
            int assess_month_end = Integer.parseInt(req.getParameter("assess_month_end"));

            try{
                LocalDate regFrom = LocalDate.of(reg_year,reg_month,reg_day);
                LocalDate regTo = LocalDate.of(reg_year_end,reg_month_end,reg_day_end);
                LocalDate groupFrom = LocalDate.of(group_year,group_month,group_day);
                LocalDate grouTo = LocalDate.of(group_year_end,group_month_end,group_day_end);
                LocalDate assessFrom = LocalDate.of(assess_year,assess_month,assess_day);
                LocalDate assessTo = LocalDate.of(assess_year_end,assess_month_end,assess_day_end);
                String assessdeadline = "["+assessFrom+","+assessTo+")";
                String regdeadline = "["+regFrom+","+regTo+")";
                String groupdeadline = "["+groupFrom+","+grouTo+")";

                if( regFrom.isAfter(regTo) || groupFrom.isAfter(grouTo) || assessFrom.isAfter(assessTo)){
                    // in this case the deadlines are not correctly set, send an error message
                    ErrorCode ec = ErrorCode.WRONG_INTERVALS;
                    res.setStatus(ec.getHTTPCode());
                    Message m = new Message(true, "Problems with deadlines");
                    req.setAttribute("message", m);

                    req.getRequestDispatcher("/jsp/professor/deadlines.jsp").forward(req, res);
                }
                else{
                    Course cur = (Course) session.getAttribute("course");
                    Professor professor = (Professor) session.getAttribute("professor");
                    int result = new UpdateCourseDeadlinesDAO(getDataSource().getConnection(),cur.getId(),regdeadline,groupdeadline,assessdeadline).update();
                    if(result == 1){
                        logger.info("the professor {} updated the deadlines for the course: {}",professor.getEmail(),cur.getName());

                        res.sendRedirect(req.getContextPath()+"/prof-home/course/"+cur.getId());

                    } else{
                        logger.error("ERROR - the professor {} COULD NOT UPDATE the deadlines for the course: {}",professor.getEmail(),cur.getName());

                        ErrorCode ec = ErrorCode.ERROR_SAVING_EVAL;
                        res.setStatus(ec.getHTTPCode());
                        Message m = new Message(true, "Errors during saving");
                        req.setAttribute("message", m);

                        req.getRequestDispatcher("/jsp/professor/deadlines.jsp").forward(req, res);
                    }
                }
            }catch (DateTimeException e){
                ErrorCode ec = ErrorCode.WRONG_INTERVALS;
                res.setStatus(ec.getHTTPCode());
                Message m = new Message(true, "Problems with deadlines");
                req.setAttribute("message", m);

                req.getRequestDispatcher("/jsp/professor/deadlines.jsp").forward(req, res);
            }

        } catch (SQLException  e) {
            writeError(res, ErrorCode.INTERNAL_ERROR);
            logger.error("stacktrace:", e);
        }

    }


    public void insertOperations(HttpServletRequest req, HttpServletResponse res) throws IOException,ServletException {

        // insert a new course in the database

        HttpSession session = req.getSession();
        Professor professor = (Professor) session.getAttribute("professor");
        try {
//            String id = req.getParameter("acronym");
            String name = req.getParameter("name");
            int year_from = Integer.parseInt(req.getParameter("year_from"));
            int year_to = Integer.parseInt(req.getParameter("year_to"));
            LocalDate yearFrom = LocalDate.of(year_from,1,1);
            LocalDate yearTo = LocalDate.of(year_to,1,1);
            String academicyear = "["+yearFrom+","+yearTo+")";
            String[] masterdegrees = req.getParameterValues("mg_list");
            String[] cfus = req.getParameterValues("cfu_mg");

            int reg_day = Integer.parseInt(req.getParameter("reg_day"));
            int reg_year = Integer.parseInt(req.getParameter("reg_year"));
            int reg_day_end = Integer.parseInt(req.getParameter("reg_day_end"))+1;
            int reg_year_end = Integer.parseInt(req.getParameter("reg_year_end"));
            int reg_month = Integer.parseInt(req.getParameter("reg_month"));
            int reg_month_end = Integer.parseInt(req.getParameter("reg_month_end"));
            LocalDate regFrom = LocalDate.of(reg_year,reg_month,reg_day);
            LocalDate regTo = LocalDate.of(reg_year_end,reg_month_end,reg_day_end);

            String regdeadline = "["+regFrom+","+regTo+")";
            int group_day = Integer.parseInt(req.getParameter("group_day"));
            int group_year = Integer.parseInt(req.getParameter("group_year"));
            int group_day_end = Integer.parseInt(req.getParameter("group_day_end"))+1;
            int group_year_end = Integer.parseInt(req.getParameter("group_year_end"));
            int group_month = Integer.parseInt(req.getParameter("group_month"));
            int group_month_end = Integer.parseInt(req.getParameter("group_month_end"));
            LocalDate groupFrom = LocalDate.of(group_year,group_month,group_day);
            LocalDate grouTo = LocalDate.of(group_year_end,group_month_end,group_day_end);
            String groupdeadline = "["+groupFrom+","+grouTo+")";

            int assess_day = Integer.parseInt(req.getParameter("assess_day"));
            int assess_year = Integer.parseInt(req.getParameter("assess_year"));
            int assess_day_end = Integer.parseInt(req.getParameter("assess_day_end"))+1;
            int assess_year_end = Integer.parseInt(req.getParameter("assess_year_end"));
            int assess_month = Integer.parseInt(req.getParameter("assess_month"));
            int assess_month_end = Integer.parseInt(req.getParameter("assess_month_end"));
            LocalDate assessFrom = LocalDate.of(assess_year,assess_month,assess_day);
            LocalDate assessTo = LocalDate.of(assess_year_end,assess_month_end,assess_day_end);
            String assessdeadline = "["+assessFrom+","+assessTo+")";


            if(yearFrom.isAfter(yearTo) || yearFrom.isEqual(yearTo) || regFrom.isAfter(regTo) || groupFrom.isAfter(grouTo) || assessFrom.isAfter(assessTo)){
                // in this case the deadlines are not correctly set, send an error message
                ErrorCode ec = ErrorCode.WRONG_INTERVALS;
                res.setStatus(ec.getHTTPCode());
                Message m = new Message(true, "Problems with deadlines - Check that the FROM day is before the TO day. In addition, the academic year interval must contain different values.");
                req.setAttribute("message", m);
                // when I do the forwad, I have also to forward the masterdegree list to choose from
                ArrayList<MasterDegree> mg = new MasterDegreeDAO(getDataSource().getConnection()).getAllMasterDegrees();
                req.setAttribute("degrees",mg);

                req.getRequestDispatcher("/jsp/professor/courses.jsp").forward(req, res);
            }else if(masterdegrees == null || masterdegrees.length == 0 ||  cfus == null || cfus.length == 0){
                // in this case the deadlines are not correctly set, send an error message
                ErrorCode ec = ErrorCode.EMPTY_MASTER_DEGREES;
                res.setStatus(ec.getHTTPCode());
                Message m = new Message(true, "Select at least one masterdegree and the associated number of cfus");
                req.setAttribute("message", m);
                // when I do the forwad, I have also to forward the masterdegree list to choose from
                ArrayList<MasterDegree> mg = new MasterDegreeDAO(getDataSource().getConnection()).getAllMasterDegrees();
                req.setAttribute("degrees",mg);
                req.getRequestDispatcher("/jsp/professor/courses.jsp").forward(req, res);
            }
            else{
                Course course = new InsertNewCourseDAO(getDataSource().getConnection(),name,academicyear,regdeadline,groupdeadline,assessdeadline).newCourse();
                if(course != null){
                    session.setAttribute("course",course);
                    // once the course is created, set the professor(s) of that course
                    int result = new InsertTeachDAO(getDataSource().getConnection(),course.getId(),professor.getId(),cfus,masterdegrees).newTeach();
                    if(result == 1){
                        sendEmail(professor.getEmail(),professor.getName(),professor.getSurname(),name);
                        logger.info("the professor {} created a new course: {}",professor.getEmail(),course.getName());
                        req.getRequestDispatcher("/jsp/professor/home.jsp").forward(req, res);

                    }else{
                        logger.error("ERROR - the professor {} COULD NOT create a new course: {}",professor.getEmail(),course.getName());

                        ErrorCode ec = ErrorCode.ERROR_SAVING_EVAL;
                        res.setStatus(ec.getHTTPCode());
                        Message m = new Message(true, "Errors during saving");
                        req.setAttribute("message", m);
                        logger.info("message {}",m.getMessage());

                        req.getRequestDispatcher("/jsp/professor/groupslist.jsp").forward(req, res);
                    }


                } else{
                    ErrorCode ec = ErrorCode.ERROR_SAVING_EVAL;
                    res.setStatus(ec.getHTTPCode());
                    Message m = new Message(true, "Errors during saving");
                    req.setAttribute("message", m);
                    logger.info("message {}",m.getMessage());

                    req.getRequestDispatcher("/jsp/professor/groupslist.jsp").forward(req, res);
                }
            }



        } catch (SQLException  e) {
            writeError(res, ErrorCode.INTERNAL_ERROR);
            logger.error("stacktrace:", e);
        }
    }




    public void listOperations(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // This method returns a json array with the courses. It is needed when the select of signup and login are dynamically filled.
        ArrayList<Course> courses;

        try {
            courses = new CourseDAO(getDataSource().getConnection()).getAllCourses();
        } catch (SQLException e) {
            logger.error("stacktrace:", e);
            writeError(response, ErrorCode.INTERNAL_ERROR);
            return;
        }
        JSONObject resJSON = new JSONObject();
        resJSON.put("courses-names-list", courses);
        response.setStatus(HttpServletResponse.SC_OK);
        response.setContentType("application/json");
        response.getWriter().write((new JSONObject()).put("data", resJSON).toString());
    }
    private void sendEmail(String to, String name, String surname, String course){
//            String to = "ornella.irrera1@gmail.com"; // recipient email address
        String from = "crane@dei.unipd.it"; // sender email address
        String host = "mail.dei.unipd.it"; // SMTP server host

        Properties properties = System.getProperties(); // create properties object
        properties.setProperty("mail.smtp.host", host); // set SMTP host

        Session session = Session.getDefaultInstance(properties); // create mail session

        try {
            MimeMessage message = new MimeMessage(session); // create a new message
            message.setFrom(new InternetAddress(from)); // set sender
            message.addRecipient(jakarta.mail.Message.RecipientType.TO, new InternetAddress(to)); // set recipient
            message.setSubject("Welcome to CRANE"); // set subject
            message.setText("Dear Professor "+name+" " + surname+",\n\n" +
                    "You created the course: " + course +" \n\n"+
                    "The CRANE team"); // set message body

            Transport.send(message); // send the message
            System.out.println("Message sent successfully!"); // success message
        } catch (MessagingException ex) {
            ex.printStackTrace(); // error message
        }
    }
}

