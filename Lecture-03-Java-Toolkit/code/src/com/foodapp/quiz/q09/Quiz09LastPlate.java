package com.foodapp.quiz.q09;

// Frame 09 PREDICT. Expected output: Plates sold: 2 (we had 1)
public class Quiz09LastPlate {
    public static void main(String[] args) throws InterruptedException {
        DishStock biryani = new DishStock(1);
        Customer rahul = new Customer("Rahul");
        Customer priya = new Customer("Priya");

        Thread t1 = new Thread(() -> rahul.orderFrom(biryani));
        Thread t2 = new Thread(() -> priya.orderFrom(biryani));
        t1.start();
        t2.start();
        t1.join();
        t2.join();

        int sold = 0;
        if (rahul.gotPlate()) {
            sold++;
        }
        if (priya.gotPlate()) {
            sold++;
        }
        System.out.println("Plates sold: " + sold + " (we had 1)");
    }
}