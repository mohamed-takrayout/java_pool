package fr._42.chat.models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class Message {

    private Long id;
    private User author;
    private Room room;
    private String text;
    private LocalDateTime date;

    public Message(Long id) {
        this.id = id;
    }

    public Message(Long id, User author, Room room, String text, LocalDateTime date) {
        this.author = author;
        this.date = date;
        this.id = id;
        this.room = room;
        this.text = text;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getAuthor() {
        return author;
    }

    public void setAuthor(User author) {
        this.author = author;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public LocalDateTime getDateTime() {
        return date;
    }

    public void setDateTime(LocalDateTime date) {
        this.date = date;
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
        final Message msg = (Message) obj;
        if (!Objects.equals(this.text, msg.text)) {
            return false;
        }
        if (!Objects.equals(this.id, msg.id)) {
            return false;
        }
        if (!Objects.equals(this.author, msg.author)) {
            return false;
        }
        if (!Objects.equals(this.room, msg.room)) {
            return false;
        }
        return Objects.equals(this.date, msg.date);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.author, this.room, this.text, this.date);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Message{");
        sb.append("id=").append(id);
        sb.append(", author=").append(author);
        sb.append(", room=").append(room);
        sb.append(", text=").append(text);
        sb.append(", date=");
        if (date != null) {
            sb.append(date.format(DateTimeFormatter.ofPattern("dd/MM/yy HH:mm")));
        } else {
            sb.append("null");
        }
        sb.append("}");
        return sb.toString();
    }

}
