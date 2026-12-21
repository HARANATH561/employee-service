package com.cdi.qualifier;


import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;

@Path("/report")
public class ReportResource {

    @Inject
    @Csv
    ReportExporter csvExporter;

    @Inject
    @Json
    ReportExporter jsonExporter;

    @GET
    @Path("/csv")
    public String exportCsv(@QueryParam("text") String text) {
        return csvExporter.export(text != null ? text : "hello world");
    }

    @GET
    @Path("/json")
    public String exportJson(@QueryParam("text") String text) {
        return jsonExporter.export(text != null ? text : "hello world");
    }
}