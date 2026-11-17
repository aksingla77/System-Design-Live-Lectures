package com.foodapp.quiz.q06;

// Frame 06 PREDICT. Expected output: try, caught boom, finally, 1
public class Quiz06Finally {

    static int check() {
        try {
            System.out.println("try");
            throw new RuntimeException("boom");
        } catch (RuntimeException e) {
            System.out.println("caught " + e.getMessage());
            return 1;
        } finally {
            System.out.println("finally");
        }
    }

    public static void main(String[] args) {
        System.out.println(check());
    }
}
