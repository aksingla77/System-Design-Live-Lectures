package slide18_switch.before;

// Business logic creates a detail itself.
// Same switch for a fan? We have to rewrite Switch.
class Switch {
    private final LightBulb bulb = new LightBulb();

    void press() {
        bulb.turnOn();
    }
}
