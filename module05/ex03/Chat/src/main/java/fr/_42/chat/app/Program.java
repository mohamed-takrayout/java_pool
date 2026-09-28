package fr._42.chat.app;

import java.time.LocalDateTime;
import java.util.Optional;

import fr._42.chat.exceptions.NotSavedSubEntityException;
import fr._42.chat.models.Message;
import fr._42.chat.repositories.DataSource;
import fr._42.chat.repositories.MessagesRepository;
import fr._42.chat.repositories.MessagesRepositoryJdbcImpl;

public class Program {

    public static void main(String[] args) {
        try {
            MessagesRepository msgRepo = new MessagesRepositoryJdbcImpl(DataSource.getInstance());
            Long id = 11L;
            Optional<Message> messageOptional = msgRepo.findById(id);
            if (messageOptional.isPresent()) {
                Message message = messageOptional.get();
                System.out.println(message);
                message.setText("Bye1");
                message.setDateTime(LocalDateTime.now());
                msgRepo.update(message);
            }
            System.out.println("fetch message again in database using findById : " + id);
            System.out.println(msgRepo.findById(id).orElse(null));
        } catch (NotSavedSubEntityException e) {
            System.err.println(e);
        } finally {
            DataSource.getInstance().close();
        }
    }
}
