package com.confProperties.ConfigMapping;

import io.smallrye.config.ConfigMapping;
import io.smallrye.config.WithDefault;
import java.util.Optional;

@ConfigMapping(prefix = "library")
public interface LibraryConfig
{

    String name();

    @WithDefault("3")
    int maxBooksPerMember();

    LateFee lateFee();

    Optional<String> supportEmail();

    interface LateFee
    {
        @WithDefault("1.00")
        double amount();

        @WithDefault("USD")
        String currency();
    }
}