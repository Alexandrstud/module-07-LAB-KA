package m7.lab.Command;

import java.util.logging.Level;
import java.util.logging.Logger;

public class ACOffCommand implements ICommand {
    private final AirConditioner ac;
    private final Logger logger = Logger.getLogger(ACOffCommand.class.getName());

    public ACOffCommand(AirConditioner ac) {
        this.ac = ac;
    }

    @Override
    public void execute() {
        logger.log(Level.INFO, "Executing ACOffCommand for " + ac.getName());
        ac.off();
    }

    @Override
    public void undo() {
        logger.log(Level.INFO, "Undoing ACOffCommand for " + ac.getName());
        ac.on();
    }

    @Override
    public String getName() {
        return "ACOff(" + ac.getName() + ")";
    }
}