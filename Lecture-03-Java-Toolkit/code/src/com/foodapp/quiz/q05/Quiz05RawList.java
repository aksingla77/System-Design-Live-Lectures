package com.foodapp.quiz.q05;

import java.util.ArrayList;
import java.util.List;

// Frame 05 PREDICT. It compiles (with a warning), prints "Masala Dosa",
// then crashes with ClassCastException on the second item.
public class Quiz05RawList {
    @SuppressWarnings({"rawtypes", "unchecked"})
    public static void main(String[] args) {
        List items = new ArrayList();
        items.add(new MenuItem("Masala Dosa"));
        items.add("Paneer Tikka");

        for (Object o : items) {
            MenuItem item = (MenuItem) o;
            System.out.println(item.getName());
        }
    }
}
