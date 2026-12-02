package slide12_birds.before;

// A penguin can only swim. It can't fly, so it refuses.
class Penguin extends Bird {
    @Override
    void fly() {
        throw new UnsupportedOperationException("Penguins can't fly");
    }
}
