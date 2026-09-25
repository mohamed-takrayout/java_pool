package fr._42.chat.repositories;

public interface MessagesRepository {
	Optional<Message> findById(Long id);
}