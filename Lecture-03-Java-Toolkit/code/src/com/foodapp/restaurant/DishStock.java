package com.foodapp.restaurant;

// synchronized: only one customer's thread can be inside order() at a time,
// so the check and the update can't be split by another thread
public class DishStock {
    private int platesLeft;
    private int confirmed = 0;

    public DishStock(int platesLeft) {
        this.platesLeft = platesLeft;
    }

    public synchronized boolean order() {
        if (platesLeft > 0) {
            checkWithKitchen();
            platesLeft--;
            confirmed++;
            return true;
        }
        return false;
    }

    private void checkWithKitchen() {
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public synchronized int getPlatesLeft() {
        return platesLeft;
    }

    public synchronized int getConfirmed() {
        return confirmed;
    }
}
