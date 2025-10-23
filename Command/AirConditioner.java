package m7.lab.Command;

public class AirConditioner {
    private final String name;
    private boolean on = false;
    private String mode = "AUTO";

    public AirConditioner(String name) {
        this.name = name;
    }

    public void on() {
        if (!on) {
            on = true;
            System.out.println(name + ": AC is ON");
        } else {
            System.out.println(name + ": AC was already ON");
        }
    }

    public void off() {
        if (on) {
            on = false;
            System.out.println(name + ": AC is OFF");
        } else {
            System.out.println(name + ": AC was already OFF");
        }
    }

    public void setMode(String newMode) {
        System.out.println(name + ": Mode changed from " + mode + " to " + newMode);
        mode = newMode;
    }

    public String getMode() {
        return mode;
    }

    public boolean isOn() {
        return on;
    }

    public String getName() {
        return name;
    }
}