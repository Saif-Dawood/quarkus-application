package com.vf.dx.api;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/accounts")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AccountResource {
    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") String id) {
        // Logic to retrieve account by ID
        return Response.ok(new Account(id, "PREPAID")).build();
    }

    public record Account(String id, String segment) {}
}
