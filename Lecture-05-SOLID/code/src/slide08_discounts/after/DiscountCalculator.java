package slide08_discounts.after;

// Never changes when a new discount is added
class DiscountCalculator {
    private final Discount discount;

    DiscountCalculator(Discount discount) {
        this.discount = discount;
    }

    double finalPrice(double amount) {
        return discount.apply(amount);
    }
}
