package GroupCreation.dao;

import GroupCreation.resource.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;


public class GetStudentByIDDAO extends AbstractDAO<Student>{
    private static final String GET_STUDENT_BY_ID = "SELECT id as studid,password,badge " +
            "as badge,courseid, masterid, email,name " +
            ",surname " +
            "from assessment.student " +
            "where id = ?";

    private final Long id_s;



    public GetStudentByIDDAO(final Connection con,Long id) {
        super(con);
        this.id_s = id;
    }

    @Override
    protected void doAccess() throws Exception {

        PreparedStatement stmnt = null;
        ResultSet rs = null;
        Student student = null;

        // the results of the search
        try {
            stmnt = con.prepareStatement(GET_STUDENT_BY_ID);
            stmnt.setLong(1, id_s);
            rs = stmnt.executeQuery();


//            logger.info("ALL STUDENTS {}",rs);

            if(rs.next()){
                student = new Student(rs.getLong("studid"),rs.getString("email"),rs.getString("password"),rs.getString("badge"),rs.getString("masterid"),rs.getLong("courseid"),rs.getString("name"),rs.getString("surname"));


            }



        } finally {
            if (rs != null) {
                rs.close();
            }

            if (stmnt != null) {
                stmnt.close();
            }

        }
        this.outputParam = student;

    }
}


