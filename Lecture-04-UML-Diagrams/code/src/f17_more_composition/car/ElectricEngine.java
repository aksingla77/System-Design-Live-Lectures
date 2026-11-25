package f17_more_composition.car;

public class ElectricEngine implements Engine {
    @Override
    public String start() {
        return "Hmm (electric)";
    }
}
