package t07_abstraction;

public class Main {
    public static void main(String[] args) {
        UpiPayment upi = new UpiPayment(410, "rahul@okaxis");
        CardPayment card = new CardPayment(250, "4111111111114242");
        CashOnDelivery cash = new CashOnDelivery(180);

        upi.pay();
        card.pay();
        cash.pay();

        upi.refund();                                               // new
        card.refund();                                              // new
        // cash.refund();                                              // new
    }
}
