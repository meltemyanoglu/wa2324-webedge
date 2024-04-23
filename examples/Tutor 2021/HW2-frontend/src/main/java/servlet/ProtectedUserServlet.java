package servlet;

import dao.SchemaDAO;
import dao.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONObject;
import resource.User;
import utils.ErrorCode;

import javax.jws.soap.SOAPBinding;
import javax.naming.NamingException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class ProtectedUserServlet  extends AbstractServlet{

    final Logger logger = LogManager.getLogger(UserServlet.class);


    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {


        try {
            String op = req.getParameter("operation");

            if (op == null){
                String email = req.getParameter("email");
                if (email == null || email.equals("")) {
                    ErrorCode ec = ErrorCode.EMAIL_MISSING;
                    res.setStatus(ec.getHTTPCode());
                    writeError(res, ec);
                } else {
                    res.setContentType("application/json");
                    JSONObject resJSON = new JSONObject();
                    resJSON.put("data", UserDAO.getUser(email).toJSON());
                    res.getWriter().write(resJSON.toString());
                }
            } else if (op.equals("list")){
                List<String> uList= UserDAO.getUsersEmailList();
                JSONObject resJSON = new JSONObject();
                resJSON.put("emails_list", uList);
                res.setContentType("application/json");
                res.getWriter().write(resJSON.toString());
            } else{
                writeError(res, ErrorCode.OPERATION_UNKNOWN);
            }

        } catch (NamingException | SQLException e) {
            writeError(res, ErrorCode.INTERNAL_ERROR);
            logger.error("stacktrace:", e);
        }

    }


    @Override
    public  void doDelete(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        deletionOperations(req, res);
    }


    public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String op = req.getParameter("operation");
        switch (op){
            case "update":
                updateOperations(req, res);
                break;
            default:
                writeError(res, ErrorCode.OPERATION_UNKNOWN);
                logger.warn("user requested operation "+op);
        }
    }


    public void deletionOperations(HttpServletRequest req, HttpServletResponse res) throws IOException {

        try {
            String email = req.getParameter("email");
            if(email==null){
                writeError(res, ErrorCode.EMAIL_MISSING);
            }
            else {
                int deletionResult = UserDAO.deleteUser(email);
                if (deletionResult == 0) {
                    res.setStatus(HttpServletResponse.SC_OK);
                    JSONObject resJSON = new JSONObject();
                    resJSON.put("success", "user removed");
                    res.setContentType("application/json");
                    res.getWriter().write(resJSON.toString());
                } else if (deletionResult == -1) {
                    writeError(res, ErrorCode.DELETED_USER_NOT_PRESENT);
                } else {
                    writeError(res, ErrorCode.INTERNAL_ERROR);
                    logger.error("problem with deleting user " + email);
                }
            }
        } catch (IOException | NamingException | SQLException e){
            writeError(res, ErrorCode.INTERNAL_ERROR);
            logger.error("stacktrace:", e);
        }
    }


    public void updateOperations(HttpServletRequest req, HttpServletResponse res) throws IOException {
        try{
            String email = req.getParameter("email");
            String first_name = req.getParameter("first_name");
            String last_name = req.getParameter("last_name");
            String role = req.getParameter("role");
            if(email==null){
                writeError(res, ErrorCode.EMAIL_MISSING);
            }
            else if(first_name==null|| first_name.equals("")||
                        last_name==null|| last_name.equals("")||
                        role==null|| role.equals("")){
                    writeError(res, ErrorCode.EMPTY_INPUT_FIELDS);
            } else {
                //is role admissible?
                List<String> roles = SchemaDAO.getEnumerationValues("amupark.roles");
                if (roles == null) {
                    writeError(res, ErrorCode.INTERNAL_ERROR);
                }
                else if (!roles.contains(role)){
                    writeError(res, ErrorCode.UNRECOGNIZED_ROLE);
                } else {
                    User new_u = new User(email, first_name, last_name, role);
                    int updateResult = UserDAO.updateUserNoPassword(email, new_u);
                    if (updateResult==0){
                        res.setStatus(HttpServletResponse.SC_OK);
                    } else{
                        writeError(res, ErrorCode.INTERNAL_ERROR);
                    }

                }

            }


        } catch (SQLException | NamingException e) {
            writeError(res, ErrorCode.INTERNAL_ERROR);
            logger.error("stacktrace:", e);
        }
    }
}
