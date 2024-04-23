package GroupCreation.servlet;

import GroupCreation.dao.CreateGroupDAO;
import GroupCreation.dao.GetStudentsWithGroupDAO;
import GroupCreation.resource.Actions;
import GroupCreation.resource.Group;
import GroupCreation.resource.Student;
import GroupCreation.resource.Message;
import jakarta.activation.MimeTypeParseException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import GroupCreation.utils.*;
import org.apache.logging.log4j.message.StringFormattedMessage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

@WebServlet(name = "GroupServlet", value = "/group/*")
@MultipartConfig
public class GroupServlet extends AbstractDatabaseServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//        searchOperations(request, response);


    }
//    public void searchOperations(HttpServletRequest request, HttpServletResponse response)
//            throws IOException,ServletException{
//        request.getRequestDispatcher("/home").forward(request, response);
//    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String op = request.getRequestURI();
        //remove everything prior to /user/ (included) and use the remainder as
        //indicator for the required operation
        op = op.substring(op.lastIndexOf("group") + 6);

        switch (op) {
            case "create":
                // create a new group
                createOperations(request, response);
                break;
            default:
                // the requested operation is unknown
                writeError(response, ErrorCode.OPERATION_UNKNOWN);
        }

    }


    public void createOperations(HttpServletRequest req, HttpServletResponse res) throws IOException,ServletException {
        Group newgroup = null;
        Message m = null;
        try{
            LogContext.setIPAddress(req.getRemoteAddr());
            LogContext.setAction(Actions.STATEMENT_GROUP_CREATION);
            // the courseid of Web app.
            newgroup = parseRequest(req);
            LogContext.setResource(newgroup.getName());
            int members = newgroup.getMembers();
            ArrayList<Student> students = new GetStudentsWithGroupDAO(getConnection()).access().getOutputParam();;
            req.setAttribute("students",students);
            if(students.size() < members){
                members = students.size();
            }
            if (students.size() == 0){
                m = new Message(
                        "Cannot create the group. No students available",
                        "E100", "Cannot create the group. No students available");
                // in catch blocks I forward to the same page!!
                req.setAttribute("message",m);
                LOGGER.error(
                        "Cannot create the group. no students available.");
                req.getRequestDispatcher("/jsp/welcome.jsp").forward(req, res);



            }else{
                final int[] interi = new Random().ints(0,students.size()).distinct().limit(members).toArray();
                ArrayList<Student> new_students = new ArrayList<>();
                LOGGER.info("Studnet {} current.", interi);

                for(int i = 0; i<interi.length; i++){
                    new_students.add(students.get(interi[i]));
                    LOGGER.info("Studnet {} current.", students.get(interi[i]).getEmail());


                }
                // creates a new object for accessing the database and stores the employee
                new CreateGroupDAO(getConnection(), newgroup,new_students).access();

                LOGGER.info("group {} successfully created.", newgroup.getName());
                req.setAttribute("group", newgroup);
                req.setAttribute("message", m);


                // forwards the control to the home servlet
                req.getRequestDispatcher("/home").forward(req, res);
//
//            LOGGER.info("Creation confirmation email for group members %d successfully sent.", newgroup.getName());

            }

        } catch (NumberFormatException ex) {
            m = new Message(
                    "Cannot create the group. Invalid input parameters",
                    "E100", ex.getMessage());
            // in catch blocks I forward to the same page!!
            req.setAttribute("message",m);

            req.getRequestDispatcher("/jsp/welcome.jsp").forward(req, res);

            LOGGER.error(
                    "Cannot create the group. Invalid input parameters.",
                    ex);
//            return;
        } catch (SQLException ex) {
            m = new Message("Cannot create the group: it already exists.",
                    "E300", ex.getMessage());
            req.setAttribute("message",m);

            LOGGER.error(new StringFormattedMessage("Cannot create the group: group {} already exists.",
                    newgroup.getName()), ex);
            req.getRequestDispatcher("/jsp/welcome.jsp").forward(req, res);
//            return;

        } catch (MimeTypeParseException ex) {
            m = new Message(
                    "Unsupported MIME media type for employee photo. Expected: image/png or image/jpeg.",
                    "E400", ex.getMessage());
            req.setAttribute("message",m);

            req.getRequestDispatcher("/jsp/welcome.jsp").forward(req, res);
//            return;
        }

//        try {
//            // stores the employee and the message as a request attribute
//            req.setAttribute("group", newgroup);
//            req.setAttribute("message", m);
//            LOGGER.info("group {} info.", newgroup.getName());
//            LOGGER.info("group {} info.", newgroup.getDescription());
//
//            // forwards the control to the home servlet
//            req.getRequestDispatcher("/home").forward(req, res);
//        }
        catch (Exception ex) {
            assert newgroup != null;
            LOGGER.error(
                    new StringFormattedMessage("Unable to send response  %d.",
                            newgroup.getName()), ex);
            req.setAttribute("message",m);
            req.getRequestDispatcher("/jsp/welcome.jsp").forward(req, res);
        } finally {

            LogContext.removeIPAddress();
            LogContext.removeAction();
            LogContext.removeResource();
        }
    }




    private Group parseRequest(HttpServletRequest req) throws ServletException, IOException, MimeTypeParseException {

        // request parameters
        String name = null;
        int members = -1;

        String description = null;
        byte[] photo = null;
        String photoMediaType = null;

        // retrieves the request parameters
        for (Part p : req.getParts()) {

            switch (p.getName()) {
                case "groupname":

                    try (InputStream is = p.getInputStream()) {
                        name = new String(is.readAllBytes(), StandardCharsets.UTF_8).trim();
                    }
                    break;

                case "description":
                    try (InputStream is = p.getInputStream()) {
                        description = new String(is.readAllBytes(), StandardCharsets.UTF_8).trim();
                    }
                    break;

                case "membersNumber":
                    try (InputStream is = p.getInputStream()) {
                        members = Integer.parseInt(new String(is.readAllBytes(), StandardCharsets.UTF_8).trim());
                    }
                    break;



                case "photo":
                    photoMediaType = p.getContentType();

                    switch (photoMediaType.toLowerCase().trim()) {

                        case "image/png":
                        case "image/jpeg":
                        case "image/jpg":
                            // nothing to do
                            break;

                        default:
//                            LOGGER.error("Unsupported MIME media type %s for employee photo.", photoMediaType);

                            throw new MimeTypeParseException(
                                    String.format("Unsupported MIME media type %s for employee photo.",
                                            photoMediaType));
                    }

                    try (InputStream is = p.getInputStream()) {
                        photo = is.readAllBytes();
                    }

                    break;
            }

        }

        // creates a new employee from the request parameters
        return new Group(11L, name, description, photo, photoMediaType,members);
    }

}
