package m7.lab.Command;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class MacroCommand implements ICommand {
    private final List<ICommand> commands;
    private final Logger logger = Logger.getLogger(MacroCommand.class.getName());

    public MacroCommand(List<ICommand> commands) {
        this.commands = commands;
    }

    @Override
    public void execute() {
        logger.log(Level.INFO, "Executing MacroCommand with " + commands.size() + " sub-commands");
        for (ICommand cmd : commands) {
            cmd.execute();
        }
    }

    @Override
    public void undo() {
        logger.log(Level.INFO, "Undoing MacroCommand with " + commands.size() + " sub-commands");
        for (int i = commands.size() - 1; i >= 0; i--) {
            commands.get(i).undo();
        }
    }

    @Override
    public String getName() {
        return "MacroCommand(" + commands.size() + ")";
    }
}