package it.unipd.dei.webapp.students_webapp.dao;

import it.unipd.dei.webapp.students_webapp.resource.Course;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class InsertNewCourseDAO {

    private static final String STATEMENT_CREATE_COURSE = "INSERT INTO assessment.course " +
            "(name,academicyear,regdeadline,groupdeadline,assessdeadline) VALUES (?,?::daterange,?::daterange,?::daterange,?::daterange)" +
            "RETURNING id;";

    private final Connection con;
    private final String name;
    private final String academicyear;
    private final String regdeadline;
    private final String groupdeadline;
    private final String assessdeadline;


    Logger logger = LogManager.getLogger(this.getClass());

    public InsertNewCourseDAO(final Connection con, final String name, final String academicyear, final String regdeadline, final String groupdeadline, final String assessdeadline) {
        this.con = con;
        this.name = name;
        this.academicyear = academicyear;
        this.regdeadline = regdeadline;
        this.groupdeadline = groupdeadline;
        this.assessdeadline = assessdeadline;

    }
    public Course newCourse() throws SQLException {

        PreparedStatement stmnt = null;
        // the results of the search
        try {
            stmnt = con.prepareStatement(STATEMENT_CREATE_COURSE);
            stmnt.setString(1, name);
            stmnt.setString(2, academicyear);
            stmnt.setString(3, regdeadline);
            stmnt.setString(4, groupdeadline);
            stmnt.setString(5, assessdeadline);
            stmnt.execute();
            ResultSet rs = stmnt.getResultSet();
            if(rs.next()){
                Long id = rs.getLong("id");
                return new Course(id,name,academicyear);
            }else{
                return null;
            }



        } finally {
            if (stmnt != null) {
                stmnt.close();
            }


            con.close();
        }

    }
}


