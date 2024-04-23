package it.unipd.dei.webapp.students_webapp.dao;

import it.unipd.dei.webapp.students_webapp.resource.Student;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class GetStudentByEmailDAO {
    private static final String STATEMENT_STUDENT_INFO = "SELECT id,email,badge,password,masterid,courseid,name,surname from assessment.student where email = ? and courseid = ?;";


    private final Connection con;
    private final String email;
    private final long course;
    Logger logger = LogManager.getLogger(this.getClass());

    public GetStudentByEmailDAO(final Connection con, final String email,final long course) {
        this.con = con;
        this.email = email;
        this.course = course;
    }
    public Student getStudent() throws SQLException {

        PreparedStatement stmnt = null;
        ResultSet rs = null;
        // the results of the search

        try {
            stmnt = con.prepareStatement(STATEMENT_STUDENT_INFO);
            stmnt.setString(1, email);
            stmnt.setLong(2, course);

            rs = stmnt.executeQuery();


            Student new_stud = null;
            if(rs.next()){
                new_stud = new Student(rs.getLong(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getLong(6),rs.getString(7),rs.getString(8));

            }
            return new_stud;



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
