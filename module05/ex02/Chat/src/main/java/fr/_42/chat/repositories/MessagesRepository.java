package fr._42.chat.repositories;

import java.util.Optional;

import fr._42.chat.models.Message;

public interface MessagesRepository {

    Optional<Message> findById(Long id);
}
