package fr._42.chat.models;

import java.util.List;
import java.util.Objects;

public class Chatroom {

    private Long id;
    private String name;
    private User owner;
    private List<Message> messages;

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

    public Chatroom(Long id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Chatroom chatroom = (Chatroom) obj;
        if (!getId().equals(chatroom.getId())) {
            return false;
        }
        if (!getName().equals(chatroom.getName())) {
            return false;
        }
        if (!getOwner().equals(chatroom.getOwner())) {
            return false;
        }
        return Objects.equals(getMessages(), chatroom.getMessages());
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, owner, messages);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Chatroom{");
        sb.append("id=").append(id);
        sb.append(", name=").append(name);
        sb.append(", owner=").append(owner);
        sb.append(", messages=").append(messages);
        sb.append('}');
        return sb.toString();
    }
}
