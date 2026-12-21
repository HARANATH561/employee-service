package com.cdi.produces;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import java.net.http.HttpClient;

@Path("/client-info")
public class ClientInfoResource {

    @Inject
    HttpClient httpClient;

    @GET
    public String getTimeoutInfo() {
        return "Configured timeout: " + httpClient.connectTimeout().orElseThrow();
    }
}