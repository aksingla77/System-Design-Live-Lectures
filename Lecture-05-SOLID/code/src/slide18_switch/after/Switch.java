package slide18_switch.after;

// Knows only the interface. Works with devices that don't exist yet.
class Switch {
    private final Switchable device;

    Switch(Switchable device) {
        this.device = device;
    }

    void press() {
        device.turnOn();
    }
}
