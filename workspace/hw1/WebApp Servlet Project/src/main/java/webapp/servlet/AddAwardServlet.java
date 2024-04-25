package webapp.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import webapp.DAO.CreateAwardDAO;
import webapp.resource.Award;


@WebServlet(name = "addAwardServlet", urlPatterns = "/addaward")
public class AddAwardServlet extends AbstractDatabaseServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        //request parameter
        int awardId = 0;
        int movieId = 0;
        int personId = 0;
        String category = null;
        Date year = null;
        String winnerName = null;
        String genre = null;
        

        //model
        Award award = null;
        String message = null;

        try {
            // Retrieve award details from request parameters
            awardId = Integer.parseInt(req.getParameter("awardId"));
            movieId = Integer.parseInt(req.getParameter("movieId"));
            personId = Integer.parseInt(req.getParameter("personId"));
            category = req.getParameter("category");
            year = Date.valueOf(req.getParameter("year"));
            winnerName = req.getParameter("winnerName"); // Use winnerName for clarity
            genre = req.getParameter("genre"); 

            String awardIdStr = req.getParameter("awardId");
            if (awardIdStr != null && !awardIdStr.isEmpty()) {
                awardId = Integer.parseInt(awardIdStr);
            } else {
                throw new ServletException("Missing or invalid award ID!");
            }

            category = req.getParameter("category");
            if (category == null || category.isEmpty()) {
                throw new ServletException("Missing required category!");
            }

            winnerName = req.getParameter("winnerName");
            if (winnerName == null || winnerName.isEmpty()) {
                throw new ServletException("Missing required winner name!");
            }

            genre = req.getParameter("genre"); // Assuming genre is optional

            award = parseRequest(req);
            // Create Award object and populate with retrieved data
            award = new Award(awardId, movieId, personId, winnerName, null, category, genre);

            // Create DAO and add award using connection pool
            new CreateAwardDAO(getConnection(), award).access().getOutputParam();
            message = "Award successfully added!";

            res.setStatus(HttpServletResponse.SC_CREATED); // Created status code

        } catch (NumberFormatException ex) {
            message = "Invalid award ID format.";
            res.setStatus(HttpServletResponse.SC_BAD_REQUEST);

            LOGGER.error("Invalid award ID format:", ex);
        } catch (SQLException ex) {
            message = "Failed to add award - database error.";
            res.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);

            LOGGER.error("Failed to add award:", ex);
        } catch (ServletException ex) {
            // Handle any other servlet exceptions
            message = ex.getMessage();
            res.setStatus(HttpServletResponse.SC_BAD_REQUEST);

            LOGGER.error("Error adding award:", ex);
        } finally {
            // Sending response
            sendResponse(res, message);
        }
    }

    private Award parseRequest(HttpServletRequest req) {
        return null;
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
        out.printf("<title>Add Award</title>%n");
        out.printf("</head>%n");
        out.printf("<body>%n");
        out.printf("<h1>Add Award</h1>%n");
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