package com.vf.dx.api;

import io.smallrye.faulttolerance.api.CircuitBreakerName;
import org.eclipse.microprofile.faulttolerance.*;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/ping")
@Produces(MediaType.TEXT_PLAIN)
public class PingResource {

    private int counter = 0;

    @GET
    @Retry(maxRetries = 3, delay = 200)
    @CircuitBreakerName("ping-upstream")
    @CircuitBreaker(requestVolumeThreshold = 4, failureRatio = 0.5, delay = 1000)
    // @Timeout(500)
    @Fallback(fallbackMethod = "pingFallback")
    public String ping() {
        counter++;
        if (counter % 3 != 0) {
            // Simulate a failure for demonstration purposes
            throw new RuntimeException("Simulated failure");
        }
        return "Pong";
    }

    public String pingFallback() {
        return "Pong from Fallback";
    }
}
