package m7.lab.Command;

import java.util.logging.Level;
import java.util.logging.Logger;

public class TVOffCommand implements ICommand {
    private final Television tv;
    private final Logger logger = Logger.getLogger(TVOffCommand.class.getName());

    public TVOffCommand(Television tv) {
        this.tv = tv;
    }

    @Override
    public void execute() {
        logger.log(Level.INFO, "Executing TVOffCommand for " + tv.getName());
        tv.off();
    }

    @Override
    public void undo() {
        logger.log(Level.INFO, "Undoing TVOffCommand for " + tv.getName());
        tv.on();
    }

    @Override
    public String getName() {
        return "TVOff(" + tv.getName() + ")";
    }
}