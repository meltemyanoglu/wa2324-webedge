package it.unipd.dei.webapp.students_webapp.dao;

import it.unipd.dei.webapp.students_webapp.resource.Student;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentRegisterDAO {
    private static final String STATEMENET_REGISTRATION = "insert into assessment.student(courseid, masterid, cfu, badge, email, password, name, surname) values (?, ?, ?, ?, ?, md5(?), ?, ?)";
    private static final String STATEMENT_SEARCH_CREDITS = "SELECT credits FROM assessment.teach WHERE courseid=? AND masterid=?";
    private final Connection con;
    private final Student student;
    private final Long courseid;
    private final String masterid;
    Logger logger = LogManager.getLogger(this.getClass());


    public StudentRegisterDAO(final Connection con, final Student student, final Long courseid, final String masterid) {
        this.con = con;
        this.student = student;
        this.courseid = courseid;
        this.masterid = masterid;
    }

    public Student registerStudent() throws SQLException {

        PreparedStatement stmnt = null;
        PreparedStatement stmnt1 = null;
        ResultSet rs1 = null;
        // the results of the search

        try {
//            short cfu = new GetCreditsDAO(con,student.getCourseID(),student.getMasterID()).getCredits();
            stmnt1 = con.prepareStatement(STATEMENT_SEARCH_CREDITS);
            stmnt1.setLong(1, courseid);
            stmnt1.setString(2, masterid);
            rs1 = stmnt1.executeQuery();
            short cfu = 0;
            if (rs1.next()){
                cfu = rs1.getShort(1);
            }

            stmnt = con.prepareStatement(STATEMENET_REGISTRATION);
            stmnt.setLong(1, student.getCourseID());
            stmnt.setString(2, student.getMasterID());
            stmnt.setShort(3, cfu);
            stmnt.setString(4, student.getBadge());
            stmnt.setString(5, student.getEmail());
            stmnt.setString(6, student.getPassword());
            stmnt.setString(7, student.getName());
            stmnt.setString(8, student.getSurname());

            int rs = stmnt.executeUpdate();

            if (rs == 1){
                return new Student(student.getEmail().toLowerCase(),student.getBadge(), student.getPassword(), student.getMasterID(),student.getCourseID(),student.getName(), student.getSurname());
            }
            else {
                return null;
            }



        } finally {
            if (rs1 != null) {
                rs1.close();
            }

            if (stmnt != null) {
                stmnt.close();
            }

            con.close();
        }

    }

}
