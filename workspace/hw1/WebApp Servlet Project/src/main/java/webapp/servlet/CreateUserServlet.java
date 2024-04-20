/**
 * 
 */
package webapp.servlet;

import webapp.DAO.CreateUserDAO;
import webapp.resource.User;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.message.StringFormattedMessage;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.SQLException;

/**
 * @author Umut Berk Cakmakci
 *
 */

@WebServlet(name="usercreateservlet", urlPatterns="/createuser")
public class CreateUserServlet extends AbstractDatabaseServlet {
	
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
		String m = null;
		
		
		try {
			// retrieves the request parameters
			username = req.getParameter("username");
			name = req.getParameter("name");
			surname = req.getParameter("surname");
			email = req.getParameter("email");
			password = req.getParameter("password");
			
			final MessageDigest digest = MessageDigest.getInstance("SHA3-256");
			final byte[] hashbytes = digest.digest(password.getBytes(StandardCharsets.UTF_8));
			String hashedPassword = bytesToHex(hashbytes);

			// creates a new employee from the request parameters
			u = new User(username, name, surname, email, hashedPassword);

			// creates a new object for accessing the database and stores the employee
			new CreateUserDAO(getConnection(), u).access();

			LOGGER.info("User %d successfully created in the database.", email);

		} catch (NumberFormatException ex) {
			
			m = "Cannot create the employee. Invalid input parameters: badge, age, and salary must be integer." + "E100" + ex.getMessage();

			LOGGER.error("Cannot create the employee. Invalid input parameters: badge, age, and salary must be integer.", ex);
			
		} catch (SQLException ex) {
			if ("23505".equals(ex.getSQLState())) {
				m = String.format("Cannot create the employee: employee %d already exists.", email, "E300", ex.getMessage());

				LOGGER.error(new StringFormattedMessage("Cannot create the employee: employee %d already exists.", email), ex);
				
			} else {
				m = ("Cannot create the employee: unexpected error while accessing the database." + "E200" + ex.getMessage());

				LOGGER.error("Cannot create the employee: unexpected error while accessing the database.", ex);
			}
		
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
			out.printf("<title>Create Employee</title>%n");
			out.printf("</head>%n");

			out.printf("<body>%n");
			out.printf("<h1>Create Employee</h1>%n");
			out.printf("<hr/>%n");

			if (!(m == null)) {
				out.printf("<ul>%n");
				out.printf("<li>message: %s</li>%n", m);
				out.printf("</ul>%n");
			} else {
				out.printf("<p>%s</p>%n", m);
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
			LOGGER.error(new StringFormattedMessage("Unable to send response when creating employee %d.", email), ex);
			throw ex;
		} finally {
			LOGGER.info(new StringFormattedMessage("User %d created succesfully in the database.", username));
		}
		
	}

}
