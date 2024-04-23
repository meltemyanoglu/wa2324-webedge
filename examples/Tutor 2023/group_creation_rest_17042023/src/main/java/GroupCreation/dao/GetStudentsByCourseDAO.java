package GroupCreation.dao;

import GroupCreation.resource.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;


public class GetStudentsByCourseDAO extends AbstractDAO<ArrayList<Student>>{
    private static final String GET_STUDENT_BY_ID = "SELECT id as studid,password,badge " +
            "as badge,courseid, masterid, email,name " +
            ",surname " +
            "from assessment.student " +
            "where courseid = ?";

    private final Long id_s;



    public GetStudentsByCourseDAO(final Connection con, Long id) {
        super(con);
        this.id_s = id;
    }

    @Override
    protected void doAccess() throws Exception {

        PreparedStatement stmnt = null;
        ResultSet rs = null;
        ArrayList<Student> students = new ArrayList<>();

        // the results of the search
        try {
            stmnt = con.prepareStatement(GET_STUDENT_BY_ID);
            stmnt.setLong(1, id_s);
            rs = stmnt.executeQuery();


//            logger.info("ALL STUDENTS {}",rs);

            while(rs.next()){
                Student student = new Student(rs.getLong("studid"),rs.getString("email"),rs.getString("password"),rs.getString("badge"),rs.getString("masterid"),rs.getLong("courseid"),rs.getString("name"),rs.getString("surname"));
                students.add(student);

            }



        } finally {
            if (rs != null) {
                rs.close();
            }

            if (stmnt != null) {
                stmnt.close();
            }

        }
        this.outputParam = students;

    }
}


