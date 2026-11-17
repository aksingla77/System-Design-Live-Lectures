package t08_lambdas;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<MenuItem> menu = new ArrayList<>();
        menu.add(new MenuItem("Paneer Tikka", 250, true));
        menu.add(new MenuItem("Masala Dosa", 120, true));
        menu.add(new MenuItem("Chicken Biryani", 320, false));
        menu.add(new MenuItem("Filter Coffee", 60, true));

        menu.sort((a, b) -> Double.compare(a.getPrice(), b.getPrice())); // new
        System.out.println(menu);

        menu.removeIf(item -> !item.isVeg());                      // new
        System.out.println("Veg only:");                           // new

        menu.forEach(item -> System.out.println(item.getName()));  // new
    }
}
