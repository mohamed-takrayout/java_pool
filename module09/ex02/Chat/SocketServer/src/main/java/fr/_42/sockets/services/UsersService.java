package fr._42.sockets.services;

import fr._42.sockets.models.User;

public interface UsersService {

    String signUp(String username, String password);

    User signIn(String username, String password);
}
