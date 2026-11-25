package f17_more_composition.car;

public class Main {
    public static void main(String[] args) {
        Car sedan = new Car(new PetrolEngine(), BodyType.SEDAN);
        Car suv = new Car(new ElectricEngine(), BodyType.SUV);
        sedan.start();
        suv.start();

        sedan.setEngine(new ElectricEngine());  // impossible if it were a PetrolSedan class
        sedan.start();
    }
}
