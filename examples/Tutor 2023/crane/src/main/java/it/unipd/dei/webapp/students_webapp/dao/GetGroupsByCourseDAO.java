package it.unipd.dei.webapp.students_webapp.dao;

import it.unipd.dei.webapp.students_webapp.resource.Course;
import it.unipd.dei.webapp.students_webapp.resource.Group;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;


public class GetGroupsByCourseDAO {
    private static final String STATEMENT_GROUPS_COURSE = "SELECT name,description from assessment.group where courseid=?;";


    private final Connection con;
    private final Course course;

    Logger logger = LogManager.getLogger(this.getClass());

    public GetGroupsByCourseDAO(final Connection con, final Course course) {
        this.con = con;
        this.course = course;
    }
    public ArrayList<Group> getGroups() throws SQLException {

        PreparedStatement stmnt = null;
        ResultSet rs = null;
        // the results of the search

        try {
            stmnt = con.prepareStatement(STATEMENT_GROUPS_COURSE);
            stmnt.setLong(1, course.getId());

            rs = stmnt.executeQuery();


            ArrayList<Group> groups_list = new ArrayList<>();

            while(rs.next()){
                Group gr = new Group(course.getId(),rs.getString(1),rs.getString(2));
                groups_list.add(gr);

            }
            return groups_list;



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


