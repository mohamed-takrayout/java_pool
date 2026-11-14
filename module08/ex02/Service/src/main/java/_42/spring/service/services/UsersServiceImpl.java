package _42.spring.service.services;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import _42.spring.service.models.User;
import _42.spring.service.repositories.UsersRepository;

@Component
public class UsersServiceImpl implements UsersService {

    UsersRepository usersRepository;

    @Autowired
    public UsersServiceImpl(@Qualifier("usersRepositoryJdbcTemplateImpl") UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    @Override
    public String signUp(String email) {
        User user;
        try {
            user = new User(null, email);
            UUID password = UUID.randomUUID();
            usersRepository.save(user);
            return password.toString();
        } catch (User.MalformedEmailException ex) {
            System.err.println(ex.getMessage());
        }
        return null;
    }

}
