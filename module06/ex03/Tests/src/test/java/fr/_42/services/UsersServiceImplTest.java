package fr._42.services;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import fr._42.exceptions.EntityNotFoundException;
import fr._42.models.User;
import fr._42.repositories.UsersRepository;

public class UsersServiceImplTest {

    private UsersRepository usersRepositoryMock;
    private UsersServiceImpl usersService;

    @BeforeEach
    public void init() {
        usersRepositoryMock = mock(UsersRepository.class);
        usersService = new UsersServiceImpl(usersRepositoryMock);
    }

    @Test
    void authenticatesWithCorrectPasswordAndUpdatesUser() {
        User user = new User(1L, "alvares", "passwd", false);
        when(usersRepositoryMock.findByLogin("alvares")).thenReturn(user);

        assertTrue(usersService.authenticate("alvares", "passwd"));
        assertTrue(user.getIsAuthenticated());
        verify(usersRepositoryMock, times(1)).update(user);
    }

    @Test
    void propagatesNotFoundForIncorrectLogin() {
        when(usersRepositoryMock.findByLogin("unknown"))
                .thenThrow(new EntityNotFoundException("User not found"));
        assertThrows(EntityNotFoundException.class, () -> usersService.authenticate("unknown", "passwd"));
        verify(usersRepositoryMock, never()).update(any(User.class));
    }

    @Test
    void returnsFalseAndDoesNotUpdateForIncorrectPassword() {
        User user = new User(1L, "alvares", "passwd", false);
        when(usersRepositoryMock.findByLogin("alvares")).thenReturn(user);

        assertFalse(usersService.authenticate("alvares", "wrongpasswd"));
        assertFalse(user.getIsAuthenticated());
        verify(usersRepositoryMock, never()).update(user);
    }
}
