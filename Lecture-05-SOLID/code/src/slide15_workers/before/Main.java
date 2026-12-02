package slide15_workers.before;

public class Main {
    public static void main(String[] args) {
        Worker[] staff = { new Human(), new Robot() };

        int lunches = 0;
        for (Worker w : staff) {
            w.eat();
            lunches++;
        }
        System.out.println("Lunches ordered: " + lunches);   // 2. One is for the robot.
    }
}
