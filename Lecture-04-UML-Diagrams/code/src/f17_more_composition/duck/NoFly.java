package f17_more_composition.duck;

public class NoFly implements FlyBehavior {
    @Override
    public void fly() {
        System.out.println("Can't fly");
    }
}
