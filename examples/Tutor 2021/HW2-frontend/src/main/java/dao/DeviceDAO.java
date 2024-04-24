package dao;

import resource.Device;
import utils.DataSourceProvider;

import javax.naming.NamingException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DeviceDAO extends AbstractDAO{

    public static Device getDevice(int deviceid) throws SQLException, NamingException {
        Device device = null;
        Connection conn = null;
        PreparedStatement stmnt = null;
        ResultSet resultSet = null;
        String query = "SELECT * FROM amupark.device WHERE deviceid=?";
        try {
            conn = DataSourceProvider.getDataSource().getConnection();
            stmnt = conn.prepareStatement(query);
            stmnt.setInt(1, deviceid);

            resultSet = stmnt.executeQuery();

            if (resultSet.next()){
                device = new Device(resultSet.getInt(1),
                                    resultSet.getString(2),
                                    resultSet.getString(3),
                                    resultSet.getString(4),
                                    resultSet.getInt(5));
            }
            return device;

        } finally {
            cleaningOperations(stmnt, resultSet, conn);
        }
    }



    public static List<Integer> getDevicesIdsByRide(int rideid) throws SQLException, NamingException {
        Connection conn = null;
        PreparedStatement stmnt = null;
        ResultSet resultSet = null;
        List<Integer> deviceids = new ArrayList<>();
        String query = "SELECT deviceid FROM amupark.device WHERE rideid=?";
        try {
            conn = DataSourceProvider.getDataSource().getConnection();
            stmnt = conn.prepareStatement(query);
            stmnt.setInt(1, rideid);


            resultSet = stmnt.executeQuery();

            while (resultSet.next()){
                deviceids.add(resultSet.getInt(1));
            }

            return deviceids;
        } finally {
            cleaningOperations(stmnt, resultSet, conn);
        }
    }


    public static int deleteDevice(int deviceid) throws SQLException, NamingException {
        Connection conn = null;
        PreparedStatement stmnt = null;
        String query = "DELETE FROM amupark.device WHERE deviceid=?";
        try {



            conn = DataSourceProvider.getDataSource().getConnection();
            stmnt = conn.prepareStatement(query);
            stmnt.setInt(1, deviceid);



            int resultDeletion = stmnt.executeUpdate();

            if (resultDeletion==1){
                return 0;
            } else {
                return -1;
            }
        } finally {
            cleaningOperations(stmnt, conn);
        }


    }

    public static int updateDevice(int deviceid, Device device) throws SQLException, NamingException {
        Connection conn = null;
        PreparedStatement stmnt = null;
        String query = "UPDATE amupark.device SET name=?, description=?, type=?::amupark.devicetypes, rideid=?  WHERE deviceid=?";
        try {

            if(getDevice(deviceid)==null){
                return -2;
            }
            if(RideDAO.getRideById(device.getRideid())==null){
                return -3;
            }

            conn = DataSourceProvider.getDataSource().getConnection();
            stmnt = conn.prepareStatement(query);
            stmnt.setString(1, device.getName());
            stmnt.setString(2, device.getDescription());
            stmnt.setString(3, device.getType());
            stmnt.setInt(4, device.getRideid());
            stmnt.setInt(5, deviceid);


            int resultUpdate = stmnt.executeUpdate();

            if (resultUpdate==1){
                return 0;
            } else {
                return -1;
            }
        } finally {
            cleaningOperations(stmnt, conn);
        }
    }

    public static int insertDevice(Device device)  throws SQLException, NamingException {
        Connection conn = null;
        PreparedStatement stmnt = null;
        String query = "INSERT INTO amupark.device(name, description, type, rideid) VALUES(?, ?, ?::amupark.devicetypes, ?)";
        try {

            if(RideDAO.getRideById(device.getRideid())==null){
                return -2;
            }

            conn = DataSourceProvider.getDataSource().getConnection();
            stmnt = conn.prepareStatement(query);
            stmnt.setString(1, device.getName());
            stmnt.setString(2, device.getDescription());
            stmnt.setString(3, device.getType());
            stmnt.setInt(4, device.getRideid());


            int resultUpdate = stmnt.executeUpdate();

            if (resultUpdate==1){
                return 0;
            } else {
                return -1;
            }
        } finally {
            cleaningOperations(stmnt, conn);
        }
    }

}
