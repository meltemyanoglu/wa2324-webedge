package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import rest.DeviceRestResource;
import rest.RideRestResource;
import utils.ErrorCode;

import javax.naming.NamingException;
import java.io.IOException;
import java.sql.SQLException;

public class RestDispatcherServlet extends AbstractServlet{



    @Override
    public void service(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        String op = req.getRequestURI();
        if(processRide(req, res)){
            return;
        }
        if(processDevice(req, res)){
            return;
        }
        writeError(res, ErrorCode.OPERATION_UNKNOWN);
        logger.warn("requested op " + op);

    }

    private boolean processRide(HttpServletRequest req, HttpServletResponse res) throws IOException {
        String op = req.getRequestURI();
        String[] tokens = op.split("/");
        //the first token will always be the empty;
        //the second will be the context;
        //the third should be "ride";
        if (tokens.length<4 || !(tokens[3].equals("ride") || tokens[3].equals("list"))){
            return false;
        }

        if (tokens.length==4 && tokens[3].equals("ride")){
            switch (req.getMethod()) {
                case "POST":
                    new RideRestResource(req, res).insertRide();
                    break;
                default:
                    writeError(res, ErrorCode.METHOD_NOT_ALLOWED);
            }
        }
        else if (tokens.length==5 && tokens[3].equals("list") && tokens[4].equals("ride")){
            switch (req.getMethod()) {
                case "GET":
                    new RideRestResource(req, res).getRideList();
                    break;
                default:
                    writeError(res, ErrorCode.METHOD_NOT_ALLOWED);
            }
        } else if(tokens[3].equals("ride")){

            try{
                Integer.parseInt(tokens[4]);
                switch (req.getMethod()) {
                    case "GET":
                        new RideRestResource(req, res).getRide();
                        break;
                    case "PUT":
                        new RideRestResource(req, res).updateRide();
                        break;
                    case "DELETE":
                        new RideRestResource(req, res).deleteRide();
                        break;
                    default:
                        writeError(res, ErrorCode.METHOD_NOT_ALLOWED);
                }
            } catch (NumberFormatException e){
                writeError(res, ErrorCode.WRONG_REST_FORMAT);
            }
        } else {
            return  false;
        }

        return true;
    }


    private boolean processDevice(HttpServletRequest req, HttpServletResponse res) throws IOException {
        String op = req.getRequestURI();
        String[] tokens = op.split("/");

        //the user is not interested in devices
        if (tokens.length<4 || !tokens[3].equals("device")){
            return false;
        }


        if(tokens.length==6 && tokens[4].equals("ride")) {
            //the user wants to deal with all the devices associated to a specific ride
            try {
                Integer.parseInt(tokens[5]);
                switch (req.getMethod()){
                    case "GET":
                        //the user wants all the devices for a ride
                        new DeviceRestResource(req, res).getRideDevices();
                        break;
                    case "POST":
                        //the user wants to put all in the DB all the devices associated to a specific ride
                        new DeviceRestResource(req, res).insertRideDevices();
                        break;
                    case "DELETE":
                        //the user wants to delete all devices associated to a ride
                        new DeviceRestResource(req, res).deleteRideDevices();
                        break;
                    default:
                        writeError(res, ErrorCode.METHOD_NOT_ALLOWED);
                        logger.warn("requested op " + op);
                }
            } catch (NumberFormatException e){
                writeError(res, ErrorCode.WRONG_REST_FORMAT);
            }
        } else if (tokens.length==5) {
            try{
                Integer.parseInt(tokens[4]);
                switch (req.getMethod()){
                    case "GET":
                        new DeviceRestResource(req, res).getDevice();
                        break;
                    case "PUT":
                        new DeviceRestResource(req, res).updateDevice();
                        break;
                    case "DELETE":
                        new DeviceRestResource(req, res).deleteDevice();
                        break;
                    default:
                        writeError(res, ErrorCode.METHOD_NOT_ALLOWED);
                        logger.warn("requested op "+op);
                }
            } catch (NumberFormatException e){
                writeError(res, ErrorCode.WRONG_REST_FORMAT);
            }
        } else if(tokens.length==4){
            switch (req.getMethod()) {
                case "POST":
                    new DeviceRestResource(req, res).insertDevice();
                    break;
                default:
                    writeError(res, ErrorCode.METHOD_NOT_ALLOWED);
                    logger.warn("requested op " + op);
            }
        } else {
            writeError(res, ErrorCode.OPERATION_UNKNOWN);
            logger.warn("requested op " + op);
        }


        return true;
    }
}
