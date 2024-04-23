package it.unipd.dei.webapp.students_webapp.dao;

import it.unipd.dei.webapp.students_webapp.resource.Course;
import it.unipd.dei.webapp.students_webapp.resource.Student;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;


public class GetStudentsWithGroupDAO {
    private static final String STATEMENT_STUDENTS_COURSE = "SELECT s.id as studid,s.badge as badge,s.cfu,s.final_score,s.courseid as studcourseid, s.masterid, s.email,s.name as studname,s.surname,s.calibrated_score,s.homeworks_score," +
            "s.exam_score,s.notes,w.groupname,m.name from assessment.student AS s INNER JOIN assessment.masterdegree as m on s.masterid = m.id " +
            "LEFT JOIN assessment.workin AS w " +
            "on s.id = w.studentid and s.courseid = w.courseid " +
            "where s.courseid = ? ORDER BY w.groupname,s.surname;";


    private final Connection con;
    private final Course course;
    Logger logger = LogManager.getLogger(this.getClass());

    public GetStudentsWithGroupDAO(final Connection con, final Course course) {
        this.con = con;
        this.course = course;
    }
    public ArrayList<Student> getStudents() throws SQLException {

        PreparedStatement stmnt = null;
        ResultSet rs = null;
        // the results of the search

        try {
            stmnt = con.prepareStatement(STATEMENT_STUDENTS_COURSE);
            stmnt.setLong(1, course.getId());

            rs = stmnt.executeQuery();


            ArrayList<Student> new_students_list = new ArrayList<>();
//            logger.info("ALL STUDENTS {}",rs);

            while(rs.next()){
                Student new_stud = new Student(rs.getLong("studid"),rs.getString("email"),rs.getString("studname"),rs.getString("surname"),
                        rs.getString("badge"),rs.getShort("cfu"),rs.getString("name"),rs.getLong("studcourseid"),rs.getFloat("calibrated_score"),
                        rs.getFloat("homeworks_score"),rs.getFloat("exam_score"),rs.getString("notes"),rs.getFloat("final_score"),rs.getString("groupname"));
                new_students_list.add(new_stud);

            }
            return new_students_list;



        } finally {
            if (rs != null) {
                rs.close();
            }

            if (stmnt != null) {
                stmnt.close();
            }

            con.close();
        }

    }
}


