package webapp.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import webapp.DAO.CreateRatesDAO;
import webapp.resource.Rates;

/**
 *
 * @author Kejsi Bimaj
 */




@WebServlet(name = "createratesservlet", urlPatterns = "/createrates")
public class CreateRatesServlet extends AbstractDatabaseServlet {

    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {

        // request parameters
        String useremail = null;
        int movieId = 0;
        int score = 0;
        String review = null;

        // model
        Rates rate = null;
        String message = null;

        try {
            // retrieves the request parameters
            useremail = req.getParameter("useremail");
            movieId = Integer.parseInt(req.getParameter("movieId"));
            score = Integer.parseInt(req.getParameter("score"));
            review = req.getParameter("review");

            // creates a new rate object from the request parameters
            rate = new Rates(movieId, useremail, score, review);

            // creates a new object for accessing the database and stores the employee
            new CreateRatesDAO(getConnection(), rate).access();

            message = "Rate successfully submitted.";

            LOGGER.info("Rate from user %s for movie %d successfully submitted.", useremail, movieId);

        } catch (SQLException ex) {
            message = "Failed to submit rate: an error occurred while accessing the database.";

            LOGGER.error("Failed to submit rate: an error occurred while accessing the database.", ex);
        } catch (NumberFormatException ex) {
            message = "Failed to submit rate: invalid input format.";

            LOGGER.error("Failed to submit rate: invalid input format.", ex);
        } finally {
            // Sending response
            sendResponse(res, message);
        }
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
        out.printf("<title>Submit Rate</title>%n");
        out.printf("</head>%n");
        out.printf("<body>%n");
        out.printf("<h1>Submit Rate</h1>%n");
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