package webapp.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import webapp.DAO.CreateWatchlistDAO;
import webapp.resource.Movie;
import webapp.resource.WatchList;
import java.util.List;

//import webapp.model.Movie; // Replace with your package path for Movie
//import webapp.model.WatchList; // Replace with your package path for WatchList

/**
 * Creates a watchlist to the database.
 * 
 * @author Meltem Yanoglu
 */
@WebServlet("/createwatchlistservlet") 
public final class CreateWatchlistServlet extends AbstractDatabaseServlet {

    public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

        // Request parameters 
        String watchlistName = req.getParameter("watchlist_name");
        List<String> movieIds = getMovieIdsFromRequest(req); // Assuming movie IDs are sent as strings

        // Model
        WatchList watchlist = null;
        String message = null;

        try {
            // Create a list of Movie objects (modify based on your logic)
            List<Movie> movies = getMoviesFromRequest(movieIds); // Implement logic to retrieve Movie objects

            // Create a new watchlist object
            watchlist = new WatchList(0, watchlistName, movies);

            // Creates a new DAO object and stores the watchlist
            new CreateWatchlistDAO(getConnection(), watchlist).access();

            message = "Watchlist successfully submitted.";

            LOGGER.info("Watchlist '%s' submitted.", watchlistName);

        } catch (SQLException ex) {
            message = "Failed to submit watchlist: an error occurred while accessing the database.";

            LOGGER.error("Failed to submit watchlist: an error occurred while accessing the database.", ex);
        } catch (NumberFormatException ex) {
            message = "Failed to submit watchlist: invalid movie ID format.";

            LOGGER.error("Failed to submit watchlist: invalid movie ID format.", ex);
        } finally {
            // Sending response
            sendResponse(res, message);
        }
    }

    private List<Movie> getMoviesFromRequest(List<String> movieIds) throws NumberFormatException {
        // Implement logic to retrieve Movie objects based on movie IDs
        // You can potentially use a DAO to fetch movies by ID from the database
        List<Movie> movies = new ArrayList<>();
        // ... (logic to get Movie objects based on movieIds)
        return movies;
    }

    private List<String> getMovieIdsFromRequest(HttpServletRequest req) {
        // Implement logic to extract movie IDs from the request
        // You can iterate through request parameters or use a specific format for movie IDs
        List<String> movieIds = new ArrayList<>();
        // ... (logic to extract movie IDs from the request)
        return movieIds;
    }

    private void sendResponse(HttpServletResponse res, String message) throws IOException {
        // set the MIME media type of the response
        res.setContentType("text/html; charset=utf-8");

        // get a stream to write the response
        PrintWriter out = res.getWriter();
    
        // write the HTML page
        out.printf("<!DOCTYPE html>%n");
        out.printf("<html lang=\"en\">%n");
        out.printf("<head>%n");
        out.printf("<meta charset=\"utf-8\">%n");
        out.printf("<title>Submit Watchlist</title>%n");
        out.printf("</head>%n");
        out.printf("<body>%n");
        out.printf("<h1>Submit Watchlist</h1>%n");
        out.printf("<hr/>%n");
        out.printf("<p>%s</p>%n", message);
        out.printf("</body>%n");
        out.printf("</html>%n");
        

        // flush the output stream buffer
        out.flush();

        // close the output stream
        out.close();
    }

}

