package fr._42.services;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.Mock;
import org.mockito.Mockito;
import static org.mockito.Mockito.*;

import fr._42.exceptions.EntityNotFoundException;
import fr._42.models.User;
import fr._42.repositories.UsersRepository;
import fr._42.services.UsersServiceImpl;

public class UsersServiceImplTest {

    private UsersRepository usersRepository;

    private UsersServiceImpl usersService;

    @BeforeEach
    void setUp() {
        usersRepository = mock(UsersRepository.class);
        usersService = new UsersServiceImpl(usersRepository);
    }

    @Test
    void authenticatesWithCorrectPasswordAndUpdatesUser() {
        User user = new User(1L, "alvares", "passwd", false);
        when(usersRepository.findByLogin("alvares")).thenReturn(user);

        assertTrue(usersService.authenticate("alvares", "passwd"));
        assertTrue(user.getIsAuthenticated());
        verify(usersRepository, times(1)).update(user);
    }

    @Test
    void propagatesNotFoundForIncorrectLogin() {
        when(usersRepository.findByLogin("unknown"))
                .thenThrow(new EntityNotFoundException("User not found"));
        assertThrows(EntityNotFoundException.class, () -> usersService.authenticate("unknown", "passwd"));
        verify(usersRepository, never()).update(any(User.class));
    }

    @Test
    void returnsFalseAndDoesNotUpdateForIncorrectPassword() {
        User user = new User(1L, "alvares", "passwd", false);
        when(usersRepository.findByLogin("alvares")).thenReturn(user);

        assertFalse(usersService.authenticate("alvares", "wrongpasswd"));
        assertFalse(user.getIsAuthenticated());
        verify(usersRepository, never()).update(user);
    }
}
