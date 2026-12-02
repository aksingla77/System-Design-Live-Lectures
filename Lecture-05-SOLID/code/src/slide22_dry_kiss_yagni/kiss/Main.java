package slide22_dry_kiss_yagni.kiss;

public class Main {
    public static void main(String[] args) {
        int a = 7, b = 12, c = 9;

        // Bad: takes a minute to check
        int max1 = a > b
                ? (a > c ? a : c)
                : (b > c ? b : c);

        // Better: takes a second
        int max2 = Math.max(a, Math.max(b, c));

        System.out.println(max1 + " " + max2);
    }
}
