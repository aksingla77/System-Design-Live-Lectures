package com.foodapp.model;

import com.foodapp.exception.InsufficientBalanceException;

public class Wallet {
    private double balance;

    public double getBalance() {
        return balance;
    }

    public void addMoney(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        balance += amount;
    }

    public void pay(double amount) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException(amount, balance);
        }
        balance -= amount;
    }
}
