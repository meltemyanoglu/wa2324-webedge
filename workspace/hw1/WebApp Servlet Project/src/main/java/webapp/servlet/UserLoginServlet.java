package webapp.servlet;

import webapp.DAO.UserLoginDAO;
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
import java.util.List;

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
	
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {

		// request parameters
		String email = null;
		String password = null;

		// model
		List<User> u = null;
		String m = null;
		
		try {
			// retrieves the request parameters
			email = req.getParameter("email");
			password = req.getParameter("password");
			
			final MessageDigest digest = MessageDigest.getInstance("SHA3-256");
			final byte[] hashbytes = digest.digest(password.getBytes(StandardCharsets.UTF_8));
			String hashedPassword = bytesToHex(hashbytes);

			// creates a new object for accessing the database and searching the user
			u = (List<User>) new UserLoginDAO(getConnection(), email, password).access().getOutputParam();

			LOGGER.info("User %d successfully searched by email and password.", email);

		} catch (SQLException ex) {
			if ("23505".equals(ex.getSQLState())) {
				m = String.format("Cannot find the user: user %d doesn't exist.", email, "E300", ex.getMessage());

				LOGGER.error(new StringFormattedMessage("Cannot find the user: user %d doesn't exist.", email), ex);
				
			} else {
				m = ("Cannot find the user: unexpected error while accessing the database." + "E200" + ex.getMessage());

				LOGGER.error("Cannot find the user: unexpected error while accessing the database.", ex);
			}
		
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

			if (!(m == null)) {
				out.printf("<ul>%n");
				out.printf("<li>message: %s</li>%n", m);
				out.printf("</ul>%n");
			} else {
				for (User u1 : u) {
					out.printf("<p>%s</p>%n", m);
					out.printf("<ul>%n");
					out.printf("<li>username: %s</li>%n", u1.getUsername());
					out.printf("<li>name: %s</li>%n", u1.getName());
					out.printf("<li>surname: %s</li>%n", u1.getSurname());
					out.printf("<li>e-mail: %s</li>%n", u1.getEmail());
					out.printf("</tr>%n");
				}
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
			LOGGER.info(new StringFormattedMessage("User %d succesfully logged in.", email));
		}		
		
	}	
}
