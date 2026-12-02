package slide11_rectangle_square.before;

class Rectangle {
    protected int width;
    protected int height;

    void setWidth(int w) {          // promise: changes only the width
        width = w;
    }

    void setHeight(int h) {         // promise: changes only the height
        height = h;
    }

    int area() {
        return width * height;
    }
}
