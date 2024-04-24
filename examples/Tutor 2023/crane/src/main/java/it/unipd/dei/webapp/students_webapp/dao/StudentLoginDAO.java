package it.unipd.dei.webapp.students_webapp.dao;

import it.unipd.dei.webapp.students_webapp.resource.Student;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentLoginDAO  {

    private static final String STATEMENT_LOGIN = "SELECT id,email,password,courseid,masterid,name,surname,badge,calibrated_score,exam_score,homeworks_score,final_score FROM assessment.student WHERE email=? AND password=md5(?) AND courseid=? AND masterid=?;";
    private static final String STATEMENT_LOGIN_COURSE = "SELECT id,email,password,courseid,masterid,name,surname,badge,calibrated_score,exam_score,homeworks_score,final_score FROM assessment.student WHERE email=? AND courseid=? ;";
//    private static final String STATEMENT_LOGIN = "SELECT id,email,password,courseid,masterid,name,surname,badge FROM assessment.student WHERE email=? AND password=md5(?) AND courseid=? AND masterid=?;";

    private final Connection con;
    private final Student student;
    Logger logger = LogManager.getLogger(this.getClass());

    public StudentLoginDAO(final Connection con, final Student student) {
        this.con = con;
        this.student = student;
    }

    public Student loginStudent() throws SQLException {

        PreparedStatement stmnt = null;
        ResultSet rs = null;
        // the results of the search

        try {
            stmnt = con.prepareStatement(STATEMENT_LOGIN);
            stmnt.setString(1, student.getEmail());
            stmnt.setString(2, student.getPassword());
            stmnt.setLong(3, student.getCourseID());
            stmnt.setString(4, student.getMasterID());
            rs = stmnt.executeQuery();


            Student student_new = null;
            if(rs.next()){

                student_new = new Student(rs.getLong(1),student.getEmail().toLowerCase(),rs.getString(8),rs.getString(3),student.getMasterID(),student.getCourseID(),rs.getString(6),rs.getString(7), rs.getFloat(9), rs.getFloat(10), rs.getFloat(11),rs.getFloat(12) );

            }

//            return null;


            return student_new;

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
    public boolean checkCourseEnrolled() throws SQLException {

        PreparedStatement stmnt = null;
        ResultSet rs = null;
        // the results of the search

        try {
            stmnt = con.prepareStatement(STATEMENT_LOGIN_COURSE);
            stmnt.setString(1, student.getEmail());
            stmnt.setLong(2, student.getCourseID());
//            stmnt.setString(4, student.getMasterID());
            rs = stmnt.executeQuery();


            Student student_new = null;
            if(rs.next()){

                return true;
            }



            return false;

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
