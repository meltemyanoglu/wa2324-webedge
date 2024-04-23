package GroupCreation.dao;

import GroupCreation.resource.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


public class DeleteMemberFromGroupDAO extends AbstractDAO<Student>{
    private static final String STATEMENT_DELETE_MEMBER_FROM_GROUP = "DELETE FROM assessment.workin where studentid = ? and groupname = ? and courseid = ? RETURNING * ;";

    private static final String GET_STUDENT = "SELECT id,name,surname,masterid,email,password,badge,email from assessment.student where id = ?";

    private final Long courseid;
    private final String group;
    private final Long id;

    public DeleteMemberFromGroupDAO(final Connection con, String groupname, Long courseid, Long id) {
        super(con);
        this.courseid = courseid;
        this.group = groupname;
        this.id = id;
    }

    @Override
    protected void doAccess() throws Exception {
        con.setAutoCommit(false);
        PreparedStatement stmnt = null;
        PreparedStatement stmnt_1 = null;
        ResultSet rs = null;
        ResultSet rs_1 = null;
        Student s = null;
        // the results of the search
        try {
            stmnt = con.prepareStatement(STATEMENT_DELETE_MEMBER_FROM_GROUP);
            stmnt.setLong(1,id);
            stmnt.setLong(3, courseid);
            stmnt.setString(2, group);
            rs = stmnt.executeQuery();
            if(rs.next()){
                stmnt_1 = con.prepareStatement(GET_STUDENT);
                stmnt_1.setLong(1,id);

                rs_1 = stmnt_1.executeQuery();
                if(rs_1.next()){
                    String name = rs_1.getString("name");
                    String surname = rs_1.getString("surname");
                    String passowrd = rs_1.getString("password");
                    String badge = rs_1.getString("badge");
                    String masterid = rs_1.getString("masterid");
                    String email = rs_1.getString("email");
                    s = new Student(id,email,passowrd,badge,masterid,courseid,surname,name);
                    con.commit();
                }

            }








        } finally {
            if (rs != null) {
                rs.close();
            }

            if (stmnt != null) {
                stmnt.close();
            }

        }
        this.outputParam = s;

    }
}


