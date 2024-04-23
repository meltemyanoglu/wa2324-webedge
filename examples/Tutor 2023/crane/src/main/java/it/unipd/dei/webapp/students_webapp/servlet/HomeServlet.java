package it.unipd.dei.webapp.students_webapp.servlet;

import it.unipd.dei.webapp.students_webapp.dao.*;
import it.unipd.dei.webapp.students_webapp.resource.Group;
import it.unipd.dei.webapp.students_webapp.resource.Homework;
import it.unipd.dei.webapp.students_webapp.resource.Student;
import it.unipd.dei.webapp.students_webapp.resource.StudentEvaluation;
import it.unipd.dei.webapp.students_webapp.utils.ErrorCode;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

@WebServlet(name = "HomeServlet", value = "/home")
public class HomeServlet extends AbstractDatabaseServlet {

//    @Override
//    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//
//        logger.info("entered");
//
//        HttpSession session = request.getSession();
//        Student student = (Student) session.getAttribute("student");
//        Group group = (Group) session.getAttribute("group");
//        String coursename = (String) session.getAttribute("coursename");
//        ArrayList<Student> members = (ArrayList<Student>) session.getAttribute("members");
//
//        request.setAttribute("group",group);
//        request.setAttribute("members",members);
//        request.setAttribute("student",student);
//        request.setAttribute("coursename",coursename);
//        session.setAttribute("group", group);
//
//        request.getRequestDispatcher("/jsp/student/home.jsp").forward(request, response);




//    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        Student student = (Student) session.getAttribute("student");
        // in this servlet we collect all the information about a student and the correlated group.
        try{
            boolean[] expired = new boolean[3];
            ArrayList<Student> members = new ArrayList<>();
            ArrayList<Homework> homeworks = new ArrayList<>();
            ArrayList<StudentEvaluation> evals = new ArrayList<>();
            Group group = new GroupInfoDAO(getDataSource().getConnection(),student).getInfo();
            ArrayList<ArrayList<LocalDate>> deadelines = new ArrayList<>();
            ArrayList<LocalDate> days_left = new ArrayList<>();

            deadelines = new GetDeadlinesDAO(getDataSource().getConnection(),student.getCourseID()).getDeadlines();
            LocalDate now = LocalDate.now();
            ArrayList<LocalDate> regdeadline = deadelines.get(0);
            ArrayList<LocalDate> groupdeadline = deadelines.get(1);
            ArrayList<LocalDate> assessdeadline = deadelines.get(2);

            days_left.add(regdeadline.get(1).minusDays(1));
            days_left.add(groupdeadline.get(1).minusDays(1));
            days_left.add(assessdeadline.get(1).minusDays(1));
            // expired is a list of booleans where each boolean determines whether the deadline has expired
            expired[0] = !((now.isAfter(regdeadline.get(0)) | now.isEqual(regdeadline.get(0))) & (now.isBefore(regdeadline.get(1)) ));
            expired[1] = !((now.isAfter(groupdeadline.get(0)) | now.isEqual(groupdeadline.get(0))) & (now.isBefore(groupdeadline.get(1)) ));
            expired[2] = !((now.isAfter(assessdeadline.get(0)) | now.isEqual(assessdeadline.get(0))) & (now.isBefore(assessdeadline.get(1))));
            session.setAttribute("deadlines",expired);
            if(group != null){
                session.setAttribute("group",group);
                // the members of the group
                members = new GroupMembersDAO(getDataSource().getConnection(),group).getMembers();
                // the homeworks evaluated by the professor
                homeworks = new GetAvailableHWScoresDAO(getDataSource().getConnection(),group).getHWScores();
                session.setAttribute("homeworks",homeworks);
                // the evaluations the student gave to his/her teammates
                evals = new GetStudentEvaluationsDAO(getDataSource().getConnection(),student).getEvals();

                // the three deadlines decided by the professor

                session.setAttribute("members",members);

            }

            request.setAttribute("evaluations",evals);
            request.setAttribute("deadlines",expired);
            request.setAttribute("daysUntilDeadline",days_left);

            request.getRequestDispatcher("/jsp/student/home.jsp").forward(request, response);
        }
        catch (SQLException e){
            writeError(response, ErrorCode.INTERNAL_ERROR);
            logger.error("stacktrace:", e);
        }



    }



}
