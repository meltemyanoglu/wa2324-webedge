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
import webapp.resource.Person;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.awt.datatransfer.MimeTypeParseException;
import org.apache.logging.log4j.message.StringFormattedMessage;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;
import java.sql.SQLException;
import webapp.DAO.CreatePersonDAO;

/**
 *
 * @author Vladislav Tikhonov
 */
@WebServlet("/create-person")
public class CreatePersonServlet extends AbstractDatabaseServlet  {

    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		Person e = null;
                String msg = null;
		try {
			e = parseRequest(req);

			// creates a new object for accessing the database and stores the person
			new CreatePersonDAO(getConnection(), e).access();
                        msg = "Person was successfully created in the database.";
			LOGGER.info("Person %s %s was successfully created in the database.", e.getName(), e.getSurname());

		} catch (NumberFormatException ex) {
                        msg = "Cannot create the person. Invalid input parameters."; 
			LOGGER.error(
					"Cannot create the person. Invalid input parameters.",
					ex);
		} catch (SQLException ex) {
			if ("23505".equals(ex.getSQLState())) {
                                msg = "Cannot create the person: person already exists.";
				LOGGER.error(new StringFormattedMessage("Cannot create the person: person %d already exists.",
						e.getName()), ex);
			} else {
				LOGGER.error("Cannot create the person: unexpected error while accessing the database.", ex);
			}
                } catch (MimeTypeParseException ex) {
                    msg = "Mime type parse error.";
		} catch (Exception ex){
                    msg = ex.getMessage();
                }
                

		try {
                        res.setContentType("text/html; charset=utf-8");

			// get a stream to write the response
			PrintWriter out = res.getWriter();
                        
                        String path = req.getContextPath() + "/css/style3.css";

			// write the HTML page
			out.printf("<!DOCTYPE html>%n");

			out.printf("<html lang=\"en\">%n");
			out.printf("<head>%n");
			out.printf("<title>Create Person</title>%n");
                        out.printf("<link rel=\"stylesheet\" type='text/css' href=" + path + ">");
			out.printf("</head>%n");

			out.printf("<body>%n");
			out.printf("<h1>Create Person</h1>%n");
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
			LOGGER.error(new StringFormattedMessage("Unable to send response after successfuly creation of person %d.",
							e.getName()), ex);
			throw ex;
		} finally {
		}

	}

	private Person parseRequest(HttpServletRequest req) throws IOException, MimeTypeParseException, ServletException {

		// request parameters
		String name = null;
                String surname = null;
                String shortBio = null;
                String role = null;
                String birthplace = null;
                Date birthdate = null;
		String photolink = null;
                
                name = req.getParameter("name");
                surname = req.getParameter("surname");
                shortBio = req.getParameter("shortBio");
                role = req.getParameter("role");
                birthplace = req.getParameter("birthplace");
                birthdate = Date.valueOf(req.getParameter("birthdate"));
                photolink = req.getParameter("photolink");

		// creates a new person from the request parameters
		return new Person(name, surname, shortBio, birthplace, birthdate, photolink, role);
	}
}
