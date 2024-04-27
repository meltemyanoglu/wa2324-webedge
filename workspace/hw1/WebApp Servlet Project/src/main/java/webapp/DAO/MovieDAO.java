package webapp.DAO;

import webapp.resource.Movie;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class MovieDAO extends AbstractDAO<List<Movie>> {

    public MovieDAO(Connection con) {
        super(con);
    }

    @Override
    protected void doAccess() throws SQLException {
        List<Movie> movies = new ArrayList<>();
        try (PreparedStatement ps = con.prepareStatement("SELECT * FROM movies")) {
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
// Assuming rs.getDate("year") returns a java.sql.Date object
                    Movie movie = new Movie(Integer.toString(rs.getInt("id")), rs.getString("title"), new Date(rs.getDate("year").getTime()), rs.getString("genre"), rs.getString("trailerURL"));
                    movies.add(movie);
                }
            }
        }
        outputParam = movies;
    }
}
