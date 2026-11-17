package com.foodapp.quiz.q09;

// No synchronized: two threads can both pass the check before either takes the plate
class DishStock {
    private int platesLeft;

    DishStock(int platesLeft) {
        this.platesLeft = platesLeft;
    }

    boolean order() {
        if (platesLeft > 0) {
            checkWithKitchen();
            platesLeft--;
            return true;
        }
        return false;
    }

    // The kitchen takes half a second to confirm, like a slow network call
    private void checkWithKitchen() {
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}