package com.cdi.Client.Proxy;


import jakarta.enterprise.context.RequestScoped;
import java.util.UUID;

@RequestScoped
public class RequestTokenService {

    // Created fresh for every incoming request
    private final String instanceId = UUID.randomUUID().toString();

    public String getInstanceId() {
        return instanceId;
    }
}