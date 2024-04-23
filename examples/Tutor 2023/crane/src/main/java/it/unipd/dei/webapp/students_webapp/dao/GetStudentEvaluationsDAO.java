package it.unipd.dei.webapp.students_webapp.dao;

import it.unipd.dei.webapp.students_webapp.resource.Student;
import it.unipd.dei.webapp.students_webapp.resource.StudentEvaluation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class GetStudentEvaluationsDAO {
    private static final String STATEMENT_GET_EVALS = "SELECT srcid,tgtid,score,comment from assessment.evaluate where srcid = ?;";
//    private static final String STATEMENT_LOGIN = "SELECT id,email,password,courseid,masterid,name,surname,badge FROM assessment.student WHERE email=? AND password=md5(?) AND courseid=? AND masterid=?;";

    private final Connection con;
    private final Student student;
    Logger logger = LogManager.getLogger(this.getClass());

    public GetStudentEvaluationsDAO(final Connection con, final Student student) {
        this.con = con;
        this.student = student;
    }


    public ArrayList<StudentEvaluation> getEvals() throws SQLException {

        PreparedStatement stmnt = null;
        ResultSet rs = null;
        ArrayList<StudentEvaluation> evals = new ArrayList<>();
        // the results of the search

        try {
            stmnt = con.prepareStatement(STATEMENT_GET_EVALS);
            stmnt.setLong(1, student.getId());

            rs = stmnt.executeQuery();

            while(rs.next()){
                logger.info("source eval {}",rs.getLong(1));
                StudentEvaluation ev = new StudentEvaluation(rs.getLong(1),rs.getLong(2), rs.getInt(3),rs.getString(4));
                evals.add(ev);
            }
            return evals;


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
