package it.unipd.dei.webapp.students_webapp.dao;

import it.unipd.dei.webapp.students_webapp.resource.Student;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UpdateStudentDAO {
    private static final String INSERT_EVAL = "UPDATE assessment.student SET calibrated_score=?,homeworks_score=?,exam_score=?,final_score=?,notes=? where id = ?";

//    private static final String STATEMENT_LOGIN = "SELECT id,email,password,courseid,masterid,name,surname,badge FROM assessment.student WHERE email=? AND password=md5(?) AND courseid=? AND masterid=?;";

    private final Connection con;
    private final Student student;
    private final String notes;
    private final float final_score;
    private final float homeworks_score;
    private final float exam_score;
    private final float calibrated_score;

    Logger logger = LogManager.getLogger(this.getClass());

    public UpdateStudentDAO(final Connection con, final Student student, final String notes, final float final_score,final float calibrated_score,final float homeworks_score, final float exam_score) {
        this.con = con;
        this.notes = notes;
        this.final_score = final_score;
        this.exam_score = exam_score;
        this.homeworks_score = homeworks_score;
        this.calibrated_score = calibrated_score;
        this.student = student;

    }
    public int update() throws SQLException {

        PreparedStatement stmnt = null;
        // the results of the search

        try {
            stmnt = con.prepareStatement(INSERT_EVAL);
            stmnt.setFloat(1, calibrated_score);
            stmnt.setFloat(2, homeworks_score);
            stmnt.setFloat(3, exam_score);
            stmnt.setFloat(4, final_score);
            stmnt.setString(5, notes);
            stmnt.setLong(6, student.getId());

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
