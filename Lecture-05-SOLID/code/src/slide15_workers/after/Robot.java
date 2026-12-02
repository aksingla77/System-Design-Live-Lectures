package slide15_workers.after;

class Robot implements Workable {
    @Override
    public void work() {
        System.out.println("Robot works");
    }
}
