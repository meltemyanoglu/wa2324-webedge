package it.unipd.dei.webapp.students_webapp.dao;

import it.unipd.dei.webapp.students_webapp.resource.Course;
import it.unipd.dei.webapp.students_webapp.resource.Homework;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class GetHomeworksByGroupDAO {
    private static final String STATEMENT_HOMEWORKS_GROUP = "SELECT id,profid,groupname,courseid,published,hwtype,comment,score,eval_timestamp from assessment.homework where courseid=? and groupname=? and published is false;";


    private final Connection con;
    private final Course course;
    private final String groupname;
//    private final String hw_type;
//    private final int score;
//    private final String comment;

    Logger logger = LogManager.getLogger(this.getClass());

    public GetHomeworksByGroupDAO(final Connection con, final Course course, final String groupname) {
        this.con = con;
        this.course = course;
        this.groupname = groupname;
//        this.hw_type = hw_type;
//        this.score = score;
//        this.comment = comment;
    }
    public ArrayList<Homework> getHomeworks() throws SQLException {

        PreparedStatement stmnt = null;
        ResultSet rs = null;
        // the results of the search

        try {
            stmnt = con.prepareStatement(STATEMENT_HOMEWORKS_GROUP);
            stmnt.setLong(1, course.getId());
            stmnt.setString(2, groupname);
//            stmnt.setString(3, hw_type);
//            stmnt.setInt(4, score);
//            stmnt.setString(5, comment);

            rs = stmnt.executeQuery();

            ArrayList<Homework> hw_list = new ArrayList<>();

            while(rs.next()){
                Homework hw = new Homework(rs.getLong(1),rs.getLong(2),rs.getString(3),rs.getLong(4),rs.getBoolean(5),
                        rs.getString(6),rs.getString(7),rs.getFloat(8),rs.getDate(9));
                hw_list.add(hw);

            }
            return hw_list;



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


