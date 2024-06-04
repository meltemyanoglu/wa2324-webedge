package webapp.servlet;

import webapp.DAO.UserLoginDAO;
import webapp.resource.User;
import webapp.resource.Message;
import webapp.utils.ErrorCode;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import javax.naming.NamingException;

import org.apache.logging.log4j.message.StringFormattedMessage;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.*;

import org.json.JSONObject;

/**
 * @author Umut Berk Cakmakci
 *
 */

@WebServlet(name="UserLoginServlet", urlPatterns="/user-login")
public class UserLoginServlet extends AbstractDatabaseServlet {
	
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
    	
        String logout = req.getParameter("query");
        if ("logout".equals(logout)) {
            HttpSession session = req.getSession();  
            if (session != null) {
                session.invalidate();  
            }
        }
    	req.getRequestDispatcher("jsp/user-login-form.jsp").forward(req, resp);
    }
	
    @Override
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
    	
    	
    	
		// request parameters
		String email = req.getParameter("email");
		String password = req.getParameter("password");

		// model
		ErrorCode ec = null;
		Message m = null;
		boolean loggable = true;
		
		//User u = null;
		User loggeduser = null;
		
		try (Connection con = getConnection()){
			// retrieves the request parameters
			
			UserLoginDAO userloginDAO = new UserLoginDAO(con, email, password);			
			User u = userloginDAO.access().getOutputParam();
			
			if (u.getEmail() == null || u.getEmail().equals("")) {
                //the email is empty
                loggable = false;
                ec = ErrorCode.EMAIL_MISSING;
                m = new Message(true, "missing email");

            } else if (u.getPassword() == null || u.getPassword().equals("")) {
                //the password is empty
                loggable = false;
                ec = ErrorCode.PASSWORD_MISSING;
                m = new Message(true, "missing password");
               
            } else{
                //try to authenticate the user
                //check if email exists and the password matches
                if (u == null) {
                    loggable = false;
                    //if not, tell it to the user
                    ec = ErrorCode.WRONG_CREDENTIALS;
                    m = new Message(true, "credentials are wrong");
                }
            }

			if (loggable){
                // activate a session to keep the user data
                HttpSession session = req.getSession();

                // insert in the session the email an the role
                session.setAttribute("user", u);
                
                m = new Message(true, "everything works");
                // login credentials were correct: we redirect the user to the homepage
                // now the session is active and its data can used to change the homepage
                
                //res.sendRedirect("user-home");
                res.setStatus(HttpServletResponse.SC_OK);
                res.setContentType("application/json");

                JSONObject jsonObject = new JSONObject();
                jsonObject.put("data", "success");

                PrintWriter writer = res.getWriter();
                writer.write(jsonObject.toString());
                writer.flush();
            } else {
                res.setStatus(ec.getHTTPCode());
                req.setAttribute("message", m);
                // req.getRequestDispatcher("/jsp/login.jsp").forward(req, res);
            }
			
		} catch (SQLException ex) {
				m = new Message ("Cannot find the user: unexpected error while accessing the database. " + "E200: " + ex.getMessage());

				LOGGER.error("Cannot find the user: unexpected error while accessing the database.", ex);
		
		}
		/*
		try {
			// set the MIME media type of the response
			res.setContentType("text/html; charset=utf-8");

			// get a stream to write the response
			PrintWriter out = res.getWriter();

			// write the HTML page
			out.printf("<!DOCTYPE html>%n");

			out.printf("<html lang=\"en\">%n");
			out.printf("<head>%n");
			out.printf("<meta charset=\"utf-8\">%n");
			out.printf("<title>User Login</title>%n");
			out.printf("</head>%n");

			out.printf("<body>%n");
			out.printf("<h1>User Login</h1>%n");
			out.printf("<hr/>%n");

			if (m.isError()) {
				out.printf("<ul>%n");
				out.printf("<li>message: %s</li>%n", m.getErrorCode());
				out.printf("<li>message: %s</li>%n", m.getMessage());
				out.printf("<li>details: %s</li>%n", m.getErrorDetails());
				out.printf("</ul>%n");
			} else {
					out.printf("<p>%s</p>%n", m.getMessage());
					out.printf("<ul>%n");
					out.printf("<li>username: %s</li>%n", u.getUsername());
					out.printf("<li>name: %s</li>%n", u.getName());
					out.printf("<li>surname: %s</li>%n", u.getSurname());
					out.printf("<li>e-mail: %s</li>%n", u.getEmail());
					out.printf("</tr>%n");
				
			} 

			out.printf("</body>%n");

			out.printf("</html>%n");

			// flush the output stream buffer
			out.flush();

			// close the output stream
			out.close();
		} catch (IOException ex) {
			LOGGER.error(new StringFormattedMessage("Unable to send response when finding user %d.", email), ex);
			throw ex;
		} finally {
			
		}		*/ 
		
	}	
}
