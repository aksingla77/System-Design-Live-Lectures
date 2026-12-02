package slide12_birds.before;

class Bird {
    void eat() {
        System.out.println(getClass().getSimpleName() + " eats");
    }

    void fly() {                    // every Bird promises fly()
        System.out.println(getClass().getSimpleName() + " flies");
    }
}
