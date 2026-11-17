package com.foodapp.quiz.q10;

// Frame 10 PREDICT. Expected output: a number below 200000, different on every run.
// Run it 2 or 3 times to show the number changes.
public class Quiz10LostUpdate {
    static int count = 0;

    public static void main(String[] args) throws InterruptedException {
        Runnable add = () -> {
            for (int i = 0; i < 100_000; i++) {
                count++;
            }
        };

        Thread a = new Thread(add);
        Thread b = new Thread(add);
        a.start();
        b.start();
        a.join();
        b.join();

        System.out.println(count);
    }
}
