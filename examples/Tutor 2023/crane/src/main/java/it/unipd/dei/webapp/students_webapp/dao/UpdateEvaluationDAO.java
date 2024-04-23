package it.unipd.dei.webapp.students_webapp.dao;

import it.unipd.dei.webapp.students_webapp.resource.StudentEvaluation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UpdateEvaluationDAO {
    private static final String INSERT_EVAL = "UPDATE assessment.evaluate SET score = ?, comment = ? where srcid = ? and tgtid = ?";

//    private static final String STATEMENT_LOGIN = "SELECT id,email,password,courseid,masterid,name,surname,badge FROM assessment.student WHERE email=? AND password=md5(?) AND courseid=? AND masterid=?;";

    private final Connection con;
    private final StudentEvaluation eval;
    Logger logger = LogManager.getLogger(this.getClass());

    public UpdateEvaluationDAO(final Connection con, final StudentEvaluation eval) {
        this.con = con;
        this.eval = eval;
    }
    public int submitEval() throws SQLException {

        PreparedStatement stmnt = null;
        // the results of the search

        try {
            stmnt = con.prepareStatement(INSERT_EVAL);
            stmnt.setLong(3, eval.getSourceId());
            stmnt.setLong(4, eval.getTargetId());
            stmnt.setInt(1, eval.getScore());
            stmnt.setString(2, eval.getComment());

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
