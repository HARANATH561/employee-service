package com.cdi.produces;



public class AppInfo {
    private String name;
    private String environment;

    public AppInfo() {
    }

    public AppInfo(String name, String environment) {
        this.name = name;
        this.environment = environment;
    }

    public String getName() {
        return name;
    }

    public String getEnvironment() {
        return environment;
    }
}