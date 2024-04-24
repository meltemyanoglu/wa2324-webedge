package GroupCreation.dao;

import GroupCreation.resource.Student;

import java.sql.*;
import java.util.ArrayList;


public class GetStudentsWithGroupDAO extends AbstractDAO<ArrayList<Student>>{
    private static final String STATEMENT_STUDENTS_COURSE = "SELECT s.id as studid,s.badge " +
            "as badge,s.cfu,s.final_score,s.courseid as studcourseid, s.masterid, s.email,s.name " +
            "as studname,s.surname,s.calibrated_score,s.homeworks_score," +
            "s.exam_score,s.notes,w.groupname,m.name from assessment.student AS s " +
            "INNER JOIN assessment.masterdegree as m on s.masterid = m.id " +
            "LEFT JOIN assessment.workin AS w " +
            "on s.id = w.studentid and s.courseid = w.courseid " +
            "where s.courseid = 11 and w.groupname IS NULL ORDER BY w.groupname,s.surname;";



    public GetStudentsWithGroupDAO(final Connection con) {
        super(con);
    }

    @Override
    protected void doAccess() throws Exception {

        PreparedStatement stmnt = null;
        ResultSet rs = null;
        ArrayList<Student> new_students_list = new ArrayList<>();

        // the results of the search
        try {
            stmnt = con.prepareStatement(STATEMENT_STUDENTS_COURSE);
            rs = stmnt.executeQuery();


//            logger.info("ALL STUDENTS {}",rs);

            while(rs.next()){
                Student new_stud = new Student(rs.getLong("studid"),rs.getString("email"),rs.getString("studname"),rs.getString("surname"),
                        rs.getString("badge"),rs.getShort("cfu"),rs.getString("name"),rs.getLong("studcourseid"),rs.getFloat("calibrated_score"),
                        rs.getFloat("homeworks_score"),rs.getFloat("exam_score"),rs.getString("notes"),rs.getFloat("final_score"),rs.getString("groupname"));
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


