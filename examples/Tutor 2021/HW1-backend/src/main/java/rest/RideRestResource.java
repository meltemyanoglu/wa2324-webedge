package rest;

import dao.RideDAO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.json.JSONException;
import org.json.JSONObject;
import resource.Message;
import resource.Ride;
import utils.ErrorCode;

import javax.naming.NamingException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class RideRestResource extends RestResource {


    public RideRestResource(HttpServletRequest req, HttpServletResponse res) {
        super(req, res);
    }

    public void getRideList() throws IOException {
        try {
            List<Integer> RideIds = RideDAO.getRideIds();
            JSONObject resJSON = new JSONObject();
            resJSON.put("ride-ids-list", RideIds);
            res.setStatus(HttpServletResponse.SC_OK);
            res.setContentType("application/json");
            res.getWriter().write((new JSONObject()).put("data", resJSON).toString());
        } catch (Throwable e){
            ErrorCode ec = ErrorCode.INTERNAL_ERROR;
            res.setStatus(ec.getHTTPCode());
            res.getWriter().write(ec.toJSON().toString());
            logger.error("stacktrace:", e);
        }
    }

    public void getRide() throws IOException{
        try {
            String op = req.getRequestURI();
            String[] tokens = op.split("/");
            int rideid = Integer.parseInt(tokens[4]);
            Ride ride = RideDAO.getRideById(rideid);
            if (ride==null){
                ErrorCode ec = ErrorCode.RIDE_NOT_FOUND;
                res.setStatus(ec.getHTTPCode());
                res.getWriter().write(ec.toJSON().toString());
            } else {
                JSONObject rideJSON = ride.toJSON();
                res.setStatus(HttpServletResponse.SC_OK);
                logger.info(rideJSON.toString());
                res.getWriter().write(rideJSON.toString());
            }
        } catch (NamingException | SQLException e){
            ErrorCode ec = ErrorCode.INTERNAL_ERROR;
            res.setStatus(ec.getHTTPCode());
            res.getWriter().write(ec.toJSON().toString());
            logger.error("stacktrace:", e);
        }
    }


    public void insertRide() throws IOException{
        try {
            final Ride ride = Ride.fromJSON(req.getInputStream());
            int insertResult = RideDAO.insertRide(ride);
            if (insertResult == -2) {
                ErrorCode ec = ErrorCode.RIDE_ALREADY_PRESENT;
                res.setStatus(ec.getHTTPCode());
                res.getWriter().write(ec.toJSON().toString());
            } else if (insertResult == -3) {
                ErrorCode ec = ErrorCode.PARK_NOT_FOUND;
                res.setStatus(ec.getHTTPCode());
                res.getWriter().write(ec.toJSON().toString());
            } else if (insertResult == -4) {
                ErrorCode ec = ErrorCode.MODEL_NOT_FOUND;
                res.setStatus(ec.getHTTPCode());
                res.getWriter().write(ec.toJSON().toString());
            } else if (insertResult==-1) {

                ErrorCode ec = ErrorCode.INTERNAL_ERROR;
                res.setStatus(ec.getHTTPCode());
                res.getWriter().write(ec.toJSON().toString());

            } else {

                JSONObject resJSON = new JSONObject();
                JSONObject newRideIdJSON = new JSONObject();
                newRideIdJSON.put("rideid", insertResult);
                resJSON.put("data", newRideIdJSON);
                res.setContentType("application/json");
                res.setStatus(HttpServletResponse.SC_OK);
                res.getWriter().write(resJSON.toString());
            }
        } catch (JSONException e){
            ErrorCode ec = ErrorCode.BADLY_FORMATTED_JSON;
            res.setStatus(ec.getHTTPCode());
            res.getWriter().write(ec.toJSON().toString());
            logger.error("stacktrace:", e);
        } catch (SQLException | NamingException e) {
            ErrorCode ec = ErrorCode.INTERNAL_ERROR;
            res.setStatus(ec.getHTTPCode());
            res.getWriter().write(ec.toJSON().toString());
            logger.error("stacktrace:", e);
        }
    }


    public void updateRide() throws IOException {

        String op = req.getRequestURI();
        String[] tokens = op.split("/");
        int rideid = Integer.parseInt(tokens[4]);
        try{
            final Ride ride = Ride.fromJSON(req.getInputStream());
            logger.debug(rideid);
            logger.debug(ride.getRideid());
            if (rideid!=ride.getRideid()){
                ErrorCode ec =  ErrorCode.RIDEID_MISMATCH;
                res.setStatus(ec.getHTTPCode());
                res.getWriter().write(ec.toJSON().toString());
            } else {
                int updateResult = RideDAO.updateRide(rideid, ride);
                if (updateResult == -2) {
                    ErrorCode ec = ErrorCode.RIDE_NOT_FOUND;
                    res.setStatus(ec.getHTTPCode());
                    res.getWriter().write(ec.toJSON().toString());
                } else if (updateResult == -3) {
                    ErrorCode ec = ErrorCode.PARK_NOT_FOUND;
                    res.setStatus(ec.getHTTPCode());
                    res.getWriter().write(ec.toJSON().toString());
                } else if (updateResult == -4) {
                    ErrorCode ec = ErrorCode.MODEL_NOT_FOUND;
                    res.setStatus(ec.getHTTPCode());
                    res.getWriter().write(ec.toJSON().toString());
                } else if (updateResult == 0) {
                    Message m = new Message(true, "Ride updated correctly");
                    res.setStatus(HttpServletResponse.SC_OK);
                    res.getWriter().write(m.toJSON().toString());
                } else {
                    ErrorCode ec = ErrorCode.INTERNAL_ERROR;
                    res.setStatus(ec.getHTTPCode());
                    res.getWriter().write(ec.toJSON().toString());
                }
            }
        } catch (JSONException e){
            ErrorCode ec = ErrorCode.BADLY_FORMATTED_JSON;
            res.setStatus(ec.getHTTPCode());
            res.getWriter().write(ec.toJSON().toString());
            logger.error("stacktrace:", e);
        } catch (SQLException | NamingException e){
            ErrorCode ec = ErrorCode.INTERNAL_ERROR;
            res.setStatus(ec.getHTTPCode());
            res.getWriter().write(ec.toJSON().toString());
            logger.error("stacktrace:", e);
        }
    }


    public void deleteRide() throws IOException {
        try {
            String op = req.getRequestURI();
            String[] tokens = op.split("/");
            int rideid = Integer.parseInt(tokens[4]);

            int deletionResult = RideDAO.deleteRide(rideid);
            if (deletionResult==-1){
                ErrorCode ec = ErrorCode.INTERNAL_ERROR;
                res.setStatus(ec.getHTTPCode());
                res.getWriter().write(ec.toJSON().toString());
            } else {
                Message m = new Message(true, "Ride deleted correctly");
                res.setStatus(HttpServletResponse.SC_OK);
                res.getWriter().write(m.toJSON().toString());
            }
        } catch (NamingException | SQLException e){
            ErrorCode ec = ErrorCode.INTERNAL_ERROR;
            res.setStatus(ec.getHTTPCode());
            res.getWriter().write(ec.toJSON().toString());
            logger.error("stacktrace:", e);
        }
    }
}
