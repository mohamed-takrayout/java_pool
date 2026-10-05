package fr._42.services;

import fr._42.exceptions.AlreadyAuthenticatedException;
import fr._42.models.User;
import fr._42.repositories.UsersRepository;

public class UsersServiceImpl {

    UsersRepository usersRepository;

    public UsersServiceImpl(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    public boolean authenticate(String login, String password) {
        User usr = usersRepository.findByLogin(login);
        if (usr == null) {
            return false;
        }
        if (usr.getIsAuthenticated()) {
            throw new AlreadyAuthenticatedException();
        }
        if (!usr.getPassword().equals(password)) {
            return false;
        }
        usr.setIsAuthenticated(true);
        usersRepository.update(usr);
        return true;
    }
}
