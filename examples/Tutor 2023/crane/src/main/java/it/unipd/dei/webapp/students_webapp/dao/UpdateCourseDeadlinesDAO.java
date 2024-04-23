package it.unipd.dei.webapp.students_webapp.dao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UpdateCourseDeadlinesDAO {

    private static final String STATEMENT_UPDATE_COURSE = "UPDATE assessment.course SET regdeadline=?::daterange,groupdeadline=?::daterange,assessdeadline=?::daterange where id=?;";

    private final Connection con;
    private final Long id;
    private final String regdeadline;
    private final String groupdeadline;
    private final String assessdeadline;


    Logger logger = LogManager.getLogger(this.getClass());

    public UpdateCourseDeadlinesDAO(final Connection con, final Long id, final String regdeadline, final String groupdeadline, final String assessdeadline) {
        this.con = con;
        this.id = id;
        this.regdeadline = regdeadline;
        this.groupdeadline = groupdeadline;
        this.assessdeadline = assessdeadline;

    }
    public int update() throws SQLException {

        PreparedStatement stmnt = null;
        // the results of the search
        try {
            stmnt = con.prepareStatement(STATEMENT_UPDATE_COURSE);
            stmnt.setString(1, regdeadline);
            stmnt.setString(2, groupdeadline);
            stmnt.setString(3, assessdeadline);
            stmnt.setLong(4, id);





            int rs = stmnt.executeUpdate();
            if(rs == 1){
                return 1;
            }else{
                return 0;
            }



        } finally {
            if (stmnt != null) {
                stmnt.close();
            }


            con.close();
        }

    }
}


