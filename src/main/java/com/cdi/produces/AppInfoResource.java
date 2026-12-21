package com.cdi.produces;


import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/app-info")
public class AppInfoResource {

    @Inject
    AppInfo appInfo;

    @Inject
    String stn;

    @GET
    public String getInfo() {
        return appInfo.getName() + " (" + appInfo.getEnvironment() + ")";
    }

    @Path("/strm")
    @GET
    public String str() {
        return stn;
    }
}