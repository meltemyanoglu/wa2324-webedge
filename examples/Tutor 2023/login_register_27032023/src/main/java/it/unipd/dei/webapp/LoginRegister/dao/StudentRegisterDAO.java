package it.unipd.dei.webapp.LoginRegister.dao;

import it.unipd.dei.webapp.LoginRegister.resource.Student;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentRegisterDAO extends AbstractDAO{

    private static final String STATEMENET_REGISTRATION = "insert into assessment.student(courseid, masterid, cfu, " +
            "badge, email, password, name, surname) values (?, ?, ?, ?, ?, md5(?), ?, ?)";
    private final Student student;
    private final short cfu;

    public StudentRegisterDAO(final Connection con, final Student student, final short cfu) {
        super(con);
        this.student = student;
        this.cfu = cfu;
    }

    @Override
    protected void doAccess() throws Exception {
        PreparedStatement stmnt = null;
        ResultSet rs1 = null;
        // the results of the search

        try {
            stmnt = con.prepareStatement(STATEMENET_REGISTRATION);
            stmnt.setLong(1, student.getCourseID());
            stmnt.setString(2, student.getMasterID());
            stmnt.setShort(3, cfu);
            stmnt.setString(4, student.getBadge());
            stmnt.setString(5, student.getEmail());
            stmnt.setString(6, student.getPassword());
            stmnt.setString(7, student.getName());
            stmnt.setString(8, student.getSurname());

            stmnt.execute();
            LOGGER.info("Student registered {}.", student.getEmail());


        } finally {

            if (stmnt != null) {
                stmnt.close();
            }


        }
    }



}
