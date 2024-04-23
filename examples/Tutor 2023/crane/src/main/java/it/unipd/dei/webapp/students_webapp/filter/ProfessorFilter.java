package it.unipd.dei.webapp.students_webapp.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;


public class ProfessorFilter extends AbstractFilter {

    final static Logger logger = LogManager.getLogger(ProfessorFilter.class);

    @Override
    public void doFilter(HttpServletRequest req, HttpServletResponse res, FilterChain chain) throws IOException, ServletException {

        HttpSession session = req.getSession(false);
        String loginURI = req.getContextPath() + "/jsp/startpage.jsp";
        String unauthorizedURI = req.getContextPath() + "/jsp/unauthorized.jsp";

        boolean loggedIn = session != null && session.getAttribute("professor") != null && session.getAttribute("role") == "professor";

        if (loggedIn) {
            res.setHeader("Cache-Control", "no-cache, no-store, must-revalidate"); // HTTP 1.1.
            res.setHeader("Pragma", "no-cache"); // HTTP 1.0.
            chain.doFilter(req, res); // User is logged in, just continue request.
        } else {
            res.sendRedirect(unauthorizedURI); // Not logged in, show login page.
        }

    }

}
