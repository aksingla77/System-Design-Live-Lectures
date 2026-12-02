package slide18_switch.after;

public class Main {
    public static void main(String[] args) {
        new Switch(new LightBulb()).press();
        new Switch(new Fan()).press();          // Switch was not edited
    }
}
