package slide12_birds.before;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Bird> birds = List.of(new Sparrow(), new Penguin());
        for (Bird bird : birds) {
            bird.fly();             // works for Sparrow, crashes at Penguin
        }
    }
}
