package rest;

import dao.DeviceDAO;
import dao.RideDAO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.json.JSONException;
import org.json.JSONObject;
import resource.Device;
import utils.ErrorCode;

import javax.naming.NamingException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DeviceRestResource extends RestResource {

    public DeviceRestResource(HttpServletRequest req, HttpServletResponse res) {
        super(req, res);
    }

    public void getRideDevices() throws IOException {
        String op = req.getRequestURI();
        String[] tokens = op.split("/");
        try {
            int rideid = Integer.parseInt(tokens[5]);

            List<Integer> devicesIdsList = DeviceDAO.getDevicesIdsByRide(rideid);

            List<Device> devices = new ArrayList<>();

            for (Integer integer : devicesIdsList) {
                devices.add(DeviceDAO.getDevice(integer));
            }

            JSONObject resJSON = new JSONObject().put("data", new JSONObject().put("devices-list", devices));
            res.setStatus(HttpServletResponse.SC_OK);
            res.getWriter().write(resJSON.toString());

        } catch (SQLException | NamingException e){
            ErrorCode ec = ErrorCode.INTERNAL_ERROR;
            res.setStatus(ec.getHTTPCode());
            res.getWriter().write(ec.toJSON().toString());
            logger.error("stacktrace:", e);
        }
    }

    public void insertRideDevices() throws IOException {
        String op = req.getRequestURI();
        String[] tokens = op.split("/");
        int rideid = Integer.parseInt(tokens[5]);
        try {
            if (RideDAO.getRideById(rideid) == null) {
                ErrorCode ec = ErrorCode.RIDE_NOT_FOUND;
                res.setStatus(ec.getHTTPCode());
                res.getWriter().write(ec.toJSON().toString());
            } else {
                List<Device> devices = Device.fromJSONlist(req.getInputStream());
                List<JSONObject> errors = new ArrayList<>();
                int resultInsert;
                JSONObject error;
                for (Device device : devices) {
                    resultInsert = DeviceDAO.insertDevice(device);
                    if (resultInsert != 0) {
                        error = new JSONObject();
                        error.put("device", device);
                        if (resultInsert == -2) {
                            error.put("reason", "rideid not found");
                        } else if (resultInsert == -1) {
                            error.put("reason", "unknown");
                        }
                        errors.add(error);
                    }
                }


                JSONObject resJSON = new JSONObject();
                if (errors.size() > 0) {
                    resJSON.put("total", devices.size());
                    resJSON.put("failed", errors.size());
                    resJSON.put("errors", errors);
                } else {
                    res.setStatus(HttpServletResponse.SC_OK);
                    resJSON.put("result", "successfull");
                }

                res.getWriter().write(resJSON.toString());

            }
        } catch (JSONException e) {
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


    public void deleteRideDevices() throws IOException {
        String op = req.getRequestURI();
        String[] tokens = op.split("/");
        int rideid = Integer.parseInt(tokens[5]);
        try {
            if (RideDAO.getRideById(rideid) == null) {
                ErrorCode ec = ErrorCode.RIDE_NOT_FOUND;
                res.setStatus(ec.getHTTPCode());
                res.getWriter().write(ec.toJSON().toString());
            } else {
                List<Integer> devicesIdsList = DeviceDAO.getDevicesIdsByRide(rideid);
                List<JSONObject> errors = new ArrayList<>();
                int resultInsert;
                JSONObject error;
                for (Integer integer : devicesIdsList) {
                    resultInsert = DeviceDAO.deleteDevice(integer);
                    if (resultInsert != 0) {
                        error = new JSONObject();
                        error.put("deviceid", integer);
                        if (resultInsert == -2) {
                            error.put("reason", "rideid not found");
                        } else if (resultInsert == -1) {
                            error.put("reason", "unknown");
                        }
                        errors.add(error);
                    }
                }


                JSONObject resJSON = new JSONObject();
                if (errors.size()>0) {
                    resJSON.put("total", devicesIdsList.size());
                    resJSON.put("failed", errors.size());
                    resJSON.put("errors", errors);
                } else {
                    res.setStatus(HttpServletResponse.SC_OK);
                    resJSON.put("result", "successfull");
                }

                res.getWriter().write(resJSON.toString());

            }
        }  catch (SQLException | NamingException e){
            ErrorCode ec = ErrorCode.INTERNAL_ERROR;
            res.setStatus(ec.getHTTPCode());
            res.getWriter().write(ec.toJSON().toString());
            logger.error("stacktrace:", e);
        }

    }

    public void getDevice() throws IOException {
        String op = req.getRequestURI();
        String[] tokens = op.split("/");
        try {
            int deviceid = Integer.parseInt(tokens[4]);
            Device device = DeviceDAO.getDevice(deviceid);
            if (device==null){
                ErrorCode ec = ErrorCode.DEVICE_NOT_FOUND;
                res.setStatus(ec.getHTTPCode());
                res.getWriter().write(ec.toJSON().toString());
            } else {
                res.setStatus(HttpServletResponse.SC_OK);
                JSONObject resJSON = new JSONObject();
                JSONObject deviceJSON = new JSONObject();
                deviceJSON.put("device", device.toJSON());
                resJSON.put("data", deviceJSON);
                res.getWriter().write(resJSON.toString());
            }

        } catch (SQLException | NamingException e){
            ErrorCode ec = ErrorCode.INTERNAL_ERROR;
            res.setStatus(ec.getHTTPCode());
            res.getWriter().write(ec.toJSON().toString());
            logger.error("stacktrace:", e);
        }
    }

    public void updateDevice() throws IOException {
        String op = req.getRequestURI();
        String[] tokens = op.split("/");
        try {
            int deviceid = Integer.parseInt(tokens[4]);
            Device device = Device.fromJSON(req.getInputStream());
            if(deviceid!=device.getDeviceid()){

            } else {
                int resultUpdate = DeviceDAO.updateDevice(deviceid, device);
                if (resultUpdate==-2){
                    ErrorCode ec = ErrorCode.DEVICE_NOT_FOUND;
                    res.setStatus(ec.getHTTPCode());
                    res.getWriter().write(ec.toJSON().toString());
                } else if (resultUpdate==-3){
                    ErrorCode ec = ErrorCode.RIDE_NOT_FOUND;
                    res.setStatus(ec.getHTTPCode());
                    res.getWriter().write(ec.toJSON().toString());
                } else if (resultUpdate==-1){
                    ErrorCode ec = ErrorCode.INTERNAL_ERROR;
                    res.setStatus(ec.getHTTPCode());
                    res.getWriter().write(ec.toJSON().toString());
                } else {
                    JSONObject resJSON = new JSONObject();
                    res.setStatus(HttpServletResponse.SC_OK);
                    resJSON.put("result", "successfull");
                    res.getWriter().write(resJSON.toString());
                }
            }


        } catch (JSONException e) {
            ErrorCode ec = ErrorCode.BADLY_FORMATTED_JSON;
            res.setStatus(ec.getHTTPCode());
            res.getWriter().write(ec.toJSON().toString());
            logger.error("stacktrace:", e);
        }  catch (SQLException | NamingException e){
            ErrorCode ec = ErrorCode.INTERNAL_ERROR;
            res.setStatus(ec.getHTTPCode());
            res.getWriter().write(ec.toJSON().toString());
            logger.error("stacktrace:", e);
        }
    }

    public void insertDevice() throws IOException {
        String op = req.getRequestURI();
        String[] tokens = op.split("/");
        try {
            Device device = Device.fromJSON(req.getInputStream());
            int resultInsertion = DeviceDAO.insertDevice(device);
            if (resultInsertion == 0) {
                JSONObject resJSON = new JSONObject();
                res.setStatus(HttpServletResponse.SC_OK);
                resJSON.put("result", "successfull");
                res.getWriter().write(resJSON.toString());
            } else if (resultInsertion == -2) {
                ErrorCode ec = ErrorCode.RIDE_NOT_FOUND;
                res.setStatus(ec.getHTTPCode());
                res.getWriter().write(ec.toJSON().toString());
            } else {
                ErrorCode ec = ErrorCode.INTERNAL_ERROR;
                res.setStatus(ec.getHTTPCode());
                res.getWriter().write(ec.toJSON().toString());
            }
        } catch (JSONException e) {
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

    public void deleteDevice() throws IOException {
        String op = req.getRequestURI();
        String[] tokens = op.split("/");
        try {
            int deviceid = Integer.parseInt(tokens[4]);
            int resultDeletion = DeviceDAO.deleteDevice(deviceid);
            if (resultDeletion==0){
                res.setStatus(HttpServletResponse.SC_OK);
                res.getWriter().write(new JSONObject().put("result", "successful").toString());
            } else if(resultDeletion==-1){
                ErrorCode ec = ErrorCode.DEVICE_NOT_FOUND;
                res.setStatus(ec.getHTTPCode());
                res.getWriter().write(ec.toJSON().toString());
            }
        } catch (SQLException | NamingException e){
            ErrorCode ec = ErrorCode.INTERNAL_ERROR;
            res.setStatus(ec.getHTTPCode());
            res.getWriter().write(ec.toJSON().toString());
            logger.error("stacktrace:", e);
        }
    }
}
