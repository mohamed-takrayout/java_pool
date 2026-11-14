package _42.spring.service.application;

import java.util.NoSuchElementException;

import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import _42.spring.service.models.User;
import _42.spring.service.repositories.UsersRepository;
import _42.spring.service.repositories.UsersRepositoryJdbcTemplateImpl;

public class Main {

    public static void main(String[] args) {
        try {
            Long lastId = 100L;
            ApplicationContext context = new ClassPathXmlApplicationContext("context.xml");
            System.out.println("\n=================using UsersRepository =================\n");
            UsersRepository usersRepository = context.getBean("usersRepositoryJdbc", UsersRepository.class);
            User user = new User(null, "alvares1@gmail.com");
            System.out.println("----------------all records before adding new user -----------------------");
            System.out.println(usersRepository.findAll());
            System.out.println("-------------------search for the user with id 1--------------------");
            usersRepository.save(user);
            try {
                User lastUser = usersRepository.findAll().getLast();
                lastId = lastUser.getIdentifier();
                System.out.println("last user found using findAll then getLast is :" + lastUser);
            } catch (NoSuchElementException ex) {
            }
            System.out.println(usersRepository.findById(1L));
            System.out.println("-------------------all records after adding new one are --------------------");
            System.out.println(usersRepository.findAll());
            System.out.println("-------------------all records after deleting user with id " + lastId + "--------------------");
            usersRepository.delete(lastId);
            System.out.println(usersRepository.findAll());
            System.out.println("\n=================using JdbcTemplate =================\n");
            UsersRepositoryJdbcTemplateImpl template = context.getBean("usersRepositoryJdbcTemplate", UsersRepositoryJdbcTemplateImpl.class);
            System.out.println("----------------all records before adding new user -----------------------");
            System.out.println(template.findAll());
            template.save(user);
            try {
                User lastUser = usersRepository.findAll().getLast();
                lastId = lastUser.getIdentifier();
                System.out.println("last user found using findAll then getLast is :" + lastUser);
            } catch (NoSuchElementException ex) {
            }
            System.out.println("-------------------search for the user with id 1--------------------");
            System.out.println(template.findById(1L));
            System.out.println("-------------------all records after adding new one are --------------------");
            System.out.println(template.findAll());
            System.out.println("-------------------all records after deleting user with id " + lastId + " --------------------");
            template.delete(lastId);
            System.out.println(template.findAll());
        } catch (User.MalformedEmailException | BeansException ex) {
            System.err.println(ex.getMessage());
        }

    }
}
