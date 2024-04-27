package webapp.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 *
 * @author Kejsi Bimaj
 */

@WebServlet("/admin")
public class CreateAdminServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String formType = request.getParameter("form");
        if ("movie".equals(formType)) {
            request.getRequestDispatcher("/create-movie-form.jsp").forward(request, response);
        } else if ("person".equals(formType)) {
            request.getRequestDispatcher("/create-person-form.jsp").forward(request, response);
        } else {
            response.getWriter().println("Invalid form type.");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}