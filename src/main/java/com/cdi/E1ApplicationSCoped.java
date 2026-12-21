package com.cdi;


import jakarta.enterprise.context.ApplicationScoped;
import java.util.concurrent.atomic.AtomicLong;

@ApplicationScoped
public class E1ApplicationSCoped {

    private final AtomicLong count = new AtomicLong(0);

    public long incrementAndGet() {
        return count.incrementAndGet();
    }
}
