package it.unipd.dei.webapp.students_webapp.dao;

import it.unipd.dei.webapp.students_webapp.resource.Course;
import it.unipd.dei.webapp.students_webapp.resource.Student;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONObject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;


public class CountStudentsPerDegreeDAO {
    private static final String STATEMENT_STUDENTS_COURSE = "SELECT COUNT(m.name) as count,m.name as mname from assessment.student AS s INNER JOIN assessment.masterdegree as m " +
            "on s.masterid = m.id " +
            "where s.courseid = ? GROUP BY (mname) order by mname;";


    private final Connection con;
    private final Course course;

    public CountStudentsPerDegreeDAO(final Connection con, final Course course) {
        this.con = con;
        this.course = course;
    }
    public JSONObject getStudentsCount() throws SQLException {

        PreparedStatement stmnt = null;
        ResultSet rs = null;
        // the results of the search

        try {
            stmnt = con.prepareStatement(STATEMENT_STUDENTS_COURSE);
            stmnt.setLong(1, course.getId());

            rs = stmnt.executeQuery();


            JSONObject json_obj = new JSONObject();
//            logger.info("ALL STUDENTS {}",rs);

            while(rs.next()){
                String name = rs.getString("mname");
                int count = rs.getInt("count");
                json_obj.put(name,count);

            }

            return json_obj;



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


