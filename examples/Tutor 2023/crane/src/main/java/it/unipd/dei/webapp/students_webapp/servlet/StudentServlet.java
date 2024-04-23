package it.unipd.dei.webapp.students_webapp.servlet;

import it.unipd.dei.webapp.students_webapp.dao.*;
import it.unipd.dei.webapp.students_webapp.resource.*;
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

//import javax.mail.Message.RecipientType;
//import javax.mail.MessagingException;
//import javax.mail.Session;
//import javax.mail.Transport;
//import javax.mail.internet.InternetAddress;
//import javax.mail.internet.MimeMessage;
import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Properties;

@WebServlet(name = "StudentServlet", value = "/student/*")
public class StudentServlet extends AbstractDatabaseServlet {

    public final static String USER_SESSION_KEY = "user";

    public final static String LOGIN_JSP = "/jsp/login.jsp";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String op = request.getRequestURI();
        //remove everything prior to /user/ (included) and use the remainder as
        //indicator for the required operation
        op = op.substring(op.lastIndexOf("student") + 8);
        ArrayList<MasterDegree> mg = getMasterDegrees();
        ArrayList<Course> course = getCourses();

        request.setAttribute("masterdegrees", mg);
        request.setAttribute("courses", course);

        logger.info("op {}",op);

        switch (op){
            case "info/":
                getStudentOperationsJSON(request,response);
                break;
            case "list/":
                // the requested operation is login
                listOperations(request, response);
                break;
            case "login/":
                request.getSession().invalidate();
                request.getRequestDispatcher("/jsp/student/login.jsp").forward(request, response);
                break;
            case "signup/":
                request.getSession().invalidate();
                request.getRequestDispatcher("/jsp/student/signup.jsp").forward(request, response);
                break;
            case "total/":
                totalOperations(request, response);
                break;
            case "logout/":
                // the requested operation is login
                logoutOperations(request, response);
                break;
            default:
                // the requested operation is unknown
                writeError(response, ErrorCode.OPERATION_UNKNOWN);
        }




    }

    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        //take the request uri
        String op = req.getRequestURI();
        //remove everything prior to /user/ (included) and use the remainder as
        //indicator for the required operation
        op = op.substring(op.lastIndexOf("student") + 8);

        switch (op){

            case "login/":
                // the requested operation is login
                loginOperations(req, res);
                break;

            case "signup/":
                // the requested operation is register
                registrationOperations(req, res);
                break;

            case "update/":
                // the requested operation is register
                updateOperations(req, res);
                break;
            default:
                // the requested operation is unknown
                writeError(res, ErrorCode.OPERATION_UNKNOWN);
        }
    }



    public void totalOperations(HttpServletRequest req, HttpServletResponse response)throws ServletException, IOException {
        // return a list of students of the course
        HttpSession session = req.getSession();
        Course course = (Course) session.getAttribute("course");
        try{
            int total = new GetTotalCountStudentsByCourseDAO(getDataSource().getConnection(),course).getStudentsCount();
            JSONObject resJSON = new JSONObject();
            resJSON.put("total",total);
            logger.info("json resp {}",resJSON);
            response.setStatus(HttpServletResponse.SC_OK);
            response.setContentType("application/json");
            response.getWriter().write((new JSONObject()).put("data", resJSON).toString());

        } catch (SQLException e) {
            logger.error("stacktrace:", e);
            writeError(response, ErrorCode.INTERNAL_ERROR);
        }

    }
    public void listOperations(HttpServletRequest req, HttpServletResponse res)throws ServletException, IOException {
        // return a list of students of the course
        HttpSession session = req.getSession();
        Course course = (Course) session.getAttribute("course");
        try{
            ArrayList<Student> students = new GetStudentsWithGroupDAO(getDataSource().getConnection(),course).getStudents();
            req.setAttribute("students",students);
            req.getRequestDispatcher("/jsp/professor/studentslist.jsp").forward(req, res);
        } catch (SQLException e) {
            logger.error("stacktrace:", e);
            writeError(res, ErrorCode.INTERNAL_ERROR);
        }

    }

    public void updateOperations(HttpServletRequest req, HttpServletResponse res)throws ServletException, IOException {
        // update the information about a student: a professor can upload the exam scores or some notes about a student
        HttpSession session = req.getSession();
        Course course = (Course) session.getAttribute("course");
        try {
            boolean update_completed = true;
            ArrayList<Student> students = new GetStudentsWithGroupDAO(getDataSource().getConnection(), course).getStudents();
            for (Student student : students) {
                float student_calibrated_score = student.getCalibratedScore();
                float student_final_score = student.getFinalScore();
                float student_homeworks_score = student.getHomeworksScore();
                float student_exam_score = student.getExamScore();
                String notes = student.getNotes();
                Long id = student.getId();

                Professor professor = (Professor) session.getAttribute("professor");
                logger.info("the professor {} updated the student: {}",professor.getEmail(),student.getEmail());

                float form_calibrated_score = Float.parseFloat(req.getParameter("calibrated_score_" + id.toString()));
                float form_final_score = Float.parseFloat(req.getParameter("final_score_" + id.toString()));
                float form_homeworks_score = Float.parseFloat(req.getParameter("hw_score_" + id.toString()));
                float form_exam_score = Float.parseFloat(req.getParameter("exam_score_" + id.toString()));
                String form_notes = req.getParameter("notes_" + id.toString());

                if ((form_exam_score != student_exam_score) || form_calibrated_score != student_calibrated_score || form_homeworks_score != student_homeworks_score || form_final_score != student_final_score || !Objects.equals(notes, form_notes)) {
                    int result = new UpdateStudentDAO(getDataSource().getConnection(), student, form_notes, form_final_score, form_calibrated_score, form_homeworks_score, form_exam_score).update();
                    if (result == 0) {
                        update_completed = false;
                    }
                }

            }
            if (update_completed) {

                res.sendRedirect(req.getContextPath() + "/prof-home/course/" + course.getId());

            }else {
                ErrorCode ec = ErrorCode.UPDATE_ERROR;
                res.setStatus(ec.getHTTPCode());
                Message m = new Message(true, "Problems in updating students");
                req.setAttribute("message", m);
                req.getRequestDispatcher("/jsp/professor/studentslist.jsp").forward(req, res);
            }


        } catch (SQLException e) {
            logger.error("stacktrace:", e);
            writeError(res, ErrorCode.INTERNAL_ERROR);
        }

    }


    public void getStudentOperationsJSON(HttpServletRequest req, HttpServletResponse res)throws ServletException, IOException {
        // When a student is adding a new member to a group we need to check if this student is available, hence if he exists, and he is not part of another group

        Student student = null;
        boolean studentAvailable = false;
        boolean isEqual = false;
        String email = req.getParameter("email").toLowerCase().trim();
        logger.info("email searched {}",email);
        HttpSession session = req.getSession();
        Student loggedUser = (Student) session.getAttribute("student");
        try {
            student = new GetStudentByEmailDAO(getDataSource().getConnection(),email,loggedUser.getCourseID()).getStudent();

            if(student != null){

                if(Objects.equals(student.getId(), loggedUser.getId())){
                    isEqual = true;
                }else {
                    ArrayList<Student> courseStudents = new GetCourseStudentsDAO(getDataSource().getConnection(),student).getStudents();
                    for (int i = 0; i < courseStudents.size(); i++) {
                        Student s = courseStudents.get(i);

                        if(Objects.equals(s.getId(), student.getId())){
                            studentAvailable = true;

                        }
                    }

                }
            }

        } catch (SQLException e) {
            logger.error("stacktrace:", e);
            writeError(res, ErrorCode.INTERNAL_ERROR);
        }
        if(studentAvailable){
            JSONObject resJSON = new JSONObject();
            resJSON.put("student", student.toJSON());
            res.setStatus(HttpServletResponse.SC_OK);
            res.setContentType("application/json");
            res.getWriter().write((new JSONObject()).put("data", resJSON).toString());

        }
        else if(isEqual){
            JSONObject resJSON = new JSONObject();
            resJSON.put("error", "You are already part of the group");
            res.setStatus(HttpServletResponse.SC_OK);
            res.setContentType("application/json");
            res.getWriter().write((new JSONObject()).put("data",resJSON).toString());
        }
        else{
            JSONObject resJSON = new JSONObject();
            resJSON.put("error", "The student already belongs to another group, he does not exist, or the mail you provided is not correct.");
            res.setStatus(HttpServletResponse.SC_OK);
            res.setContentType("application/json");
            res.getWriter().write((new JSONObject()).put("data",resJSON).toString());

        }

    }


    public ArrayList<MasterDegree> getMasterDegrees(){
        ArrayList<MasterDegree> mg;

        try {
            mg = new MasterDegreeDAO(getDataSource().getConnection()).getAllMasterDegrees();
        } catch (SQLException e) {
            logger.error("stacktrace:", e);
//            writeError(res, ErrorCode.INTERNAL_ERROR);
            return null;
        }
        return mg;
    }
    public ArrayList<Course> getCourses(){
        ArrayList<Course> course;
        try {
            course = new CourseDAO(getDataSource().getConnection()).getAllCourses();
        } catch (SQLException e) {
            logger.error("stacktrace:", e);
//            writeError(response, ErrorCode.INTERNAL_ERROR);
            return null;
        }
        return course;
    }


    public void logoutOperations(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
            HttpSession session = request.getSession();
            Student student = (Student) session.getAttribute("student");
            logger.info("the STUDENT {} logged out",student.getEmail());

            request.getSession().invalidate();
            // master degrees and courses need to be forwarded
            request.getRequestDispatcher("/jsp/startpage.jsp").forward(request, response);
//        }
    }

    public void loginOperations(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            //take from the request, the parameters (email and password)
            String email = req.getParameter("email");
            String password = req.getParameter("password");
            String courseid = req.getParameter("course");
            String masterid = req.getParameter("masterdegree");
            ArrayList<MasterDegree> mg = getMasterDegrees();
            ArrayList<Course> course_list = getCourses();
            // these lists are needed in the case of page refresh once that the form is submitted but an error occurred.
            req.setAttribute("masterdegrees", mg);
            req.setAttribute("courses", course_list);
            logger.info("student {} is trying to login",email);

            if (email == null || email.equals("")) {
                //the email is null (was not set on the parameters) or an empty string
                //notify this to the user
                ErrorCode ec = ErrorCode.EMAIL_MISSING;
                res.setStatus(ec.getHTTPCode());
                Message m = new Message(true, "missing email");

                //we used jsp for the login page: thus we forward the request
                req.setAttribute("message", m);
                req.getRequestDispatcher("/jsp/student/login.jsp").forward(req, res);

            } else if (password == null || password.equals("")) {
                //the password was empty
                ErrorCode ec = ErrorCode.PASSWORD_MISSING;
                res.setStatus(ec.getHTTPCode());
                Message m = new Message(true, "missing password");
                req.setAttribute("message", m);
                req.getRequestDispatcher("/jsp/student/login.jsp").forward(req, res);

            } else if (courseid == null || courseid.equals("")) {
                //the password was empty
                ErrorCode ec = ErrorCode.COURSEID_MISSING;
                res.setStatus(ec.getHTTPCode());
                Message m = new Message(true, "missing course");
                req.setAttribute("message", m);
                req.getRequestDispatcher("/jsp/student/login.jsp").forward(req, res);

            } else if (masterid == null || masterid.equals("")) {
                //the password was empty
                ErrorCode ec = ErrorCode.COURSEID_MISSING;
                res.setStatus(ec.getHTTPCode());
                Message m = new Message(true, "missing master degree");
                req.setAttribute("message", m);
                req.getRequestDispatcher("/jsp/student/login.jsp").forward(req, res);

            } else{
                //try to authenticate the user
                email = email.toLowerCase();
                Student u = new Student(email,password,masterid,Long.parseLong(courseid));
                logger.info("student {}",u);
                // try to find the user in the database
                Student student = new StudentLoginDAO(getDataSource().getConnection(),u).loginStudent();



                //the UserDAO will tell us if the email exists and the password
                //matches
                if (student == null){
                    //if not, tell it to the user
                    ErrorCode ec = ErrorCode.WRONG_CREDENTIALS;
                    res.setStatus(ec.getHTTPCode());
                    Message m = new Message(true, "Credentials are wrong");
                    req.setAttribute("message", m);
                    req.getRequestDispatcher("/jsp/student/login.jsp").forward(req, res);
                }
                else{
                    // activate a session to keep the user data
                    HttpSession session = req.getSession();
                    session.setAttribute("student", student);
                    session.setAttribute("role", "student");
                    logger.info("the STUDENT {} LOGGED IN",student.getEmail());
                    Course course = null;

                    for (int i = 0; i < course_list.size(); i++) {
                        Course c = course_list.get(i);
                        if(Objects.equals(c.getId(), Long.parseLong(courseid))){
                            course = c;
                            break;
                        }
                    }

                    session.setAttribute("course",course);

//
                    // login credentials were correct: we redirect the user to the homepage
                    // now the session is active and its data can used to change the homepage
                    res.sendRedirect(req.getContextPath()+"/home");

//                    req.getRequestDispatcher("/jsp/student/home.jsp").forward(req, res);
                }
            }
        } catch (SQLException e){
            //something unexpected happened: we write it into the logger
            writeError(res, ErrorCode.INTERNAL_ERROR);
            logger.error("stacktrace:", e);
        }
    }


    public void registrationOperations(HttpServletRequest req, HttpServletResponse res) throws IOException {

        try {
            ArrayList<MasterDegree> mg = getMasterDegrees();
            ArrayList<Course> course = getCourses();

            req.setAttribute("masterdegrees", mg);
            req.setAttribute("courses", course);
            //get the registration patameters
            String email = req.getParameter("email");
            String password = req.getParameter("password");
            String name = req.getParameter("name");
            String surname  = req.getParameter("surname");
            String courseid  = req.getParameter("course");
            String masterid  = req.getParameter("masterdegree");
            String badge  = req.getParameter("badge");
            logger.info("student {} is trying to register",email);




            //check that all registrations parameters have been set and are not null
            if (email==null||email.equals("")||
                    password==null||password.equals("")||
                    courseid==null||courseid.equals("")||
                    masterid==null||masterid.equals("")||
                    name==null||name.equals("")||
                    surname==null||surname.equals("")){
                //if not, notify it to the user
                ErrorCode ec = ErrorCode.EMPTY_INPUT_FIELDS;
                res.setStatus(ec.getHTTPCode());
                Message m = new Message(true, "Some fields are empty");
                req.setAttribute("message", m);
                req.getRequestDispatcher("/jsp/student/signup.jsp").forward(req, res);

            }
            else {

                int course_belongs_master = new CheckCourseMasterDAO(getDataSource().getConnection(),Long.parseLong(courseid),masterid).check();
                ArrayList<ArrayList<LocalDate>> deadelines = new ArrayList<>();
                ArrayList<LocalDate> days_left = new ArrayList<>();
                boolean[] expired = new boolean[3];
                deadelines = new GetDeadlinesDAO(getDataSource().getConnection(),Long.parseLong(courseid)).getDeadlines();
                LocalDate now = LocalDate.now();
                ArrayList<LocalDate> regdeadline = deadelines.get(0);
                ArrayList<LocalDate> groupdeadline = deadelines.get(1);
                ArrayList<LocalDate> assessdeadline = deadelines.get(2);

                days_left.add(regdeadline.get(1).minusDays(1));
                days_left.add(groupdeadline.get(1).minusDays(1));
                days_left.add(assessdeadline.get(1).minusDays(1));
                expired[0] = !((now.isAfter(regdeadline.get(0)) | now.isEqual(regdeadline.get(0))) & (now.isBefore(regdeadline.get(1)) ));
                expired[1] = !((now.isAfter(groupdeadline.get(0)) | now.isEqual(groupdeadline.get(0))) & (now.isBefore(groupdeadline.get(1)) ));
                expired[2] = !((now.isAfter(assessdeadline.get(0)) | now.isEqual(assessdeadline.get(0))) & (now.isBefore(assessdeadline.get(1)) ));

                Student stud = new Student(email,password,masterid,Long.parseLong(courseid));
                boolean student_exists_for_this_course = new StudentLoginDAO(getDataSource().getConnection(),stud).checkCourseEnrolled();
                if(course_belongs_master == 0){
                    // the course is not comprised in the master degree study plan of the student
                    ErrorCode ec = ErrorCode.COURSE_NOT_MATCH_MASTER;
                    res.setStatus(ec.getHTTPCode());
                    Message m = new Message(true, "Your master degree does not include this course");
                    req.setAttribute("message", m);
                    req.getRequestDispatcher("/jsp/student/signup.jsp").forward(req, res);
                }
                else if(student_exists_for_this_course){
                    // the student is already signed up for this course
                    ErrorCode ec = ErrorCode.REGISTRATION_ALREADY_IN;
                    res.setStatus(ec.getHTTPCode());
                    Message m = new Message(true, "Your are already enrolled");
                    req.setAttribute("message", m);
                    req.getRequestDispatcher("/jsp/student/signup.jsp").forward(req, res);
                }

                else if(expired[0]){
                    // if the registration deadline expired we do not insert the new student in the database
                    ErrorCode ec = ErrorCode.REGISTRATION_CLOSED;
                    res.setStatus(ec.getHTTPCode());
                    Message m = new Message(true, "Registration is closed");
                    req.setAttribute("message", m);
                    req.getRequestDispatcher("/jsp/student/signup.jsp").forward(req, res);
                }
                else{
                    email = email.toLowerCase();
                    Student u = new Student(email,password,masterid,Long.parseLong(courseid));
                    Student student = new StudentLoginDAO(getDataSource().getConnection(),u).loginStudent();
                    //if the email has been already used (the DAO did not return null)
                    if (student!=null){
                        //notify it to the user
                        ErrorCode ec = ErrorCode.MAIL_ALREADY_USED;
                        res.setStatus(ec.getHTTPCode());
                        Message m = new Message(true, "This mail has been already used for this course");
                        req.setAttribute("message", m);
                        req.getRequestDispatcher("/jsp/student/signup.jsp").forward(req, res);
                    } else {
                        //else, create a new user resource
                        Student student_to_reg = new Student(email,badge,password,masterid,Long.parseLong(courseid),name,surname);
                        //pass it to the dao to register it
                        Student registered_student = new StudentRegisterDAO(getDataSource().getConnection(),student_to_reg,Long.parseLong(courseid),masterid).registerStudent();
                        if (registered_student != null) {
                            logger.info("REGISTERED STUDENT {} {} {}",email,courseid,masterid);

                            //if the registration ended correctly, forward the user to the
                            //login service: note that, now the login service will login the user
                            //and create the session. We are not redirecting the user to the
                            //login page
                            req.setAttribute("email", email);
                            req.setAttribute("password", password);
                            req.setAttribute("courseid", courseid);
                            req.setAttribute("masterid", masterid);


                            sendEmail(email,name,surname);
                            req.getRequestDispatcher("/student/login/").forward(req, res);
                        } else {
                            writeError(res, ErrorCode.INTERNAL_ERROR);
                        }
                    }
                }

                //look for a user with the same email as the one used to register

            }




        } catch (SQLException | ServletException e) {
            writeError(res, ErrorCode.INTERNAL_ERROR);
            logger.error("stacktrace:", e);
        }

    }
    private void sendEmail(String to, String name, String surname){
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
            message.setText("Dear "+name+" " + surname+",\n\n" +
                    "Welcome to CRANE. From now on you can join groups, evaluate team mates, and check your homework scores.\n\n" +
                    "The CRANE team"); // set message body

            Transport.send(message); // send the message
            System.out.println("Message sent successfully!"); // success message
        } catch (MessagingException ex) {
            ex.printStackTrace(); // error message
        }
    }
}






