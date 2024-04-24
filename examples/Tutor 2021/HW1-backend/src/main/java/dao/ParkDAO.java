



package dao;

import resource.Park;
import utils.DataSourceProvider;

import javax.naming.NamingException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ParkDAO extends AbstractDAO{


    public static List<String> getParksNamesList() throws NamingException, SQLException {
        Connection conn = null;
        PreparedStatement stmnt = null;
        ResultSet result = null;
        String query = "SELECT name FROM amupark.park;";

        try {
            conn = DataSourceProvider.getDataSource().getConnection();

            stmnt = conn.prepareStatement(query);

            result = stmnt.executeQuery();

            List<String> parkNames = new ArrayList<>();

            while (result.next()) {
                parkNames.add(result.getString(1));
            }
            return parkNames;
        } finally {
            cleaningOperations(stmnt, result, conn);
        }
    }

    public static Park getPark(String parkName) throws SQLException, NamingException{
        Connection conn = null;
        PreparedStatement stmnt = null;
        ResultSet result = null;
        String query = "SELECT * FROM amupark.park WHERE name=?;";
        Park park = null;
        try {

            conn = DataSourceProvider.getDataSource().getConnection();

            stmnt = conn.prepareStatement(query);
            stmnt.setString(1, parkName);

            result = stmnt.executeQuery();

            if (result.next()) {
                park = new Park(result.getString(1), result.getString(2), result.getString(3));
            }
            return park;
        } finally {
            cleaningOperations(stmnt, result, conn);
        }
    }

    public static List<Park> getParksList()  throws NamingException, SQLException {
        Connection conn = null;
        PreparedStatement stmnt = null;
        ResultSet result = null;
        String query = "SELECT * FROM amupark.park;";
        try {

            conn = DataSourceProvider.getDataSource().getConnection();

            stmnt = conn.prepareStatement(query);

            result = stmnt.executeQuery();

            List<Park> parks = new ArrayList<>();

            while (result.next()) {
                parks.add(new Park(result.getString(1), result.getString(2), result.getString(3)));
            }
            return parks;
        } finally {
            cleaningOperations(stmnt, result, conn);
        }
    }

    public static int deleteParkByName(String parkName) throws NamingException, SQLException{
        Connection conn = null;
        PreparedStatement stmnt = null;
        String query = "DELETE FROM amupark.park WHERE name=?;";
        try {

            conn = DataSourceProvider.getDataSource().getConnection();

            stmnt = conn.prepareStatement(query);
            stmnt.setString(1, parkName);

            int result = stmnt.executeUpdate();

            if (result==1){
                return 0;
            }
            else {
                return -1;
            }

        } finally {
            cleaningOperations(stmnt, conn);
        }
    }


    public static int insertPark(Park park) throws NamingException, SQLException{
        Connection conn = null;
        PreparedStatement stmnt = null;
        String query = "INSERT INTO amupark.park VALUES(?, ?, ?);";
        try {

            conn = DataSourceProvider.getDataSource().getConnection();

            if (getPark(park.getName())!=null){

                return -2;

            } else {

                stmnt = conn.prepareStatement(query);
                stmnt.setString(1, park.getName());
                stmnt.setString(2, park.getEmail());
                stmnt.setString(3, park.getAddress());

                int result = stmnt.executeUpdate();

                if (result == 1) {
                    return 0;
                } else {
                    return -1;
                }
            }

        } finally {
            cleaningOperations(stmnt, conn);
        }
    }

    public static int updatePark(String name, Park park) throws NamingException, SQLException{
        Connection conn = null;
        PreparedStatement stmnt = null;
        String query = "UPDATE amupark.park SET email=?, address=? WHERE name=?;";
        try {

            conn = DataSourceProvider.getDataSource().getConnection();

            if (getPark(park.getName())==null){

                return -2;

            } else {

                stmnt = conn.prepareStatement(query);
                stmnt.setString(1, park.getEmail());
                stmnt.setString(2, park.getAddress());
                stmnt.setString(3, park.getName());

                int result = stmnt.executeUpdate();

                if (result == 1) {
                    return 0;
                } else {
                    return -1;
                }
            }

        } finally {
            cleaningOperations(stmnt, conn);
        }
    }
}
