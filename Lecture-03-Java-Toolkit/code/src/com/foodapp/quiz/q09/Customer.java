package com.foodapp.quiz.q09;

class Customer {
    private final String name;
    private String result = "still waiting";

    Customer(String name) {
        this.name = name;
    }

    void orderFrom(DishStock stock) {
        if (stock.order()) {
            result = "got the biryani";
        } else {
            result = "was told it's sold out";
        }
    }

    boolean gotPlate() {
        return result.equals("got the biryani");
    }

    @Override
    public String toString() {
        return name + ": " + result;
    }
}
