package com.cdi;


import jakarta.enterprise.context.RequestScoped;
import java.util.UUID;

@RequestScoped
public class E3RequestScoped {

    private final String requestId = UUID.randomUUID().toString();

    public String getRequestId() {
        return requestId;
    }
}
