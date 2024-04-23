package GroupCreation.dao;

import GroupCreation.resource.Group;
import GroupCreation.resource.Student;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class GroupMembersDAO extends AbstractDAO<ArrayList<Student>> {
    private static final String STATEMENT_GROUP_MEMBERS = "SELECT s.id,s.email,s.badge,s.password,s.masterid,s.courseid,s.name,s.surname FROM assessment.workin AS w " +
            "INNER JOIN assessment.student AS s ON s.id = w.studentid and w.courseid = s.courseid where w.groupname = ? and w.courseid = ?;";
//    private static final String STATEMENT_LOGIN = "SELECT id,email,password,courseid,masterid,name,surname,badge FROM assessment.student WHERE email=? AND password=md5(?) AND courseid=? AND masterid=?;";

    private final Group group;

    public GroupMembersDAO(final Connection con, final Group group) {
        super(con);
        this.group = group;
    }


    @Override
    protected void doAccess() throws Exception {

        PreparedStatement stmnt = null;
        ResultSet rs = null;
        ArrayList<Student> members = new ArrayList<>();
        // the results of the search

        try {
            stmnt = con.prepareStatement(STATEMENT_GROUP_MEMBERS);
            stmnt.setString(1, group.getName());
            stmnt.setLong(2, group.getCourseID());

            rs = stmnt.executeQuery();

            while(rs.next()){
                Student s = new Student(rs.getLong(1), rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getLong(6),rs.getString(7),rs.getString(8));
                members.add(s);
            }


        } finally {
            if (rs != null) {
                rs.close();
            }

            if (stmnt != null) {
                stmnt.close();
            }

        }
        this.outputParam = members;

    }
}
