package webapp.servlet;

import webapp.DAO.UserLoginDAO;
import webapp.DAO.GetMovieByIdDAO;
import webapp.DAO.GetRatesByUserEmailDAO;
import webapp.DAO.GetWatchlistByUserEmailDAO;
import webapp.resource.User;
import webapp.resource.Movie;
import webapp.resource.Rates;
import webapp.resource.WatchList;
import webapp.resource.Message;
import webapp.utils.ErrorCode;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import javax.naming.NamingException;

import org.apache.logging.log4j.message.StringFormattedMessage;
import java.util.logging.Logger;
import java.util.logging.Level;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.*;

import org.json.JSONObject;

@WebServlet(name = "UserHomeServlet", urlPatterns ="/user-home")

public class UserHomeServlet extends AbstractDatabaseServlet {

	@Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		List<Movie> movielist = new ArrayList<>();
		List<Rates> rateslist = new ArrayList<>();
		List<Movie> ratedMovieList = new ArrayList<>();
		
        try (Connection con = getConnection()) {
        	HttpSession session = req.getSession();
        	
            String email = (String) session.getAttribute("email");
            String username = (String) session.getAttribute("username");
            String name = (String) session.getAttribute("name");
            String surname = (String) session.getAttribute("surname");

        	// Create a new User object
                //User user = new User(email, name, surname, email, "-1");
                //test
        	User user = new User("johndoe@gmail.com", "John", "Doe", "johndoe", "12345678");

        	// Store the User object in the session
        	//session.setAttribute("user", user);
        	req.setAttribute("user", user);

        	GetWatchlistByUserEmailDAO userWatchlistDAO = new GetWatchlistByUserEmailDAO(con, user);
        	Integer[] userMovies = userWatchlistDAO.access().getOutputParam();
        	
        	if (userMovies != null) {
	        	for (int movies1 : userMovies) {
	        		Connection con2 = getConnection();
	        		GetMovieByIdDAO movieDAO = new GetMovieByIdDAO(con2, movies1);
	        		Movie movie = movieDAO.access().getOutputParam();
	        		movielist.add(movie);
	        	}
        	} else {
        		System.out.println("The movie list is empty.");
        	}
        	
        	Connection con3 = getConnection();
        	GetRatesByUserEmailDAO getRatesDAO = new GetRatesByUserEmailDAO(con3, user.getEmail());
        	rateslist = getRatesDAO.access().getOutputParam();
        	
        	for (Rates rates1 : rateslist) {
        		Connection con4 = getConnection();
        		GetMovieByIdDAO movieDAO = new GetMovieByIdDAO(con4, rates1.getMovieId());
        		Movie movie = movieDAO.access().getOutputParam();
        		ratedMovieList.add(movie);
        	}

        	req.setAttribute("userWatchlist", movielist);
        	req.setAttribute("userRatings", rateslist);
        	req.setAttribute("userRatedMovies", ratedMovieList);
        	
        	req.getRequestDispatcher("jsp/user-home-page.jsp").forward(req, resp);
        	
//			PrintWriter out = resp.getWriter();
//	     	out.println("<html><body>");
//	        out.println("<h1>Welcome, " + user.getEmail() + "!</h1>");
//	        out.println("<h2>Your Watchlist</h2>");
//	        out.println("<ul>");
//	        out.println("<li>" + ratedMovieList.size() + "</li>");
//	        req.setAttribute("Your Watchlist", userMovies);
//	        out.println("</ul>");
//	        out.println("<a href='/main'>Main Page</a>");
//	        out.println("</body></html>");
	    } catch (SQLException e) {
	        // Handle SQLException
	        e.printStackTrace();
	    }
	} 

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");

        String movie = req.getParameter("movie");
        user.addToWatchlist(movie);

        resp.sendRedirect("jsp/user-home-page.jsp");
    }

}
