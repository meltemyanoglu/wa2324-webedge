/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package webapp.servlet;
import jakarta.servlet.ServletException;
import webapp.DAO.GetPersonByIdDAO;
import webapp.DAO.GetMoviesByPersonIdDAO;
import webapp.resource.Person;
import webapp.resource.Movie;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.apache.logging.log4j.message.StringFormattedMessage;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.SQLException;
import java.util.List;
import webapp.resource.Award;
import org.javatuples.Pair;
import webapp.DAO.GetAwardsAndMovieNameByPersonIdDAO;
import webapp.resource.Message;

/**
 *
 * @author Vladislav Tikhonov
 */

@WebServlet(name = "getpersonservlet", urlPatterns = "/get-person")
public class GetPersonServlet extends AbstractDatabaseServlet {
    
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {


		// request parameter
                int id = -1;

		// model
		Person el = null;
                List<Pair<Award, String>> aw = null;
                List<Movie> mv = null;
                
                boolean errorFlag = false;
                boolean moviesFlag = false;
                boolean awardsFlag = false;
                String msg = "";

		try {

			// retrieves the request parameter
                        id = Integer.parseInt(req.getParameter("id"));

			// creates a new object for accessing the database and searching the employees
			el = new GetPersonByIdDAO(getConnection(), id).access().getOutputParam();

			LOGGER.info("Person was successfully searched by id %d.", id);

		} catch (NumberFormatException ex) {
                    
                        errorFlag = true;
			LOGGER.error("Cannot search for person. Invalid input parameters: salary must be integer.", ex);
		} catch (SQLException ex) {
                        errorFlag = true;
			LOGGER.error("Cannot search for person: unexpected error while accessing the database.", ex);
		}
                
                 if (!errorFlag){
                    try{
                        aw = new GetAwardsAndMovieNameByPersonIdDAO(getConnection(), el.getId()).access().getOutputParam();
                    } catch (SQLException ex) {
                        awardsFlag = true;
                        errorFlag = true;
			LOGGER.error("Cannot search for person: unexpected error while accessing the database.", ex);
		}
                 }
                
                if (!errorFlag){
                    try{
                        mv = new GetMoviesByPersonIdDAO(getConnection(), el.getId()).access().getOutputParam();
                    } catch (SQLException ex) {
                        moviesFlag = true;
                        errorFlag = true;
			LOGGER.error("Cannot search for person: unexpected error while accessing the database.", ex);
		}
                } 
                
                 HttpSession session = req.getSession();

                // insert in the session the email an the role
                session.setAttribute("person", el);
                session.setAttribute("awards", aw);
                session.setAttribute("movies", mv);
                req.getRequestDispatcher(req.getContextPath()+"/jsp/get-person.jsp").forward(req, res);
                
		/*try {
			// set the MIME media type of the response
			res.setContentType("text/html; charset=utf-8");

			// get a stream to write the response
			PrintWriter out = res.getWriter();

			// write the HTML page
			out.printf("<!DOCTYPE html>%n");

			out.printf("<html lang=\"en\">%n");
			out.printf("<head>%n");
			out.printf("<meta charset=\"UTF-8\">%n");
                        out.printf("<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">%n");
                        out.printf("<title>Movie Showcase</title>%n");
                        out.printf("<link href=\"https://fonts.googleapis.com/css2?family=Roboto:wght@400;700&display=swap\" rel=\"stylesheet\">%n");
			out.printf("</head>%n");

			out.printf("<body>%n");
			out.printf("<h1>Search Person</h1>%n");
			out.printf("<hr/>%n");

			if (errorFlag) {
				out.printf("<ul>%n");
				out.printf("<li>There was an error</li>%n");
				out.printf("</ul>%n");
			} else {

				out.printf("<ul>%n");
				out.printf("<h3><li>%s %s</li></h3>%n", el.getName(), el.getSurname());
                                out.printf("<li>Date of Birth: %s, Place of Birth: %s</li>%n", el.getBirthdate(), el.getBirthplace());
				out.printf("<li>%s</li>%n", el.getRole());
                                if (el.getPhotolink() == null){
                                    out.printf("<img src=\"default.webp\" alt=\"Default picture\" width=\"250\" height=\"250\">");
                                } else {
                                    out.printf("<img src=\"%s\" alt=\"Default picture\" width=\"250\" height=\"250\">", el.getPhotolink());
                                }
                                out.printf("<li>%s</li>%n", el.getShortBio());
                                if (!awardsFlag && aw != null){
                                    out.printf("<h3><li>Awards</li></h3>%n");
                                    for (Pair<Award, String> a : aw) {
                                        Award awar = a.getValue0();
                                        String movieName = a.getValue1();
					out.printf("<tr>%n");
					out.printf("<td>%s</td> | <td>%s</td> | <td>%s</td>  | <td>%s</td>", movieName,
							awar.getGenre(), awar.getYear(), awar.getCategory());
					out.printf("</tr>%n");
				}
                                }
                                if (!moviesFlag && mv != null){
                                    out.printf("<h3><li>Credits</li></h3>%n");
                                    for (Movie m : mv) {
					out.printf("<tr>%n");
					out.printf("<a href=\"http://localhost:8080/movie-webapp-1.00/movie?id=%s\"><td>%s</td> | <td>%s</td> | <td>%s</td>%n</a>", m.getId(), m.getTitle(),
							m.getGenre(), m.getReleaseDate());
					out.printf("</tr>%n");
				}
                                }
				out.printf("</ul>%n");
			}

			out.printf("</body>%n");

			out.printf("</html>%n");

			// flush the output stream buffer
			out.flush();

			// close the output stream
			out.close();
		} catch (IOException ex) {
			LOGGER.error(new StringFormattedMessage("Unable to get response when searching for person with id %d.", id), ex);
			throw ex;
		} finally {
		}*/
	}

    
}
