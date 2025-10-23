package m7.lab.Mediator;

public class User extends Colleague {

    public User(String name) {
        super(name);
    }

    @Override
    public void receiveMessage(String from, String message) {
        if (from == null) {
            System.out.println("[" + name + "] (system): " + message);
        } else {
            System.out.println("[" + name + "] " + from + ": " + message);
        }
    }
}