package com.exception;

import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/accounts")
@Produces(MediaType.APPLICATION_JSON)
public class AccountResource {

    @Inject
    AccountService accountService;

    @POST
    @Path("/withdraw")
    public Response withdraw(@QueryParam("amount") double amount) {
        double remaining = accountService.withdraw(amount);
        return Response.ok()
                .entity("{\"remainingBalance\":" + remaining + "}")
                .build();
    }
}