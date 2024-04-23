package it.unipd.dei.webapp.students_webapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class GetDeadlinesDAO {
    private static final String STATEMENT_GET_DEADLINES_EXPIRED = "SELECT regdeadline,groupdeadline,assessdeadline FROM assessment.course where id = ?;";

//    private static final String STATEMENT_LOGIN = "SELECT id,email,password,courseid,masterid,name,surname,badge FROM assessment.student WHERE email=? AND password=md5(?) AND courseid=? AND masterid=?;";

    private final Connection con;
    private final Long courseid;

    public GetDeadlinesDAO(final Connection con, final Long courseid) {
        this.con = con;
        this.courseid = courseid;
    }
    public ArrayList<ArrayList<LocalDate>> getDeadlines() throws SQLException {

        PreparedStatement stmnt = null;
        ResultSet rs = null;
        // the results of the search

        try {
            stmnt = con.prepareStatement(STATEMENT_GET_DEADLINES_EXPIRED);
            stmnt.setLong(1, courseid);
            ArrayList<ArrayList<LocalDate>> deadlines = new ArrayList<>();
            ArrayList<LocalDate> regdeadlinelist = new ArrayList<>();
            ArrayList<LocalDate> groupdeadlinelist = new ArrayList<>();
            ArrayList<LocalDate> assessdeadlinelist = new ArrayList<>();

            rs = stmnt.executeQuery();


            if(rs.next()){
                String regdead = rs.getString("regdeadline");
                String regdeadline = regdead.substring(1, regdead.length()-1);
                String[] regdeadlineSplitted = regdeadline.split(",");
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

                LocalDate dateRegFrom = LocalDate.parse(regdeadlineSplitted[0], formatter);
                LocalDate dateRegTo = LocalDate.parse(regdeadlineSplitted[1], formatter);
                regdeadlinelist.add(dateRegFrom);
                regdeadlinelist.add(dateRegTo);

                deadlines.add(regdeadlinelist);

                String groupdead = rs.getString("groupdeadline");
                String groupdeadline = groupdead.substring(1, regdead.length()-1);
                String[] groupdeadlineSplitted = groupdeadline.split(",");
                LocalDate dateGrFrom = LocalDate.parse(groupdeadlineSplitted[0], formatter);
                LocalDate dateGrTo = LocalDate.parse(groupdeadlineSplitted[1], formatter);
                groupdeadlinelist.add(dateGrFrom);
                groupdeadlinelist.add(dateGrTo);
                long diff_days_group = ChronoUnit.DAYS.between(dateRegFrom, dateRegTo);
                deadlines.add(groupdeadlinelist);

                String assessdead = rs.getString("assessdeadline");
                String assessdeadline = assessdead.substring(1, regdead.length()-1);
                String[] assessdeadlineSplitted = assessdeadline.split(",");
                LocalDate dateAssessFrom = LocalDate.parse(assessdeadlineSplitted[0], formatter);
                LocalDate dateDateAssessTo = LocalDate.parse(assessdeadlineSplitted[1], formatter);
                assessdeadlinelist.add(dateAssessFrom);
                assessdeadlinelist.add(dateDateAssessTo);
                long diff_days_assess = ChronoUnit.DAYS.between(dateAssessFrom, dateDateAssessTo);
                deadlines.add(assessdeadlinelist);


            }
            return deadlines;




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
