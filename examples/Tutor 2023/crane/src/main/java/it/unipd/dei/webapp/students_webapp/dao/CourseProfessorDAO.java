package it.unipd.dei.webapp.students_webapp.dao;

import it.unipd.dei.webapp.students_webapp.resource.Course;
import it.unipd.dei.webapp.students_webapp.resource.Professor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class CourseProfessorDAO {

    private static final String STATEMENT_PROF_COURSE = "SELECT distinct c.id,c.name,c.academicyear FROM assessment.course as c inner join assessment.teach as t on " +
            "c.id = t.courseid where profid=?";

    private final Connection con;
    private final Professor professor;

    public CourseProfessorDAO(final Connection con, final Professor professor) {
        this.con = con;
        this.professor = professor;
    }

    public ArrayList<Course> getAllCourses() throws SQLException,NullPointerException {
        PreparedStatement stmnt = null;
        ResultSet rs = null;
        // the results of the search

        try {
            stmnt = con.prepareStatement(STATEMENT_PROF_COURSE);
            stmnt.setLong(1, professor.getId());

            rs = stmnt.executeQuery();


            ArrayList<Course> courses = new ArrayList<>();
    //            logger.info("ALL STUDENTS {}",rs);

            while(rs.next()){
                String academicYear = rs.getString("academicyear");
                Course c = new Course(rs.getLong(1),rs.getString(2),academicYear);
                courses.add(c);

            }
            return courses;

        } finally {
            if (rs != null) {
                rs.close();
            }

            if (stmnt != null) {
                stmnt.close();
            }

            con.close();
        }

    }


}
