package slide11_rectangle_square.before;

public class Main {
    // Written for Rectangle. Width 5, height 4, so it expects 20.
    static void resize(Rectangle r) {
        r.setWidth(5);
        r.setHeight(4);
        System.out.println("Area: " + r.area());
    }

    public static void main(String[] args) {
        resize(new Rectangle());    // 20
        resize(new Square());       // 16: setHeight(4) also set the width to 4
    }
}
