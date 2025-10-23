package m7.lab.Command;

import java.util.logging.Level;
import java.util.logging.Logger;

public class TVOnCommand implements ICommand {
    private final Television tv;
    private final Logger logger = Logger.getLogger(TVOnCommand.class.getName());

    public TVOnCommand(Television tv) {
        this.tv = tv;
    }

    @Override
    public void execute() {
        logger.log(Level.INFO, "Executing TVOnCommand for " + tv.getName());
        tv.on();
    }

    @Override
    public void undo() {
        logger.log(Level.INFO, "Undoing TVOnCommand for " + tv.getName());
        tv.off();
    }

    @Override
    public String getName() {
        return "TVOn(" + tv.getName() + ")";
    }
}