package m7.lab.Mediator;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ChatMediator implements IMediator {
    private final Map<String, Colleague> users = Collections.synchronizedMap(new LinkedHashMap<>());
    private final Map<String, ChatRoom> rooms = Collections.synchronizedMap(new LinkedHashMap<>());
    private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public void register(Colleague colleague) {
        if (colleague == null) return;
        synchronized (users) {
            if (users.containsKey(colleague.getName())) {
                colleague.receiveMessage(null, "Registration failed: name already registered.");
                return;
            }
            users.put(colleague.getName(), colleague);
            colleague.setMediator(this);
        }
        broadcastSystem(colleague.getName() + " has joined the chat.");
    }

    @Override
    public void unregister(Colleague colleague) {
        if (colleague == null) return;
        boolean removed;
        synchronized (users) {
            removed = users.remove(colleague.getName()) != null;
        }
        if (removed) {
            broadcastSystem(colleague.getName() + " has left the chat.");
        } else {
            colleague.receiveMessage(null, "Unregister failed: not registered.");
        }
        synchronized (rooms) {
            for (ChatRoom room : rooms.values()) {
                if (room.hasMember(colleague)) {
                    room.removeMember(colleague);
                }
            }
        }
    }

    @Override
    public void sendMessage(String message, Colleague sender) {
        if (sender == null) return;
        synchronized (users) {
            if (!users.containsKey(sender.getName())) {
                sender.receiveMessage(null, "Message not sent: you are not registered in mediator.");
                return;
            }
            String entry = timestamp() + " [" + sender.getName() + "->all] " + message;
            logGlobal(entry);
            for (Colleague c : users.values()) {
                if (!c.getName().equals(sender.getName())) {
                    c.receiveMessage(sender.getName(), message);
                }
            }
        }
    }

    @Override
    public void sendPrivateMessage(String message, Colleague sender, String recipientName) {
        if (sender == null) return;
        synchronized (users) {
            if (!users.containsKey(sender.getName())) {
                sender.receiveMessage(null, "Private message not sent: you are not registered in mediator.");
                return;
            }
            Colleague recipient = users.get(recipientName);
            if (recipient == null) {
                sender.receiveMessage(null, "Private message not sent: recipient '" + recipientName + "' not found.");
                return;
            }
            String entry = timestamp() + " [" + sender.getName() + "->" + recipientName + "] " + message;
            logGlobal(entry);
            recipient.receiveMessage(sender.getName() + " (private)", message);
            sender.receiveMessage(null, "Private message sent to " + recipientName + ".");
        }
    }

    @Override
    public boolean createRoom(String roomName) {
        if (roomName == null || roomName.isEmpty()) return false;
        synchronized (rooms) {
            if (rooms.containsKey(roomName)) return false;
            rooms.put(roomName, new ChatRoom(roomName));
        }
        broadcastSystem("Room created: " + roomName);
        return true;
    }

    @Override
    public boolean joinRoom(String roomName, Colleague colleague) {
        if (roomName == null || colleague == null) return false;
        synchronized (users) {
            if (!users.containsKey(colleague.getName())) {
                colleague.receiveMessage(null, "Cannot join room: you are not registered in mediator.");
                return false;
            }
        }
        ChatRoom room;
        synchronized (rooms) {
            room = rooms.get(roomName);
        }
        if (room == null) {
            colleague.receiveMessage(null, "Cannot join room: room '" + roomName + "' does not exist.");
            return false;
        }
        return room.addMember(colleague);
    }

    @Override
    public boolean leaveRoom(String roomName, Colleague colleague) {
        if (roomName == null || colleague == null) return false;
        ChatRoom room;
        synchronized (rooms) {
            room = rooms.get(roomName);
        }
        if (room == null) {
            colleague.receiveMessage(null, "Cannot leave room: room '" + roomName + "' does not exist.");
            return false;
        }
        boolean removed = room.removeMember(colleague);
        if (!removed) {
            colleague.receiveMessage(null, "Cannot leave room: you are not a member of '" + roomName + "'.");
        }
        return removed;
    }

    @Override
    public void sendRoomMessage(String roomName, String message, Colleague sender) {
        if (roomName == null || sender == null) return;
        ChatRoom room;
        synchronized (rooms) {
            room = rooms.get(roomName);
        }
        if (room == null) {
            sender.receiveMessage(null, "Room message not sent: room '" + roomName + "' does not exist.");
            return;
        }
        if (!room.hasMember(sender)) {
            sender.receiveMessage(null, "Room message not sent: you are not a member of '" + roomName + "'.");
            return;
        }
        room.broadcast(message, sender);
    }

    @Override
    public List<String> getRoomHistory(String roomName) {
        ChatRoom room;
        synchronized (rooms) {
            room = rooms.get(roomName);
        }
        if (room == null) return new ArrayList<>();
        return room.getHistory();
    }

    private void broadcastSystem(String message) {
        synchronized (users) {
            for (Colleague c : users.values()) {
                c.receiveMessage(null, timestamp() + " " + message);
            }
        }
    }

    private void logGlobal(String entry) {
    }

    private String timestamp() {
        return LocalDateTime.now().format(fmt);
    }
}