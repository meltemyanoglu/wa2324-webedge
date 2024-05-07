package webapp.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import webapp.resource.Award;
public class AwardDAO extends AbstractDAO<List<Award>> {

    public AwardDAO(Connection con) {
        super(con);
    }

    @Override
    protected void doAccess() throws SQLException {
        List<Award> awards = new ArrayList<>();
        try (PreparedStatement ps = con.prepareStatement("SELECT * FROM awards")) {
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
// Assuming rs.getDate("year") returns a java.sql.Date object
                    Award award = new Award(rs.getInt("id"), 0, 0, rs.getString("name"), new Date(rs.getDate("year").getTime()), "", "");
                    awards.add(award);
                }
            }
        }
        outputParam = awards;
    }
}
