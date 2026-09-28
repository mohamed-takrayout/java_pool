package fr._42.chat.repositories;

import java.util.List;
import java.util.Optional;

import fr._42.chat.models.User;

public interface UsersRepository {

    Optional<User> findById(Long id);

    List<User> findAll(int page, int size);
}
