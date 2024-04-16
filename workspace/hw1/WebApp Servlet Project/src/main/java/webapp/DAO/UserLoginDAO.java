package webapp.DAO;

import webapp.resource.Person;
import webapp.resource.Role;
import webapp.resource.User;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

//import javax.servlet.RequestDispatcher;
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import javax.servlet.http.HttpSession;

//import org.apache.catalina.Session;


public class UserLoginDAO extends AbstractDAO<User> {
	
	private static final String STATEMENT = 
            "SELECT name, surname, email, username, password"
          + "FROM movie.User WHERE username = ? AND password = ?";

	private final String username;
	private final String password;
	
	public UserLoginDAO(final Connection con, final String username, final String password) {
		super(con);
	    this.username = username;
	    this.password = password;
	}
	
	@Override
	public final void doAccess() throws SQLException {
	
		PreparedStatement pstmt = null;
		ResultSet rs = null;
	
		// the results of the search
		final User user;
	
		try {
			pstmt = con.prepareStatement(STATEMENT);
	        pstmt.setString(1, username);
	        pstmt.setString(2, password);
	
			rs = pstmt.executeQuery();
	
			user = new User(rs.getString("name"), 
	                        rs.getString("surname"), 
	                        rs.getString("email"), 
	                        rs.getString("username"), 
	                        rs.getString("password"));
	
			LOGGER.info("User: %d successfully logged in.", username, password);
		} finally {
			if (rs != null) {
				rs.close();
			}
	
			if (pstmt != null) {
				pstmt.close();
			}
	
		}
	
		this.outputParam = user;
	}
	
}
