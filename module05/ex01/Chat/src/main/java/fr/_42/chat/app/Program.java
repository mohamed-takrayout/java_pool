package fr._42.chat.app;

import fr._42.chat.models.Message;
import fr._42.chat.repositories.DataSource;
import fr._42.chat.repositories.MessagesRepository;
import fr._42.chat.repositories.MessagesRepositoryJdbcImpl;

import java.util.Optional;

public class Program {
	public static void main(String[] args) {
		System.out.println("Hello World!");
		MessagesRepository msgRepo = new MessagesRepositoryJdbcImpl(DataSource.getInstance());
		Optional<Message> msg = msgRepo.findById(1L);
		if (msg.isPresent()){
			System.out.println(msg.get());
		}
		else {
			System.out.println("no data in message");
		}
	}
}