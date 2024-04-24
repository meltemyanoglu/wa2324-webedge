package it.unipd.dei.webapp.students_webapp.dao;

import it.unipd.dei.webapp.students_webapp.resource.Course;
import it.unipd.dei.webapp.students_webapp.resource.Student;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;


public class GetTotalCountStudentsByCourseDAO {
    private static final String STATEMENT_STUDENTS_COURSE = "SELECT COUNT(id),courseid FROM assessment.student where courseid=? group by courseid";


    private final Connection con;
    private final Course course;
    Logger logger = LogManager.getLogger(this.getClass());

    public GetTotalCountStudentsByCourseDAO(final Connection con, final Course course) {
        this.con = con;
        this.course = course;
    }
    public int getStudentsCount() throws SQLException {

        PreparedStatement stmnt = null;
        ResultSet rs = null;
        // the results of the search

        try {
            stmnt = con.prepareStatement(STATEMENT_STUDENTS_COURSE);
            stmnt.setLong(1, course.getId());

            rs = stmnt.executeQuery();

            if(rs.next()){
                int total = rs.getInt(1);
                return total;

            }
            return 0;
//            logger.info("ALL STUDENTS {}",rs);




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


