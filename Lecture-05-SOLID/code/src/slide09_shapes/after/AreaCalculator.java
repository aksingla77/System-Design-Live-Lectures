package slide09_shapes.after;

import java.util.List;

class AreaCalculator {
    double totalArea(List<Shape> shapes) {
        double total = 0;
        for (Shape s : shapes) {
            total += s.area();
        }
        return total;
    }
}
