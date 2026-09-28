package fr._42.chat.app;

import java.util.List;

import fr._42.chat.models.User;
import fr._42.chat.repositories.DataSource;
import fr._42.chat.repositories.UsersRepository;
import fr._42.chat.repositories.UsersRepositoryJdbcImpl;

public class Program {

    public static void main(String[] args) {
        try {
            UsersRepository usersRepositories;
            usersRepositories = new UsersRepositoryJdbcImpl(DataSource.getInstance());

            List<User> users = usersRepositories.findAll(2, 6);
            users.forEach(System.out::println);
        } finally {
            DataSource.getInstance().close();
        }

    }
}
