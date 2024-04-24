package it.unipd.dei.webapp.students_webapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CheckCourseMasterDAO {

    private static final String STATEMENT_SEARCH_COURSE = "SELECT * FROM assessment.teach WHERE courseid=? AND masterid=?";

    private final Connection con;
    private final Long courseid;
    private final String masterid;

    public CheckCourseMasterDAO(final Connection con, final long courseid, final String masterid) {
        this.con = con;
        this.courseid = courseid;
        this.masterid = masterid;
    }

    public int check() throws SQLException,NullPointerException {
        PreparedStatement stmnt = null;
        ResultSet rs = null;
        // the results of the search

        try {
            stmnt = con.prepareStatement(STATEMENT_SEARCH_COURSE);
            stmnt.setLong(1, courseid);
            stmnt.setString(2, masterid);

            rs = stmnt.executeQuery();




            while(rs.next()){
                return 1;

            }
            return 0;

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
