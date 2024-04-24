package dao;

import resource.User;
import utils.DataSourceProvider;

import javax.naming.NamingException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserDAO extends AbstractDAO{

    public static int authenticateUser(User u) throws SQLException, NamingException {
        /*
        authenticateUser verify that, given a User u, exists a tuple in the
        amupark.account table with the email associated to u and the password coincides
        input:
           User u: user to be authenticated
        output:
            int authenticationResult: 0 if the email exists and email
                                      and password coincide -1 else
         */


        //for the dao, methods are all very similar

        //declare resources to connect ot the database
        Connection conn = null;
        PreparedStatement stmnt = null;
        ResultSet result = null;
        try {
            //use the data source provider to get the connection
            conn = DataSourceProvider.getDataSource().getConnection();


            //write the string that can be used by the "prepareStatement" method
            String query = "SELECT * FROM amupark.account WHERE email=? AND password=md5(?);";

            //prepare the statement
            stmnt = conn.prepareStatement(query);
            stmnt.setString(1, u.getEmail());
            stmnt.setString(2, u.getPassword());


            //execute the query
            result = stmnt.executeQuery();

            //handle the results of the query
            int authenticationResult = -1;

            if (result.next()) {
                authenticationResult = 0;

            }

            return authenticationResult;
        } finally {
            //close all the possible resources
            cleaningOperations(stmnt, result, conn);
        }
    }


    public static User getUser(String email) throws SQLException, NamingException {

        Connection conn = null;
        PreparedStatement stmnt = null;
        ResultSet result = null;
        try {
            conn = DataSourceProvider.getDataSource().getConnection();

            String query = "SELECT email, first_name, last_name, role FROM amupark.account WHERE email=?;";


            stmnt = conn.prepareStatement(query);
            stmnt.setString(1, email);

            result = stmnt.executeQuery();


            User u = null;
            if (result.next()) {
                u = new User(result.getString(1), result.getString(2), result.getString(3), result.getString(4));
            }

            return u;
        } finally {
            cleaningOperations(stmnt, result, conn);
        }
    }


    public static int registerUser(User u) throws NamingException, SQLException {

        Connection conn = null;
        PreparedStatement stmnt = null;

        try {
            conn = DataSourceProvider.getDataSource().getConnection();
            String query = "INSERT INTO amupark.account VALUES (?, md5(?), ?, ?, ?::amupark.roles);";

            stmnt = conn.prepareStatement(query);
            stmnt.setString(1, u.getEmail());
            stmnt.setString(2, u.getPassword());
            stmnt.setString(3, u.getFirst_name());
            stmnt.setString(4, u.getLast_name());
            stmnt.setString(5, u.getRole());

            int result = stmnt.executeUpdate();

            if (result == 1) {
                return 0;
            } else {
                return -1;
            }
        } finally {
            cleaningOperations(stmnt, conn);
        }
    }

    public static int deleteUser(String email) throws SQLException, NamingException {
        Connection conn = null;
        PreparedStatement stmnt = null;

        try {
            User u = getUser(email);
            if (u == null) {
                return -1;
            }

            conn = DataSourceProvider.getDataSource().getConnection();

            String query = "DELETE FROM amupark.account WHERE email=?;";

            stmnt = conn.prepareStatement(query);
            stmnt.setString(1, email);

            int result = stmnt.executeUpdate();


            if (result == 1) {
                return 0;
            } else {
                return -2;
            }
        } finally {
            cleaningOperations(stmnt, conn);
        }
    }

    public static List<String> getUsersEmailList() throws SQLException, NamingException {
        PreparedStatement stmnt = null;
        ResultSet result = null;
        Connection conn= null;
        try {
            conn = DataSourceProvider.getDataSource().getConnection();

            String query = "SELECT email FROM amupark.account;";


            stmnt = conn.prepareStatement(query);

            result = stmnt.executeQuery();

            List<String> emails = new ArrayList<>();

            while (result.next()) {
                emails.add(result.getString(1));
            }
            stmnt.close();
            result.close();
            conn.close();
            return emails;
        } finally {
            cleaningOperations(stmnt, result, conn);
        }
    }


    public static int updateUserNoPassword(String email, User u) throws SQLException, NamingException {
        PreparedStatement stmnt = null;
        Connection conn= null;
        try {
            conn = DataSourceProvider.getDataSource().getConnection();

            String query = "UPDATE amupark.account SET email=?, first_name=?, last_name=?, role=?::amupark.roles WHERE email=?;";

            stmnt = conn.prepareStatement(query);
            stmnt.setString(1, u.getEmail());
            stmnt.setString(2, u.getFirst_name());
            stmnt.setString(3, u.getLast_name());
            stmnt.setString(4, u.getRole());
            stmnt.setString(5, email);


            int updateResult = stmnt.executeUpdate();
            if (updateResult == 1) {
                return 0;
            } else {
                return -1;
            }
        } finally {
            cleaningOperations(stmnt, conn);
        }
    }
}
