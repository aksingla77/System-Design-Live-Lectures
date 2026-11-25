package f17_more_composition.duck;

public class Main {
    public static void main(String[] args) {
        Duck mallard = new Duck("Mallard", new FlyWithWings());
        Duck rubber = new Duck("Rubber duck", new NoFly());
        mallard.fly();
        rubber.fly();

        mallard.setFlyBehavior(new NoFly());    // hurt its wing: behaviour changes at runtime
        mallard.fly();
    }
}
