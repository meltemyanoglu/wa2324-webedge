/*
 * Copyright 2018-2023 University of Padua, Italy
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */ 
package webapp.servlet;

import jakarta.servlet.ServletException;
import webapp.resource.Movie;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.awt.datatransfer.MimeTypeParseException;
import org.apache.logging.log4j.message.StringFormattedMessage;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;
import java.sql.SQLException;
import webapp.DAO.CreateMovieDAO;
import static webapp.servlet.AbstractDatabaseServlet.LOGGER;

/**
 *
 * @author Vladislav Tikhonov
 */
@WebServlet("/create-movie")
public class CreateMovieServlet extends AbstractDatabaseServlet  {

    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		Movie e = null;
                String msg = null;
		try {
			e = parseRequest(req);

			// creates a new object for accessing the database and stores the person
			new CreateMovieDAO(getConnection(), e).access();
                        msg = "Movie was successfully added to the database.";
			LOGGER.info("Movie %s was successfully created in the database.", e.getTitle());

		} catch (NumberFormatException ex) {
                        msg = "Cannot create the movie. Invalid input parameters."; 
			LOGGER.error(
					"Cannot create the employee. Invalid input parameters.",
					ex);
		} catch (SQLException ex) {
			if ("23505".equals(ex.getSQLState())) {
                                msg = "Cannot create the employee: employee already exists.";
				LOGGER.error(new StringFormattedMessage("Cannot create the employee: employee %d already exists.",
						e.getTitle()), ex);
			} else {
                                msg = "Cannot create the employee: unexpected error while accessing the database.";
				LOGGER.error("Cannot create the employee: unexpected error while accessing the database.", ex);
			}
                } catch (MimeTypeParseException ex) {
                    msg = "Mime type parse error.";
		}

		try {
                        res.setContentType("text/html; charset=utf-8");

			// get a stream to write the response
			PrintWriter out = res.getWriter();

			// write the HTML page
			out.printf("<!DOCTYPE html>%n");

			out.printf("<html lang=\"en\">%n");
			out.printf("<head>%n");
			out.printf("<meta charset=\"utf-8\">%n");
			out.printf("<title>Create Movie</title>%n");
			out.printf("</head>%n");

			out.printf("<body>%n");
			out.printf("<h1>Create Movie</h1>%n");
			out.printf("<hr/>%n");

			out.printf("<ul>%n");
			out.printf("<li>%s</li>%n", msg);
			out.printf("</ul>%n");

			out.printf("</body>%n");

			out.printf("</html>%n");

			// flush the output stream buffer
			out.flush();

			// close the output stream
			out.close();
		} catch (Exception ex) {
			LOGGER.error(new StringFormattedMessage("Unable to send response after successfuly creation of employee %d.",
							e.getTitle()), ex);
			throw ex;
		} finally {
		}

	}

	private Movie parseRequest(HttpServletRequest req) throws IOException, MimeTypeParseException, ServletException {

		// request parameters
		String title = null;
                String director = null;
                Date release_date = null;
                String genre = null;
                
                title = req.getParameter("title");
                director = req.getParameter("director");
                genre = req.getParameter("genre");
                release_date = Date.valueOf(req.getParameter("releasedate"));

		// creates a new person from the request parameters
		return new Movie(title, director, release_date, genre);
	}
}