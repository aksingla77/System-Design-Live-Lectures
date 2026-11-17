package com.foodapp.quiz.q04;

import java.util.HashMap;
import java.util.Map;

// Frame 04 PREDICT. Expected output: 2 3 null
public class Quiz04MapPut {
    public static void main(String[] args) {
        Map<String, Integer> stock = new HashMap<>();
        stock.put("Dosa", 10);
        stock.put("Idli", 5);
        stock.put("Dosa", 3);
        System.out.println(stock.size() + " " + stock.get("Dosa") + " " + stock.get("Vada"));
    }
}
