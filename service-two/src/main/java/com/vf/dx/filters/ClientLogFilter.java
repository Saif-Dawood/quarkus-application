package com.vf.dx.filters;

import jakarta.ws.rs.client.*;
import jakarta.ws.rs.core.MultivaluedMap;
import java.io.IOException;
import org.jboss.logging.Logger;

public class ClientLogFilter implements ClientRequestFilter, ClientResponseFilter {
    private static final Logger LOG = Logger.getLogger(ClientLogFilter.class);

    @Override
    public void filter(ClientRequestContext requestContext) throws IOException {
        LOG.infof("→ %s %s", requestContext.getMethod(), requestContext.getUri());
    }

    @Override
    public void filter(ClientRequestContext requestContext, ClientResponseContext responseContext) throws IOException {
        LOG.infof("← %d %s", responseContext.getStatus(),
            responseContext.getStatusInfo());
    }
}

