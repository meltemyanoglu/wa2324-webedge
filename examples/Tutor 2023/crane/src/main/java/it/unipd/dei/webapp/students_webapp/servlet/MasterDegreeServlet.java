package it.unipd.dei.webapp.students_webapp.servlet;

import it.unipd.dei.webapp.students_webapp.dao.CountStudentsPerDegreeDAO;
import it.unipd.dei.webapp.students_webapp.dao.MasterDegreeDAO;
import it.unipd.dei.webapp.students_webapp.resource.Course;
import it.unipd.dei.webapp.students_webapp.resource.MasterDegree;
import it.unipd.dei.webapp.students_webapp.utils.ErrorCode;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.json.JSONObject;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Objects;

@WebServlet(name = "MasterDegreeServlet", value = "/masterdegree/*")
public class MasterDegreeServlet extends AbstractDatabaseServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String op = request.getRequestURI();
        String[] tokens = op.split("/");
        HttpSession session = request.getSession();

        switch (tokens[3]) {
            case "list":
                // list all the masterdegrees available. a json is returned
                listOperations(request, response);
                break;

            case "studentscount":
                // list all the masterdegrees available. a json is returned
                try{
                    Course course = (Course) session.getAttribute("course");
                    JSONObject resJSON = new CountStudentsPerDegreeDAO(getDataSource().getConnection(), course).getStudentsCount();
                    logger.info("json resp {}",resJSON);
                    response.setStatus(HttpServletResponse.SC_OK);
                    response.setContentType("application/json");
                    response.getWriter().write((new JSONObject()).put("data", resJSON).toString());

                }
                catch (SQLException e){
                    writeError(response, ErrorCode.INTERNAL_ERROR);
                    logger.error("stacktrace:", e);
                }
                break;

        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    }

    public void listOperations(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        ArrayList<MasterDegree> mg;

        try {
            mg = new MasterDegreeDAO(getDataSource().getConnection()).getAllMasterDegrees();
        } catch (SQLException e) {
            logger.error("stacktrace:", e);
            writeError(response, ErrorCode.INTERNAL_ERROR);
            return;
        }
        JSONObject resJSON = new JSONObject();
        resJSON.put("mg-names-list", mg);
        response.setStatus(HttpServletResponse.SC_OK);
        response.setContentType("application/json");
        response.getWriter().write((new JSONObject()).put("data", resJSON).toString());
    }
}
