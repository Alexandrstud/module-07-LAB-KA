package m7.lab.Command;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.logging.Level;
import java.util.logging.Logger;

public class RemoteControl {
    private ICommand onCommand;
    private ICommand offCommand;
    private final Deque<ICommand> history = new ArrayDeque<>();
    private final Logger logger = Logger.getLogger(RemoteControl.class.getName());

    public void setCommands(ICommand onCommand, ICommand offCommand) {
        this.onCommand = onCommand;
        this.offCommand = offCommand;
        logger.log(Level.INFO, "Commands set. ON: " + (onCommand == null ? "null" : onCommand.getName())
                + " OFF: " + (offCommand == null ? "null" : offCommand.getName()));
    }

    public void pressOnButton() {
        if (onCommand == null) {
            System.out.println("On-button: no command assigned.");
            logger.log(Level.WARNING, "Attempt to press On with no command assigned.");
            return;
        }
        try {
            onCommand.execute();
            history.addLast(onCommand);
            logger.log(Level.INFO, "Pressed On: " + onCommand.getName());
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error executing onCommand: " + e.getMessage(), e);
            System.out.println("Error executing on-command: " + e.getMessage());
        }
    }

    public void pressOffButton() {
        if (offCommand == null) {
            System.out.println("Off-button: no command assigned.");
            logger.log(Level.WARNING, "Attempt to press Off with no command assigned.");
            return;
        }
        try {
            offCommand.execute();
            history.addLast(offCommand);
            logger.log(Level.INFO, "Pressed Off: " + offCommand.getName());
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error executing offCommand: " + e.getMessage(), e);
            System.out.println("Error executing off-command: " + e.getMessage());
        }
    }

    public void pressUndoButton() {
        if (history.isEmpty()) {
            System.out.println("Undo: no commands to undo.");
            logger.log(Level.WARNING, "Attempt to undo with empty history.");
            return;
        }
        ICommand last = history.removeLast();
        try {
            last.undo();
            logger.log(Level.INFO, "Undone command: " + last.getName());
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error undoing command: " + e.getMessage(), e);
            System.out.println("Error undoing command: " + e.getMessage());
        }
    }

    public int historySize() {
        return history.size();
    }

    public void printHistory() {
        if (history.isEmpty()) {
            System.out.println("History: (empty)");
            return;
        }
        System.out.println("History (oldest -> newest):");
        for (ICommand cmd : history) {
            System.out.println(" - " + cmd.getName());
        }
    }
}