/**
 * 
 */
package webapp.servlet;

import webapp.DAO.CreateUserDAO;
import webapp.DAO.GetUserByMailDAO;
import webapp.resource.User;
import webapp.resource.Message;
import webapp.utils.ErrorCode;
import webapp.servlet.AbstractDatabaseServlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.GenericServlet;
import java.awt.datatransfer.MimeTypeParseException;
import javax.naming.NamingException;

import org.apache.logging.log4j.message.StringFormattedMessage;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.SQLException;
import java.sql.Connection;
import java.util.List;
import java.util.*;

import org.json.JSONObject;

/**
 * @author Umut Berk Cakmakci
 *
 */

@WebServlet("/register-user")
public class RegisterUserServlet extends AbstractDatabaseServlet {
	
	@Override
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		// model
		User u = null;
		String msg = null;
		
		try {
			
			u = parseRequest(req);
			Connection con = getConnection();
           	new CreateUserDAO(con, u).access();
            	
           	msg = "User was successfully created in the database.";
    		LOGGER.info("User was successfully created in the database.");

		} catch (SQLException ex) {
                    if ("02000".equals(ex.getSQLState())) {
                msg = "User was successfully created in the database.";
    		LOGGER.info("User was successfully created in the database.");
			} else if ("23505".equals(ex.getSQLState())) {
                msg = "Cannot register the user: user already exists.";
                LOGGER.error(new StringFormattedMessage("Cannot create the user: user %d already exists.",
                		u.getEmail()), ex);
			} else {
                msg = "Cannot register the user: unexpected error while accessing the database." + ex.getSQLState();
                LOGGER.error("Cannot register the user: unexpected error while accessing the database.", ex);
			}
		} catch (MimeTypeParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			msg = "Mime type parse error.";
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
			out.printf("<title>Register User</title>%n");
			out.printf("</head>%n");

			out.printf("<body>%n");
			out.printf("<h1>Register User</h1>%n");
			out.printf("<hr/>%n");

			/*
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
			*/
			
			out.printf("<ul>%n");
			out.printf("<li>%s</li>%n", msg);
			out.printf("</ul>%n");

			out.printf("</body>%n");

			out.printf("</html>%n");

			// flush the output stream buffer
			out.flush();

			// close the output stream
			out.close();
		} catch (IOException ex) {
			LOGGER.error(new StringFormattedMessage("Unable to send response when registering user %d.", u.getEmail()), ex);
			throw ex;
		} finally {
			
		}
		
	}
	
	private User parseRequest (HttpServletRequest req) throws IOException, MimeTypeParseException, ServletException {
		
		// request parameters
		String username = null;
		String name = null;
		String surname = null;
		String email = null;
		String password = null;
		
		// retrieves the request parameters
		email = req.getParameter("email");
		name = req.getParameter("name");
		surname = req.getParameter("surname");
		username = req.getParameter("username");
		password = req.getParameter("password");
		
		return new User(email, name, surname, username, password);
	}

}
