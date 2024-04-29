package webapp.servlet;

import webapp.DAO.AwardDAO;
import webapp.DAO.MovieDAO;
import webapp.DAO.TopRatedMovieDAO;
import webapp.resource.Movie;


import jakarta.servlet.ServletException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

@WebServlet(name = "MainMenuServlet", urlPatterns = {"/main-menu"})
public class MainMenuServlet extends AbstractDatabaseServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try (Connection con = getConnection()) {
            // Retrieve movies
            MovieDAO movieDAO = new MovieDAO(con);
            List<Movie> movies = movieDAO.access().getOutputParam();

            // Retrieve awards
            AwardDAO awardDAO = new AwardDAO(con);
            List<webapp.resource.Award> awards = awardDAO.getOutputParam(); // Assuming awardDAO is an instance of AwardDAO
            request.setAttribute("awards", awards);




            // Retrieve top-rated movies
            TopRatedMovieDAO topRatedMovieDAO = new TopRatedMovieDAO(con);
            List<Movie> topRatedMovies = topRatedMovieDAO.access().getOutputParam();

            // Set attributes for JSP rendering
            request.setAttribute("movies", movies);
            request.setAttribute("awards", awards);
            request.setAttribute("topRatedMovies", topRatedMovies);

            // Forward to main menu JSP
            request.getRequestDispatcher("/main_menu.jsp").forward(request, response);
        } catch (SQLException e) {
            // Handle SQLException
            e.printStackTrace();
        }
    }
}
