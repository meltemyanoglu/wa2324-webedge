package it.unipd.dei.webapp.LoginRegister.dao;

import it.unipd.dei.webapp.LoginRegister.resource.Course;
import it.unipd.dei.webapp.LoginRegister.resource.MasterDegree;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class MasterDegreeDAO extends AbstractDAO<ArrayList<MasterDegree>> {


    private static final String STATEMENT_ALL_MASTER_DEGREES = "SELECT id,name FROM assessment.masterdegree ORDER BY name";


    public MasterDegreeDAO(final Connection con) {
        super(con);
    }

    @Override
    protected void doAccess() throws Exception {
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


        } finally {
            if (rs != null) {
                rs.close();
            }

            if (stmnt != null) {
                stmnt.close();
            }

            con.close();
        }
        this.outputParam = masterDegrees;
    }

}
