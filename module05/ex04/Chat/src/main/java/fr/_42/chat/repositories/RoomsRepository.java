package fr._42.chat.repositories;

import java.util.Optional;

import fr._42.chat.models.Room;

public interface RoomsRepository {

    Optional<Room> findById(Long id);
}
