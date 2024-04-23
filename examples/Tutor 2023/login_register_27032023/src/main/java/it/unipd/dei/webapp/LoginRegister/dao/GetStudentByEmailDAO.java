package it.unipd.dei.webapp.LoginRegister.dao;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import it.unipd.dei.webapp.LoginRegister.resource.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class GetStudentByEmailDAO extends AbstractDAO<Boolean> {
    private static final String STATEMENT_STUDENT_INFO = "SELECT id,email,badge,password,masterid,courseid,name,surname from assessment.student where email = ? and courseid = ?;";


    private final String email;
    private final long course;

    public GetStudentByEmailDAO(final Connection con, final Student student) {
        super(con);
        this.email = student.getEmail();
        this.course = student.getCourseID();
    }

    @Override
    protected void doAccess() throws Exception {
        PreparedStatement stmnt = null;
        ResultSet rs = null;
        boolean found = false;
        // the results of the search

        try {
            stmnt = con.prepareStatement(STATEMENT_STUDENT_INFO);
            stmnt.setString(1, email);
            stmnt.setLong(2, course);

            rs = stmnt.executeQuery();

            if(rs.next()){
                found = true;
                LOGGER.info("Student found {}, {}.", email,course);

            }else{
                LOGGER.info("Student NOT found {}, {}.", email,course);

            }



        } finally {
            if (rs != null) {
                rs.close();
            }

            if (stmnt != null) {
                stmnt.close();
            }

            con.close();
        }
        this.outputParam = found;
    }


}
