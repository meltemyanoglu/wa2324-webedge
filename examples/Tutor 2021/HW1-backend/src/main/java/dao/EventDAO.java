package dao;

import resource.Event;
import resource.Ride;
import resource.User;
import rest.RestResource;
import utils.DataSourceProvider;

import javax.naming.NamingException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EventDAO extends AbstractDAO {


    public static int insertEvent(Event event) throws SQLException, NamingException {


        Ride ride = RideDAO.getRideById(event.getRideid());
        if (ride==null){
            return -1;
        }
        User user = UserDAO.getUser(event.getUserid());
        if (user==null){
            return -2;
        }
        Connection conn = null;
        PreparedStatement stmnt = null;

        String query = "INSERT INTO amupark.event (type, description, rideid, userid, date_performed, planned) VALUES(?::amupark.eventcategories, ?, ?, ?, TO_DATE(?, 'YYYY/MM/DD'), ?);";
        try {
            conn = DataSourceProvider.getDataSource().getConnection();

            stmnt = conn.prepareStatement(query);
            stmnt.setString(1, event.getType());
            stmnt.setString(2, event.getDescription());
            stmnt.setInt(3, event.getRideid());
            stmnt.setString(4, event.getUserid());
            stmnt.setString(5, event.getDate_performed());
            stmnt.setBoolean(6, event.isPlanned());

            int result = stmnt.executeUpdate();

            if (result==1){
                return 0;
            }
            else {
                return -3;
            }

        } finally {
            cleaningOperations(stmnt, conn);
        }


    }


    public static List<Event> getEventList(int rideid, boolean planned, boolean notPlanned, String start_date, String end_date) throws NamingException, SQLException {
        String query = "SELECT * FROM amupark.event WHERE rideid=?";
        PreparedStatement stmnt = null;
        ResultSet result = null;
        Connection conn = null;

        if (!planned) {
            query += " AND planned=FALSE";
        }
        if(!notPlanned){
            query += " AND planned=TRUE";
        }
        if (start_date!=null&&!start_date.equals("")){
            query += " AND date_performed>=TO_DATE(?, 'YYYY/MM/DD')";
        }

        if (end_date!=null&&!end_date.equals("")){
            query += " AND date_performed<=TO_DATE(?, 'YYYY/MM/DD')";
        }
        try {
            conn = DataSourceProvider.getDataSource().getConnection();
            stmnt = conn.prepareStatement(query);

            stmnt.setInt(1, rideid);
            if (start_date!=null&&!start_date.equals("")){
                stmnt.setString(2, start_date);
                if (end_date!=null&&!end_date.equals("")){
                    stmnt.setString(3, end_date);
                }
            } else if(end_date!=null&&!end_date.equals("")) {
                stmnt.setString(2, end_date);
            }

            result = stmnt.executeQuery();

            List<Event> eventList = new ArrayList<>();
            while (result.next()){
                eventList.add(new Event(result.getInt(1),
                        result.getString(2),
                        result.getString(3),
                        result.getInt(4),
                        result.getString(5),
                        result.getString(6),
                        result.getBoolean(7)));
            }
            return eventList;

        } finally {
            cleaningOperations(stmnt, result, conn);

        }
    }

    public static int deleteEvent(){
        return 0;
    }

}
