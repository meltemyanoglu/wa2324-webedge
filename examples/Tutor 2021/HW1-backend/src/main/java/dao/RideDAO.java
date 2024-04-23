package dao;

import resource.Ride;
import servlet.AbstractServlet;
import utils.DataSourceProvider;

import javax.naming.NamingException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RideDAO extends AbstractDAO {

    public static Ride getRideById(int rideid) throws SQLException, NamingException {

        PreparedStatement stmnt = null;
        ResultSet result = null;
        Connection conn = null;
        try{
            conn = DataSourceProvider.getDataSource().getConnection();

            String query = "SELECT * FROM amupark.ride WHERE rideid=?;";


            stmnt = conn.prepareStatement(query);
            stmnt.setInt(1, rideid);

            result = stmnt.executeQuery();

            Ride ride = null;

            if (result.next()) {
                ride = new Ride(result.getInt(1), result.getString(2), result.getString(3), result.getString(4));
            }
            return ride;
        } finally {
            cleaningOperations(stmnt, result, conn);
        }
    }

    public static List<Integer> getRideIds() throws SQLException, NamingException{
        PreparedStatement stmnt = null;
        ResultSet result = null;
        Connection conn = null;
        try {
            conn = DataSourceProvider.getDataSource().getConnection();


            String query = "SELECT rideid FROM amupark.ride";


            stmnt = conn.prepareStatement(query);
            result = stmnt.executeQuery();

            List<Integer> rideIds = new ArrayList<>();

            while (result.next()) {
                rideIds.add(result.getInt(1));
            }
            return rideIds;
        } finally {
            cleaningOperations(stmnt, result, conn);
        }
    }


    public static List<Ride> getRidesByPark(String parkid) throws SQLException, NamingException {

        PreparedStatement stmnt = null;
        ResultSet result = null;
        Connection conn = null;
        try {
            conn = DataSourceProvider.getDataSource().getConnection();


            String query = "SELECT * FROM amupark.ride WHERE parkid=?;";


            stmnt = conn.prepareStatement(query);
            stmnt.setString(1, parkid);

            result = stmnt.executeQuery();

            List<Ride> rides = new ArrayList<>();

            while (result.next()) {
                rides.add(new Ride(result.getInt(1), result.getString(2), result.getString(3), result.getString(4)));
            }
            return rides;
        }finally {
            cleaningOperations(stmnt, result, conn);
        }
    }

    public static int deleteRide(int rideid) throws SQLException, NamingException {
        Connection conn = null;
        PreparedStatement stmnt = null;
        String query = "DELETE FROM amupark.ride WHERE rideid=?;";
        try {

            conn = DataSourceProvider.getDataSource().getConnection();

            stmnt = conn.prepareStatement(query);
            stmnt.setInt(1, rideid);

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


    public static int insertRide(Ride ride) throws SQLException, NamingException{
        Connection conn = null;
        PreparedStatement stmnt = null;
        ResultSet resultSet = null;
        String query = "INSERT INTO amupark.ride (description, parkid, modelid) VALUES (?, ?, ?);";
        try {

            if (!(getRideById(ride.getRideid())==null)){
                return -2;
            }

            if(ParkDAO.getPark(ride.getParkid())==null){
                return -3;
            }

            if(ModelDAO.getModelByName(ride.getModelid())==null){
                return -4;
            }

            conn = DataSourceProvider.getDataSource().getConnection();

            stmnt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);

            stmnt.setString(1, ride.getDescription());
            stmnt.setString(2, ride.getParkid());
            stmnt.setString(3, ride.getModelid());
            int result = stmnt.executeUpdate();


            if (result==1){
                resultSet = stmnt.getGeneratedKeys();
                resultSet.next();
                return resultSet.getInt(1);
            }
            else {
                return -1;
            }

        } finally {
            cleaningOperations(stmnt, resultSet, conn);
        }
    }

    public static List<Integer> getRidesIdListByPark(String parkid) throws SQLException, NamingException {

        PreparedStatement stmnt = null;
        ResultSet result = null;
        Connection conn = null;
        try {
            conn = DataSourceProvider.getDataSource().getConnection();


            String query = "SELECT rideid FROM amupark.ride WHERE parkid=?;";


            stmnt = conn.prepareStatement(query);
            stmnt.setString(1, parkid);

            result = stmnt.executeQuery();

            List<Integer> rideIds = new ArrayList<>();

            while (result.next()) {
                rideIds.add(result.getInt(1));
            }
            return rideIds;
        }finally {
            cleaningOperations(stmnt, result, conn);
        }
    }

    public static int updateRide(int rideid, Ride ride) throws SQLException, NamingException{
        Connection conn = null;
        PreparedStatement stmnt = null;
        String query = "UPDATE amupark.ride SET description=?, parkid=?, modelid=? WHERE rideid=?;";
        try {

            if (getRideById(ride.getRideid())==null){
                return -2;
            }

            if(ParkDAO.getPark(ride.getParkid())==null){
                return -3;
            }

            if(ModelDAO.getModelByName(ride.getModelid())==null){
                return -4;
            }

            conn = DataSourceProvider.getDataSource().getConnection();

            stmnt = conn.prepareStatement(query);
            stmnt.setString(1, ride.getDescription());
            stmnt.setString(2, ride.getParkid());
            stmnt.setString(3, ride.getModelid());
            stmnt.setInt(4, rideid);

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
}
