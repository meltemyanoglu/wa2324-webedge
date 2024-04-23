package GroupCreation.dao;

import GroupCreation.resource.Student;
import GroupCreation.resource.Group;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class CreateGroupDAO extends AbstractDAO<Group>{

    private static final String STATEMENT_GROUP_CREATION = "insert into assessment.group(courseid, name,description," +
            "logo,logomediatype,creation_time) " +
            "values (?,?, ?, ?,?,current_timestamp)";

    private static final String STATEMENT_MEMBER_ADD = "INSERT INTO assessment.workin " +
            "(courseid,studentid,groupname) VALUES(?,?,?)";
    private Group group = null;
    private ArrayList<Student> students = null;

    public CreateGroupDAO(final Connection con, final Group group, final ArrayList<Student> students) throws SQLException {
        super(con);
        con.setAutoCommit(false);
        this.group = group;
        this.students = students;

    }

    @Override
    protected void doAccess() throws Exception {
        PreparedStatement stmnt = null;
        PreparedStatement stmnt_members = null;
        // the results of the search

        try {
            stmnt = con.prepareStatement(STATEMENT_GROUP_CREATION);
            stmnt.setLong(1, group.getCourseID());
            stmnt.setString(2, group.getName());
            stmnt.setString(3, group.getDescription());
            stmnt.setBytes(4, group.getPhoto());
            stmnt.setString(5, group.getPhotoMediaType());
            stmnt.execute();
            LOGGER.info("Group registered {}.", group.getName());
            for(Student student:this.students){
                stmnt_members = con.prepareStatement(STATEMENT_MEMBER_ADD);
                stmnt_members.setLong(1, student.getCourseID());
                stmnt_members.setLong(2, student.getId());
                stmnt_members.setString(3, group.getName());
                stmnt_members.execute();
            }
            con.commit();


        }
        finally {

            if (stmnt != null) {
                stmnt.close();
            }


        }
    }



}
