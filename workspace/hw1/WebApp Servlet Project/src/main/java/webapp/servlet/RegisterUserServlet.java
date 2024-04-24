/**
 * 
 */
package webapp.servlet;

import webapp.DAO.CreateUserDAO;
import webapp.DAO.GetUserByMailDAO;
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

@WebServlet(name="registeruserservlet", urlPatterns="/registeruser")
public class RegisterUserServlet extends AbstractDatabaseServlet {
	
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
	
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {

		// request parameters
		String username = null;
		String name = null;
		String surname = null;
		String email = null;
		String password = null;

		// model
		User u = null;
		Message m = null;
		ErrorCode ec = null;
		boolean registrable = true;
		
		try {
			// retrieves the request parameters
			email = req.getParameter("email");
			name = req.getParameter("name");
			surname = req.getParameter("surname");
			username = req.getParameter("username");
			password = req.getParameter("password");
			
			final MessageDigest digest = MessageDigest.getInstance("SHA3-256");
			final byte[] hashbytes = digest.digest(password.getBytes(StandardCharsets.UTF_8));
			String hashedPassword = bytesToHex(hashbytes);

			// creates a new user from the request parameters
			//check that all registrations parameters have been set and are not null
            if (email==null||email.equals("")||  name==null||name.equals("")||
                password==null|| password.equals("")|| surname==null||surname.equals("")||
                username==null||username.equals("")){

                registrable = false;
                //if not, notify it to the user
                ec = ErrorCode.EMPTY_INPUT_FIELDS;
                m = new Message(true, "Some fields are empty");

            }
            else {
                u = new User(email, name, surname, username, password);

                //if the email has been already used (the DAO did not return null)
                if (new GetUserByMailDAO(getConnection(), u).access().getOutputParam() != null) {
                    registrable = false;
                    //notify it to the user
                    ec = ErrorCode.MAIL_ALREADY_USED;
                    m = new Message(true, "This mail has been already used");
                }
            }
            
            if(registrable) {
                //else, create a new user resource

                //pass it to the dao to register it
                User newUser = new CreateUserDAO(getConnection(), u).access().getOutputParam();
                
                if (newUser!=null) {
                    //if the registration ended correctly, forward the user to the
                    //login service: note that, now the login service will login the user
                    //and create the session. We are not redirecting the user to the
                    //login page
                    req.getRequestDispatcher("/user/login/").forward(req, res);
                } else {
                    //m = new Message(res, ErrorCode.INTERNAL_ERROR);
                }
            } else {
                res.setStatus(ec.getHTTPCode());
                req.setAttribute("message", m);
                //req.getRequestDispatcher("/jsp/register.jsp").forward(req, res);
            }

		} catch (SQLException | ServletException ex) {
				//m = new Message("Cannot register the user: unexpected error while accessing the database. " + "E200 " + ex.getMessage());
				ex.printStackTrace();
				LOGGER.error("Cannot register the user: unexpected error while accessing the database. ", ex);
			
		
		} catch (NoSuchAlgorithmException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			
		} try {
			// set the MIME media type of the response
			res.setContentType("text/html; charset=utf-8");

			// get a stream to write the response
			PrintWriter out = res.getWriter();

			// write the HTML page
			out.printf("<!DOCTYPE html>%n");

			out.printf("<html lang=\"en\">%n");
			out.printf("<head>%n");
			out.printf("<meta charset=\"utf-8\">%n");
			out.printf("<title>Register User</title>%n");
			out.printf("</head>%n");

			out.printf("<body>%n");
			out.printf("<h1>Register User</h1>%n");
			out.printf("<hr/>%n");

			if (!(m == null)) {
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
				out.printf("<li>password: %s</li>%n", u.getPassword());
				out.printf("</ul>%n");
			}

			out.printf("</body>%n");

			out.printf("</html>%n");

			// flush the output stream buffer
			out.flush();

			// close the output stream
			out.close();
		} catch (IOException ex) {
			LOGGER.error(new StringFormattedMessage("Unable to send response when registering user %d.", email), ex);
			throw ex;
		} finally {
			
		}
		
	}

}
