package it.unipd.dei.webapp.students_webapp.dao;

import it.unipd.dei.webapp.students_webapp.resource.Course;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class CourseDAO {

    private static final String STATEMENT_ALL_COURSE = "SELECT id,name,academicyear FROM assessment.course";

    private final Connection con;

    public CourseDAO(final Connection con) {
        this.con = con;
    }

    public ArrayList<Course> getAllCourses() throws SQLException,NullPointerException {

        Statement stmnt = null;
        ResultSet rs = null;
        // the results of the search
        ArrayList<Course> courses = new ArrayList<>();

        try {
            stmnt = con.createStatement();
            rs = stmnt.executeQuery(STATEMENT_ALL_COURSE);


            while(rs.next()){
                String academicYear = rs.getString("academicyear");


                courses.add(new Course(rs.getLong(1),rs.getString(2),academicYear));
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
