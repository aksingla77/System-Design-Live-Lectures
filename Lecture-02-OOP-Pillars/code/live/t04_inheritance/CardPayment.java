package t04_inheritance;

class CardPayment extends Payment {
    private final String cardNumber;

    CardPayment(double amount, String cardNumber) {
        super(amount);
        this.cardNumber = cardNumber;
    }

    @Override                                                                   // new
    void pay() {                                                                // new
        String lastFour = cardNumber.substring(cardNumber.length() - 4);        // new
        System.out.println("Paid Rs " + amount + " using card ending " + lastFour); // new
    }                                                                           // new
}
