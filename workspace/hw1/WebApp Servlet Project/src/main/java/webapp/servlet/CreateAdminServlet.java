package webapp.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


import webapp.resource.Movie;
import webapp.resource.Person;
import webapp.resource.Role;


/**
 *
 * @author Kejsi Bimaj
 */

@WebServlet(name = "createadminservlet", urlPatterns = "/createadmin")
public class CreateAdminServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String action = request.getParameter("action");

        if (action != null) {
            switch (action) {
                case "addMovie":
                    addMovie(request, response);
                    break;
                case "addPerson":
                    addPerson(request, response);
                    break;
                default:
                    response.getWriter().println("Invalid action");
            }
        } else {
            // If no action parameter is provided, generate the HTML form
            sendResponse(response);
        }
    }

    private void addMovie(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String title = request.getParameter("title");
        String director = request.getParameter("director");
        Date releaseDate = Date.valueOf(request.getParameter("releaseDate"));
        String genre = request.getParameter("genre");

        // Create a new Movie object
        Movie movie = new Movie(title, director, releaseDate, genre);

        // Save to database or perform other actions
        // For now, just print the details
        response.getWriter().println("Movie added: " + movie.getTitle());
    }

    private void addPerson(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String name = request.getParameter("name");
        String surname = request.getParameter("surname");
        String gender = request.getParameter("gender");
        Role role = Role.valueOf(request.getParameter("role"));
        String birthplace = request.getParameter("birthplace");
        Date birthdate = Date.valueOf(request.getParameter("birthdate"));
        int movieId = Integer.parseInt(request.getParameter("movieId")); // Get the movie ID

        // Create a new Person object
        Person person = new Person(name, surname, gender, role, birthplace, birthdate, null, null);

        // Associate the person with the movie (assuming you have a method to do this)
        // For example:
        // movieDao.addPersonToMovie(person, movieId);

        // Save to database or perform other actions
        // For now, just print the details
        response.getWriter().println("Person added to Movie ID " + movieId + ": " + person.getName() + " " + person.getSurname());
    }

    private void sendResponse(HttpServletResponse response) throws IOException {
        // Generate HTML form dynamically
        response.setContentType("text/html; charset=utf-8");
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Create Admin</title>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h2>Add Movie</h2>");
        out.println("<form action=\"createadmin\" method=\"post\">");
        out.println("<input type=\"hidden\" name=\"action\" value=\"addMovie\">");
        out.println("Title: <input type=\"text\" name=\"title\"><br><br>");
        out.println("Director: <input type=\"text\" name=\"director\"><br><br>");
        out.println("Release Date: <input type=\"date\" name=\"releaseDate\"><br><br>");
        out.println("Genre: <input type=\"text\" name=\"genre\"><br><br>");
        out.println("<input type=\"submit\" value=\"Add Movie\">");
        out.println("</form>");

        out.println("<h2>Add Person to Movie</h2>");
        out.println("<form action=\"createadmin\" method=\"post\">");
        out.println("<input type=\"hidden\" name=\"action\" value=\"addPerson\">");
        out.println("Name: <input type=\"text\" name=\"name\"><br><br>");
        out.println("Surname: <input type=\"text\" name=\"surname\"><br><br>");
        out.println("Gender: <input type=\"text\" name=\"gender\"><br><br>");
        out.println("Role: <input type=\"text\" name=\"role\"><br><br>");
        out.println("Birthplace: <input type=\"text\" name=\"birthplace\"><br><br>");
        out.println("Birthdate: <input type=\"date\" name=\"birthdate\"><br><br>");
        out.println("Movie ID: <input type=\"text\" name=\"movieId\"><br><br>"); // Input for movie ID
        // Add input fields for photo upload if needed
        out.println("<input type=\"submit\" value=\"Add Person to Movie\">");
        out.println("</form>");

        out.println("</body>");
        out.println("</html>");
    }
}