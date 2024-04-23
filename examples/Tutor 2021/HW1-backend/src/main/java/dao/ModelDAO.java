package dao;

import com.sun.corba.se.pept.transport.ConnectionCache;
import resource.Model;
import resource.Ride;
import utils.DataSourceProvider;

import javax.naming.NamingException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ModelDAO extends AbstractDAO{

    public static Model getModelByName(String name) throws SQLException, NamingException {
        Connection conn = null;
        PreparedStatement stmnt = null;
        ResultSet result = null;
        try {
            conn = DataSourceProvider.getDataSource().getConnection();

            String query = "SELECT * FROM amupark.model WHERE name=?;";


            stmnt = conn.prepareStatement(query);
            stmnt.setString(1, name);

            result = stmnt.executeQuery();

            Model model = null;

            if (result.next()) {
                model = new Model(result.getString(1), result.getString(2));
            }
            return  model;

        } finally {
            cleaningOperations(stmnt, result, conn);
        }
    }

    public static List<String> getModelNamesList() throws NamingException, SQLException{
        Connection conn = null;
        PreparedStatement stmnt = null;
        ResultSet result = null;
        try {
            conn = DataSourceProvider.getDataSource().getConnection();

            String query = "SELECT name FROM amupark.model;";


            stmnt = conn.prepareStatement(query);

            result = stmnt.executeQuery();

            List<String> modelNames = new ArrayList<>();

            while (result.next()) {
                modelNames.add(result.getString(1));
            }
            return modelNames;

        } finally {
            cleaningOperations(stmnt, result, conn);
        }
    }


    public static int insertModel(Model model) throws NamingException, SQLException{
        Connection conn = null;
        PreparedStatement stmnt = null;

        try {

            if (getModelByName(model.getName())!=null){
                return  -2;
            }

            conn = DataSourceProvider.getDataSource().getConnection();

            String query = "INSERT INTO amupark.model VALUES(?, ?);";


            stmnt = conn.prepareStatement(query);
            stmnt.setString(1, model.getName());
            stmnt.setString(2, model.getDescription());


            int result = stmnt.executeUpdate();
            if (result==1){
                return 0;
            } else {
                return -1;
            }
        } finally {
            cleaningOperations(stmnt, conn);
        }
    }

    public static int updateModel(String modelName, Model model) throws NamingException, SQLException{
        Connection conn = null;
        PreparedStatement stmnt = null;

        try {


            conn = DataSourceProvider.getDataSource().getConnection();

            String query = "UPDATE amupark.model SET description=? WHERE name=?;";


            stmnt = conn.prepareStatement(query);
            stmnt.setString(1, model.getDescription());
            stmnt.setString(2, modelName);


            int result = stmnt.executeUpdate();
            if (result==1){
                return 0;
            } else if (result==0) {
                return -2;
            } else{
                return -1;
            }
        } finally {
            cleaningOperations(stmnt, conn);
        }
    }

    public static int deleteModel(String modelName) throws NamingException, SQLException{
        Connection conn = null;
        PreparedStatement stmnt = null;

        try {


            conn = DataSourceProvider.getDataSource().getConnection();

            String query = "DELETE FROM amupark.model WHERE name=?;";


            stmnt = conn.prepareStatement(query);
            stmnt.setString(1, modelName);


            int result = stmnt.executeUpdate();
            if (result==1){
                return 0;
            } else if (result==0) {
                return -2;
            } else{
                return -1;
            }
        } finally {
            cleaningOperations(stmnt, conn);
        }
    }
}
