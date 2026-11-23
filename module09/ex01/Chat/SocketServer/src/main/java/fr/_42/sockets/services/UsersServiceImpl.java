package fr._42.sockets.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import fr._42.sockets.models.User;
import fr._42.sockets.repositories.UsersRepository;

@Component
public class UsersServiceImpl implements UsersService {

    UsersRepository usersRepository;
    PasswordEncoder passwordEncoder;

    @Autowired
    public UsersServiceImpl(UsersRepository usersRepository, PasswordEncoder passwordEncoder) {
        this.usersRepository = usersRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public String signUp(String username, String password) {
        try {
            User user;
            user = new User(username, passwordEncoder.encode(password));
            usersRepository.save(user);
        } catch (Exception e) {
            return null;
        }
        return "Successful!";
    }

    @Override
    public User signIn(String username, String password) {
        Optional<User> user = usersRepository.findByUsername(username);
        if (user.isPresent() && !user.isEmpty()) {
            if (passwordEncoder.matches(password, user.get().getPassword())) {
                return user.get();
            }
        }
        return null;
    }

}
