package servlet;

import dao.SchemaDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONObject;
import utils.ErrorCode;

import javax.naming.NamingException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class SchemaServlet extends AbstractServlet {


    public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

        try {
            String op = req.getRequestURI();
            op = op.substring(op.lastIndexOf("schema") + 7);
            boolean error = false;
            List<String> resource = null;
            switch(op){
                case "roles/":
                    resource = SchemaDAO.getEnumerationValues("amupark.roles");
                    break;
                case "sessiontypes/":
                    resource = SchemaDAO.getEnumerationValues("amupark.sessiontypes");
                    break;
                case "eventcategories/":
                    resource = SchemaDAO.getEnumerationValues("amupark.eventcategories");
                    break;
                case "devicetypes/":
                    resource = SchemaDAO.getEnumerationValues("amupark.devicetypes");
                    break;
                default:
                    error = true;
                    ErrorCode ec = ErrorCode.OPERATION_UNKNOWN;
                    writeError(res, ec);
                    break;
            }
            if (!error){
                res.setContentType("application/json");
                JSONObject resJSON = new JSONObject();
                resJSON.put("data", resource);
                res.getWriter().write(resJSON.toString());
            }
        } catch (SQLException | NamingException e){
            ErrorCode ec = ErrorCode.INTERNAL_ERROR;
            writeError(res, ec);
            logger.error("stacktrace:", e);
        }
    }
}
