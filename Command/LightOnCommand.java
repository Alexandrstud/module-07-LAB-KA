package m7.lab.Command;

import java.util.logging.Level;
import java.util.logging.Logger;

public class LightOnCommand implements ICommand {
    private final Light light;
    private final Logger logger = Logger.getLogger(LightOnCommand.class.getName());

    public LightOnCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        logger.log(Level.INFO, "Executing LightOnCommand for " + light.getName());
        light.on();
    }

    @Override
    public void undo() {
        logger.log(Level.INFO, "Undoing LightOnCommand for " + light.getName());
        light.off();
    }

    @Override
    public String getName() {
        return "LightOn(" + light.getName() + ")";
    }
}