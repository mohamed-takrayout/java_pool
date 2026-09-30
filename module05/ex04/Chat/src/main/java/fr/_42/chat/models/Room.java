package fr._42.chat.models;

import java.util.List;
import java.util.Objects;

public class Room {

    private Long id;
    private String name;
    private User owner;
    private List<Message> messages;

    public Room() {

    }

    public Room(Long id) {
        this.id = id;
    }

    public Room(Long id, String name, User owner, List<Message> messages) {
        this.id = id;
        this.messages = messages;
        this.name = name;
        this.owner = owner;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public User getOwner() {
        return owner;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }

    public List<Message> getMessages() {
        return messages;
    }

    public void setMessages(List<Message> messages) {
        this.messages = messages;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Room Room = (Room) obj;
        if (!getId().equals(Room.getId())) {
            return false;
        }
        if (!getName().equals(Room.getName())) {
            return false;
        }
        if (!getOwner().equals(Room.getOwner())) {
            return false;
        }
        return Objects.equals(getMessages(), Room.getMessages());
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, owner, messages);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Room{");
        sb.append("id=").append(id);
        sb.append(", name=").append(name);
        sb.append(", owner=").append(owner);
        sb.append(", messages=").append(messages);
        sb.append('}');
        return sb.toString();
    }
}
