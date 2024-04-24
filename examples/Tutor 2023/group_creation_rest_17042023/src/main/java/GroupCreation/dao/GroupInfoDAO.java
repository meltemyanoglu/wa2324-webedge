package GroupCreation.dao;

import GroupCreation.resource.Group;
import GroupCreation.resource.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class GroupInfoDAO extends AbstractDAO<Group> {
    private static final String STATEMENT_GROUP_INFO = "SELECT * FROM assessment.group where courseid= 11 and name=?";
//    private static final String STATEMENT_LOGIN = "SELECT id,email,password,courseid,masterid,name,surname,badge FROM assessment.student WHERE email=? AND password=md5(?) AND courseid=? AND masterid=?;";

    private final String name;

    public GroupInfoDAO(final Connection con, final String name) {
        super(con);
        this.name = name;
    }


    @Override
    protected void doAccess() throws Exception {

        PreparedStatement stmnt = null;
        ResultSet rs = null;
        ArrayList<Student> members = new ArrayList<>();
        // the results of the search
        Group g = null;
        try {
            stmnt = con.prepareStatement(STATEMENT_GROUP_INFO);
            stmnt.setString(1, name);

            rs = stmnt.executeQuery();

            if(rs.next()){
                g = new Group(11L,name,rs.getString("description"));
            }


        } finally {
            if (rs != null) {
                rs.close();
            }

            if (stmnt != null) {
                stmnt.close();
            }

        }
        this.outputParam = g;

    }
}
