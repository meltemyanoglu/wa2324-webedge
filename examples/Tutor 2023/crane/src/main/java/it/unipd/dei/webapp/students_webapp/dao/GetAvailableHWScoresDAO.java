package it.unipd.dei.webapp.students_webapp.dao;

import it.unipd.dei.webapp.students_webapp.resource.Group;
import it.unipd.dei.webapp.students_webapp.resource.Homework;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class GetAvailableHWScoresDAO {

    private static final String STATEMENT_HOMEWORK_RESULTS = "SELECT id,profid,groupname,courseid,published,hwtype,comment,score,eval_timestamp FROM assessment.homework where published is true and courseid = ? and groupname = ?;";

//    private static final String STATEMENT_LOGIN = "SELECT id,email,password,courseid,masterid,name,surname,badge FROM assessment.student WHERE email=? AND password=md5(?) AND courseid=? AND masterid=?;";

    private final Connection con;
    private final Group group;
    Logger logger = LogManager.getLogger(this.getClass());

    public GetAvailableHWScoresDAO(final Connection con, final Group group) {
        this.con = con;
        this.group = group;
    }
    public ArrayList<Homework> getHWScores() throws SQLException {

        PreparedStatement stmnt = null;
        ResultSet rs = null;
        // the results of the search

        try {
            stmnt = con.prepareStatement(STATEMENT_HOMEWORK_RESULTS);
            stmnt.setLong(1, group.getCourseID());
            stmnt.setString(2, group.getName());

            rs = stmnt.executeQuery();
//            logger.info("result {}",student.getCourseID());
//            logger.info("result {}",student.getMasterID());
//            logger.info("result {}",student.getEmail());

            ArrayList<Homework> homeworks = new ArrayList<>();
            while(rs.next()){
//                logger.info("result before login {}",rs);

                Homework homework = new Homework(rs.getLong(1),rs.getLong(2),rs.getString(3),rs.getLong(4),rs.getBoolean(5),rs.getString(6),rs.getString(7),rs.getFloat(8),rs.getDate(9));
                homeworks.add(homework);

            }
            return homeworks;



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
