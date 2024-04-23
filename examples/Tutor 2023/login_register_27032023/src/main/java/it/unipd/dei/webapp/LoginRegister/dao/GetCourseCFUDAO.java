package it.unipd.dei.webapp.LoginRegister.dao;
import it.unipd.dei.webapp.LoginRegister.resource.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class GetCourseCFUDAO extends AbstractDAO<Short> {
    private static final String STATEMENT_SEARCH_CREDITS = "SELECT credits FROM assessment.teach WHERE courseid=? AND masterid=?";


    private final long course;
    private final String masterid;

    public GetCourseCFUDAO(final Connection con, final Student student) {
        super(con);
        this.masterid = student.getMasterID();
        this.course = student.getCourseID();
    }

    @Override
    protected void doAccess() throws Exception {
        PreparedStatement stmnt = null;
        ResultSet rs = null;
        short cfu = 0;
        // the results of the search

        try {
            stmnt = con.prepareStatement(STATEMENT_SEARCH_CREDITS);
            stmnt.setLong(1, course);
            stmnt.setString(2, masterid);

            rs = stmnt.executeQuery();

            if(rs.next()){
                cfu = rs.getShort(1);
            }

            LOGGER.info("Course cfu {}, {}, {}.", course,masterid,cfu);


        } finally {
            if (rs != null) {
                rs.close();
            }

            if (stmnt != null) {
                stmnt.close();
            }

            con.close();
        }
        this.outputParam = cfu;
    }


}
