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

public class GetUnpublishedHomeworksDAO {
    private static final String STATEMENT_HOMEWORKS_UNPUBLISHED = "SELECT id,profid,groupname,courseid,published,hwtype,comment,score,eval_timestamp from assessment.homework where courseid=? and published is false;";
    private static final String STATEMENT_HOMEWORKS_UNPUBLISHED_BY_GROUP = "SELECT id,profid,groupname,courseid,published,hwtype,comment,score,eval_timestamp from assessment.homework where courseid=? and  groupname = ? and published is false;";

    private final Connection con;
    private final Course course;
    private final String groupname;

    Logger logger = LogManager.getLogger(this.getClass());

    public GetUnpublishedHomeworksDAO(final Connection con, final Course course) {
        this.con = con;
        this.course = course;
        this.groupname = null;

    }

    public GetUnpublishedHomeworksDAO(final Connection con, final Course course,final String groupname) {
        this.con = con;
        this.course = course;
        this.groupname = groupname;

    }
    public ArrayList<Homework> getHomeworks() throws SQLException {

        PreparedStatement stmnt = null;
        ResultSet rs = null;
        // the results of the search

        try {
            if(groupname != null){
                stmnt = con.prepareStatement(STATEMENT_HOMEWORKS_UNPUBLISHED_BY_GROUP);
                stmnt.setLong(1, course.getId());
                stmnt.setString(2, groupname);
            }else{
                stmnt = con.prepareStatement(STATEMENT_HOMEWORKS_UNPUBLISHED);
                stmnt.setLong(1, course.getId());
            }



            rs = stmnt.executeQuery();

            ArrayList<Homework> hw_list = new ArrayList<>();

            while(rs.next()){
                Homework hw = new Homework(rs.getLong(1),rs.getLong(2),rs.getString(3),rs.getLong(4),rs.getBoolean(5),
                        rs.getString(6),rs.getString(7),rs.getInt(8),rs.getDate(9));
                hw_list.add(hw);

            }
            logger.info("lista {}",hw_list);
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


