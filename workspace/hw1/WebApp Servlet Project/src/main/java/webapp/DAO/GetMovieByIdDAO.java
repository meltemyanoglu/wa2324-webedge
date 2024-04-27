package webapp.DAO;

import webapp.resource.Movie;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class GetMovieByIdDAO extends AbstractDAO {

    private static final String QUERY = "SELECT * FROM movie WHERE id = ?";
    private final int movieId;

    public GetMovieByIdDAO(Connection con, int movieId) {
        super(con);
        this.movieId = movieId;
    }

    @Override
    protected void doAccess() throws SQLException {
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            pstmt = con.prepareStatement(QUERY);
            pstmt.setInt(1, movieId);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                // Retrieve movie details from the result set
                String title = rs.getString("title");
                String director = rs.getString("director");
                java.util.Date releaseDate = rs.getDate("release_date");
                String genre = rs.getString("genre");
                String trailerURL = rs.getString("trailerURL");

                
                // Create a Movie object with the retrieved details
                Movie movie = new Movie(title, director, releaseDate, genre, trailerURL);

                // Set the output parameter of the DAO
                OutputParam(movie);
            } else {
                throw new SQLException("Movie not found with ID: " + movieId);
            }
        } finally {
            if (rs != null) {
                rs.close();
            }
            if (pstmt != null) {
                pstmt.close();
            }
        }
    }

    private void OutputParam(Movie movie) {
    }
}
