package m7.lab.Mediator;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ChatRoom {
    private final String name;
    private final Map<String, Colleague> members = Collections.synchronizedMap(new LinkedHashMap<>());
    private final List<String> history = Collections.synchronizedList(new ArrayList<>());
    private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public ChatRoom(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public boolean addMember(Colleague c) {
        if (c == null) return false;
        synchronized (members) {
            if (members.containsKey(c.getName())) return false;
            members.put(c.getName(), c);
        }
        String sys = timestamp() + " [room:" + name + "] " + c.getName() + " joined";
        addHistory(sys);
        broadcastSystem(sys);
        return true;
    }

    public boolean removeMember(Colleague c) {
        if (c == null) return false;
        boolean removed;
        synchronized (members) {
            removed = members.remove(c.getName()) != null;
        }
        if (removed) {
            String sys = timestamp() + " [room:" + name + "] " + c.getName() + " left";
            addHistory(sys);
            broadcastSystem(sys);
        }
        return removed;
    }

    public void broadcast(String message, Colleague sender) {
        String entry = timestamp() + " [" + sender.getName() + "->room:" + name + "] " + message;
        addHistory(entry);
        synchronized (members) {
            for (Colleague c : members.values()) {
                if (!c.getName().equals(sender.getName())) {
                    c.receiveMessage(sender.getName(), message);
                }
            }
        }
    }

    public boolean sendPrivate(String message, Colleague sender, String recipientName) {
        Colleague recipient;
        synchronized (members) {
            recipient = members.get(recipientName);
        }
        if (recipient == null) {
            return false;
        }
        String entry = timestamp() + " [" + sender.getName() + "->" + recipientName + " in room:" + name + "] " + message;
        addHistory(entry);
        recipient.receiveMessage(sender.getName() + " (private in " + name + ")", message);
        sender.receiveMessage(null, "Private message sent to " + recipientName + " in room " + name + ".");
        return true;
    }

    private void broadcastSystem(String systemMessage) {
        synchronized (members) {
            for (Colleague c : members.values()) {
                c.receiveMessage(null, systemMessage);
            }
        }
    }

    private void addHistory(String entry) {
        history.add(entry);
    }

    public List<String> getHistory() {
        synchronized (history) {
            return new ArrayList<>(history);
        }
    }

    public boolean hasMember(Colleague c) {
        synchronized (members) {
            return members.containsKey(c.getName());
        }
    }

    private String timestamp() {
        return LocalDateTime.now().format(fmt);
    }
}