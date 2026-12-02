package slide15_workers.after;

class Human implements Workable, Eatable {
    @Override
    public void work() {
        System.out.println("Human works");
    }

    @Override
    public void eat() {
        System.out.println("Human eats lunch");
    }
}
