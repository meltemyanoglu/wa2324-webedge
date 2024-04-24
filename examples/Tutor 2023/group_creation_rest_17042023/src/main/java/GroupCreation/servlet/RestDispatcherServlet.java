package GroupCreation.servlet;

import GroupCreation.rest.*;
import GroupCreation.resource.*;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Objects;


public final class RestDispatcherServlet extends AbstractDatabaseServlet {

    /**
     * The JSON UTF-8 MIME media type
     */
    private static final String JSON_UTF_8_MEDIA_TYPE = "application/json; charset=utf-8";

    @Override
    protected void service(final HttpServletRequest req, final HttpServletResponse res) throws IOException {

        LogContext.setIPAddress(req.getRemoteAddr());

        final OutputStream out = res.getOutputStream();

        try {

            // if the requested resource was an Student, delegate its processing and return
            if (processStudent(req, res)) {
                return;
            }


            // if none of the above process methods succeeds, it means an unknown resource has been requested
            LOGGER.warn("Unknown resource requested: %s.", req.getRequestURI());

            final Message m = new Message("Unknown resource requested.", "E4A6",
                    String.format("Requested resource is %s.", req.getRequestURI()));
            res.setStatus(HttpServletResponse.SC_NOT_FOUND);
            res.setContentType(JSON_UTF_8_MEDIA_TYPE);
            m.toJSON(out);
        } catch (Throwable t) {
            LOGGER.error("Unexpected error while processing the REST resource.", t);

            final Message m = new Message("Unexpected error.", "E5A1", t.getMessage());
            res.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            m.toJSON(out);
        } finally {

            // ensure to always flush and close the output stream
            if (out != null) {
                out.flush();
                out.close();
            }

            LogContext.removeIPAddress();
        }
    }


    /**
     * Checks whether the request if for an {@link Student} resource and, in case, processes it.
     *
     * @param req the HTTP request.
     * @param res the HTTP response.
     *
     * @return {@code true} if the request was for an {@code Employee}; {@code false} otherwise.
     *
     * @throws Exception if any error occurs.
     */
    private boolean processStudent(final HttpServletRequest req, final HttpServletResponse res) throws Exception {

        final String method = req.getMethod();

        String path = req.getRequestURI();
        Message m = null;

        // the requested resource was not a student
        if (path.lastIndexOf("rest/student/") <= 0) {
            return false;
        }

        // strip everything until after the /employee
        path = path.substring(path.lastIndexOf("student/") + 8);

        // I can have multiple paths. Split on "/"
        String[] splitted_path = path.split("/");



        // the request URI is: /student
        // if method GET, list students
        if (path.length() == 0) {

            switch (method) {
                case "GET":
                    new ListStudentsRR(req, res, getConnection()).serve();
                    break;
                default:
                    LOGGER.warn("Unsupported operation for URI /student: %s.", method);

                    m = new Message("Unsupported operation for URI /student.", "E4A5",
                            String.format("Requested operation %s.", method));
                    res.setStatus(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
                    m.toJSON(res.getOutputStream());
                    break;
            }
        } else if (path.contains("course")) {
            // the request URI is: /student/course/{id} --> print students given a courseid
            path = path.substring(path.lastIndexOf("course") + 6);

            if (path.length() == 0 || path.equals("/")) {
                LOGGER.warn("Wrong format for URI /student/course/{id}: no {id} specified. Requested URI: %s.", req.getRequestURI());

                m = new Message("Wrong format for URI /student/course/{id}: no {id} specified.", "E4A7",
                        String.format("Requested URI: %s.", req.getRequestURI()));
                res.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                m.toJSON(res.getOutputStream());
            } else {
                switch (method) {
                    case "GET":
                        new SearchStudentsByCourseRR(req, res, getConnection()).serve();

                        break;
                    default:
                        LOGGER.warn("Unsupported operation for URI /student/course/{id}: %s.", method);

                        m = new Message("Unsupported operation for URI /student/course/{id}.", "E4A5",
                                String.format("Requested operation %s.", method));
                        res.setStatus(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
                        m.toJSON(res.getOutputStream());
                        break;
                }

            }
        }else if(!path.contains("/")){
            // the request URI is: /student/{id}

            switch (method) {
                case "GET":
                    new SearchStudentsByIDRR(req, res, getConnection()).serve();

                    break;
                default:
                    LOGGER.warn("Unsupported operation for URI /student/{id}: %s.", method);

                    m = new Message("Unsupported operation for URI /student/{id}.", "E4A5",
                            String.format("Requested operation %s.", method));
                    res.setStatus(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
                    m.toJSON(res.getOutputStream());
                    break;
            }


        }
        else if(splitted_path.length == 2){
            // the request URI is: /student/{course_id}/{group_name}
            switch (method) {
                case "GET":
                    new SearchStudentsByGroupRR(req, res, getConnection()).serve();

                    break;
                case "POST":
                    new AddStudentToGroupRR(req, res, getConnection()).serve();

                    break;
                default:
                    LOGGER.warn("Unsupported operation for URI /student/{course_id}/{group_name}: %s.", method);

                    m = new Message("Unsupported operation for URI /student/{course_id}/{group_name}.", "E4A5",
                            String.format("Requested operation %s.", method));
                    res.setStatus(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
                    m.toJSON(res.getOutputStream());
                    break;
            }
        }
        else if(splitted_path.length == 3){
            // the request URI is: /student/{course_id}/{group_name}/{id}
            switch (method) {
                case "DELETE":
                    new DeleteStudentFromGroupRR(req, res, getConnection()).serve();
                    break;

                default:
                    LOGGER.warn("Unsupported operation for URI /student/{course_id}/{group_name}/{id}: %s.", method);

                    m = new Message("Unsupported operation for URI /student/{course_id}/{group_name}/{id}.", "E4A5",
                            String.format("Requested operation %s.", method));
                    res.setStatus(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
                    m.toJSON(res.getOutputStream());
                    break;
            }
        }


        return true;

    }
}
