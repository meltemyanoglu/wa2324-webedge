package it.unipd.dei.webapp.students_webapp.servlet;

import it.unipd.dei.webapp.students_webapp.dao.*;
import it.unipd.dei.webapp.students_webapp.resource.Course;
import it.unipd.dei.webapp.students_webapp.resource.Group;
import it.unipd.dei.webapp.students_webapp.resource.Message;
import it.unipd.dei.webapp.students_webapp.resource.Student;
import it.unipd.dei.webapp.students_webapp.utils.ErrorCode;
import jakarta.mail.MessagingException;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

//import javax.mail.MessagingException;
//import javax.mail.Session;
//import javax.mail.Transport;
//import javax.mail.internet.InternetAddress;
//import javax.mail.internet.MimeMessage;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Objects;
import java.util.Properties;


@WebServlet(name = "GroupServlet", value = "/group/*")
public class GroupServlet extends AbstractDatabaseServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String op = request.getRequestURI();
        //indicator for the required operation
        op = op.substring(op.lastIndexOf("group") + 6);
        HttpSession session = request.getSession();

        switch (op){
            case "":
//                Student student = (Student) session.getAttribute("student");
//                request.setAttribute("student",student);
                // in this case the group creation page is rendered
                request.getRequestDispatcher("/jsp/student/group.jsp").forward(request, response);
                break;
            case "addmember":
                request.getRequestDispatcher("/jsp/student/addmember.jsp").forward(request, response);
                break;

            case "list":
                try{
                    // list all the groups. This is for the professor who check the entire list of groups to provide an evaluation
                    Course course = (Course) session.getAttribute("course");
                    ArrayList<Group> groups = new GetGroupsByCourseDAO(getDataSource().getConnection(),course).getGroups();
                    request.setAttribute("groups",groups);
                    session.setAttribute("coursegroups",groups);
                    request.getRequestDispatcher("/jsp/professor/groupslist.jsp").forward(request, response);
                }catch (SQLException e){
                    //something unexpected happened: we write it into the logger
                    writeError(response, ErrorCode.INTERNAL_ERROR);
                    logger.error("stacktrace:", e);
                }
                break;


            default:
                // the requested operation is unknown
                writeError(response, ErrorCode.OPERATION_UNKNOWN);
        }
    }
    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String op = request.getRequestURI();

        //remove everything prior to /user/ (included) and use the remainder as
        //indicator for the required operation
//        op = op.substring(op.lastIndexOf("group") + 6);
        String email = op.split("/")[op.split("/").length -1];
        logger.info("delete member 1 {}",email);


        deleteMemberOperations(request,response,email);


    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        logger.info("delete member post");
        String op = request.getRequestURI();
        //remove everything prior to /user/ (included) and use the remainder as
        //indicator for the required operation
        op = op.substring(op.lastIndexOf("group") + 6);

        switch (op){
            case "create/":
                // create a new group
                createOperations(request,response);
//                request.getRequestDispatcher("/jsp/student/login.jsp").forward(request, response);
                break;
            case "addmember/":
                // create a new group
                addmemberOperations(request,response);
//                request.getRequestDispatcher("/jsp/student/login.jsp").forward(request, response);
                break;




            default:
                // the requested operation is unknown
                writeError(response, ErrorCode.OPERATION_UNKNOWN);
        }
    }


    public void createOperations(HttpServletRequest req, HttpServletResponse res) throws IOException,ServletException {

        try {
            String name = req.getParameter("groupname");
            String description = req.getParameter("description");
            String[] members = req.getParameterValues("member");
            logger.info("members {}",members);
            HttpSession session = req.getSession();
            Student student = (Student) session.getAttribute("student");
            long courseid = student.getCourseID();
            boolean[] deadlines = (boolean[]) session.getAttribute("deadlines");
            boolean create_group_member = true;
            if(name != null && description != null && members != null && !deadlines[1]){
                boolean group_exists = new GetGroupExistenceDAO(getDataSource().getConnection(),courseid,name).getGroup();
                if(!group_exists){
                    Group new_group = new Group(student.getCourseID(),name,description);

                    int creation = new CreateGroupDAO(getDataSource().getConnection(),new_group).createGroup();
                    if (creation == 1){
                        logger.info("student {} created the group {} {}",student.getEmail(),name,description);
                        sendEmail(student.getEmail(),student.getName(),student.getSurname(),new_group.getName(),student);

                        for (int i = 0; i<members.length; i++){

                            Student student_cur = new GetStudentByEmailDAO(getDataSource().getConnection(),members[i].toLowerCase().trim(),courseid).getStudent();

                            if(student_cur != null){

                                int rs = new AddMemberToGroupDAO(getDataSource().getConnection(), new_group, student_cur).addMember();
                                if(rs == 0){
                                    create_group_member = false;
                                }


                            }else{
                                create_group_member = false;
                                ErrorCode ec = ErrorCode.WRONG_GROUP_INFO;
                                res.setStatus(ec.getHTTPCode());
                                Message m = new Message(true, "An error occurred");
                                req.setAttribute("message", m);
                                req.getRequestDispatcher("/jsp/student/group.jsp").forward(req, res);
                            }


                        }
                        // delegates home servlet to render the new page
                        if(create_group_member){
                            sendEmail(student.getEmail(),student.getName(),student.getSurname(),new_group.getName(),student);

                            for (int i = 0; i<members.length; i++){
                                Student student_cur = new GetStudentByEmailDAO(getDataSource().getConnection(),members[i].toLowerCase().trim(),courseid).getStudent();

                                if(!Objects.equals(student_cur.getEmail().toLowerCase(), student.getEmail().toLowerCase())){
                                    sendEmail(student_cur.getEmail(),student_cur.getName(),student_cur.getSurname(),new_group.getName(),student);
                                    logger.info("student {} added to the group {} the student {}",student.getEmail(),name,student_cur.getEmail());

                                }
                            }
                            res.sendRedirect(req.getContextPath()+"/home");

                        }

                    }else{
                        ErrorCode ec = ErrorCode.WRONG_GROUP_INFO;
                        res.setStatus(ec.getHTTPCode());
                        Message m = new Message(true, "An error occurred");
                        req.setAttribute("message", m);
                        req.getRequestDispatcher("/jsp/student/group.jsp").forward(req, res);
                    }
                }else{
                    ErrorCode ec = ErrorCode.WRONG_GROUP_INFO;
                    res.setStatus(ec.getHTTPCode());
                    Message m = new Message(true, "The group name you provided has already been taken");
                    req.setAttribute("message", m);
                    req.getRequestDispatcher("/jsp/student/group.jsp").forward(req, res);
                }


            }else{
                ErrorCode ec = ErrorCode.WRONG_GROUP_INFO;
                res.setStatus(ec.getHTTPCode());
                Message m = new Message(true, "Group information are not correct or the deadline has expired");
                req.setAttribute("message", m);
                req.getRequestDispatcher("/jsp/student/group.jsp").forward(req, res);
            }

        } catch (SQLException e){
            //something unexpected happened: we write it into the logger
            writeError(res, ErrorCode.INTERNAL_ERROR);
            logger.error("stacktrace:", e);
        }
    }

    public void addmemberOperations(HttpServletRequest req, HttpServletResponse res) throws IOException,ServletException {

        try {
            String email = req.getParameter("email");

            HttpSession session = req.getSession();
            Student student = (Student) session.getAttribute("student");
            long courseid = student.getCourseID();
            Group group = (Group) session.getAttribute("group");
            String groupname = group.getName();
            boolean[] deadlines = (boolean[]) session.getAttribute("deadlines");
            boolean create_group_member = true;
            boolean studentAvailable = false;

            if (email != null && groupname != null && !deadlines[1]) {


                Student student_cur = new GetStudentByEmailDAO(getDataSource().getConnection(), email.toLowerCase().trim(), courseid).getStudent();

                if (student_cur != null) {
                    ArrayList<Student> courseStudents = new GetCourseStudentsDAO(getDataSource().getConnection(),student).getStudents();
                    for (int j = 0; j < courseStudents.size(); j++) {
                        Student s = courseStudents.get(j);

                        if(Objects.equals(s.getId(), student_cur.getId())){
                            studentAvailable = true;

                        }
                    }
                    if(studentAvailable) {
                        int rs = new AddMemberToGroupDAO(getDataSource().getConnection(), group, student_cur).addMember();
                        if (rs == 0) {
                            create_group_member = false;
                        }
                    }else{
                        create_group_member = false;
                        ErrorCode ec = ErrorCode.WRONG_GROUP_INFO;
                        res.setStatus(ec.getHTTPCode());
                        Message m = new Message(true, "The member not exists, or already belongs to another group");
                        req.setAttribute("message", m);
                        req.getRequestDispatcher("/jsp/student/addmember.jsp").forward(req, res);
                    }





                } else {
                    create_group_member = false;
                    ErrorCode ec = ErrorCode.WRONG_GROUP_INFO;
                    res.setStatus(ec.getHTTPCode());
                    Message m = new Message(true, "An error occurred");
                    req.setAttribute("message", m);
                    req.getRequestDispatcher("/jsp/student/addmember.jsp").forward(req, res);
                }


                // delegates home servlet to render the new page
                if (create_group_member) {
//                    sendEmail(student.getEmail(), student.getName(), student.getSurname(), group.getName(), student);

                    student_cur = new GetStudentByEmailDAO(getDataSource().getConnection(), email.toLowerCase().trim(), courseid).getStudent();

                    if (!Objects.equals(student_cur.getEmail().toLowerCase(), student.getEmail().toLowerCase())) {
                        sendEmail(student_cur.getEmail(), student_cur.getName(), student_cur.getSurname(), group.getName(), student);
                        logger.info("student {} added to the group {} the student {}", student.getEmail(), groupname, student_cur.getEmail());


                    }
                    res.sendRedirect(req.getContextPath() + "/home");

                }


            } else {
                ErrorCode ec = ErrorCode.WRONG_GROUP_INFO;
                res.setStatus(ec.getHTTPCode());
                Message m = new Message(true, "An error occurred");
                req.setAttribute("message", m);
                req.getRequestDispatcher("/jsp/student/addmember.jsp").forward(req, res);
            }


        } catch (SQLException e) {
            //something unexpected happened: we write it into the logger
            writeError(res, ErrorCode.INTERNAL_ERROR);
            logger.error("stacktrace:", e);
        }
    }


    public void deleteMemberOperations(HttpServletRequest req, HttpServletResponse res, String email) throws IOException,ServletException {

        try {
//            String email = req.getParameter("email");
            logger.info("student to del {}",email);

            HttpSession session = req.getSession();
            Student student = (Student) session.getAttribute("student");
            long courseid = student.getCourseID();
            logger.info("student to del {}",courseid);

            Group group = (Group) session.getAttribute("group");

            String groupname = group.getName();
            logger.info("student to del {}",groupname);

            boolean[] deadlines = (boolean[]) session.getAttribute("deadlines");
            logger.info("student to del {}",deadlines);


            if (email != null && groupname != null && !deadlines[1]) {

                Student student_cur = new GetStudentByEmailDAO(getDataSource().getConnection(), email.toLowerCase().trim(), courseid).getStudent();
                logger.info("student cur {}",student_cur.getEmail());
                if (student_cur != null) {
                    int rs = new RemoveStudentFromGroupDAO(getDataSource().getConnection(), student_cur, group).removeStudent();
                    logger.info("student to del {}",student_cur.getEmail());
                    logger.info("student to del {}",rs);

                    if (rs == 0) {

                        res.sendError(HttpServletResponse.SC_BAD_REQUEST);
                    }else{
                        if(Objects.equals(student_cur.getEmail(), student.getEmail())){
                            session.removeAttribute("group");
                            session.removeAttribute("members");
                        }else{
                            ArrayList<Student> members = new GroupMembersDAO(getDataSource().getConnection(),group).getMembers();
                            session.setAttribute("members",members);
                        }
                    }


                }
//                else {
//                    ErrorCode ec = ErrorCode.WRONG_GROUP_INFO;
//                    res.setStatus(ec.getHTTPCode());
//                    Message m = new Message(true, "An error occurred");
//                    req.setAttribute("message", m);
//                    req.getRequestDispatcher("/jsp/student/home.jsp").forward(req, res);
//                }


            }
//            else {
//                ErrorCode ec = ErrorCode.WRONG_GROUP_INFO;
//                res.setStatus(ec.getHTTPCode());
//                Message m = new Message(true, "An error occurred");
//                req.setAttribute("message", m);
//                req.getRequestDispatcher("/jsp/student/home.jsp").forward(req, res);
//            }

        } catch (SQLException e) {
            //something unexpected happened: we write it into the logger
            writeError(res, ErrorCode.INTERNAL_ERROR);
            logger.error("stacktrace:", e);
        }
    }


    private void sendEmail(String to, String name, String surname, String group, Student creator){
//            String to = "ornella.irrera1@gmail.com"; // recipient email address
        String from = "crane@dei.unipd.it"; // sender email address
        String host = "mail.dei.unipd.it"; // SMTP server host
//        to = "orenlla.irrera@gmail.com";
        Properties properties = System.getProperties(); // create properties object
        properties.setProperty("mail.smtp.host", host); // set SMTP host

        Session session = Session.getDefaultInstance(properties); // create mail session

        try {
            MimeMessage message = new MimeMessage(session); // create a new message
            message.setFrom(new InternetAddress(from)); // set sender
            message.addRecipient(jakarta.mail.Message.RecipientType.TO, new InternetAddress(to)); // set recipient
            if(Objects.equals(creator.getEmail(), to)){
                message.setSubject("Welcome to CRANE"); // set subject
                message.setText("Dear "+name+" " + surname+",\n\n" +
                        "you just created the "+group+" group.\n\n" +
                        "The CRANE team"); // set message body
                Transport.send(message);
            }else{
                message.setSubject("Welcome to CRANE"); // set subject
                message.setText("Dear "+name+" " + surname+",\n\n" +
                        "" + creator.getName() + " " + creator.getSurname()+ " just added you to the "+group+" group.\n\n" +
                        "The CRANE team"); // set message body
                Transport.send(message);
            }


             // send the message
        } catch (MessagingException ex) {
            ex.printStackTrace(); // error message
        }
    }
}


//    private void sendEmail(String to, String first_name, String last_name, String group, Student creator) {
//
//        // Sender's email ID needs to be mentioned
//        String from = "crane@dei.unipd.it";
//
//        // Assuming you are sending email from localhost
//        String host = "localhost";
//
//        // Get system properties
//        Properties properties = System.getProperties();
//
//        // Setup mail server
//        properties.setProperty("mail.dei.unipd.it", host);
//
//        // Get the default Session object.
//        Session session = Session.getDefaultInstance(properties);
//
//
//        try {
//            // Create a default MimeMessage object.
//            MimeMessage message = new MimeMessage(session);
//
//            // Set From: header field of the header.
//            message.setFrom(new InternetAddress(from));
//
//            // Set To: header field of the header.
//            message.addRecipient(javax.mail.Message.RecipientType.TO, new InternetAddress(to));
//
//            // Set Subject: header field
//            message.setSubject("You joined "+group+"");
//
//            // Now set the actual message
//            message.setText("Dear "+first_name+" "+last_name+",\n"+
//                    creator.getName() + " "+ creator.getSurname()+"added you to the group: "+group+"\n\n"+
//                    "the CRANE TEAM");
//
//            // Send message
//            Transport.send(message);
//
//        } catch (MessagingException mex) {
//            mex.printStackTrace();
//        }
//    }

