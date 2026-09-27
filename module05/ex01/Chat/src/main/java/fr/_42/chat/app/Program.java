package fr._42.chat.app;

import java.time.format.DateTimeFormatter;

import fr._42.chat.models.Message;
import fr._42.chat.repositories.DataSource;
import fr._42.chat.repositories.MessagesRepository;
import fr._42.chat.repositories.MessagesRepositoryJdbcImpl;

public class Program {

    public static void main(String[] args) {
        try {
            MessagesRepository msgRepo = new MessagesRepositoryJdbcImpl(DataSource.getInstance());
            IO.println("Enter a message ID:");
            Long id = Long.valueOf(IO.readln());
            Message msg = msgRepo.findById(id).orElse(null);
            if (msg != null) {
                System.out.println("Message : {");
                System.out.println("id=" + msg.getId() + ",");
                System.out.println("author=" + msg.getAuthor() + ",");
                System.out.println("room=" + msg.getRoom() + ",");
                System.out.println("text=" + msg.getText() + ",");
                System.out.println("dateTime=" + msg.getDateTime().format(DateTimeFormatter.ofPattern("dd/MM/yy HH:mm")));
                System.out.println("}");
            } else {
                System.out.println("no message with id :" + id);
            }
        } finally {
            DataSource.getInstance().close();
        }
    }
}
