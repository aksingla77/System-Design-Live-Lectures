package f17_more_composition.car;

// One Car class instead of PetrolSedan, ElectricSedan, PetrolSUV, ElectricSUV
public class Car {
    private Engine engine;
    private final BodyType body;

    public Car(Engine engine, BodyType body) {
        this.engine = engine;
        this.body = body;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    public void start() {
        System.out.println(body + ": " + engine.start());
    }
}
