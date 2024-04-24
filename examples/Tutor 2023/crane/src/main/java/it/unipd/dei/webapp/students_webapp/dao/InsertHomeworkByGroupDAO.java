package it.unipd.dei.webapp.students_webapp.dao;

import it.unipd.dei.webapp.students_webapp.resource.Course;
import it.unipd.dei.webapp.students_webapp.resource.Professor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertHomeworkByGroupDAO {

    private static final String STATEMENT_INSERT_HW = "INSERT INTO assessment.homework (profid,groupname,courseid,published,hwtype,comment,score,eval_timestamp) VALUES (?,?,?,?,?,?,?,now());";


    private final Connection con;
    private final Course course;
    private final String groupname;
    private final String hw_type;
    private final String comment;
    private final Professor professor;
    private final float score;

    Logger logger = LogManager.getLogger(this.getClass());

    public InsertHomeworkByGroupDAO(final Connection con, final Professor professor, final String hw_type, final float score, final String comment, final String groupname, final Course course) {
        this.con = con;
        this.course = course;
        this.groupname = groupname;
        this.hw_type = hw_type;
        this.score = score;
        this.comment = comment;
        this.professor = professor;

    }
    public int insertHomework() throws SQLException {

        PreparedStatement stmnt = null;
        // the results of the search
        java.sql.Date sqlDate = new java.sql.Date(System.currentTimeMillis());
        try {
            stmnt = con.prepareStatement(STATEMENT_INSERT_HW);
            stmnt.setLong(1, professor.getId());
            stmnt.setString(2, groupname);
            stmnt.setLong(3, course.getId());
            stmnt.setBoolean(4, false);
            stmnt.setString(5, hw_type);
            stmnt.setString(6, comment);
            stmnt.setFloat(7, score);
//            stmnt.setDate(8, sqlDate);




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


