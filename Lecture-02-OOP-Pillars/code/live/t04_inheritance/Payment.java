package t04_inheritance;

class Payment {
    protected final double amount;

    Payment(double amount) {
        this.amount = amount;
    }

    void pay() {                                        // new
        System.out.println("Paying Rs " + amount);      // new
    }                                                   // new

    final String getReceipt() {
        return "Receipt: Rs " + amount + " paid";
    }
}
