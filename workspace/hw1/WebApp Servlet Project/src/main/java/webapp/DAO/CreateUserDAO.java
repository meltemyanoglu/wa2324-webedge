/**
 * 
 */
package webapp.DAO;
import webapp.resource.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * @author Umut Berk Cakmakci
 *
 */
public class CreateUserDAO extends AbstractDAO<User> {

    private static final String STATEMENT = "INSERT INTO movie.Users (email, name, surname, username, password) VALUES (?, ?, ?, ?, ?) RETURNING *;";
    
    private final User user;

	public CreateUserDAO(final Connection con, final User user) {
		super(con);
		// TODO Auto-generated constructor stub
		
		this.user = user;
	}
	
    @Override
    protected final void doAccess() throws SQLException {

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        User newUser = null;

        try {
            pstmt = con.prepareStatement(STATEMENT);
            pstmt.setString(1, user.getEmail());
            pstmt.setString(2, user.getName());
            pstmt.setString(3, user.getSurname());
            pstmt.setString(4, user.getUsername());
            pstmt.setString(5, user.getPassword());

            rs = pstmt.executeQuery();
            
            if (rs.next()) {
            	newUser = new User(rs.getString("email"), 
            			rs.getString("name"), 
                		rs.getString("surname"), 
                		rs.getString("username"), 
                		rs.getString("password"));
            }

        } finally {
            if (pstmt != null) {
                pstmt.close();
            }
            if (rs != null) {
            	rs.close();
            }
        }
        
        this.outputParam = newUser;

    }

}
