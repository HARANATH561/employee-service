package com.validation.custom;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/enrollments")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.TEXT_PLAIN)
public class EnrollmentResource {

    @Inject
    EnrollmentService enrollmentService;

    @POST
    public Response enroll(@Valid EnrollmentRequest request) {
        String result = enrollmentService.enroll(request);
        return Response.status(Response.Status.CREATED).entity(result).build();
    }
}