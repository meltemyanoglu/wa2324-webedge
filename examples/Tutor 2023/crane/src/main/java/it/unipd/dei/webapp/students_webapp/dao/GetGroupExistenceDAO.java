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


public class GetGroupExistenceDAO {
    private static final String STATEMENT_GROUPS_COURSE = "SELECT name,description from assessment.group where courseid=? and name = ?;";


    private final Connection con;
    private final long course;
    private final String name;

    Logger logger = LogManager.getLogger(this.getClass());

    public GetGroupExistenceDAO(final Connection con, final long course, final String name) {
        this.con = con;
        this.course = course;
        this.name = name;
    }
    public boolean getGroup() throws SQLException {

        PreparedStatement stmnt = null;
        ResultSet rs = null;
        // the results of the search

        try {
            stmnt = con.prepareStatement(STATEMENT_GROUPS_COURSE);
            stmnt.setLong(1, course);
            stmnt.setString(2, name);

            rs = stmnt.executeQuery();




            if(rs.next()){
                return true;
            }
            return false;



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


