package fr._42.sockets.models;

import java.time.LocalDateTime;
import java.util.Objects;

public class Message {

    private Long id;
    private Long sender;
    private Long roomId;
    private String text;
    private LocalDateTime date;

    public Message() {

    }

    public Message(Long sender, String text) {
        this.sender = sender;
        this.text = text;
    }

    public Message(Long id, Long sender, String text) {
        this.id = id;
        this.sender = sender;
        this.text = text;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getSender() {
        return sender;
    }

    public void setSender(Long sender) {
        this.sender = sender;
    }

    public Long getRoomId() {
        return roomId;
    }

    public void setRoomId(Long roomId) {
        this.roomId = roomId;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, sender, roomId, text, date);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Message other = (Message) obj;
        if (!Objects.equals(this.text, other.text)) {
            return false;
        }
        if (!Objects.equals(this.id, other.id)) {
            return false;
        }
        if (!Objects.equals(this.sender, other.sender)) {
            return false;
        }
        if (!Objects.equals(this.roomId, other.roomId)) {
            return false;
        }
        return Objects.equals(this.date, other.date);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Message{");
        sb.append("id=").append(id);
        sb.append(", sender=").append(sender);
        sb.append(", roomId=").append(roomId);
        sb.append(", text=").append(text);
        sb.append(", date=").append(date);
        sb.append('}');
        return sb.toString();
    }
}
