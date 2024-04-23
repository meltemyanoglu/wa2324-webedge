package it.unipd.dei.webapp.LoginRegister.dao;

import it.unipd.dei.webapp.LoginRegister.resource.Course;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class CourseDAO extends AbstractDAO<ArrayList<Course>> {

    private static final String STATEMENT_ALL_COURSE = "SELECT id,name,academicyear FROM assessment.course";


    public CourseDAO(final Connection con) {
        super(con);
    }

    @Override
    protected final void doAccess() throws SQLException {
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
            LOGGER.info("Courses above {} successfully listed.", courses);

        } finally {
            if (rs != null) {
                rs.close();
            }

            if (stmnt != null) {
                stmnt.close();
            }

            con.close();
        }
        this.outputParam = courses;

    }


}
