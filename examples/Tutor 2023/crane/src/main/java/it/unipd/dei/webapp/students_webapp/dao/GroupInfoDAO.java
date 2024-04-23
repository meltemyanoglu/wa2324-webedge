package it.unipd.dei.webapp.students_webapp.dao;

import it.unipd.dei.webapp.students_webapp.resource.Group;
import it.unipd.dei.webapp.students_webapp.resource.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class GroupInfoDAO {
    private static final String STATEMENT_GROUP_INFO = "SELECT g.name, g.description, g.courseid FROM assessment.group AS g " +
            "INNER JOIN assessment.workin AS w ON g.name = w.groupname and g.courseid = w.courseid where w.studentid = ?;";

//    private static final String STATEMENT_LOGIN = "SELECT id,email,password,courseid,masterid,name,surname,badge FROM assessment.student WHERE email=? AND password=md5(?) AND courseid=? AND masterid=?;";

    private final Connection con;
    private final Student student;

    public GroupInfoDAO(final Connection con, final Student student) {
        this.con = con;
        this.student = student;
    }
    public Group getInfo() throws SQLException {

        PreparedStatement stmnt = null;
        ResultSet rs = null;
        // the results of the search

        try {
            stmnt = con.prepareStatement(STATEMENT_GROUP_INFO);
            stmnt.setLong(1, student.getId());

            rs = stmnt.executeQuery();
//            logger.info("result {}",student.getCourseID());
//            logger.info("result {}",student.getMasterID());
//            logger.info("result {}",student.getEmail());

            Group new_group = null;
            if(rs.next()){
//                logger.info("result before login {}",rs);

                new_group = new Group(rs.getLong(3), rs.getString(1), rs.getString(2));

            }
            return new_group;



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
