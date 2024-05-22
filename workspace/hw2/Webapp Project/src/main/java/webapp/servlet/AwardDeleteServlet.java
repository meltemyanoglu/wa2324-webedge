package main.java.webapp.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import webapp.util.DatabaseConnection;

@WebServlet(name = "DeleteAwardServlet", urlPatterns ="/award-delete")
public class DeleteAwardServlet extends HttpServlet {
    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String pathInfo = req.getPathInfo();
        int awardId = Integer.parseInt(pathInfo.substring(1));
        boolean success = false;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement("DELETE FROM awards WHERE awardId = ?")) {
            statement.setInt(1, awardId);
            int rowsAffected = statement.executeUpdate();
            success = rowsAffected > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }

        res.setContentType("application/json");
        PrintWriter out = res.getWriter();
        out.print("{\"success\":" + success + "}");
        out.flush();
    }
}
