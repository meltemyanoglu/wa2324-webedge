package GroupCreation.servlet;
import GroupCreation.dao.LoadingLogoDAO;
import GroupCreation.resource.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;

@WebServlet(name = "LoadImageServlet", value = "/load")
public final class LoadImageServlet extends AbstractDatabaseServlet {

    /**
     * Loads the photo of an employee.
     *
     * @param req the HTTP request from the client.
     * @param res the HTTP response from the server.
     *
     * @throws ServletException if any error occurs while executing the servlet.
     * @throws IOException      if any error occurs in the client/server communication.
     */
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

        LogContext.setIPAddress(req.getRemoteAddr());


        try {

            // retrieves the request parameter
            String name = req.getParameter("group");

            LogContext.setResource(req.getParameter("group"));

            Group group = new LoadingLogoDAO(getConnection(), name).access().getOutputParam();
//            LOGGER.info("Photo for group {} successfully sent.", group.getPhotoMediaType());
//            LOGGER.info("Photo for group {} successfully sent.", group.getPhoto());

            res.setContentType(group.getPhotoMediaType());
            res.getOutputStream().write(group.getPhoto());
            res.getOutputStream().flush();

            LOGGER.info("Photo for group {} successfully sent.", group.getName());


        } catch (Exception ex) {
            LOGGER.error("Unable to load the photo of the group.", ex);

            res.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        } finally {
            LogContext.removeIPAddress();
            LogContext.removeAction();
            LogContext.removeUser();
        }

    }

}