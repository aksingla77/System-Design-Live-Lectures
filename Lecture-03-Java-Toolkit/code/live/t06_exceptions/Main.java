package t06_exceptions;

public class Main {
    public static void main(String[] args) {
        Menu menu = new Menu();
        menu.add(new MenuItem("Masala Dosa", 120));
        menu.add(new MenuItem("Paneer Tikka", 250));

        try {
            MenuItem item = menu.findItem("Pizza");
            System.out.println("Added to cart");
            System.out.println("Price: Rs " + item.getPrice());
        } catch (ItemNotFoundException e) {
            System.out.println("Sorry: " + e.getMessage());
        } finally {
            System.out.println("Search finished");
        }

        Wallet wallet = new Wallet();
        wallet.addMoney(100);
        try {                                                      // new
            wallet.pay(menu.findItem("Paneer Tikka").getPrice());
            System.out.println("Paid");                            // new
        } catch (InsufficientBalanceException e) {                 // new
            System.out.println("Payment failed: " + e.getMessage()); // new
        }                                                          // new
    }
}
