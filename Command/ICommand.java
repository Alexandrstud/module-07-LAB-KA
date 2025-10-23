package m7.lab.Command;

public interface ICommand {
    void execute();
    void undo();
    String getName();
}