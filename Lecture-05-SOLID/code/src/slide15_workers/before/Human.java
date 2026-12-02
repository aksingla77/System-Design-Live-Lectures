package slide15_workers.before;

class Human implements Worker {
    @Override
    public void work() {
        System.out.println("Human works");
    }

    @Override
    public void eat() {
        System.out.println("Human eats lunch");
    }
}
