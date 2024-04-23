package it.unipd.dei.webapp.students_webapp.dao;

import it.unipd.dei.webapp.students_webapp.resource.Student;
import it.unipd.dei.webapp.students_webapp.resource.Group;
import it.unipd.dei.webapp.students_webapp.resource.Course;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class RemoveStudentFromGroupDAO {
    private static final String REMOVE_STUDENT = "DELETE FROM assessment.workin WHERE groupname = ? and courseid=? and studentid=?;";
//    private static final String STATEMENT_LOGIN = "SELECT id,email,password,courseid,masterid,name,surname,badge FROM assessment.student WHERE email=? AND password=md5(?) AND courseid=? AND masterid=?;";

    private final Connection con;
    private final Group group;
    private final Student student;
    Logger logger = LogManager.getLogger(this.getClass());

    public RemoveStudentFromGroupDAO(final Connection con, final Student student,final Group group) {
        this.con = con;
        this.student = student;
        this.group = group;
    }


    public int removeStudent() throws SQLException {

        PreparedStatement stmnt = null;
        // the results of the search

        try {
            stmnt = con.prepareStatement(REMOVE_STUDENT);
            stmnt.setString(1, group.getName());
            stmnt.setLong(2, student.getCourseID());
            stmnt.setLong(3, student.getId());

            int rs = stmnt.executeUpdate();
            if (rs == 1) {
                logger.info("member removed {} from group {}",student.getEmail(),group.getName());
                return 1;

            } else {
                logger.info("member not removed {} from group {}",student.getEmail(),group.getName());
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
