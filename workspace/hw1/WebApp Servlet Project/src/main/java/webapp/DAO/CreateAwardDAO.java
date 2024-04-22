package webapp.DAO;
import webapp.DAO.AbstractDAO;
import webapp.resource.Award;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * 
 * @author Meltem Yanoglu
 *
 */

public class CreateAwardDAO extends AbstractDAO {
    
    private static final String STATEMENT = 
    "INSERT INTO movie.Award (AwardID, winnername, year, category, genre) VALUES (?, ?, ?, ?, ?)";
    
    private final Award award;

	public CreateAwardDAO(final Connection con, final Award award) {
		super(con);
		
		if (award==null) {
            LOGGER.error("The award cannot be null.");
            throw new NullPointerException("The award cannot be null.");
		}
		
		this.award = award;
	}

	@Override
	protected void doAccess() throws SQLException {
		
        PreparedStatement pstmt = null;

        try {
            pstmt = con.prepareStatement(STATEMENT);
            pstmt.setInt(1, award.getAwardId());
            pstmt.setString(2, award.getWinnername());
            pstmt.setDate(3, (Date) award.getYear());
            pstmt.setString(4, award.getCategory());
            pstmt.setString(5, award.getGenre());

            pstmt.execute();

            LOGGER.info("Award %d successfully stored in the database.", award.getAwardId(), award.getCategory());
        } finally {
            if (pstmt != null) {
                pstmt.close();
            }
        }

    }
}
