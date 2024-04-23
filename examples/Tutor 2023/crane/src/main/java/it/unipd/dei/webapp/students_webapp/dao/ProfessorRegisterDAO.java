package it.unipd.dei.webapp.students_webapp.dao;

import it.unipd.dei.webapp.students_webapp.resource.Professor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProfessorRegisterDAO {
    private final String STATEMENET_PROF_REGISTRATION = "insert into assessment.professor(badge, email, password, name, surname) values ( ?, ?, md5(?), ?, ?)";
    private final Connection con;
    private final Professor professor;

    Logger logger = LogManager.getLogger(this.getClass());


    public ProfessorRegisterDAO(final Connection con, final Professor professor) {
        this.con = con;
        this.professor = professor;

    }

    public Professor registerProfessor() throws SQLException {

        PreparedStatement stmnt = null;
        ResultSet rs1 = null;
        // the results of the search

        try {

            stmnt = con.prepareStatement(STATEMENET_PROF_REGISTRATION);
            stmnt.setString(1, professor.getBadge());
            stmnt.setString(2, professor.getEmail());
            stmnt.setString(3, professor.getPassword());
            stmnt.setString(4, professor.getName());
            stmnt.setString(5, professor.getSurname());


            int rs = stmnt.executeUpdate();

            if (rs == 1){
                return professor;
            }
            else {
                return null;
            }



        } finally {
            if (rs1 != null) {
                rs1.close();
            }

            if (stmnt != null) {
                stmnt.close();
            }

            con.close();
        }

    }

}
