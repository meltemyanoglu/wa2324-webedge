package it.unipd.dei.webapp.students_webapp.servlet;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import it.unipd.dei.webapp.students_webapp.dao.StudentLoginDAO;
import it.unipd.dei.webapp.students_webapp.resource.Course;
import it.unipd.dei.webapp.students_webapp.resource.MasterDegree;
import it.unipd.dei.webapp.students_webapp.resource.Message;
import it.unipd.dei.webapp.students_webapp.resource.Student;
import it.unipd.dei.webapp.students_webapp.utils.ErrorCode;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Objects;

@WebServlet(name = "AdminServlet", value = "/admin/*")
public class AdminServlet extends AbstractDatabaseServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String op = request.getRequestURI();
        //remove everything prior to /user/ (included) and use the remainder as
        //indicator for the required operation
        op = op.substring(op.lastIndexOf("admin") + 6);


        switch (op) {
            case "":

                request.getRequestDispatcher("/jsp/admin/login.jsp").forward(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String op = request.getRequestURI();
        //remove everything prior to /user/ (included) and use the remainder as
        //indicator for the required operation
        op = op.substring(op.lastIndexOf("admin") + 6);


        switch (op) {
            case "login/":

                loginOperations(request,response);
                break;
        }
    }
    public void loginOperations(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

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
                req.getRequestDispatcher("/jsp/admin/login.jsp").forward(req, res);

            } else if (password == null || password.equals("")) {
                //the password was empty
                ErrorCode ec = ErrorCode.PASSWORD_MISSING;
                res.setStatus(ec.getHTTPCode());
                Message m = new Message(true, "missing password");
                req.setAttribute("message", m);
                req.getRequestDispatcher("/jsp/admin/login.jsp").forward(req, res);


            } else{
                //try to authenticate the user
                boolean email_login = Objects.equals(convertiMD5(email), "***");
                boolean psw_login = Objects.equals(convertiMD5(password), "****");

                if(email_login && psw_login){
                    HttpSession session = req.getSession();
                    session.setAttribute("role","admin");
                    res.sendRedirect(req.getContextPath()+"/professor/signup/");

                }else{
                    ErrorCode ec = ErrorCode.WRONG_CREDENTIALS;
                    res.setStatus(ec.getHTTPCode());
                    Message m = new Message(true, "Credentials are wrong");
                    req.setAttribute("message", m);
                    req.getRequestDispatcher("/jsp/admin/login.jsp").forward(req, res);
                }



            }

    }
    public static String convertiMD5(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] array = md.digest(password.getBytes(Charset.forName("UTF-8")));
            StringBuffer buf = new StringBuffer();
            String salt = "Er93%s0aet#";
            for(int i = 0; i < array.length; i++)
                buf.append(String.format("%x", array[i]) + salt);
            return buf.toString();
        } catch(NoSuchAlgorithmException exc) {
            return null;
        }
    }
}


