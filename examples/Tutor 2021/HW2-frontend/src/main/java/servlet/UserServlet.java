package servlet;

import dao.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONObject;
import resource.Message;
import resource.User;
import utils.DataSourceProvider;
import utils.ErrorCode;

import javax.naming.NamingException;
import javax.sql.DataSource;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;

public class UserServlet extends AbstractServlet{


    //the doGet method is used only to logout the user
    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String op = req.getParameter("operation");
        // if the requested operation is not null and is equal to logout
        if (op!=null && op.equals("logout")) {
            //invalidate the user session
            req.getSession().invalidate();
            //redirect the browser to the homepage
            res.sendRedirect(req.getContextPath() + "/jsp/homepage.jsp");
        } else {
            //else, notify the user that the request is not known.
            writeError(res, ErrorCode.OPERATION_UNKNOWN);
        }


    }


    //post requests used both to login and to register a new user
    //URI: /user/login/ allows to login a user
    //URI: /user/register/ allows registering a new user
    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        //take the request uri
        String op = req.getRequestURI();
        //remove everything prior to /user/ (included) and use the remainder as
        //indicator for the required operation
        op = op.substring(op.lastIndexOf("user") + 5);


        switch (op){
            case "login/":
                // the requested operation is login
                loginOperations(req, res);
                break;
            case "register/":
                // the requested operation is register
                registrationOperations(req, res);
                break;
            default:
                // the requested operation is unknown
                writeError(res, ErrorCode.OPERATION_UNKNOWN);
        }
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
                req.getRequestDispatcher("/jsp/login.jsp").forward(req, res);

            } else if (password == null || password.equals("")) {
                //the password was empty
                ErrorCode ec = ErrorCode.EMAIL_MISSING;
                res.setStatus(ec.getHTTPCode());
                Message m = new Message(true, "missing password");
                req.setAttribute("message", m);
                req.getRequestDispatcher("/jsp/login.jsp").forward(req, res);

            } else{
                //try to authenticate the user
                User u = new User(email, password);

                //the UserDAO will tell us if the email exists and the password
                //matches
                int authenticationResult = UserDAO.authenticateUser(u);

                if (authenticationResult==-1){
                    //if not, tell it to the user
                    ErrorCode ec = ErrorCode.WRONG_CREDENTIALS;
                    res.setStatus(ec.getHTTPCode());
                    Message m = new Message(true, "credentials are wrong");
                    req.setAttribute("message", m);
                    req.getRequestDispatcher("/jsp/login.jsp").forward(req, res);
                }
                else{
                    // get the user using the dao, this is to get her role
                    u = UserDAO.getUser(u.getEmail());

                    // activate a session to keep the user data
                    HttpSession session = req.getSession();

                    // insert in the session the email an the role
                    session.setAttribute("email", u.getEmail());
                    session.setAttribute("role", u.getRole());

                    // login credentials were correct: we redirect the user to the homepage
                    // now the session is active and its data can used to change the homepage
                    res.sendRedirect(req.getContextPath()+"/jsp/homepage.jsp");
                }
            }
        } catch (NamingException | SQLException e){
            //something unexpected happened: we write it into the logger
            writeError(res, ErrorCode.INTERNAL_ERROR);
            logger.error("stacktrace:", e);
        }
    }

    public void registrationOperations(HttpServletRequest req, HttpServletResponse res) throws IOException {
        try {
            //get the registration patameters
            String email = req.getParameter("email");
            String password = req.getParameter("password");
            String rpassword = req.getParameter("rpassword");
            String first_name = req.getParameter("first_name");
            String last_name  = req.getParameter("last_name");

            //check that all registrations parameters have been set and are not null
            if (email==null||email.equals("")||
                    password==null||password.equals("")||
                    rpassword==null||rpassword.equals("")||
                    first_name==null||first_name.equals("")||
                    last_name==null||last_name.equals("")){
                //if not, notify it to the user
                ErrorCode ec = ErrorCode.EMPTY_INPUT_FIELDS;
                res.setStatus(ec.getHTTPCode());
                Message m = new Message(true, "Some fields are empty");
                req.setAttribute("message", m);
                req.getRequestDispatcher("/jsp/register.jsp").forward(req, res);

            }
            // check that the password and the repeated password are equal
            else if (!password.equals(rpassword)){
                //if not, notify it to the user
                ErrorCode ec = ErrorCode.DIFFERENT_PASSWORDS;
                res.setStatus(ec.getHTTPCode());
                Message m = new Message(true, "Passwords do not coincide");
                req.setAttribute("message", m);
                req.getRequestDispatcher("/jsp/register.jsp").forward(req, res);
            } else {
                //look for a user with the same email as the one used to register
                User u = UserDAO.getUser(email);

                //if the email has been already used (the DAO did not return null)
                if (u!=null){
                    //notify it to the user
                    ErrorCode ec = ErrorCode.MAIL_ALREADY_USED;
                    res.setStatus(ec.getHTTPCode());
                    Message m = new Message(true, "This mail has been already used");
                    req.setAttribute("message", m);
                    req.getRequestDispatcher("/jsp/register.jsp").forward(req, res);
                } else {
                    //else, create a new user resource
                    u = new User(email, password, first_name, last_name, "base");
                    //pass it to the dao to register it
                    int registrationResult = UserDAO.registerUser(u);
                    if (registrationResult==0) {
                        //if the registration ended correctly, forward the user to the
                        //login service: note that, now the login service will login the user
                        //and create the session. We are not redirecting the user to the
                        //login page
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

}
