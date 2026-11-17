package com.foodapp.quiz.q03;

import java.util.HashSet;
import java.util.Set;

// Frame 03 PREDICT. Expected output: 2
public class Quiz03SetTrap {
    public static void main(String[] args) {
        Set<MenuItem> dishes = new HashSet<>();
        dishes.add(new MenuItem("Masala Dosa", 120));
        dishes.add(new MenuItem("Masala Dosa", 120));
        System.out.println(dishes.size());
    }
}
