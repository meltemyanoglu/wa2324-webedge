package webapp.servlet;

import webapp.DAO.CreateMovieDAO;
import webapp.DAO.GetMovieByIdDAO;

import webapp.resource.Movie;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.message.StringFormattedMessage;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

@WebServlet(name = "MoviePageServlet", urlPatterns = "/movie")
public class MoviePageServlet extends AbstractDatabaseServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {

        // request parameter
        int movieId = Integer.parseInt(req.getParameter("id"));

        // model
        Movie movie = null;
        String msg = "";

        try {
            // retrieve movie information by id
            movie = new GetMovieByIdDAO(getConnection(), movieId).access().getOutputParam();

            msg = "Everything is fine";
            LOGGER.info("Movie details retrieved successfully for movie id: {}", movieId);
        } catch (NumberFormatException ex) {
            LOGGER.error("Invalid movie id provided: {}", req.getParameter("id"), ex);
        } catch (SQLException ex) {
            msg = "Cannot create the person: person already exists." + ex.getSQLState();
            LOGGER.error("Error while retrieving movie details for movie id: {}", movieId, ex);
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
            out.printf("<title>%s</title>%n", movie.getTitle()); // Set the title of the movie page
            out.printf("</head>%n");
            out.printf("<body>%n");
            //out.printf("<h2>%s</h2>%n", msg); //error handling

            // Display movie details
            out.printf("<h1>%s</h1>%n", movie.getTitle());
            out.printf("<p><strong>Director:</strong> %s</p>%n", movie.getDirector());
            out.printf("<p><strong>Release Date:</strong> %s</p>%n", movie.getReleaseDate());
            out.printf("<p><strong>Genre:</strong> %s</p>%n", movie.getGenre());

            // Add section for tutorial
            out.printf("<h2>Tutorial</h2>%n");
            out.printf("<p>Add tutorial content here</p>%n");

            // Add section for rating
            out.printf("<h2>Rating</h2>%n");
            out.printf("<p>Add rating details here</p>%n");

            // Add section for reviews
            out.printf("<h2>Reviews</h2>%n");
            out.printf("<p>Add review comments here</p>%n");

            // Add section for cast names
            out.printf("<h2>Cast Names</h2>%n");
            out.printf("<p>Add cast names here</p>%n");

            // Add section for pictures
            out.printf("<h2>Pictures</h2>%n");
            out.printf("<p>Add movie pictures here</p>%n");

            out.printf("</body>%n");
            out.printf("</html>%n");

            // flush the output stream buffer
            out.flush();
        } catch (IOException ex) {
            LOGGER.error("Unable to get response for movie id: {}", movieId, ex);
            throw ex;
        }
    }
}
