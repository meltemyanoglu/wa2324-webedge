package it.unipd.dei.webapp.students_webapp.dao;

import it.unipd.dei.webapp.students_webapp.resource.Homework;
import it.unipd.dei.webapp.students_webapp.resource.Professor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UpdateHomeworkByGroupDAO {
    private static final String STATEMENT_UPDATE_HW = "UPDATE assessment.homework SET hwtype=?, score=?,comment=?,profid=?,published = false,eval_timestamp=now() where id=?";


    private final Connection con;
    private final String hwtype;
    private final Homework hw;
    private final String comment;
    private final Professor professor;
    private final float score;

    Logger logger = LogManager.getLogger(this.getClass());

    public UpdateHomeworkByGroupDAO(final Connection con, final Professor professor,String hwtype, final float score, final String comment, final Homework hw) {
        this.con = con;
        this.hw = hw;
        this.score = score;
        this.comment = comment;
        this.professor = professor;
        this.hwtype = hwtype;

    }
    public int updateHomework() throws SQLException {

        PreparedStatement stmnt = null;
        // the results of the search

        try {
            stmnt = con.prepareStatement(STATEMENT_UPDATE_HW);
            stmnt.setLong(4, professor.getId());
            stmnt.setLong(5, hw.getId());
            stmnt.setString(3, comment);
            stmnt.setString(1, hwtype);
            stmnt.setFloat(2, score);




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


