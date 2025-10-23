package m7.lab.Command;

import java.util.logging.Level;
import java.util.logging.Logger;

public class ACOnCommand implements ICommand {
    private final AirConditioner ac;
    private final Logger logger = Logger.getLogger(ACOnCommand.class.getName());

    public ACOnCommand(AirConditioner ac) {
        this.ac = ac;
    }

    @Override
    public void execute() {
        logger.log(Level.INFO, "Executing ACOnCommand for " + ac.getName());
        ac.on();
    }

    @Override
    public void undo() {
        logger.log(Level.INFO, "Undoing ACOnCommand for " + ac.getName());
        ac.off();
    }

    @Override
    public String getName() {
        return "ACOn(" + ac.getName() + ")";
    }
}