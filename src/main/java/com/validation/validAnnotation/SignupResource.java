package com.validation.validAnnotation;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/signup")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.TEXT_PLAIN)
public class SignupResource {

    @Inject
    SignupService signupService;

    @POST
    public Response signup(@Valid UserSignupRequest request) {
        String message = signupService.register(request);
        return Response.status(Response.Status.CREATED).entity(message).build();
    }
}