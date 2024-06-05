package webapp.servlet;

import jakarta.servlet.ServletException;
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

    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {

        // request parameter
        int movieId = Integer.parseInt(req.getParameter("id"));

        // model
        Movie movie = null;

        try {
            // retrieve movie information by id
            movie = new GetMovieByIdDAO(getConnection(), movieId).access().getOutputParam();
            req.setAttribute("title", movie.getTitle());
            req.setAttribute("director", movie.getDirector());
            req.setAttribute("releaseDate", movie.getReleaseDate());
            req.setAttribute("genre", movie.getGenre());

            req.getRequestDispatcher("/jsp/movie.jsp").forward(req, res); // Forward to JSP page
        } catch (NumberFormatException | SQLException ex) {
            // Handle exceptions
            req.setAttribute("error", ex.getMessage());
            req.getRequestDispatcher("/error.jsp").forward(req, res);
        }
    }
}

