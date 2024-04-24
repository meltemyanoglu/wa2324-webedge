package dao;

import utils.DataSourceProvider;

import javax.naming.NamingException;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SchemaDAO extends AbstractDAO{

    public static List<String> getEnumerationValues(String enumeration) throws SQLException, NamingException {

        Connection conn = null;
        PreparedStatement stmnt = null;
        ResultSet result = null;
        try {
            DataSource ds = DataSourceProvider.getDataSource();
            conn = ds.getConnection();
            String query;
            switch (enumeration) {
                case "amupark.roles":
                    query = "SELECT unnest(enum_range(NULL::amupark.roles));";
                    break;
                case "amupark.eventcategories":
                    query = "SELECT unnest(enum_range(NULL::amupark.eventcategories));";
                    break;
                case "amupark.devicetypes":
                    query = "SELECT unnest(enum_range(NULL::amupark.devicetypes));";
                    break;
                case "amupark.sessiontypes":
                    query = "SELECT unnest(enum_range(NULL::amupark.sessiontypes));";
                    break;
                default:
                    return null;
            }

            stmnt = conn.prepareStatement(query);
            result = stmnt.executeQuery();


            List<String> enumValues = new ArrayList<>();

            while (result.next()) {
                enumValues.add(result.getString(1));
            }

            return enumValues;
        } finally {
            cleaningOperations(stmnt, result, conn);
        }
    }
}
