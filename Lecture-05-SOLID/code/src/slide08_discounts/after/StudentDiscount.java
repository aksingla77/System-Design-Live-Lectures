package slide08_discounts.after;

class StudentDiscount implements Discount {
    @Override
    public double apply(double amount) {
        return amount * 0.8;
    }
}
