package slide12_birds.after;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Bird> birds = List.of(new Sparrow(), new Penguin());
        for (Bird bird : birds) {
            bird.eat();             // every bird can eat
        }

        List<FlyingBird> flyers = List.of(new Sparrow());
        for (FlyingBird bird : flyers) {
            bird.fly();
        }
        // List<FlyingBird> flyers = List.of(new Penguin());   does not compile

        new Penguin().swim();
    }
}
