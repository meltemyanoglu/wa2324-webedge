package it.unipd.dei.webapp.students_webapp.dao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertTeachDAO {

    private static final String STATEMENT_CREATE_TEACH = "INSERT INTO assessment.teach (courseid,profid,masterid,credits) VALUES (?,?,?,?);";

    private final Connection con;
    private final Long courseid;
    private final Long profid;
    private final String[] credits;
    private final String[] masterdegrees;


    Logger logger = LogManager.getLogger(this.getClass());

    public InsertTeachDAO(final Connection con, final Long courseid, final Long profid, final String[] credits, final String[] masterdegrees) {
        this.con = con;
        this.courseid = courseid;
        this.profid = profid;
        this.credits = credits;
        this.masterdegrees = masterdegrees;


    }
    public int newTeach() throws SQLException {

        PreparedStatement stmnt = null;
        // the results of the search
        try {
            for(int i = 0; i<masterdegrees.length;i++){
                stmnt = con.prepareStatement(STATEMENT_CREATE_TEACH);
                stmnt.setLong(1, courseid);
                stmnt.setLong(2, profid);
                stmnt.setString(3, masterdegrees[i]);
                stmnt.setInt(4, Integer.parseInt(credits[i]));

                int rs = stmnt.executeUpdate();
                if(rs == 0){
                   return 0;
                }
            };
            return 1;

//            stmnt.setDate(8, sqlDate);








        } finally {
            if (stmnt != null) {
                stmnt.close();
            }


            con.close();
        }

    }
}


