package slide09_shapes.before;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Object> shapes = List.of(new Circle(1), new Square(2));
        System.out.printf("Total area: %.2f%n", new AreaCalculator().totalArea(shapes));   // 7.14

        // Add a Triangle: write the class, then open AreaCalculator for another else-if,
        // and every other method that checks the type (perimeter, draw...).
    }
}
