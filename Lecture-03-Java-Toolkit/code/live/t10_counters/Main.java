package t10_counters;

// Frame 10: lost updates.
// Live: two tablets each take 100,000 orders on one shared counter. Then fix it twice: synchronized, then AtomicInteger.
public class Main {
    public static void main(String[] args) throws InterruptedException {
        OrderCounter counter = new OrderCounter();

        Runnable takeOrders = () -> {
            for (int i = 0; i < 100_000; i++) {
                counter.next();
            }
        };

        Thread tablet1 = new Thread(takeOrders);
        Thread tablet2 = new Thread(takeOrders);
        tablet1.start();
        tablet2.start();
        tablet1.join();
        tablet2.join();

        System.out.println("Orders counted: " + counter.get() + " (expected 200000)");
    }
}
