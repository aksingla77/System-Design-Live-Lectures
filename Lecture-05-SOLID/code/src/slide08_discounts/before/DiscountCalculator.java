package slide08_discounts.before;

class DiscountCalculator {
    double finalPrice(String type, double amount) {
        if (type.equals("REGULAR")) {
            return amount;
        } else if (type.equals("PREMIUM")) {
            return amount * 0.9;
        } else if (type.equals("STUDENT")) {
            return amount * 0.8;
        }
        // festive? employee? first order? Open this class again.
        throw new IllegalArgumentException("Unknown type: " + type);
    }
}
