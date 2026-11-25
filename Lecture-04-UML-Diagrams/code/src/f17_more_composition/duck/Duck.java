package f17_more_composition.duck;

public class Duck {
    private final String name;
    private FlyBehavior flyBehavior;    // has-a, instead of every duck inheriting fly()

    public Duck(String name, FlyBehavior flyBehavior) {
        this.name = name;
        this.flyBehavior = flyBehavior;
    }

    public void setFlyBehavior(FlyBehavior flyBehavior) {
        this.flyBehavior = flyBehavior;
    }

    public void fly() {
        System.out.print(name + ": ");
        flyBehavior.fly();              // delegation
    }
}
