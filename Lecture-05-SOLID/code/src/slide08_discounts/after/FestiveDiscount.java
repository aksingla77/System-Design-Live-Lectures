package slide08_discounts.after;

// Added later. No existing class was opened.
class FestiveDiscount implements Discount {
    @Override
    public double apply(double amount) {
        return amount - 150;
    }
}
