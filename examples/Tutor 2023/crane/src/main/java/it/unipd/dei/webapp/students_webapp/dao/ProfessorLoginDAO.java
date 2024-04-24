package it.unipd.dei.webapp.students_webapp.dao;

import it.unipd.dei.webapp.students_webapp.resource.Professor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProfessorLoginDAO {

    private static final String STATEMENT_LOGIN = "SELECT id,email,password,name,surname,badge FROM assessment.professor WHERE email=? AND password=md5(?) ;";
//    private static final String STATEMENT_LOGIN = "SELECT id,email,password,courseid,masterid,name,surname,badge FROM assessment.student WHERE email=? AND password=md5(?) AND courseid=? AND masterid=?;";

    private final Connection con;
    private final Professor professor;

    public ProfessorLoginDAO(final Connection con, final Professor professor) {
        this.con = con;
        this.professor = professor;
    }

    public Professor loginProfessor() throws SQLException {

        PreparedStatement stmnt = null;
        ResultSet rs = null;
        // the results of the search

        try {
            stmnt = con.prepareStatement(STATEMENT_LOGIN);
            stmnt.setString(1, professor.getEmail());
            stmnt.setString(2, professor.getPassword());

            rs = stmnt.executeQuery();
            Professor prof_new = null;
            if(rs.next()){

                prof_new = new Professor(rs.getLong(1),professor.getEmail().toLowerCase(),rs.getString(3),rs.getString(4),rs.getString(5),rs.getString(6));
            }

//            return null;


            return prof_new;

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
