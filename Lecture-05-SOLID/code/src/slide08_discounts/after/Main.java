package slide08_discounts.after;

public class Main {
    public static void main(String[] args) {
        System.out.println("Premium: " + new DiscountCalculator(new PremiumDiscount()).finalPrice(1000));
        System.out.println("Student: " + new DiscountCalculator(new StudentDiscount()).finalPrice(1000));
        System.out.println("Festive: " + new DiscountCalculator(new FestiveDiscount()).finalPrice(1000));

        // A typo is now a compile error: new StudnetDiscount() does not exist.
    }
}
