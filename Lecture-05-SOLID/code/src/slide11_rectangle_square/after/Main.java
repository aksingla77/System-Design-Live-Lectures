package slide11_rectangle_square.after;

import java.util.List;

public class Main {
    static void resize(Rectangle r) {
        r.setWidth(5);
        r.setHeight(4);
        System.out.println("Area: " + r.area());
    }

    public static void main(String[] args) {
        resize(new Rectangle());    // 20
        // resize(new Square(4));   // does not compile: a Square is not a Rectangle anymore

        Rectangle r = new Rectangle();
        r.setWidth(5);
        r.setHeight(4);
        for (Shape s : List.of(r, new Square(4))) {
            System.out.println("Shape area: " + s.area());
        }
    }
}
