package it.unipd.dei.webapp.LoginRegister.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class CheckCourseMasterDAO extends AbstractDAO<Boolean> {

    private static final String STATEMENT_SEARCH_COURSE = "SELECT * FROM assessment.teach WHERE courseid=? AND masterid=?";

    private final Long courseid;
    private final String masterid;

    public CheckCourseMasterDAO(final Connection con, final long courseid, final String masterid) {
        super(con);
        this.courseid = courseid;
        this.masterid = masterid;
    }

    @Override
    protected void doAccess() throws Exception {
        PreparedStatement stmnt = null;
        ResultSet rs = null;
        boolean course_and_master = false;
        // the results of the search

        try {
            stmnt = con.prepareStatement(STATEMENT_SEARCH_COURSE);
            stmnt.setLong(1, courseid);
            stmnt.setString(2, masterid);

            rs = stmnt.executeQuery();




            while(rs.next()){
                course_and_master = true;
                LOGGER.info("Course {} in master degree {}.", courseid,masterid);

            }


        } finally {
            if (rs != null) {
                rs.close();
            }

            if (stmnt != null) {
                stmnt.close();
            }

        }
        this.outputParam = course_and_master;
    }




}
