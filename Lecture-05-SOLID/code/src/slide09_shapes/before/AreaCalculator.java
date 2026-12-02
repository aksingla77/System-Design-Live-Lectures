package slide09_shapes.before;

import java.util.List;

class AreaCalculator {
    double totalArea(List<Object> shapes) {
        double total = 0;
        for (Object s : shapes) {
            if (s instanceof Circle) {
                Circle c = (Circle) s;
                total += Math.PI * c.radius * c.radius;
            } else if (s instanceof Square) {
                Square q = (Square) s;
                total += q.side * q.side;
            }
            // Triangle? another else-if
        }
        return total;
    }
}
