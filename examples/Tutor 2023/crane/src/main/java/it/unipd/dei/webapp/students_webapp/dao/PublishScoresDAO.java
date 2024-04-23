package it.unipd.dei.webapp.students_webapp.dao;

import it.unipd.dei.webapp.students_webapp.resource.Course;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PublishScoresDAO {
    private static final String STATEMENT_PUBLISH_HW = "UPDATE assessment.homework SET published='true' where groupname=? and courseid=? and hwtype=? and comment=? and score =?";


    private final Connection con;
    private final Course course;
    private final String groupname;
    private final String hw_type;
    private final String comment;
    private final float score;


    Logger logger = LogManager.getLogger(this.getClass());

    public PublishScoresDAO(final Connection con, final String hw_type, final String groupname, final Course course, final String comment, final float score) {
        this.con = con;
        this.course = course;
        this.groupname = groupname;
        this.hw_type = hw_type;
        this.comment = comment;
        this.score = score;
    }

    public int publishScores() throws SQLException {

        PreparedStatement stmnt = null;
        // the results of the search

        try {
            stmnt = con.prepareStatement(STATEMENT_PUBLISH_HW);
            stmnt.setString(1, groupname);
            stmnt.setLong(2, course.getId());
            stmnt.setString(3, hw_type);
            stmnt.setString(4, comment);
            stmnt.setFloat(5, score);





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


