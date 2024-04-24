package rest;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class RestResource {

    protected final HttpServletRequest req;
    protected final HttpServletResponse res;
    protected final Logger logger;
    public RestResource(HttpServletRequest req, HttpServletResponse res){
        this.req = req;
        this.res = res;
        this.logger = LogManager.getLogger(this.getClass());
    }

}
