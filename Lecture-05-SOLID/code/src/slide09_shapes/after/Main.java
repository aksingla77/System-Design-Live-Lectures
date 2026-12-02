package slide09_shapes.after;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Shape> shapes = List.of(new Circle(1), new Square(2), new Triangle(4, 3));
        System.out.printf("Total area: %.2f%n", new AreaCalculator().totalArea(shapes));

        // 13.14. The triangle can't be forgotten: Triangle must implement area() to compile.
    }
}
