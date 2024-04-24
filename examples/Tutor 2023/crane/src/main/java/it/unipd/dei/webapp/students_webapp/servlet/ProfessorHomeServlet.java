package it.unipd.dei.webapp.students_webapp.servlet;

import it.unipd.dei.webapp.students_webapp.dao.CountStudentsPerDegreeDAO;
import it.unipd.dei.webapp.students_webapp.resource.Course;
import it.unipd.dei.webapp.students_webapp.resource.Professor;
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

@WebServlet(name = "ProfessorHomeServlet", value = "/prof-home/*")
public class ProfessorHomeServlet extends AbstractDatabaseServlet {



    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        Professor professor = (Professor) session.getAttribute("professor");

        String op = request.getRequestURI();

        op = op.substring(op.lastIndexOf("prof-home") + 10);
        String[] tokens = op.split("/");

        switch (tokens[0]){
            case "deadlines":
                // delegated to render the jsp with deadlines set
                request.getRequestDispatcher("/jsp/professor/deadlines.jsp").forward(request,response);

            default:
//                try{
                    String courseid = tokens[1];
                    ArrayList<Course> courses = (ArrayList<Course>) session.getAttribute("courses");
                    for (int i = 0; i < courses.size(); i++) {
                        Course c = courses.get(i);
                        // cast to string, the courseid is long while the tokens[1] is a string
                        if(Objects.equals(c.getId().toString(), courseid.toString())){
                            session.setAttribute("course",c);

                        }
                    }

                    request.getRequestDispatcher("/jsp/professor/home.jsp").forward(request, response);


                    break;
        }





    }



}
