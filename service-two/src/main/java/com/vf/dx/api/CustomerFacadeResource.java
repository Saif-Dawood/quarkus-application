package com.vf.dx.api;

import com.vf.dx.client.AccountClient;
import io.smallrye.mutiny.Uni;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

@Path("/customers")
@Produces(MediaType.APPLICATION_JSON)
public class CustomerFacadeResource {
    @Inject @RestClient AccountClient accountClient;

    @GET
    @Path("/{id}/account")
    public Uni<AccountClient.AccountDto> getCustomerAccount(@PathParam("id") String id) {
        return accountClient.getById(id);
    }
}
