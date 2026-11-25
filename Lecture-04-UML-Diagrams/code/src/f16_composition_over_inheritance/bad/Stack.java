package f16_composition_over_inheritance.bad;

import java.util.ArrayList;

// "A Stack IS AN ArrayList": a shortcut that hands out every list method
public class Stack extends ArrayList<Integer> {
    private static final long serialVersionUID = 1L;

    public void push(int value) {
        add(value);
    }

    public int pop() {
        return remove(size() - 1);
    }
}
