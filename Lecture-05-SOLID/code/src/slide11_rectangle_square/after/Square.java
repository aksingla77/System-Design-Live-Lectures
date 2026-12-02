package slide11_rectangle_square.after;

// A sibling of Rectangle, not a child. No setWidth or setHeight to break.
class Square implements Shape {
    private final int side;

    Square(int side) {
        this.side = side;
    }

    @Override
    public int area() {
        return side * side;
    }
}
