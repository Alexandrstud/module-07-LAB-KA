package m7.lab.Mediator;

public abstract class Colleague {
    protected IMediator mediator;
    protected final String name;

    protected Colleague(String name) {
        this.name = name;
    }

    public void setMediator(IMediator mediator) {
        this.mediator = mediator;
    }

    public String getName() {
        return name;
    }

    public void send(String message) {
        if (mediator == null) {
            receiveMessage(null, "Cannot send message: not connected to a mediator.");
            return;
        }
        mediator.sendMessage(message, this);
    }

    public void sendPrivate(String recipientName, String message) {
        if (mediator == null) {
            receiveMessage(null, "Cannot send private message: not connected to a mediator.");
            return;
        }
        mediator.sendPrivateMessage(message, this, recipientName);
    }

    public void joinRoom(String roomName) {
        if (mediator == null) {
            receiveMessage(null, "Cannot join room: not connected to a mediator.");
            return;
        }
        mediator.joinRoom(roomName, this);
    }

    public void leaveRoom(String roomName) {
        if (mediator == null) {
            receiveMessage(null, "Cannot leave room: not connected to a mediator.");
            return;
        }
        mediator.leaveRoom(roomName, this);
    }

    public void sendRoom(String roomName, String message) {
        if (mediator == null) {
            receiveMessage(null, "Cannot send room message: not connected to a mediator.");
            return;
        }
        mediator.sendRoomMessage(roomName, message, this);
    }

    public abstract void receiveMessage(String from, String message);
}