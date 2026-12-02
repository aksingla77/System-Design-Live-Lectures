package slide08_discounts.before;

public class Main {
    public static void main(String[] args) {
        DiscountCalculator calc = new DiscountCalculator();
        System.out.println("Regular: " + calc.finalPrice("REGULAR", 1000));
        System.out.println("Premium: " + calc.finalPrice("PREMIUM", 1000));
        System.out.println("Student: " + calc.finalPrice("STUDENT", 1000));

        // A typo compiles fine. It only fails when a real customer hits it.
        System.out.println("Student: " + calc.finalPrice("STUDNET", 1000));
    }
}
