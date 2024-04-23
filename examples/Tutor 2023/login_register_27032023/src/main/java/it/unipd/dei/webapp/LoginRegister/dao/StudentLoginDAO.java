package it.unipd.dei.webapp.LoginRegister.dao;

import it.unipd.dei.webapp.LoginRegister.resource.Student;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentLoginDAO extends AbstractDAO<Student>  {

    private static final String STATEMENT_LOGIN = "SELECT id,email,password,courseid,masterid,name,surname,badge,calibrated_score,exam_score,homeworks_score,final_score FROM assessment.student WHERE email=? AND password=md5(?) AND courseid=? AND masterid=?;";

    private final Student student;

    public StudentLoginDAO(final Connection con, final Student student) {
        super(con);
        this.student = student;
    }

    @Override
    protected void doAccess() throws Exception {
        PreparedStatement stmnt = null;
        ResultSet rs = null;
        // the results of the search
        Student student_new = null;
        try {
            stmnt = con.prepareStatement(STATEMENT_LOGIN);
            stmnt.setString(1, student.getEmail());
            stmnt.setString(2, student.getPassword());
            stmnt.setLong(3, student.getCourseID());
            stmnt.setString(4, student.getMasterID());
            rs = stmnt.executeQuery();



            if(rs.next()){

                student_new = new Student(rs.getLong(1),student.getEmail().toLowerCase(),rs.getString(8),rs.getString(3),student.getMasterID(),student.getCourseID(),rs.getString(6),rs.getString(7), rs.getFloat(9), rs.getFloat(10), rs.getFloat(11),rs.getFloat(12) );
                LOGGER.info("Student logged in {}.", student_new.getEmail());

            }else{
                LOGGER.error("error logging in the student {}",student.getEmail());

            }

//            return null;



        } finally {
            if (rs != null) {
                rs.close();
            }

            if (stmnt != null) {
                stmnt.close();
            }

        }
        this.outputParam = student_new;
    }




}
