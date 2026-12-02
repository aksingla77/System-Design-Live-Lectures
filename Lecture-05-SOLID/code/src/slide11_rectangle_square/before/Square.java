package slide11_rectangle_square.before;

// A square IS A rectangle in maths. In code?
class Square extends Rectangle {
    @Override
    void setWidth(int w) {
        width = w;
        height = w;
    }

    @Override
    void setHeight(int h) {
        width = h;
        height = h;
    }
}
