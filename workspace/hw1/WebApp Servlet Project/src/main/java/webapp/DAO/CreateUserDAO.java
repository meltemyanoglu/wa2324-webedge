/**
 * 
 */
package it.unipd.dei.webapp.database;
import webapp.resource.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * @author Umut Berk Cakmakci
 *
 */
public class CreateUserDAO extends AbstractDAO {

    private static final String STATEMENT = "INSERT INTO movie.User (username, name, surname, email, password) VALUES (?, ?, ?, ?, ?)";
    
    private final User user;

	public CreateUserDAO(final Connection con, final User user) {
		super(con);
		// TODO Auto-generated constructor stub
		
		if (user==null) {
            LOGGER.error("The user cannot be null.");
            throw new NullPointerException("The user cannot be null.");
		}
		
		this.user = user;
	}
	
    @Override
    protected final void doAccess() throws SQLException {

        PreparedStatement pstmt = null;

        try {
            pstmt = con.prepareStatement(STATEMENT);
            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getName());
            pstmt.setString(3, user.getSurname());
            pstmt.setString(4, user.getEmail());
            pstmt.setString(5, user.getPassword());

            pstmt.execute();

            LOGGER.info("User %d successfully stored in the database.", user.getUsername(), user.getPassword());
        } finally {
            if (pstmt != null) {
                pstmt.close();
            }
        }

    }

}
