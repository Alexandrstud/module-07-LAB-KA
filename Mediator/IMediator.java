package m7.lab.Mediator;

import java.util.List;

public interface IMediator {
    void register(Colleague colleague);
    void unregister(Colleague colleague);
    void sendMessage(String message, Colleague sender);
    void sendPrivateMessage(String message, Colleague sender, String recipientName);
    boolean createRoom(String roomName);
    boolean joinRoom(String roomName, Colleague colleague);
    boolean leaveRoom(String roomName, Colleague colleague);
    void sendRoomMessage(String roomName, String message, Colleague sender);
    List<String> getRoomHistory(String roomName);
}