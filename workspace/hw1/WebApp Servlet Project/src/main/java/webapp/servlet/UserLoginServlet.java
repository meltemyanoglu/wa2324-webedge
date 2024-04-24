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
import java.sql.SQLException;
import java.util.List;
import java.util.*;

import org.json.JSONObject;

/**
 * @author Umut Berk Cakmakci
 *
 */

@WebServlet(name="userloginservlet", urlPatterns="/userlogin")
public class UserLoginServlet extends AbstractDatabaseServlet {
	
	private static String bytesToHex(byte[] hash) {
	    StringBuilder hexString = new StringBuilder(2 * hash.length);
	    for (int i = 0; i < hash.length; i++) {
	        String hex = Integer.toHexString(0xff & hash[i]);
	        if(hex.length() == 1) {
	            hexString.append('0');
	        }
	        hexString.append(hex);
	    }
	    return hexString.toString();
	}
	
	
	
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		// request parameters
		String email = null;
		String password = null;

		// model
		ErrorCode ec = null;
		Message m = null;
		boolean loggable = true;
		
		User u = null;
		User loggeduser = null;
		
		try {
			// retrieves the request parameters
			email = req.getParameter("email");
			password = req.getParameter("password");
			
			u = new User(email, password);
			
			
			final MessageDigest digest = MessageDigest.getInstance("SHA3-256");
			final byte[] hashbytes = digest.digest(password.getBytes(StandardCharsets.UTF_8));
			String hashedPassword = bytesToHex(hashbytes);

			// creates a new object for accessing the database and searching the user
			
			if (email == null || email.equals("")) {
                //the email is empty
                loggable = false;
                ec = ErrorCode.EMAIL_MISSING;
                m = new Message(true, "missing email");

            } else if (password == null || password.equals("")) {
                //the password is empty
                loggable = false;
                ec = ErrorCode.EMAIL_MISSING;
                m = new Message(true, "missing password");

            } else{
                //try to authenticate the user
                //check if email exists and the password matches
                loggeduser = new UserLoginDAO(getConnection(), u).access().getOutputParam();
                if (loggeduser == null) {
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
                session.setAttribute("email", loggeduser.getEmail());
                session.setAttribute("username", loggeduser.getUsername());

                // login credentials were correct: we redirect the user to the homepage
                // now the session is active and its data can used to change the homepage
                // res.sendRedirect(req.getContextPath()+"/jsp/homepage.jsp");
            } else {
                res.setStatus(ec.getHTTPCode());
                req.setAttribute("message", m);
                // req.getRequestDispatcher("/jsp/login.jsp").forward(req, res);
            }
			
		} catch (SQLException ex) {
				m = new Message ("Cannot find the user: unexpected error while accessing the database. " + "E200: " + ex.getMessage());

				LOGGER.error("Cannot find the user: unexpected error while accessing the database.", ex);
		
		} catch (NoSuchAlgorithmException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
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
			
		}		
		
	}	
}
