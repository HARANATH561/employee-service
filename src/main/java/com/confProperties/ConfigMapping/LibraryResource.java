package com.confProperties.ConfigMapping;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/library")
@Produces(MediaType.TEXT_PLAIN)
public class LibraryResource {

    @Inject
    LibraryConfig config;

    @Inject
    FineCalculatorService fineService;

    @GET
    @Path("/info")
    public String info() {
        return fineService.describeRules();
    }

    @GET
    @Path("/fine/{days}")
    public String fine(@PathParam("days") int days) {
        return "Overdue " + days + " day(s) in " + config.name()
                + " -> Fine: " + fineService.calculateFine(days);
    }
}