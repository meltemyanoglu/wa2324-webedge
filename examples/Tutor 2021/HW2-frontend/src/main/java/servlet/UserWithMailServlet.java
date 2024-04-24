package servlet;

import dao.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import resource.Message;
import resource.User;
import utils.ErrorCode;

import javax.naming.NamingException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Properties;

import javax.mail.Message.RecipientType;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class UserWithMailServlet extends UserServlet{


    @Override
    public void registrationOperations(HttpServletRequest req, HttpServletResponse res) throws IOException {
        try {

            String email = req.getParameter("email");
            String password = req.getParameter("password");
            String rpassword = req.getParameter("rpassword");
            String first_name = req.getParameter("first_name");
            String last_name = req.getParameter("last_name");

            if (email == null || email.equals("") ||
                    password == null || password.equals("") ||
                    rpassword == null || rpassword.equals("") ||
                    first_name == null || first_name.equals("") ||
                    last_name == null || last_name.equals("")) {

                ErrorCode ec = ErrorCode.EMPTY_INPUT_FIELDS;
                res.setStatus(ec.getHTTPCode());
                Message m = new Message(true, "Some fields are empty");
                req.setAttribute("message", m);
                req.getRequestDispatcher("/jsp/register.jsp").forward(req, res);

            } else if (!password.equals(rpassword)) {
                ErrorCode ec = ErrorCode.DIFFERENT_PASSWORDS;
                res.setStatus(ec.getHTTPCode());
                Message m = new Message(true, "Passwords do not coincide");
                req.setAttribute("message", m);
                req.getRequestDispatcher("/jsp/register.jsp").forward(req, res);
            } else {
                User u = UserDAO.getUser(email);
                if (u != null) {
                    ErrorCode ec = ErrorCode.MAIL_ALREADY_USED;
                    res.setStatus(ec.getHTTPCode());
                    Message m = new Message(true, "This mail has been already used");
                    req.setAttribute("message", m);
                    req.getRequestDispatcher("/jsp/register.jsp").forward(req, res);
                } else {
                    u = new User(email, password, first_name, last_name, "base");
                    int registrationResult = UserDAO.registerUser(u);
                    if (registrationResult == 0) {
                        sendEmail(email, first_name, last_name);

                        req.getRequestDispatcher("/user/login/").forward(req, res);
                    } else {
                        writeError(res, ErrorCode.INTERNAL_ERROR);
                    }
                }
            }


        } catch (SQLException | NamingException | ServletException e) {
            writeError(res, ErrorCode.INTERNAL_ERROR);
            logger.error("stacktrace:", e);
        }

    }

    private void sendEmail(String to, String first_name, String last_name) {

        // Sender's email ID needs to be mentioned
        String from = "noreply@aaahmupark.com";

        // Assuming you are sending email from localhost
        String host = "localhost";

        // Get system properties
        Properties properties = System.getProperties();

        // Setup mail server
        properties.setProperty("mail.smtp.host", host);

        // Get the default Session object.
        Session session = Session.getDefaultInstance(properties);


        try {
            // Create a default MimeMessage object.
            MimeMessage message = new MimeMessage(session);

            // Set From: header field of the header.
            message.setFrom(new InternetAddress(from));

            // Set To: header field of the header.
            message.addRecipient(RecipientType.TO, new InternetAddress(to));

            // Set Subject: header field
            message.setSubject("Welcome to AAAHmusement park!");

            // Now set the actual message
            message.setText("Dear "+first_name+" "+last_name+",\n"+
                    "We warmly welcome you in our brand new site.\n\n"+
                    "Kind regards,\n"+
                    "AAAHmusement park inc.");

            // Send message
            Transport.send(message);

        } catch (MessagingException mex) {
            mex.printStackTrace();
        }
    }

}
