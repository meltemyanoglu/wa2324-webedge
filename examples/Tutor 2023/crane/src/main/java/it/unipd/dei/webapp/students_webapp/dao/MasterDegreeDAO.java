package it.unipd.dei.webapp.students_webapp.dao;

import it.unipd.dei.webapp.students_webapp.resource.MasterDegree;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class MasterDegreeDAO {


    private static final String STATEMENT_ALL_MASTER_DEGREES = "SELECT id,name FROM assessment.masterdegree ORDER BY name";

    private final Connection con;

    public MasterDegreeDAO(final Connection con) {
        this.con = con;
    }

    public ArrayList<MasterDegree> getAllMasterDegrees() throws SQLException,NullPointerException {

        Statement stmnt = null;
        ResultSet rs = null;
        // the results of the search
        ArrayList<MasterDegree> masterDegrees = new ArrayList<>();

        try {
            stmnt = con.createStatement();
            rs = stmnt.executeQuery(STATEMENT_ALL_MASTER_DEGREES);
            

            while(rs.next()){
                masterDegrees.add(new MasterDegree(rs.getString(1),rs.getString(2)));
            }
            return masterDegrees;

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
