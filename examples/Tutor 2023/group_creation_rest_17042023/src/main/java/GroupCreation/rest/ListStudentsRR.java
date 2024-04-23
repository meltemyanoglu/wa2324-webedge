package GroupCreation.rest;

import GroupCreation.resource.*;
import GroupCreation.dao.*;
import GroupCreation.servlet.*;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.EOFException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

/**
 * A REST resource for searching {@link Student}s by salary.
 *
 * @author Nicola Ferro (ferro@dei.unipd.it)
 * @version 1.00
 * @since 1.00
 */
public final class ListStudentsRR extends AbstractRR {

    /**
     * Creates a new REST resource for searching {@code Student}s.
     *
     * @param req the HTTP request.
     * @param res the HTTP response.
     * @param con the connection to the database.
     */
    public ListStudentsRR(final HttpServletRequest req, final HttpServletResponse res, Connection con) {
        super(Actions.LIST_STUDENTS, req, res, con);
    }


    @Override
    protected void doServe() throws IOException {

        ArrayList<Student> el = null;
        Message m = null;

        try {
            // parse the URI path to extract the salary


            LogContext.setResource("students");

            // creates a new DAO for accessing the database and searches the Student(s)
            el = new ListStudentsDAO(con).access().getOutputParam();
            LOGGER.info("students {}",el);

            if (el != null) {
                LOGGER.info("Student(s) successfully retrieved");

                res.setStatus(HttpServletResponse.SC_OK);
                new ResourceList(el).toJSON(res.getOutputStream());
            } else { // it should not happen
                LOGGER.error("Fatal error while searching Student(s).");

                m = new Message("Cannot search Student(s): unexpected error.", "E5A1", null);
                res.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                m.toJSON(res.getOutputStream());
            }
        } catch (IndexOutOfBoundsException | NumberFormatException ex) {
            LOGGER.warn("Cannot search Student(s): wrong format for URI /student/.", ex);

            m = new Message("Cannot search Student(s): wrong format for URI /student/.", "E4A7",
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
