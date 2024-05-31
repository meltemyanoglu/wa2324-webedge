package webapp.servlet;

import webapp.DAO.GetPersonByIdDAO;
import webapp.DAO.DeletePersonDAO;
import webapp.resource.Person;
import webapp.resource.Message;
import webapp.utils.ErrorCode;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.apache.logging.log4j.message.StringFormattedMessage;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.SQLException;
import java.util.List;
import java.util.*;

import org.json.JSONObject;
import static webapp.servlet.AbstractDatabaseServlet.LOGGER;

@WebServlet(name = "deletepersonservlet", urlPatterns = "/delete-person")
public class DeletePersonServlet extends AbstractDatabaseServlet {
	
	public void doPost (HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		ErrorCode ec = null;
		Message m = null;
		
		try {
                Integer id = Integer.parseInt(req.getParameter("id"));
            
			if (id == null || id < 1) {
                //the id is null
                //TODO: add errors
                m = new Message(true, "missing id");
            }
            else {
                Person p = new GetPersonByIdDAO(getConnection(), id).access().getOutputParam();
                Person delPerson = new DeletePersonDAO(getConnection(), p).access().getOutputParam();
                
                if (delPerson != null) {
                    res.setStatus(HttpServletResponse.SC_OK);
                    res.setContentType("application/json");
                    m = new Message(false, "Person with id = " + id + "was succesfully deleted");
                    res.getWriter().write(new JSONObject().put("success", "person removed").toString());
                } else {
                	//TODO: add error
                	m = new Message(true, "Person not found");
                }
            }
			
        } catch (IOException | SQLException e){
        	ec = ErrorCode.INTERNAL_ERROR;
        	m = new Message ("Cannot find the person: unexpected error while accessing the database. " + "E200: " + e.getMessage());
			LOGGER.error("Cannot find the person: unexpected error while accessing the database.", e);
	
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
			out.printf("<title>Delete Person</title>%n");
                        out.printf("<link rel=\"stylesheet\" type='text/css' href=" + path + ">");
			out.printf("</head>%n");

			out.printf("<body>%n");
			out.printf("<h1>Delete Person</h1>%n");
			out.printf("<hr/>%n");

			out.printf("<ul>%n");
			out.printf("<li>%s</li>%n", m.getMessage());
			out.printf("</ul>%n");

			out.printf("</body>%n");

			out.printf("</html>%n");

			// flush the output stream buffer
			out.flush();

			// close the output stream
			out.close();
		} catch (IOException ex) {
			//LOGGER.error(new StringFormattedMessage("Unable to send response when finding user %d.", ), ex);
			throw ex;
		} finally {
			
		}	
	}

}

