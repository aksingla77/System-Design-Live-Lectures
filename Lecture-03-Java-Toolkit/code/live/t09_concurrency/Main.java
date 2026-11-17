package t09_concurrency;

// Frame 09: two customers, one last biryani.
// Live: run the two orders on two threads, watch the last plate sell twice, then fix it with synchronized.
public class Main {
    public static void main(String[] args) {
        DishStock biryani = new DishStock(1);
        Customer rahul = new Customer("Rahul");
        Customer priya = new Customer("Priya");

        rahul.orderFrom(biryani);
        priya.orderFrom(biryani);

        System.out.println(rahul);
        System.out.println(priya);
    }
}