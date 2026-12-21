package com.cdi.Client.Proxy;


import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/proxy/app")
public class AppProxyDemoResource {

    // 'appTokenService' is a CDI client proxy pointing to one shared instance
    @Inject
    AppTokenService appTokenService;

    @GET
    public String checkProxy() {
        return "Proxy class: " + appTokenService.getClass().getName()
                + " | Real instanceId: " + appTokenService.getInstanceId();
    }
}