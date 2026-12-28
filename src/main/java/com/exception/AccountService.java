package com.exception;

import jakarta.enterprise.context.ApplicationScoped;
import java.util.concurrent.atomic.AtomicReference;

@ApplicationScoped
public class AccountService {

    private final AtomicReference<Double> balance = new AtomicReference<>(500.0);

    public double withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than 0");
        }

        double current = balance.get();
        if (amount > current) {
            throw new InsufficientBalanceException(current, amount);
        }

        return balance.updateAndGet(b -> b - amount);
    }
}