package it.unipd.dei.webapp.students_webapp.dao;

import it.unipd.dei.webapp.students_webapp.resource.Group;
import it.unipd.dei.webapp.students_webapp.resource.Student;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AddMemberToGroupDAO {
    private static final String STATEMENT_MEMBER_ADD = "INSERT INTO assessment.workin (courseid,studentid,groupname) VALUES(?,?,?)";

//    private static final String STATEMENT_LOGIN = "SELECT id,email,password,courseid,masterid,name,surname,badge FROM assessment.student WHERE email=? AND password=md5(?) AND courseid=? AND masterid=?;";

    private final Connection con;
    private final Group group;
    private final Student student;
    Logger logger = LogManager.getLogger(this.getClass());

    public AddMemberToGroupDAO(final Connection con, final Group group, final Student student) {
        this.con = con;
        this.group = group;
        this.student = student;
    }
    public int addMember() throws SQLException {

        PreparedStatement stmnt = null;
        // the results of the search

        try {
            stmnt = con.prepareStatement(STATEMENT_MEMBER_ADD);
            stmnt.setLong(1, student.getCourseID());
            stmnt.setLong(2, student.getId());
            stmnt.setString(3, group.getName());

            int rs = stmnt.executeUpdate();
            if(rs == 1){
                logger.info("member added");
                return 1;

            }else{
                logger.info("member NOT added");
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
