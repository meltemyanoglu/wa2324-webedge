package webapp.DAO;

import webapp.resource.User;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.logging.log4j.message.StringFormattedMessage;

public class UserLoginDAO extends AbstractDAO<User> {
	
	private static final String STATEMENT = 
            "SELECT name, surname, email, username, password"
          + "FROM movie.User WHERE email = ? AND password = ?";

	private final String email;
	private final String password;
	
	public UserLoginDAO (final Connection con, final String email, final String password) {
		super(con);
	    this.email = email;
	    this.password = password;
	}
	
	@Override
	public final void doAccess() throws SQLException {
	
		PreparedStatement pstmt = null;
		ResultSet rs = null;
	
		// the results of the search
		User user = null;
		String m = null;
	
		try {
			pstmt = con.prepareStatement(STATEMENT);
	        pstmt.setString(1, email);
	        pstmt.setString(2, password);
	
			rs = pstmt.executeQuery();
	
			user = new User(rs.getString("name"), 
	                        rs.getString("surname"), 
	                        rs.getString("email"), 
	                        rs.getString("username"), 
	                        rs.getString("password"));
	
			LOGGER.info("User %d successfully logged in.", email, password);
		} catch (SQLException ex) {
			if ("23505".equals(ex.getSQLState())) {
				m = String.format("Cannot logged in: user %d does not registered.", email, "E300", ex.getMessage());

				LOGGER.error(new StringFormattedMessage("Cannot logged in: user %d does not registered.", email), ex);
			} else {
				m = ("Cannot logged in: unexpected error while accessing the database." + "E200" + ex.getMessage());

				LOGGER.error("Cannot logged in: unexpected error while accessing the database.", ex);
			}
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
