package t04_inheritance;

public class Main {
    public static void main(String[] args) {
        UpiPayment upi = new UpiPayment(410, "rahul@okaxis");
        CardPayment card = new CardPayment(250, "4111111111114242");

        upi.pay();                                  // new
        System.out.println(upi.getReceipt());

        card.pay();                                 // new
        System.out.println(card.getReceipt());
    }
}
