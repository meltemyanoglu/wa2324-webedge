package GroupCreation.rest;

import GroupCreation.dao.GetStudentByIDDAO;
import GroupCreation.dao.ListStudentsDAO;
import GroupCreation.resource.Actions;
import GroupCreation.resource.Message;
import GroupCreation.resource.ResourceList;
import GroupCreation.resource.Student;
import GroupCreation.servlet.LogContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 * A REST resource for searching {@link Student}s by salary.
 *
 * @author Nicola Ferro (ferro@dei.unipd.it)
 * @version 1.00
 * @since 1.00
 */
public final class SearchStudentsByIDRR extends AbstractRR {

    /**
     * Creates a new REST resource for searching {@code Student}s by salary.
     *
     * @param req the HTTP request.
     * @param res the HTTP response.
     * @param con the connection to the database.
     */
    public SearchStudentsByIDRR(final HttpServletRequest req, final HttpServletResponse res, Connection con) {
        super(Actions.GET_STUDENT_BY_ID, req, res, con);
    }


    @Override
    protected void doServe() throws IOException {

        Student el = null;
        Message m = null;

        try {
            // parse the URI path to extract the salary

            String path = req.getRequestURI();
            path = path.substring(path.lastIndexOf("student") + 8);

            final Long id_s = Long.parseLong(path);

            LogContext.setResource(path);

            // creates a new DAO for accessing the database and searches the Student(s)
            el = new GetStudentByIDDAO(con,id_s).access().getOutputParam();
            LOGGER.info("student",id_s);

            if (el != null) {
                LOGGER.info("Student %d successfully retrieved",id_s);

                res.setStatus(HttpServletResponse.SC_OK);
                el.toJSON(res.getOutputStream());
            } else { // it should not happen
                LOGGER.error("Fatal error while searching Student(s) %d.",id_s);

                m = new Message("Student not found.", "E5A1", null);
                res.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                m.toJSON(res.getOutputStream());
            }
        } catch (IndexOutOfBoundsException | NumberFormatException ex) {
            LOGGER.warn("Cannot search Student(s): wrong format for URI /student/{id}.", ex);

            m = new Message("Cannot search Student(s): wrong format for URI /student/{id}.", "E4A7",
                    ex.getMessage());
            res.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            m.toJSON(res.getOutputStream());
        } catch (SQLException ex) {
            LOGGER.error("Cannot search Student(s): unexpected database error.", ex);

            m = new Message("Cannot search Student(s): unexpected database error.", "E5A1", ex.getMessage());
            res.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            m.toJSON(res.getOutputStream());
        }
    }


}
