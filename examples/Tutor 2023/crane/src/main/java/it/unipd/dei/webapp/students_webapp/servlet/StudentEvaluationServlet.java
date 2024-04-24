package it.unipd.dei.webapp.students_webapp.servlet;

import it.unipd.dei.webapp.students_webapp.dao.GetStudentEvaluationsDAO;
import it.unipd.dei.webapp.students_webapp.dao.SubmitNewEvaluationDAO;
import it.unipd.dei.webapp.students_webapp.dao.UpdateEvaluationDAO;
import it.unipd.dei.webapp.students_webapp.resource.Message;
import it.unipd.dei.webapp.students_webapp.resource.Student;
import it.unipd.dei.webapp.students_webapp.resource.StudentEvaluation;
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
import org.json.JSONArray;
import org.json.JSONObject;

//import javax.mail.Message.RecipientType;
//import javax.mail.MessagingException;
//import javax.mail.Session;
//import javax.mail.Transport;
//import javax.mail.internet.InternetAddress;
//import javax.mail.internet.MimeMessage;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Properties;


@WebServlet(name = "StudentEvaluationServlet", value = "/evaluation/*")
public class StudentEvaluationServlet extends AbstractDatabaseServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String op = request.getRequestURI();
        //remove everything prior to /user/ (included) and use the remainder as
        //indicator for the required operation
        op = op.substring(op.lastIndexOf("evaluation") + 11);
        HttpSession session = request.getSession();
        Student student = (Student) session.getAttribute("student");
        ArrayList<Student> members = (ArrayList<Student>) session.getAttribute("members");
        members.removeIf(s -> Objects.equals(s.getId(), student.getId()));
        request.setAttribute("members", members);

        switch (op) {
            case "":
                request.getRequestDispatcher("/jsp/student/evaluation.jsp").forward(request, response);
                break;

            case "update/":
                returnJsonEvlas(request, response) ;

                break;

            default:
                // the requested operation is unknown
                writeError(response, ErrorCode.OPERATION_UNKNOWN);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String op = request.getRequestURI();
        //indicator for the required operation
        op = op.substring(op.lastIndexOf("evaluation") +11);
        switch (op){
            case "insert/":
                insertStudentEvaluation(request,response);
                break;

            default:
                // the requested operation is unknown
                writeError(response, ErrorCode.OPERATION_UNKNOWN);
        }
    }

    public void returnJsonEvlas(HttpServletRequest request, HttpServletResponse res)throws IOException,ServletException {
        // return a json used to fill the evaluation form. In this case the student is provided with the evaluations he gave to other team mates and can update them
        HttpSession session = request.getSession();
        try{
            Student stud = (Student) session.getAttribute("student");
            ArrayList<StudentEvaluation> evals = new GetStudentEvaluationsDAO(getDataSource().getConnection(),stud).getEvals();
            Student student = (Student) session.getAttribute("student");
            ArrayList<Student> members = (ArrayList<Student>) session.getAttribute("members");
//            ArrayList<StudentEvaluation> evals = (ArrayList<StudentEvaluation>) session.getAttribute("evaluations");
            logger.info("info json {}",evals);

            JSONObject resJSON = new JSONObject();
            JSONArray lista_evals = new JSONArray();
            members.removeIf(s -> Objects.equals(s.getId(), student.getId()));
            for (StudentEvaluation ev : evals) {
                JSONObject json_ev = ev.toJSON();
                lista_evals.put(json_ev);

            }
            resJSON.put("evaluations", lista_evals);
            logger.info("info json {}",lista_evals);
            res.setStatus(HttpServletResponse.SC_OK);
            res.setContentType("application/json");
            res.getWriter().write((new JSONObject()).put("data", resJSON).toString());
        }
        catch (SQLException  e) {
            writeError(res, ErrorCode.INTERNAL_ERROR);
            logger.error("stacktrace:", e);
        }


    }

    public void insertStudentEvaluation(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        HttpSession session = req.getSession();
        Student student = (Student) session.getAttribute("student");
        boolean[] deadlines = (boolean[]) session.getAttribute("deadlines");

        ArrayList<Student> members = (ArrayList<Student>) session.getAttribute("members");
//        ArrayList<StudentEvaluation> evals = (ArrayList<StudentEvaluation>) session.getAttribute("evaluations");


        try {
            boolean eval_wrong = false;
            // members include also the student who logged in, but I have to remove it from the team mates evaluated since he cannot evaluate himself.
            members.removeIf(s -> s.getId() == student.getId());
            ArrayList<StudentEvaluation> evals = new GetStudentEvaluationsDAO(getDataSource().getConnection(),student).getEvals();
            if(!deadlines[2]){
                for (int i = 0; i < members.size(); i++) {
                    Student s = members.get(i);
                    //handle form parameters
                    String score = req.getParameter(s.getId().toString());
                    String comment = req.getParameter("comment_" + s.getId());
                    logger.info("student {} evaluated {}: score {} comment {}",student.getEmail(),s.getEmail(),score,comment);

                    StudentEvaluation eval = new StudentEvaluation(student.getId(),s.getId(),Integer.parseInt(score),comment);
                    int eval_submit = -1;
                    if(evals.size() == 0){
                        eval_submit = new SubmitNewEvaluationDAO(getDataSource().getConnection(), eval).submitEval();

                    }else{
                        eval_submit = new UpdateEvaluationDAO(getDataSource().getConnection(), eval).submitEval();
                    }
                    if(eval_submit == 0){
                        logger.error("PROBLEMS student {} evaluated {}: score {} comment {}",student.getEmail(),s.getEmail(),score,comment);

                        eval_wrong = true;
                        ErrorCode ec = ErrorCode.ERROR_SAVING_EVAL;
                        res.setStatus(ec.getHTTPCode());
                        Message m = new Message(true, "Errors during saving");
                        req.setAttribute("message", m);
                        req.getRequestDispatcher("/jsp/student/evaluation.jsp").forward(req, res);
                    }
                }
                if(!eval_wrong){
                    logger.info("student {} evaluated teammates - success",student.getEmail());
                    sendEmail(student.getEmail(),student.getName(),student.getSurname());
                }
                res.sendRedirect(req.getContextPath()+"/home");
            }else{
                ErrorCode ec = ErrorCode.DEADLINE_EXPIRED;
                res.setStatus(ec.getHTTPCode());
                Message m = new Message(true, "The deadline has expired");
                req.setAttribute("message", m);
                req.getRequestDispatcher("/jsp/student/evaluation.jsp").forward(req, res);
            }



//        try {
//
//
        } catch (SQLException  e) {
            writeError(res, ErrorCode.INTERNAL_ERROR);
            logger.error("stacktrace:", e);
        }

    }
    private void sendEmail(String to, String name, String surname){
//            String to = "ornella.irrera1@gmail.com"; // recipient email address
        String from = "crane@dei.unipd.it"; // sender email address
        String host = "mail.dei.unipd.it"; // SMTP server host

        Properties properties = System.getProperties(); // create properties object
        properties.setProperty("mail.smtp.host", host); // set SMTP host

        Session session = Session.getDefaultInstance(properties); // create mail session

        try {
            MimeMessage message = new MimeMessage(session); // create a new message
            message.setFrom(new InternetAddress(from)); // set sender
            message.addRecipient(jakarta.mail.Message.RecipientType.TO, new InternetAddress(to)); // set recipient
            message.setSubject("Welcome to CRANE"); // set subject
            message.setText("Dear "+name+" " + surname+",\n\n" +
                    "The team evaluation has been successfully upload.\n\n" +
                    "The CRANE team"); // set message body

            Transport.send(message); // send the message
            System.out.println("Message sent successfully!"); // success message
        } catch (MessagingException ex) {
            ex.printStackTrace(); // error message
        }
    }
//    private void sendEmail(String to, String first_name, String last_name) {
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
//            message.addRecipient(RecipientType.TO, new InternetAddress(to));
//
//            // Set Subject: header field
//            message.setSubject("Evaluation uploaded");
//
//            // Now set the actual message
//            message.setText("Dear "+first_name+" "+last_name+",\n"+
//                    "You have uploaded a new evaluation.\n\n"+
//                    "The CRANE TEAM");
//
//            // Send message
//            Transport.send(message);
//
//        } catch (MessagingException mex) {
//            mex.printStackTrace();
//        }
//    }
}
