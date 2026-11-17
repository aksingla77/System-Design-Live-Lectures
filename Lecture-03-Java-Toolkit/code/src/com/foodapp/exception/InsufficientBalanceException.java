package com.foodapp.exception;

// Checked: a low balance is normal, so the compiler makes every caller plan for it
public class InsufficientBalanceException extends Exception {
    private static final long serialVersionUID = 1L;

    private final double shortBy;

    public InsufficientBalanceException(double needed, double available) {
        super("Need Rs " + needed + ", have Rs " + available);
        this.shortBy = needed - available;
    }

    public double getShortBy() {
        return shortBy;
    }
}
