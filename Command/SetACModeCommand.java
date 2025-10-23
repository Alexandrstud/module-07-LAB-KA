package m7.lab.Command;

import java.util.logging.Level;
import java.util.logging.Logger;

public class SetACModeCommand implements ICommand {
    private final AirConditioner ac;
    private final String mode;
    private String previousMode = null;
    private final Logger logger = Logger.getLogger(SetACModeCommand.class.getName());

    public SetACModeCommand(AirConditioner ac, String mode) {
        this.ac = ac;
        this.mode = mode;
    }

    @Override
    public void execute() {
        logger.log(Level.INFO, "Executing SetACModeCommand for " + ac.getName() + " to " + mode);
        previousMode = ac.getMode();
        ac.setMode(mode);
    }

    @Override
    public void undo() {
        logger.log(Level.INFO, "Undoing SetACModeCommand for " + ac.getName() + ", restoring " + previousMode);
        if (previousMode != null) {
            ac.setMode(previousMode);
        }
    }

    @Override
    public String getName() {
        return "SetACMode(" + ac.getName() + "," + mode + ")";
    }
}