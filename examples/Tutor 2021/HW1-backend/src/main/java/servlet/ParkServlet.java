package servlet;

import dao.ModelDAO;
import dao.ParkDAO;
import dao.RideDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.json.JSONObject;
import resource.Message;
import resource.Model;
import resource.Park;
import resource.Ride;
import utils.ErrorCode;

import javax.naming.NamingException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ParkServlet extends AbstractServlet{

    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException{
        String op = req.getRequestURI();
        op = op.substring(op.lastIndexOf("park") + 5);

        switch (op){
            case "editable/":
                String parkName = req.getParameter("park");
                if (parkName==null || parkName.equals("")){
                    req.getRequestDispatcher("/jsp/builder-area/edit-park.jsp").forward(req, res);
                }
                try {
                    Park park = ParkDAO.getPark(parkName);
                    if (park == null) {
                        Message m = new Message(true, "park not found");
                        res.setStatus(200);
                        req.getRequestDispatcher("/jsp/builder-area/edit-park.jsp").forward(req, res);
                    } else {
                        req.setAttribute("park", park);
                        res.setStatus(200);
                        req.getRequestDispatcher("/jsp/builder-area/edit-park.jsp").forward(req, res);
                    }
                } catch(NamingException | SQLException e){
                    writeError(res, ErrorCode.INTERNAL_ERROR);
                }
                break;
            case "list/":
                try{
                    List<String> parkNames = ParkDAO.getParksNamesList();
                    JSONObject resJSON = new JSONObject();
                    resJSON.put("park-names-list", parkNames);
                    res.setStatus(HttpServletResponse.SC_OK);
                    res.setContentType("application/json");
                    res.getWriter().write((new JSONObject()).put("data", resJSON).toString());
                } catch (NamingException | SQLException e){
                    writeError(res, ErrorCode.INTERNAL_ERROR);
                }
                break;
            case "overview/":
                overviewDataOperations(req, res);
                break;
            default:
                writeError(res, ErrorCode.OPERATION_UNKNOWN);
                logger.warn("requested op "+op);
        }

    }

    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException{
        String op = req.getRequestURI();
        op = op.substring(op.lastIndexOf("edit")+5);

        switch (op){
            case "update/":
                updateOperations(req, res);
                break;
            case "insert/":
                insertionOperations(req, res);
                break;
            default:
                writeError(res, ErrorCode.OPERATION_UNKNOWN);
                logger.warn("requested op "+op);
        }

    }

    @Override
    public void doDelete(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException{
        String parkname = req.getParameter("original_name");
        try {
            if (parkname == null || parkname.equals("")) {
                Message m = new Message(true, "Park not found");
                ErrorCode ec = ErrorCode.PARK_NOT_FOUND;
                res.setStatus(ec.getHTTPCode());
                req.setAttribute("message", m);
                req.getRequestDispatcher("/jsp/builder-area/edit-park.jsp").forward(req, res);
            } else {
                int deletionResult = ParkDAO.deleteParkByName(parkname);
                if (deletionResult==0){
                    logger.error("park deleted correctly");
                    Message m = new Message(true, "Park deleted correctly");
                    res.setStatus(HttpServletResponse.SC_OK);

                    res.getWriter().write(m.toJSON().toString());
                }
                else{
                    ErrorCode ec = ErrorCode.INTERNAL_ERROR;
                    writeError(res, ec);
                    logger.error("problem when deleting park: "+req.getRequestURL());
                }
            }
        } catch (SQLException | NamingException e){
            ErrorCode ec = ErrorCode.INTERNAL_ERROR;
            writeError(res, ec);
            logger.error("stacktrace:", e);
        }
    }



    private void overviewDataOperations(HttpServletRequest req, HttpServletResponse res) throws IOException {
        try {
            logger.debug("overview page shown");
            List <JSONObject> result = new ArrayList<>();
            List<Park> parks = ParkDAO.getParksList();

            List<Ride> rides = null;
            JSONObject parkJSON  = null;
            JSONObject rideJSON = null;
            List<JSONObject> ridesJSON = null;

            Model model = null;

            for(int i=0; i<parks.size(); i++){
                parkJSON = new JSONObject();
                parkJSON.put("name", parks.get(i).getName());
                parkJSON.put("address", parks.get(i).getAddress());
                parkJSON.put("email", parks.get(i).getEmail());


                rides = RideDAO.getRidesByPark(parks.get(i).getName());
                ridesJSON = new ArrayList<>();
                for(int j=0; j<rides.size(); j++){
                    rideJSON = new JSONObject();
                    rideJSON.put("description", rides.get(j).getDescription());
                    model = ModelDAO.getModelByName(rides.get(j).getModelid());
                    rideJSON.put("model_desc", model.getDescription());
                    ridesJSON.add(rideJSON);
                }
                parkJSON.put("rides", ridesJSON);

                result.add(parkJSON);
            }

            JSONObject resultJSON = new JSONObject();
            resultJSON.put("data", result);

            res.setStatus(HttpServletResponse.SC_OK);
            res.setContentType("application/json");
            res.getWriter().write(resultJSON.toString());

        } catch (NamingException | SQLException e){
            writeError(res, ErrorCode.INTERNAL_ERROR);
            logger.error("stacktrace:", e);
        }
    }

    private void insertionOperations(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException{

        try {
            String name = req.getParameter("name");
            String address = req.getParameter("address");
            String email = req.getParameter("email");

            Park park = new Park(name, email, address);
            if (name == null || name.equals("") || address == null || address.equals("") || email == null || email.equals("")) {
                ErrorCode ec = ErrorCode.EMPTY_INPUT_FIELDS;
                Message m = new Message(true, ec.getErrorMessage());
                req.setAttribute("message", m);
                res.setStatus(ec.getHTTPCode());
                req.getRequestDispatcher("/jsp/builder-area/edit-park.jsp").forward(req, res);
            } else {
                int resultInsertion = ParkDAO.insertPark(park);
                if (resultInsertion==0){
                    Message m = new Message(true, "Park inserted correctly");
                    res.setStatus(HttpServletResponse.SC_OK);
                    req.setAttribute("message", m);
                    req.getRequestDispatcher("/jsp/message-page.jsp").forward(req, res);
                } else if (resultInsertion==-1){
                    writeError(res, ErrorCode.INTERNAL_ERROR);
                    logger.error("unknown error: "+req.getRequestURL());
                }
                else if (resultInsertion==-2){
                    ErrorCode ec = ErrorCode.PARK_ALREADY_PRESENT;
                    Message m = new Message(true, ec.getErrorMessage());
                    req.setAttribute("message", m);
                    //req.setAttribute("park", park);
                    res.setStatus(ec.getHTTPCode());
                    req.getRequestDispatcher("/jsp/builder-area/edit-park.jsp").forward(req, res);
                }
            }
        } catch (NamingException | SQLException e){
            writeError(res, ErrorCode.INTERNAL_ERROR);
            logger.error("stacktrace:", e);
        }
    }

    private void updateOperations(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        try {
            String name = req.getParameter("original_name");
            String address = req.getParameter("address");
            String email = req.getParameter("email");

            Park park = new Park(name, email, address);
            if (name == null || name.equals("") || address == null || address.equals("") || email == null || email.equals("")) {
                ErrorCode ec = ErrorCode.EMPTY_INPUT_FIELDS;
                Message m = new Message(true, ec.getErrorMessage());
                req.setAttribute("message", m);
                //req.setAttribute("park", park);
                res.setStatus(ec.getHTTPCode());
                req.getRequestDispatcher("/jsp/builder-area/edit-park.jsp").forward(req, res);
            } else {

                int updateResult = ParkDAO.updatePark(name, park);
                if (updateResult == 0) {
                    Message m = new Message(true, "Park updated correctly");
                    res.setStatus(HttpServletResponse.SC_OK);
                    req.setAttribute("message", m);
                    req.getRequestDispatcher("/jsp/message-page.jsp").forward(req, res);
                }
                if (updateResult == -2) {
                    ErrorCode ec = ErrorCode.PARK_NOT_FOUND;
                    Message m = new Message(true, ec.getErrorMessage());
                    req.setAttribute("message", m);
                    req.setAttribute("park", park);
                    res.setStatus(ec.getHTTPCode());
                    req.getRequestDispatcher("/jsp/builder-area/edit-park.jsp").forward(req, res);
                } else {
                    writeError(res, ErrorCode.INTERNAL_ERROR);
                    logger.error("problem when updating park: " + req.getRequestURL());
                }
            }
        } catch (NamingException | SQLException e) {
            writeError(res, ErrorCode.INTERNAL_ERROR);
            logger.error("stacktrace:", e);
        }
    }
}
