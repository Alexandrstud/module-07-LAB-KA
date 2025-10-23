package m7.lab.Command;

import java.util.logging.Level;
import java.util.logging.Logger;

public class LightOffCommand implements ICommand {
    private final Light light;
    private final Logger logger = Logger.getLogger(LightOffCommand.class.getName());

    public LightOffCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        logger.log(Level.INFO, "Executing LightOffCommand for " + light.getName());
        light.off();
    }

    @Override
    public void undo() {
        logger.log(Level.INFO, "Undoing LightOffCommand for " + light.getName());
        light.on();
    }

    @Override
    public String getName() {
        return "LightOff(" + light.getName() + ")";
    }
}