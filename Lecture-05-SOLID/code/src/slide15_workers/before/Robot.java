package slide15_workers.before;

class Robot implements Worker {
    @Override
    public void work() {
        System.out.println("Robot works");
    }

    @Override
    public void eat() {
        // forced to write this. A robot doesn't eat.
    }
}
