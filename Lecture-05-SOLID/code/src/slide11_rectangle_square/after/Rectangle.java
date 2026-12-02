package slide11_rectangle_square.after;

class Rectangle implements Shape {
    private int width;
    private int height;

    void setWidth(int w) {
        width = w;
    }

    void setHeight(int h) {
        height = h;
    }

    @Override
    public int area() {
        return width * height;
    }
}
