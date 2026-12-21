package com.confProperties.normal;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.config.inject.ConfigProperty;

@Path("/ncp")
public class normalConfProp
{
    @ConfigProperty(name = "app.pname", defaultValue = "Hi")
    String pname;

    @Path("/prop")
    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String propMethod()
    {
        return pname;
    }
}
