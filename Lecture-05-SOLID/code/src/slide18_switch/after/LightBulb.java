package slide18_switch.after;

class LightBulb implements Switchable {
    @Override
    public void turnOn() {
        System.out.println("Bulb is on");
    }
}
