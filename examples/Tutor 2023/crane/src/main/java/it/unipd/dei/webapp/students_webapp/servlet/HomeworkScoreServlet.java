package it.unipd.dei.webapp.students_webapp.servlet;

import it.unipd.dei.webapp.students_webapp.dao.*;
import it.unipd.dei.webapp.students_webapp.resource.*;
import it.unipd.dei.webapp.students_webapp.utils.ErrorCode;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;


@WebServlet(name = "HomeworkScoreServlet", value = "/homeworkscore/*")
public class HomeworkScoreServlet extends AbstractDatabaseServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String op = request.getRequestURI();

        //remove everything prior to /user/ (included) and use the remainder as
        //indicator for the required operation
        op = op.substring(op.lastIndexOf("homeworkscore") + 14);

        switch (op){
            case "":
                HttpSession session = request.getSession();
//                Student student = (Student) session.getAttribute("student");
//                Group group = (Group) session.getAttribute("group");
                ArrayList<Homework> homeworks = (ArrayList<Homework>) session.getAttribute("homeworks");
                request.setAttribute("homeworks",homeworks);
//                request.setAttribute("group",group);
//                request.setAttribute("student",student);
                request.getRequestDispatcher("/jsp/student/homeworkpanel.jsp").forward(request, response);
                break;
            case "group/":
                returnJsonEvlas(request,response);
                break;
            default:
                // the requested operation is unknown
                writeError(response, ErrorCode.OPERATION_UNKNOWN);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String op = request.getRequestURI();
        HttpSession session = request.getSession();

        ArrayList<Group> list_groups = (ArrayList<Group>) session.getAttribute("coursegroups");
        op = op.substring(op.lastIndexOf("homeworkscore") + 14);
        int groupindex = -1;
        String[] tokens = op.split("/");
        Group group = null;
        switch (tokens[0]){
            case "insert":
                // the evaluation is only submitted and not published, hence students cannot see it
                insertOperations(request, response);
                break;
            case "publish":
                // the submitted evaluations are published, hence students can see them
                publishOperations(request, response);
                break;
            default:
                // the requested operation is unknown
                writeError(response, ErrorCode.OPERATION_UNKNOWN);
        }
    }

    public void returnJsonEvlas(HttpServletRequest request, HttpServletResponse res)throws IOException,ServletException {

        HttpSession session = request.getSession();
        Course course = (Course) session.getAttribute("course");
        // this method returns a json with the list of unpublished homeworks evaluations: the form for the professor is precompiled with these values.
        // It is handled by a AJAX.
        try{
            ArrayList<Homework> hw_list = new GetUnpublishedHomeworksDAO(getDataSource().getConnection(),course).getHomeworks();

            JSONObject resJSON = new JSONObject();
            JSONArray lista_evals = new JSONArray();
            for(int i = 0; i<hw_list.size(); i++){
                Homework hw = hw_list.get(i);
                JSONObject json_ev = hw.toJSON();
                lista_evals.put(json_ev);

            }
            resJSON.put("homeworks", lista_evals);
            res.setStatus(HttpServletResponse.SC_OK);
            res.setContentType("application/json");

            res.getWriter().write((new JSONObject()).put("data", resJSON).toString());
        }
        catch (SQLException  e) {
            writeError(res, ErrorCode.INTERNAL_ERROR);
            logger.error("stacktrace:", e);
        }

    }

    public void publishOperations(HttpServletRequest req, HttpServletResponse res) throws IOException,ServletException {
        try {
            HttpSession session = req.getSession();
            Course course = (Course) session.getAttribute("course");
            Professor professor = (Professor) session.getAttribute("professor");
            String hw_type = req.getParameter("type");
            String comment = req.getParameter("comment");
            String groupname = req.getParameter("group");
//            logger.info("score {}",hw_type);
//            logger.info("score {}",comment);
//            logger.info("score {}",groupname);
//            logger.info("score {}",req.getParameter("type"));
//            logger.info("score {}",req.getParameter("comment"));
//            logger.info("score {}",req.getParameter("group"));
            float score = Float.parseFloat(req.getParameter("score"));
            ArrayList<Homework> hw_list = new GetUnpublishedHomeworksDAO(getDataSource().getConnection(),course,groupname).getHomeworks();
            if (hw_list == null){
                logger.warn("professor {} tried to publish scores for the group {} but the list was empty",professor.getEmail(),groupname);

                ErrorCode ec = ErrorCode.NO_HOMEWORKS_TO_PUBLISH;
                res.setStatus(ec.getHTTPCode());
                Message m = new Message(true, "No homeworks to publish");
                req.setAttribute("message", m);
                req.getRequestDispatcher("/jsp/professor/groupslist.jsp").forward(req, res);
            }
            else{
                int publish = new PublishScoresDAO(getDataSource().getConnection(),hw_type,groupname,course, comment,score).publishScores();

                if(publish == 1){
                    logger.info("professor {} published the homework type: {} score: {} comment: {} for the group {}",professor.getEmail(),hw_type,score,comment,groupname);
                    Message m = new Message(false, "Success");
                    req.setAttribute("message", m);
                    req.getRequestDispatcher("/jsp/professor/groupslist.jsp").forward(req, res);

                }else{
                    logger.error("ERROR: professor {} DID NOT published the homework type: {} score: {} comment: {} for the group {}",professor.getEmail(),hw_type,score,comment,groupname);

                    ErrorCode ec = ErrorCode.ERROR_SAVING_EVAL;
                    res.setStatus(ec.getHTTPCode());
                    Message m = new Message(true, "Errors during saving");
                    req.setAttribute("message", m);
                    req.getRequestDispatcher("/jsp/professor/groupslist.jsp").forward(req, res);
                }
            }

        } catch (SQLException  e) {
            writeError(res, ErrorCode.INTERNAL_ERROR);
            logger.error("stacktrace:", e);
        }
    }

    public void insertOperations(HttpServletRequest req, HttpServletResponse res) throws IOException,ServletException {

        HttpSession session = req.getSession();
        Professor professor = (Professor) session.getAttribute("professor");
        Course course = (Course) session.getAttribute("course");



        try {
            float score = Float.parseFloat(req.getParameter("score"));
            String comment = req.getParameter("comment");
            String hw_type = req.getParameter("type");
            String groupname = req.getParameter("group");

            // first check if there are some evaluations not published. In the database there is at most 1 eval not published per group. If any, update it.
            ArrayList<Homework> hw = new GetHomeworksByGroupDAO(getDataSource().getConnection(), course, groupname).getHomeworks();

            int update = 0;
            int insertion = 0;
            if(hw.size()>0){
                // update
                update = new UpdateHomeworkByGroupDAO(getDataSource().getConnection(), professor, hw_type,score,comment,hw.get(0)).updateHomework();
                logger.info("professor {} is uodating the homework type: {} score: {} comment: {} for the group {}",professor.getEmail(),hw_type,score,comment,groupname);

            }else{
                // insert
                insertion = new InsertHomeworkByGroupDAO(getDataSource().getConnection(),professor, hw_type,score,comment,groupname,course).insertHomework();
                logger.info("professor {} is adding the homework type: {} score: {} comment: {} for the group {}",professor.getEmail(),hw_type,score,comment,groupname);

            }
            if(insertion == 1 || update == 1){
                logger.info("professor {} added the homework type: {} score: {} comment: {} for the group {}",professor.getEmail(),hw_type,score,comment,groupname);

                Message m = new Message(false, "Success");
                req.setAttribute("message", m);
                req.getRequestDispatcher("/jsp/professor/groupslist.jsp").forward(req, res);
            }else{
                logger.error("ERROR: professor {} DID NOT added the homework type: {} score: {} comment: {} for the group {}",professor.getEmail(),hw_type,score,comment,groupname);

                ErrorCode ec = ErrorCode.ERROR_SAVING_EVAL;
                res.setStatus(ec.getHTTPCode());
                Message m = new Message(true, "Errors during saving");
                req.setAttribute("message", m);

                req.getRequestDispatcher("/jsp/professor/groupslist.jsp").forward(req, res);
            }



        } catch (SQLException  e) {
            writeError(res, ErrorCode.INTERNAL_ERROR);
            logger.error("stacktrace:", e);
        }
    }
}
