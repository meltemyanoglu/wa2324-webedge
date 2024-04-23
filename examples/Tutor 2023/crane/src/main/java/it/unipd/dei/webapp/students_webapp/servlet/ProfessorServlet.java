package it.unipd.dei.webapp.students_webapp.servlet;

import it.unipd.dei.webapp.students_webapp.dao.ProfessorLoginDAO;
import it.unipd.dei.webapp.students_webapp.dao.ProfessorRegisterDAO;
import it.unipd.dei.webapp.students_webapp.resource.Message;
import it.unipd.dei.webapp.students_webapp.resource.Professor;
import it.unipd.dei.webapp.students_webapp.utils.ErrorCode;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

//import javax.mail.Message.RecipientType;
//import javax.mail.MessagingException;
//import javax.mail.Session;
//import javax.mail.Transport;
//import javax.mail.internet.InternetAddress;
//import javax.mail.internet.MimeMessage;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Locale;
import java.util.Properties;
import jakarta.mail.*;
import jakarta.mail.internet.*;



@WebServlet(name = "ProfessorServlet", value = "/professor/*")
public class ProfessorServlet extends AbstractDatabaseServlet {


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String op = request.getRequestURI();
        //remove everything prior to /user/ (included) and use the remainder as
        //indicator for the required operation
        op = op.substring(op.lastIndexOf("professor") + 10);


        switch (op) {
            case "login/":
                request.getSession().invalidate();
                // the requested operation is login
                request.getRequestDispatcher("/jsp/professor/login.jsp").forward(request, response);
                break;
            case "signup/":
//                request.getSession().invalidate();
                // the requested operation is login
                request.getRequestDispatcher("/jsp/professor/signup.jsp").forward(request, response);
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
//        logger.info("POST!");
        //remove everything prior to /user/ (included) and use the remainder as
        //indicator for the required operation
        op = op.substring(op.lastIndexOf("professor") + 10);

        switch (op) {
//            case "info/":
//                // the requests arrives when the member is added, get the info of a member
//                getStudentOperations(req,res);
//                break;

            case "login/":
                // the requested operation is login
                loginOperations(req, res);
                break;

            case "signup/":
                // the requested operation is register
                registrationOperations(req, res);
                break;
            default:
                // the requested operation is unknown
                writeError(res, ErrorCode.OPERATION_UNKNOWN);
        }
    }


//    public ArrayList<Course> getCourses(Professor professor){
//        ArrayList<Course> course;
//        try {
//            course = new CourseProfessorDAO(getDataSource().getConnection(),professor).getAllCourses();
//        } catch (SQLException e) {
//            logger.error("stacktrace:", e);
////            writeError(response, ErrorCode.INTERNAL_ERROR);
//            return null;
//        }
//        return course;
//    }


    public void logoutOperations(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        request.getSession().invalidate();
        request.getRequestDispatcher("/jsp/startpage.jsp").forward(request, response);

    }

    public void loginOperations(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            //take from the request, the parameters (email and password)
            String email = req.getParameter("email");
            String password = req.getParameter("password");
            if (email == null || email.equals("")) {
                //the email is null (was not set on the parameters) or an empty string
                //notify this to the user
                ErrorCode ec = ErrorCode.EMAIL_MISSING;
                res.setStatus(ec.getHTTPCode());
                Message m = new Message(true, "missing email");

                //we used jsp for the login page: thus we forward the request
                req.setAttribute("message", m);
                req.getRequestDispatcher("/jsp/professor/login.jsp").forward(req, res);

            } else if (password == null || password.equals("")) {
                //the password was empty
                ErrorCode ec = ErrorCode.PASSWORD_MISSING;
                res.setStatus(ec.getHTTPCode());
                Message m = new Message(true, "missing password");
                req.setAttribute("message", m);
                req.getRequestDispatcher("/jsp/professor/login.jsp").forward(req, res);

            } else {
                //try to authenticate the user
                email = email.toLowerCase();
                Professor u = new Professor(email, password);
                // try to find the user in the database
                Professor professor = new ProfessorLoginDAO(getDataSource().getConnection(), u).loginProfessor();

                //the UserDAO will tell us if the email exists and the password
                //matches
                if (professor == null) {
                    //if not, tell it to the user
                    ErrorCode ec = ErrorCode.WRONG_CREDENTIALS;
                    res.setStatus(ec.getHTTPCode());
                    Message m = new Message(true, "Credentials are wrong");
                    req.setAttribute("message", m);
                    req.getRequestDispatcher("/jsp/professor/login.jsp").forward(req, res);
                } else {
//                    ArrayList<Course> course_list = getCourses(professor);
                    // activate a session to keep the user data
                    logger.info("PROFESSOR {} logged in", email);
                    HttpSession session = req.getSession();
                    session.setAttribute("professor", professor);
                    session.setAttribute("role", "professor");
                    // login credentials were correct: we redirect the user to the homepage with all the courses
                    // now the session is active and its data can used to change the homepage
                    res.sendRedirect(req.getContextPath() + "/courses/all");
                }
            }
        } catch (SQLException e) {
            //something unexpected happened: we write it into the logger
            writeError(res, ErrorCode.INTERNAL_ERROR);
            logger.error("stacktrace:", e);
        }
    }


    public void registrationOperations(HttpServletRequest req, HttpServletResponse res) throws IOException {

        try {

            //get the registration patameters
            String email = req.getParameter("email");
//            String password = req.getParameter("password");
            String name = req.getParameter("name");
            String surname = req.getParameter("surname");
            String badge = req.getParameter("badge");


            //check that all registrations parameters have been set and are not null
            if (email == null || email.equals("") ||
//                    password==null||password.equals("")||
                    name == null || name.equals("") ||
                    surname == null || surname.equals("")) {
                //if not, notify it to the user
                ErrorCode ec = ErrorCode.EMPTY_INPUT_FIELDS;
                res.setStatus(ec.getHTTPCode());
                Message m = new Message(true, "Some fields are empty");
                req.setAttribute("message", m);
                req.getRequestDispatcher("/jsp/professor/signup.jsp").forward(req, res);

            } else {
                //look for a user with the same email as the one used to register
                email = email.toLowerCase();
                String password = getAlphaNumericString(8);

                Professor u = new Professor(email, password);
                Professor professor = new ProfessorLoginDAO(getDataSource().getConnection(), u).loginProfessor();
                //if the email has been already used (the DAO did not return null)
                if (professor != null) {
                    //notify it to the user
                    ErrorCode ec = ErrorCode.MAIL_ALREADY_USED;
                    res.setStatus(ec.getHTTPCode());
                    Message m = new Message(true, "This mail has been already used");
                    req.setAttribute("message", m);
                    req.getRequestDispatcher("/jsp/professor/signup.jsp").forward(req, res);
                } else {
                    //else, create a new user resource
                    Professor prof = new Professor(email, password, name, surname, badge);
                    //pass it to the dao to register it
                    Professor registered_professor = new ProfessorRegisterDAO(getDataSource().getConnection(), prof).registerProfessor();
                    if (registered_professor != null) {
                        logger.info("PROFESSOR {} {} {} has been registered", name, surname, email);

                        //if the registration ended correctly, forward the user to the
                        //login service: note that, now the login service will login the user
                        //and create the session. We are not redirecting the user to the
                        //login page
                        req.setAttribute("email", email);
                        req.setAttribute("password", password);
                        sendEmail(email, name, surname,password);

//                        ErrorCode ec = ErrorCode.MAIL_ALREADY_USED;
//                        res.setStatus(ec.getHTTPCode());
                        Message m = new Message(false, "OK");
                        req.setAttribute("message", m);
                        req.getRequestDispatcher("/jsp/professor/signup.jsp").forward(req, res);

//                        req.getRequestDispatcher("/professor/login/").forward(req, res);
//                        req.getRequestDispatcher("/professor/login/").forward(req, res);
                    } else {
                        writeError(res, ErrorCode.INTERNAL_ERROR);
                    }
                }
            }


        } catch (SQLException | ServletException e) {
            writeError(res, ErrorCode.INTERNAL_ERROR);
            logger.error("stacktrace:", e);
        }

    }

    private void sendEmail(String to, String name, String surname,String password) {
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
            message.setText("Dear Professor " + name + " " + surname + ",\n\n" +
                    "Welcome to CRANE. From now on you can publish homework evaluations, " +
                    "students' grades, and manage homework groups.\n\n Your password is: " + password +"\n\n" +

                    "The CRANE team"); // set message body

            Transport.send(message); // send the message
            System.out.println("Message sent successfully!"); // success message
        } catch (MessagingException ex) {
            ex.printStackTrace(); // error message
        }
    }


    //generate random password

    private String getAlphaNumericString(int n) {

        // choose a Character random from this String
        String AlphaNumericString = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
                + "0123456789"
                + "abcdefghijklmnopqrstuvxyz";

        // create StringBuffer size of AlphaNumericString
        StringBuilder sb = new StringBuilder(n);

        for (int i = 0; i < n; i++) {

            // generate a random number between
            // 0 to AlphaNumericString variable length
            int index
                    = (int) (AlphaNumericString.length()
                    * Math.random());

            // add Character one by one in end of sb
            sb.append(AlphaNumericString
                    .charAt(index));
        }

        return sb.toString();
    }
}

//    private void sendEmail(String to, String first_name, String last_name) {
//
//        // Sender's email ID needs to be mentioned
//        String from = "crane@dei.unipd.it";
//
//        // Assuming you are sending email from localhost
//        String host = "localhost";
//
//        // Get system properties
//        Properties properties = System.getProperties();
//
//        // Setup mail server
//        properties.setProperty("mail.dei.unipd.it", host);
//
//        // Get the default Session object.
//        Session session = Session.getDefaultInstance(properties);
//
//
//        try {
//            // Create a default MimeMessage object.
//            MimeMessage message = new MimeMessage(session);
//
//            // Set From: header field of the header.
//            message.setFrom(new InternetAddress(from));
//
//            // Set To: header field of the header.
//            message.addRecipient(RecipientType.TO, new InternetAddress(to));
//
//            // Set Subject: header field
//            message.setSubject("Welcome to Crane");
//
//            // Now set the actual message
//            message.setText("Dear Prof. "+first_name+" "+last_name+",\n"+
//                    "Welcome to CRANE. Start creating a course. You will be able to publish homework evaluations, manage your students and their group.\n\n"+
//                    "Kind regards,\n"+
//                    "CRANE TEAM");
//
//            // Send message
//            Transport.send(message);
//
//        } catch (MessagingException mex) {
//            mex.printStackTrace();
//        }
//    }







