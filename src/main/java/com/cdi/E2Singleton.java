package com.cdi;



import jakarta.inject.Singleton;
import java.time.Instant;

@Singleton
public class E2Singleton {

    private final Instant startedAt = Instant.now();

    public Instant getStartedAt() {
        return startedAt;
    }
}
