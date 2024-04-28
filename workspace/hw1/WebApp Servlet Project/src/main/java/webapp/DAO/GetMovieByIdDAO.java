package webapp.DAO;

import webapp.resource.Movie;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;

public class GetMovieByIdDAO extends AbstractDAO<Movie> {

    private static final String QUERY = "SELECT movieid, title, releasedate, director, genre, trailerurl FROM movie WHERE movieid = ?";
    private final int movieId;

    public GetMovieByIdDAO(Connection con, int movieId) {
        super(con);
        this.movieId = movieId;
    }

    @Override
    protected void doAccess() throws SQLException {
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        Movie movie = null;

        try {
            pstmt = con.prepareStatement(QUERY);
            pstmt.setInt(1, movieId);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                // Retrieve movie details from the result set
                String title = rs.getString("title");
                String director = rs.getString("director");
                Date releaseDate = rs.getDate("releasedate");
                String genre = rs.getString("genre");
                String trailerURL = rs.getString("trailerurl");

                
                // Create a Movie object with the retrieved details
                movie = new Movie(title, director, releaseDate, genre, trailerURL);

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
        this.outputParam = movie;
    }

}
