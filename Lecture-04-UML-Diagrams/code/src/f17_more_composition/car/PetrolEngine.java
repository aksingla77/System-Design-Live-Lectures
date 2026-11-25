package f17_more_composition.car;

public class PetrolEngine implements Engine {
    @Override
    public String start() {
        return "Vroom (petrol)";
    }
}
