package GroupCreation.rest;

import GroupCreation.dao.GetStudentByIDDAO;
import GroupCreation.dao.GetStudentsByCourseDAO;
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
public final class SearchStudentsByCourseRR extends AbstractRR {

    /**
     * Creates a new REST resource for searching {@code Student}s by salary.
     *
     * @param req the HTTP request.
     * @param res the HTTP response.
     * @param con the connection to the database.
     */
    public SearchStudentsByCourseRR(final HttpServletRequest req, final HttpServletResponse res, Connection con) {
        super(Actions.GET_STUDENTS_BY_COURSEID, req, res, con);
    }


    @Override
    protected void doServe() throws IOException {

        ArrayList<Student> el = null;
        Message m = null;

        try {
            // parse the URI path to extract the salary

            String path = req.getRequestURI();
            path = path.substring(path.lastIndexOf("course") + 7);

            final Long id_s = Long.parseLong(path);

            LogContext.setResource(path);

            // creates a new DAO for accessing the database and searches the Student(s)
            el = new GetStudentsByCourseDAO(con,id_s).access().getOutputParam();
            LOGGER.info("course",id_s);

            if (el != null & el.size() > 0) {
                LOGGER.info("Students of course %d successfully retrieved",id_s);

                res.setStatus(HttpServletResponse.SC_OK);
                new ResourceList(el).toJSON(res.getOutputStream());
            } else if(el.size() == 0){
                LOGGER.error("0 student(s) for the course %d.",id_s);

                m = new Message("0 students for this course.");
                res.setStatus(HttpServletResponse.SC_OK);
                m.toJSON(res.getOutputStream());
            }


            else { // it should not happen
                LOGGER.error("Fatal error while searching student(s) for the course %d.",id_s);

                m = new Message("Errors reading Students for this course.", "E5A1", null);
                res.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                m.toJSON(res.getOutputStream());
            }
        } catch (IndexOutOfBoundsException | NumberFormatException ex) {
            LOGGER.warn("Cannot search Student(s): wrong format for URI /student/course/{id}.", ex);

            m = new Message("Cannot search Student(s): wrong format for URI /student/course/{id}.", "E4A7",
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
