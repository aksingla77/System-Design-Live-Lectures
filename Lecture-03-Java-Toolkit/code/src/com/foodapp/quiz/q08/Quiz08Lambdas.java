package com.foodapp.quiz.q08;

// Frame 08 PREDICT. Expected output: 400.0
public class Quiz08Lambdas {
    public static void main(String[] args) {
        Discount festive = amount -> amount * 0.9;
        Discount flat50 = amount -> amount - 50;
        System.out.println(flat50.apply(festive.apply(500)));
    }
}
