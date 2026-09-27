package fr._42.chat.repositories;

import java.util.Optional;

public interface Repository<T> {

    Optional<T> findById(Long id);
}
