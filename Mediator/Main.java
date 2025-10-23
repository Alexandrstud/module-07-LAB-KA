package m7.lab.Mediator;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        ChatMediator mediator = new ChatMediator();

        User alice = new User("Alice");
        User bob = new User("Bob");
        User charlie = new User("Charlie");
        User dave = new User("Dave");

        mediator.register(alice);
        mediator.register(bob);
        mediator.register(charlie);

        alice.send("Hello everyone!");
        bob.send("Hi Alice!");
        charlie.send("Good morning!");

        dave.send("Am I heard?");

        mediator.register(dave);
        dave.send("Now I'm registered.");

        bob.sendPrivate("Alice", "This is a private note.");
        alice.sendPrivate("Eve", "Are you there?");

        mediator.createRoom("sports");
        alice.joinRoom("sports");
        bob.joinRoom("sports");
        charlie.joinRoom("sports");

        alice.sendRoom("sports", "Anyone watching the game tonight?");
        bob.sendRoom("sports", "Yes, I am!");

        List<String> sportsHistory = mediator.getRoomHistory("sports");
        System.out.println("\nRoom 'sports' history:");
        for (String h : sportsHistory) {
            System.out.println(h);
        }

        charlie.leaveRoom("sports");
        mediator.unregister(bob);

        bob.send("Can I still send?");

        mediator.createRoom("movies");
        dave.joinRoom("movies");
        dave.sendRoom("movies", "Movie night on Friday?");
        dave.leaveRoom("movies");
    }
}