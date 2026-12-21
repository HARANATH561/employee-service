package com.baseApplication;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class GreetingService
{
    public String greet(String name)
    {
        return "Hello, " + (name != null ? name : "World") + " from Quarkus!";
    }
}
