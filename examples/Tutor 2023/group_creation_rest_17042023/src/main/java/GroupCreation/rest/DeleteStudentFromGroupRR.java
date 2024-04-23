package GroupCreation.rest;

import GroupCreation.dao.AddStudentToGroupDAO;
import GroupCreation.dao.DeleteMemberFromGroupDAO;
import GroupCreation.resource.Actions;
import GroupCreation.resource.Message;
import GroupCreation.resource.Student;
import GroupCreation.servlet.LogContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

/**
 * A REST resource for searching {@link Student}s by salary.
 *
 * @author Nicola Ferro (ferro@dei.unipd.it)
 * @version 1.00
 * @since 1.00
 */
public final class DeleteStudentFromGroupRR extends AbstractRR {

    /**
     * Creates a new REST resource for searching {@code Student}s by salary.
     *
     * @param req the HTTP request.
     * @param res the HTTP response.
     * @param con the connection to the database.
     */
    public DeleteStudentFromGroupRR(final HttpServletRequest req, final HttpServletResponse res, Connection con) {
        super(Actions.ADD_STUDENT_TO_GROUP, req, res, con);
    }


    @Override
    protected void doServe() throws IOException {

        Student el = null;
        Message m = null;

        try {
            // parse the URI path to extract the salary

            String path = req.getRequestURI();
            path = path.substring(path.lastIndexOf("student") + 8);
            String course = path.split("/")[0];
            String group = path.split("/")[1];
            Long stud = Long.parseLong(path.split("/")[2]);
            Long courseid = Long.parseLong(path.split("/")[0]);
            LogContext.setResource(path);
            LogContext.setResource(path.split("/")[2]);

            // creates a new DAO for accessing the database and stores the employee
            el = new DeleteMemberFromGroupDAO(con, group,courseid,stud).access().getOutputParam();


            // creates a new DAO for accessing the database and searches the Student(s)

            if (el != null ) {
                LOGGER.info("Student for the course %d and group %s successfully deleted",course, group);

                res.setStatus(HttpServletResponse.SC_OK);
                el.toJSON(res.getOutputStream());
            }

            else { // it should not happen
                LOGGER.error("Fatal error while deleting Student(s) %d.,",course,group);

                m = new Message("Student not found.", "E5A1", null);
                res.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                m.toJSON(res.getOutputStream());
            }
        } catch (IndexOutOfBoundsException | NumberFormatException ex) {
            LOGGER.warn("Cannot search Student(s): wrong format for URI /student/{course_id}/{name}/{id}.", ex);

            m = new Message("Cannot search Student(s): wrong format for URI /student/{course_id}/{name}/{id}.", "E4A7",
                    ex.getMessage());
            res.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            m.toJSON(res.getOutputStream());
        } catch (SQLException ex) {
            LOGGER.error("Cannot delete the Student(s): unexpected database error.", ex);

            m = new Message("Cannot delete the Student(s): unexpected database error.", "E5A1", ex.getMessage());
            res.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            m.toJSON(res.getOutputStream());
        }
    }


}
