package com.confProperties.ConfigMapping;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class FineCalculatorService {

    @Inject
    LibraryConfig config;

    public String calculateFine(int overdueDays) {
        int safeDays = Math.max(0, overdueDays);
        double total = safeDays * config.lateFee().amount();
        return total + " " + config.lateFee().currency();
    }

    public String describeRules() {
        String contact = config.supportEmail().orElse("not configured");
        return "Library: " + config.name()
                + " | Max books: " + config.maxBooksPerMember()
                + " | Support: " + contact;
    }
}