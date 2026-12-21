package com.baseApplication;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.config.inject.ConfigProperty;

@Path("/hello")
public class GreetingResource
{

    @Inject
    GreetingService service;

    @ConfigProperty(name = "app.pname", defaultValue = "Hi")
    String pname;
    //Base Application Example1
    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String hello(@QueryParam("name") String name)
    {
        return service.greet(name);
    }
//Properties Example2
    @Path("/prop")
    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String propMethod()
    {
        return pname;
    }


}