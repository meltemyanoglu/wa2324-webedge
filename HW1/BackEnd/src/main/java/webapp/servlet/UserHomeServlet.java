package webapp.servlet;

import webapp.DAO.UserLoginDAO;
import webapp.DAO.GetWatchlistByUserEmailDAO;
import webapp.resource.User;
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

@WebServlet(name = "UserHomePageServlet", urlPatterns ={"/user-home"})
public class UserHomeServlet extends AbstractDatabaseServlet {
	
	@Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try (Connection con = getConnection()) {
        	HttpSession session = req.getSession();
        	User user = (User) session.getAttribute("user");
        	
        	GetWatchlistByUserEmailDAO userWatchlistDAO = new GetWatchlistByUserEmailDAO(con, user);
        	WatchList userMovies = userWatchlistDAO.access().getOutputParam();

        	PrintWriter out = resp.getWriter();
        	out.println("<html><body>");
	        out.println("<h1>Welcome, " + user.getUsername() + "!</h1>");
	        out.println("<h2>Your Watchlist</h2>");
	        out.println("<ul>");
	        out.println("<li>" + userMovies + "</li>");
	        req.setAttribute("Your Watchlist", userMovies);
	        out.println("</ul>");
	        out.println("<a href='/main'>Main Page</a>");
	        out.println("</body></html>");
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

        resp.sendRedirect("/user-home-page.jsp");
    }

}
