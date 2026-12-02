package slide08_discounts.after;

class PremiumDiscount implements Discount {
    @Override
    public double apply(double amount) {
        return amount * 0.9;
    }
}
