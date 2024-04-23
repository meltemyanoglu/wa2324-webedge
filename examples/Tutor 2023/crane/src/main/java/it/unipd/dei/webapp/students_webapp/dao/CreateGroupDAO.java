package it.unipd.dei.webapp.students_webapp.dao;

import it.unipd.dei.webapp.students_webapp.resource.Group;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CreateGroupDAO {
    private static final String STATEMENT_GROUP_CREATION = "INSERT INTO assessment.group (courseid,name,description) VALUES(?,?,?)";

//    private static final String STATEMENT_LOGIN = "SELECT id,email,password,courseid,masterid,name,surname,badge FROM assessment.student WHERE email=? AND password=md5(?) AND courseid=? AND masterid=?;";

    private final Connection con;
    private final Group group;

    public CreateGroupDAO(final Connection con, final Group group) {
        this.con = con;
        this.group = group;
    }
    public int createGroup() throws SQLException {

        PreparedStatement stmnt = null;
        // the results of the search

        try {
            stmnt = con.prepareStatement(STATEMENT_GROUP_CREATION);
            stmnt.setLong(1, group.getCourseID());
            stmnt.setString(2, group.getName());
            stmnt.setString(3, group.getDescription());

            int rs = stmnt.executeUpdate();
            if(rs == 1){
                return 1;
            }else{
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
