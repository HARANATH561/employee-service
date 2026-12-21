package com.cdi.Client.Proxy;


import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/proxy/request")
public class RequestProxyDemoResource {

    // 'requestTokenService' is a CDI client proxy that switches target per request
    @Inject
    RequestTokenService requestTokenService;

    @GET
    public String checkProxy() {
        return "Proxy class: " + requestTokenService.getClass().getName()
                + " | Real instanceId: " + requestTokenService.getInstanceId();
    }
}