package slide12_birds.java_does_it_too;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// Slide 12 PREDICT: Java's own List breaks L the same way
public class Main {
    public static void main(String[] args) {
        List<String> copy = new ArrayList<>(Arrays.asList("Asha", "Ravi"));
        copy.add("Meena");
        System.out.println("Copied into an ArrayList: " + copy.size());   // 3

        List<String> names = Arrays.asList("Asha", "Ravi");
        System.out.println(names.size());   // 2
        names.add("Meena");                 // UnsupportedOperationException: fixed size
        System.out.println(names.size());
    }
}
