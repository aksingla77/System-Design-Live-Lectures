package slide15_workers.after;

public class Main {
    public static void main(String[] args) {
        Workable[] staff = { new Human(), new Robot() };
        for (Workable w : staff) {
            w.work();
        }

        Eatable[] eaters = { new Human() };     // { new Robot() } does not compile
        int lunches = 0;
        for (Eatable e : eaters) {
            e.eat();
            lunches++;
        }
        System.out.println("Lunches ordered: " + lunches);   // 1
    }
}
