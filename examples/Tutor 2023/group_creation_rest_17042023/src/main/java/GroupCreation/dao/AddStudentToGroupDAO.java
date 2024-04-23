package GroupCreation.dao;

import GroupCreation.resource.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;


public class AddStudentToGroupDAO extends AbstractDAO<Student>{
    private static final String GET_STUDENT = "SELECT id,name,surname,masterid,email,password,badge from assessment.student where courseid=? and email = ?";
    private static final String STATEMENT_STUDENTS_COURSE = "INSERT INTO assessment.workin (courseid, studentid,groupname) values (?,?,?) RETURNING *";


    private final Long courseid;
    private final String group;
    private final Student student;

    public AddStudentToGroupDAO(final Connection con,Student student, Long courseid, String groupname) {
        super(con);
        this.courseid = courseid;
        this.group = groupname;
        this.student = student;
    }

    @Override
    protected void doAccess() throws Exception {

        PreparedStatement stmnt = null;
        PreparedStatement stmnt_1 = null;
        ResultSet rs = null;
        ResultSet rs_1 = null;
        Student s = null;
        // the results of the search
        try {
            stmnt = con.prepareStatement(GET_STUDENT);
            stmnt.setLong(1, student.getCourseID());
            stmnt.setString(2, student.getEmail());
            rs = stmnt.executeQuery();
            Long id = null;
            if(rs.next()){
                id = rs.getLong("id");
                String name = rs.getString("name");
                String surname = rs.getString("surname");
                String passowrd = rs.getString("password");
                String badge = rs.getString("badge");
                String masterid = rs.getString("masterid");

                stmnt_1 = con.prepareStatement(STATEMENT_STUDENTS_COURSE);
                stmnt_1.setLong(1, student.getCourseID());
                stmnt_1.setLong(2, id);
                stmnt_1.setString(3, group);
                rs_1 = stmnt_1.executeQuery();
                if(rs_1.next()){
                    s = new Student(id,student.getEmail(),passowrd,badge,masterid,courseid,surname,name);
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


