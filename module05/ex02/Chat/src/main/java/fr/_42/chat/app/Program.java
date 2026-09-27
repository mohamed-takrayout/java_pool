package fr._42.chat.app;

import java.time.LocalDateTime;
import java.util.ArrayList;

import fr._42.chat.exceptions.NotSavedSubEntityException;
import fr._42.chat.models.Message;
import fr._42.chat.models.Room;
import fr._42.chat.models.User;
import fr._42.chat.repositories.DataSource;
import fr._42.chat.repositories.MessagesRepository;
import fr._42.chat.repositories.MessagesRepositoryJdbcImpl;

public class Program {

    public static void main(String[] args) {
        try {
            MessagesRepository msgRepo = new MessagesRepositoryJdbcImpl(DataSource.getInstance());
            User creator = new User(5L, "user", "user", new ArrayList(), new ArrayList());
            User author = creator;
            Room room = new Room(3L, "room", creator, new ArrayList());
            Message message = new Message(null, author, room, "Hello!", LocalDateTime.now());
            msgRepo.save(message);
            System.out.println(message.getId());
        } catch(NotSavedSubEntityException e){
            System.err.println(e);
        } finally {
            DataSource.getInstance().close();
        }
    }
}
