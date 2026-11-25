package f16_composition_over_inheritance.good;

import java.util.ArrayList;
import java.util.List;

// "A Stack HAS AN ArrayList": only push, pop and size are let through
public class Stack {
    private final List<Integer> items = new ArrayList<Integer>();

    public void push(int value) {
        items.add(value);
    }

    public int pop() {
        return items.remove(items.size() - 1);
    }

    public int size() {
        return items.size();    // delegation
    }
}
