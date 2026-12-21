package com.cdi.produces;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Singleton;

@ApplicationScoped
public class AppInfoProducer1 {

    @Produces
    @ApplicationScoped
    public AppInfo createAppInfo() {
        return new AppInfo("Billing Service", "dev");
    }

    @Produces
    @Singleton
    public String stn() {
        return "Hello Haranath";
    }

}