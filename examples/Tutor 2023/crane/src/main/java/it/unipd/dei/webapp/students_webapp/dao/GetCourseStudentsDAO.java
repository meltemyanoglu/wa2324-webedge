package it.unipd.dei.webapp.students_webapp.dao;

import it.unipd.dei.webapp.students_webapp.resource.Student;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;


public class GetCourseStudentsDAO {
    private static final String STATEMENT_STUDENTS_COURSE = "SELECT email,badge,password,masterid,s.courseid,name,surname,id from assessment.student AS s LEFT JOIN assessment.workin AS w " +
            "on s.id = w.studentid and s.courseid = w.courseid where w.studentid IS null and s.courseid = ?;";


    private final Connection con;
    private final Student student;
    Logger logger = LogManager.getLogger(this.getClass());

    public GetCourseStudentsDAO(final Connection con, final Student student) {
        this.con = con;
        this.student = student;
    }
    public ArrayList<Student> getStudents() throws SQLException {

        PreparedStatement stmnt = null;
        ResultSet rs = null;
        // the results of the search

        try {
            stmnt = con.prepareStatement(STATEMENT_STUDENTS_COURSE);
            stmnt.setLong(1, student.getCourseID());

            rs = stmnt.executeQuery();


            ArrayList<Student> new_students_list = new ArrayList<>();
//            logger.info("ALL STUDENTS {}",rs);

            while(rs.next()){
                Student new_stud = new Student(rs.getLong(8),rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getLong(5),rs.getString(6),rs.getString(7));
                new_students_list.add(new_stud);

            }
            return new_students_list;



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


