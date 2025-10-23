package m7.lab.Command;

public class Television {
    private final String name;
    private boolean on = false;

    public Television(String name) {
        this.name = name;
    }

    public void on() {
        if (!on) {
            on = true;
            System.out.println(name + ": TV is ON");
        } else {
            System.out.println(name + ": TV was already ON");
        }
    }

    public void off() {
        if (on) {
            on = false;
            System.out.println(name + ": TV is OFF");
        } else {
            System.out.println(name + ": TV was already OFF");
        }
    }

    public boolean isOn() {
        return on;
    }

    public String getName() {
        return name;
    }
}