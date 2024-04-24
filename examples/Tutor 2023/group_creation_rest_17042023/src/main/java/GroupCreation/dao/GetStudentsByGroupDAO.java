package GroupCreation.dao;

import GroupCreation.resource.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;


public class GetStudentsByGroupDAO extends AbstractDAO<ArrayList<Student>>{
    private static final String STATEMENT_STUDENTS_COURSE = "SELECT s.id as studid,s.badge " +
            "as badge,s.cfu,s.courseid, s.masterid, s.email,s.name " +
            ",s.surname," +
            "w.groupname from assessment.student AS s " +
            "INNER JOIN assessment.workin AS w " +
            "on s.id = w.studentid and s.courseid = w.courseid " +
            "WHERE w.groupname = ? and s.courseid = ?;";


    private final Long courseid;
    private final String group;

    public GetStudentsByGroupDAO(final Connection con,Long courseid,String groupname) {
        super(con);
        this.courseid = courseid;
        this.group = groupname;
    }

    @Override
    protected void doAccess() throws Exception {

        PreparedStatement stmnt = null;
        ResultSet rs = null;
        ArrayList<Student> new_students_list = new ArrayList<>();

        // the results of the search
        try {
            stmnt = con.prepareStatement(STATEMENT_STUDENTS_COURSE);
            stmnt.setLong(2, courseid);
            stmnt.setString(1, group);

            rs = stmnt.executeQuery();



            while(rs.next()){
                Student new_stud = new Student(rs.getLong("studid"),rs.getString("email"),rs.getString("name"),rs.getString("surname"),rs.getString("badge"),rs.getShort("cfu"),rs.getString("masterid"),rs.getLong("courseid"),rs.getString("groupname"));
                new_students_list.add(new_stud);

            }



        } finally {
            if (rs != null) {
                rs.close();
            }

            if (stmnt != null) {
                stmnt.close();
            }

        }
        this.outputParam = new_students_list;

    }
}


